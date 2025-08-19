package X;

import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.0HOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444520HOl {
    public static final byte[] LIZ = {116, 99, 6, 16, 0, 0};

    public static byte[] LIZLLL(String str) {
        try {
            return MessageDigest.getInstance("SHA-512").digest(str.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ut.EnCryptUtil", "sha512", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LIZJ(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() == 1) {
                    sb.append('0');
                }
                sb.append(hexString);
            }
            return sb.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ut.EnCryptUtil", "getMD5Hex", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LIZ(String str, String str2) {
        try {
            char[] charArray = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();
            char[] cArr = new char[32];
            for (int i = 0; i < 32; i++) {
                cArr[i] = charArray[Math.min((int) (Math.random() * charArray.length), charArray.length - 1)];
            }
            String str3 = new String(cArr);
            Pair<byte[], byte[]> pairLIZIZ = LIZIZ(str3, str2);
            SecretKeySpec secretKeySpec = new SecretKeySpec((byte[]) pairLIZIZ.second, "AES");
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, (byte[]) pairLIZIZ.first);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeySpec, gCMParameterSpec);
            byte[] bArrLIZLLL = LIZLLL(str);
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrLIZLLL.length + bytes.length);
            byteBufferAllocate.put(bArrLIZLLL);
            byteBufferAllocate.put(bytes);
            byte[] bArrDoFinal = cipher.doFinal(byteBufferAllocate.array());
            byte[] bytes2 = str3.getBytes(StandardCharsets.UTF_8);
            byte[] bArr = LIZ;
            ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(6 + bytes2.length + bArrDoFinal.length);
            byteBufferAllocate2.put(bArr);
            byteBufferAllocate2.put(bytes2);
            byteBufferAllocate2.put(bArrDoFinal);
            return Base64.encodeToString(byteBufferAllocate2.array(), 2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ut.EnCryptUtil", "aesEncrypt", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static Pair<byte[], byte[]> LIZIZ(String str, String str2) {
        byte[] bArr;
        byte[] bArrDigest;
        byte[] bArrLIZLLL = LIZLLL(str);
        int length = str2.length();
        if (length % 2 == 1) {
            length++;
            bArr = new byte[length / 2];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0");
            sb.append(str2);
            str2 = StringBuilderCache.release(sb);
        } else {
            bArr = new byte[length / 2];
        }
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 2;
            bArr[i2] = (byte) Integer.parseInt(str2.substring(i, i3), 16);
            i2++;
            i = i3;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrLIZLLL.length + bArr.length);
        byteBufferAllocate.put(bArrLIZLLL);
        byteBufferAllocate.put(bArr);
        try {
            bArrDigest = MessageDigest.getInstance("SHA-512").digest(byteBufferAllocate.array());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ut.EnCryptUtil", "sha512", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            bArrDigest = null;
        }
        byte[] bArr2 = new byte[32];
        byte[] bArr3 = new byte[12];
        for (int i4 = 0; i4 < 44; i4++) {
            if (i4 < 32) {
                bArr2[i4] = bArrDigest[i4];
            } else {
                bArr3[i4 - 32] = bArrDigest[i4];
            }
        }
        return new Pair<>(bArr3, bArr2);
    }
}
