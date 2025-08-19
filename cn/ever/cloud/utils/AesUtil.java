package cn.ever.cloud.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AesUtil {
    public static final AesUtil INSTANCE = new AesUtil();

    public final byte[] decrypt(byte[] source, byte[] secretKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        LogHelper.INSTANCE.d("AesUtil", "start decrypt");
        SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        byte[] bArr = new byte[16];
        ArraysKt.copyInto(source, bArr, 0, 0, 16);
        cipher.init(2, secretKeySpec, new IvParameterSpec(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(source);
        try {
            byteArrayInputStream.skip(16);
            CipherOutputStream cipherOutputStream = new CipherOutputStream(byteArrayOutputStream, cipher);
            try {
                byte[] bArr2 = new byte[1048576];
                while (true) {
                    int i = byteArrayInputStream.read(bArr2);
                    if (i != -1) {
                        cipherOutputStream.write(bArr2, 0, i);
                    } else {
                        CloseableKt.closeFinally(cipherOutputStream, null);
                        CloseableKt.closeFinally(byteArrayInputStream, null);
                        LogHelper.INSTANCE.d("AesUtil", "finished decrypt");
                        try {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            CloseableKt.closeFinally(byteArrayOutputStream, null);
                            Intrinsics.checkNotNullExpressionValue(byteArray, "output1.use {\n          …t.toByteArray()\n        }");
                            return byteArray;
                        } finally {
                        }
                    }
                }
            } finally {
            }
        } finally {
        }
    }

    public final void decryptFile(File sourceFile, File decryptFile, byte[] secretKey) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(sourceFile, "sourceFile");
        Intrinsics.checkNotNullParameter(decryptFile, "decryptFile");
        Intrinsics.checkNotNullParameter(secretKey, "secretKey");
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start decrypt sourceFile:");
        sb.append(sourceFile);
        logHelper.d("AesUtil", StringBuilderCache.release(sb));
        SecretKeySpec secretKeySpec = new SecretKeySpec(secretKey, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(new byte[16]));
        FileInputStream fileInputStream = new FileInputStream(sourceFile);
        try {
            fileInputStream.skip(16);
            CipherOutputStream cipherOutputStream = new CipherOutputStream(new FileOutputStream(decryptFile), cipher);
            try {
                byte[] bArr = new byte[1048576];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i != -1) {
                        cipherOutputStream.write(bArr, 0, i);
                    } else {
                        CloseableKt.closeFinally(cipherOutputStream, null);
                        CloseableKt.closeFinally(fileInputStream, null);
                        LogHelper logHelper2 = LogHelper.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("finished decryptFile:");
                        sb2.append(sourceFile);
                        logHelper2.d("AesUtil", StringBuilderCache.release(sb2));
                        return;
                    }
                }
            } finally {
            }
        } finally {
        }
    }
}
