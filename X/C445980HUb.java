package X;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HUb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445980HUb {
    public static final /* synthetic */ int LIZ = 0;

    public static byte[] LIZIZ(byte[] rawByte, String key) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(rawByte, "rawByte");
        Intrinsics.checkNotNullParameter(key, "key");
        int length = key.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            String strSubstring = key.substring(i2, i2 + 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            bArr[i] = (byte) Integer.valueOf(strSubstring, 16).intValue();
        }
        byte[] textBytes = Arrays.copyOfRange(rawByte, 12, rawByte.length);
        byte[] ivBytes = Arrays.copyOfRange(rawByte, 0, 12);
        Intrinsics.checkNotNull(ivBytes);
        Intrinsics.checkNotNull(textBytes);
        Intrinsics.checkNotNullParameter(ivBytes, "ivBytes");
        Intrinsics.checkNotNullParameter(textBytes, "textBytes");
        IvParameterSpec ivParameterSpec = new IvParameterSpec(ivBytes);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, secretKeySpec, ivParameterSpec);
        byte[] bArrDoFinal = cipher.doFinal(textBytes);
        Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
        return bArrDoFinal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r9, java.lang.String r10, java.lang.String r11) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "inputPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "outputPath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.io.File r0 = new java.io.File
            java.lang.String r3 = ""
            r0.<init>(r9)
            boolean r0 = r0.exists()
            r8 = 0
            java.lang.String r6 = "RocketDecryption"
            if (r0 == 0) goto Lb6
            boolean r0 = kotlin.text.StringsKt.isBlank(r10)
            if (r0 != 0) goto Lb6
            if (r11 == 0) goto L9e
            int r0 = r11.length()
            if (r0 == 0) goto L9e
            r7 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L60
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Exception -> L5a java.lang.Throwable -> L92
            java.io.File r0 = new java.io.File     // Catch: java.lang.Exception -> L5a java.lang.Throwable -> L92
            r0.<init>(r10)     // Catch: java.lang.Exception -> L5a java.lang.Throwable -> L92
            r1.<init>(r0)     // Catch: java.lang.Exception -> L5a java.lang.Throwable -> L92
            byte[] r0 = kotlin.io.ByteStreamsKt.readBytes(r2)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            if (r11 != 0) goto L45
            r11 = r3
        L45:
            byte[] r0 = LIZIZ(r0, r11)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r1.write(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57
            r2.close()
            r1.close()
            r8 = 1
            return r8
        L54:
            r0 = move-exception
            r7 = r1
            goto L93
        L57:
            r5 = move-exception
            r7 = r1
            goto L5b
        L5a:
            r5 = move-exception
        L5b:
            r4 = r7
            r7 = r2
            goto L62
        L5e:
            r0 = move-exception
            throw r0
        L60:
            r5 = move-exception
            r4 = r7
        L62:
            java.lang.String r3 = "c.s.a.u.aw.i.bu.mediaselectpage.sender.dec17"
            java.lang.String r2 = "dec1fi"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L8e
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)     // Catch: java.lang.Throwable -> L8e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "decrypt exception: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L8e
            r1.append(r5)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L8e
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r6, r0)     // Catch: java.lang.Throwable -> L8e
            if (r7 == 0) goto L88
            r7.close()
        L88:
            if (r4 == 0) goto Lbb
            r4.close()
            return r8
        L8e:
            r0 = move-exception
            if (r7 == 0) goto L98
            goto L95
        L92:
            r0 = move-exception
        L93:
            r4 = r7
            r7 = r2
        L95:
            r7.close()
        L98:
            if (r4 == 0) goto L9d
            r4.close()
        L9d:
            throw r0
        L9e:
            java.io.File r2 = new java.io.File
            r2.<init>(r10)
            java.lang.String r0 = "secretKey empty, only Copy!"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r6, r0)
            java.lang.String r1 = r2.getParent()
            java.lang.String r0 = r2.getName()
            boolean r8 = com.bytedance.common.utility.io.FileUtils.copyFile(r9, r1, r0)
            return r8
        Lb6:
            java.lang.String r0 = "decrypt can't start since src/des error"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r6, r0)
        Lbb:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445980HUb.LIZ(java.lang.String, java.lang.String, java.lang.String):boolean");
    }
}
