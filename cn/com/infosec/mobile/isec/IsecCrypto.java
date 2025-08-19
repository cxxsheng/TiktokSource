package cn.com.infosec.mobile.isec;

import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class IsecCrypto {
    public static int errCode;

    public static native int base64DecodeNative(String str, ByteArrayOutputStream byteArrayOutputStream);

    public static native String base64EncodeNative(byte[] bArr, int i);

    public static native int genRandomNative(int i, ByteArrayOutputStream byteArrayOutputStream);

    public static native int messageDecryptNative(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream);

    public static native int messageEncryptNative(byte[] bArr, byte[] bArr2, ByteArrayOutputStream byteArrayOutputStream);

    public static int base64Decode(String str, ByteArrayOutputStream byteArrayOutputStream) {
        return base64DecodeNative(str, byteArrayOutputStream);
    }

    public static String base64Encode(byte[] bArr, int i) {
        return base64EncodeNative(bArr, i);
    }

    public static int genRandom(int i, ByteArrayOutputStream byteArrayOutputStream) {
        return genRandomNative(i, byteArrayOutputStream);
    }

    public static int messageDecrypt(byte[] bArr, ByteArrayOutputStream byteArrayOutputStream) {
        return messageDecryptNative(bArr, byteArrayOutputStream);
    }

    public static int messageEncrypt(byte[] bArr, byte[] bArr2, ByteArrayOutputStream byteArrayOutputStream) {
        return messageEncryptNative(bArr, bArr2, byteArrayOutputStream);
    }
}
