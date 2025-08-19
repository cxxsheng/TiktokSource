package X;

import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;

/* renamed from: X.0I7P, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7P {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String roomId) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        StringBuilder sb = new StringBuilder();
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(32, roomId.length());
        int i = 1;
        for (int i2 = 1; i2 <= iCoerceAtLeast; i2 *= 2) {
            String strSubstring2 = "";
            if (i2 > 32) {
                strSubstring = "";
            } else {
                strSubstring = "7f5fb48cb16bac939c1ac077077d8ad8".substring(i2 - 1, RangesKt___RangesKt.coerceAtMost(32, (i2 * 2) - 1));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            if (i2 <= roomId.length()) {
                strSubstring2 = roomId.substring(i2 - 1, RangesKt___RangesKt.coerceAtMost(roomId.length(), (i2 * 2) - 1));
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            }
            if (i % 2 == 1) {
                if (strSubstring2.length() > 0) {
                    sb.insert(0, strSubstring2);
                }
                if (strSubstring.length() > 0) {
                    sb.insert(0, strSubstring);
                }
            } else {
                if (strSubstring.length() > 0) {
                    sb.append(strSubstring);
                }
                if (strSubstring2.length() > 0) {
                    sb.append(strSubstring2);
                }
            }
            i++;
        }
        String strMd5Hex = DigestUtils.md5Hex(sb.toString());
        Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
        return strMd5Hex;
    }

    public static String LIZIZ(long j, String cipherText, String crypt) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        Intrinsics.checkNotNullParameter(cipherText, "cipherText");
        Intrinsics.checkNotNullParameter(crypt, "crypt");
        try {
            byte[] bArrDecode = Base64.decode(cipherText, 0);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(DigestUtils.hexStringToBytes(LIZ(String.valueOf(j))));
            StringBuilder sb = StringBuilderCache.get();
            byte[] bArrDecode2 = Base64.decode(crypt, 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(...)");
            Charset charset = Charsets.UTF_8;
            sb.append(new String(bArrDecode2, charset));
            byte[] bArrDecode3 = Base64.decode("OGJjNmMyYWFhOWE5ZjE3ZDlkZTllY2E1OTZkOTA3ZjI=", 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode3, "decode(...)");
            sb.append(new String(bArrDecode3, charset));
            String strRelease = StringBuilderCache.release(sb);
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = strRelease.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            SecretKeySpec secretKeySpec = new SecretKeySpec(messageDigest.digest(bytes), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
            Intrinsics.checkNotNull(bArrDoFinal);
            return new String(bArrDoFinal, charset);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.ut.dec11", "dec1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("DecryptUtil.decrypt() :\n ");
            sb2.append(e);
            ALogger.e("OPEN_LIVE_GAME", StringBuilderCache.release(sb2));
            return null;
        }
    }
}
