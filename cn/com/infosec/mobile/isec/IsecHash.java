package cn.com.infosec.mobile.isec;

import java.io.ByteArrayOutputStream;

/* loaded from: classes35.dex */
public class IsecHash extends IsecBase {

    public enum HashAlgEnum {
        HASH_ALG_NONE,
        HASH_ALG_SM3
    }

    public static native int HashNative(HashAlgEnum hashAlgEnum, byte[] bArr, ByteArrayOutputStream byteArrayOutputStream);

    public static int Hash(HashAlgEnum hashAlgEnum, byte[] bArr, ByteArrayOutputStream byteArrayOutputStream) {
        return HashNative(hashAlgEnum, bArr, byteArrayOutputStream);
    }
}
