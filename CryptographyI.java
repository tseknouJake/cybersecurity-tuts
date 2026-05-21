public final class CryptographyI {
    private CryptographyI() {
        // Utility class.
    }

    /**
     * Lab 1.1: Vigenere-style encryption exposed as a block cipher.
     *
     * Required by the lab:
     * - accept an arbitrary ASCII message
     * - apply the cipher with the provided key
     * - encode the encrypted text as UTF-8
     * - split it into 64-bit blocks
     * - return those blocks as a long[]
     */
    public static long[] encrypt(String message, String key) {
        requireText(message, "message");
        requireKey(key);

        // TODO:
        // 1. Apply the Vigenere encryption step to message using key.
        // 2. Convert the encrypted string to UTF-8 bytes.
        // 3. Pack the bytes into 64-bit long blocks.
        // 4. Return the block array.

        String actualKey;

        for (int i = 0; i < message.length(); i++) {
            actualKey = message.charAt(i);

        }

    }

    /**
     * Lab 1.2: Reverse encrypt(String, String).
     *
     * Required by the lab:
     * - accept the long[] produced by encrypt
     * - reverse the 64-bit block encoding
     * - undo the Vigenere step with the same key
     * - return the original plaintext
     */
    public static String decrypt(long[] ciphertext, String key) {
        requireBlocks(ciphertext, "ciphertext");
        requireKey(key);

        // TODO:
        // 1. Unpack 64-bit blocks into UTF-8 bytes.
        // 2. Decode the bytes into the encrypted string.
        // 3. Reverse the Vigenere encryption step using key.
        // 4. Return the plaintext.
        throw new UnsupportedOperationException("TODO: implement Lab 1.2 decryption");
    }

    /**
     * Lab 2: Counter-mode encryption built on top of the block-cipher function.
     *
     * The nonce/counter value is separated so tests can be deterministic.
     */
    public static long[] encryptCounterMode(String message, String key, long nonce) {
        requireText(message, "message");
        requireKey(key);

        // TODO:
        // 1. Encode the plaintext as UTF-8 bytes.
        // 2. Generate one block-cipher output per counter value.
        // 3. XOR the generated stream with the plaintext bytes.
        // 4. Pack and return the resulting ciphertext blocks.
        throw new UnsupportedOperationException("TODO: implement Lab 2 counter-mode encryption");
    }

    /**
     * Lab 2: Counter-mode decryption.
     *
     * In CTR mode, decryption uses the same generated stream as encryption.
     */
    public static String decryptCounterMode(long[] ciphertext, String key, long nonce) {
        requireBlocks(ciphertext, "ciphertext");
        requireKey(key);

        // TODO:
        // 1. Unpack ciphertext blocks into bytes.
        // 2. Regenerate the same counter-mode stream.
        // 3. XOR the stream with the ciphertext bytes.
        // 4. Decode and return the plaintext string.
        throw new UnsupportedOperationException("TODO: implement Lab 2 counter-mode decryption");
    }

    private static void requireText(String value, String name) {
        if (value == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
    }

    private static void requireKey(String key) {
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("key must not be null or empty");
        }
    }

    private static void requireBlocks(long[] blocks, String name) {
        if (blocks == null) {
            throw new IllegalArgumentException(name + " must not be null");
        }
    }
}
