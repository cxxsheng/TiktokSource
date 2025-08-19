package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0HOQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HOQ {
    public static String LIZ(String secretkey, String filePath) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        boolean z;
        Intrinsics.checkNotNullParameter(secretkey, "secretkey");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (secretkey.length() % 2 != 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            int length = secretkey.length() / 2;
            byte[] bArr = new byte[length];
            int i = 0;
            while (i < secretkey.length()) {
                int i2 = i / 2;
                int i3 = i + 2;
                String strSubstring = secretkey.substring(i, i3);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                int iLIZ = C0HIV.LIZ(strSubstring.charAt(0));
                bArr[i2] = (byte) ((iLIZ << 4) + C0HIV.LIZ(strSubstring.charAt(1)));
                i = i3;
            }
            int i4 = length * 8;
            if (i4 != 128 && i4 != 192 && i4 != 256) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Invalid key size for AES : ");
                sb.append(i4);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            if (Cipher.getMaxAllowedKeyLength("AES") >= i4) {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher.init(2, secretKeySpec, new IvParameterSpec(new byte[16]));
                Intrinsics.checkNotNull(cipher);
                try {
                    FileInputStream fileInputStream = new FileInputStream(filePath);
                    try {
                        CipherInputStream cipherInputStream = new CipherInputStream(fileInputStream, cipher);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[8192];
                            while (true) {
                                int i5 = cipherInputStream.read(bArr2);
                                if (i5 != -1) {
                                    byteArrayOutputStream.write(bArr2, 0, i5);
                                } else {
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
                                    String str = new String(byteArray, Charsets.UTF_8);
                                    CloseableKt.closeFinally(cipherInputStream, null);
                                    CloseableKt.closeFinally(fileInputStream, null);
                                    return str;
                                }
                            }
                        } finally {
                            th = th;
                        }
                    } finally {
                        th = th;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.ut.sec8", "dec1andrea", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Key size of ");
                sb2.append(i4);
                sb2.append(" not supported in this runtime");
                throw new InvalidParameterException(StringBuilderCache.release(sb2));
            }
        } else {
            "Invalid hexadecimal String supplied.".toString();
            throw new IllegalArgumentException("Invalid hexadecimal String supplied.");
        }
    }
}
