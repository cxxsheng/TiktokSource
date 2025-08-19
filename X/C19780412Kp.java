package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.bdp.bdpbase.util.RSAUtil;
import com.bytedance.bdp.bdpbase.util.StringUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Kp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19780412Kp {
    public static C19780512Kq LIZ;

    public static C19780512Kq LIZIZ(Context context) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        if (LIZ == null) {
            C19780512Kq c19780512Kq = new C19780512Kq();
            c19780512Kq.LIZ = C453490Hjc.LIZ();
            c19780512Kq.LIZIZ = C453490Hjc.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c19780512Kq.LIZ);
            sb.append("#");
            sb.append(c19780512Kq.LIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            int i = 2;
            do {
                byte[] bArrEncryptContent = RSAUtil.encryptContent(context, strRelease);
                if (bArrEncryptContent != null && bArrEncryptContent.length > 0) {
                    c19780512Kq.LIZJ = Base64.encodeToString(bArrEncryptContent, 2);
                }
                if (!TextUtils.isEmpty(c19780512Kq.LIZJ)) {
                    break;
                }
                i--;
            } while (i >= 0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("generateTTCode = ");
            sb2.append(c19780512Kq.LIZJ);
            AppBrandLogger.d("safetyUtil", StringBuilderCache.release(sb2), c19780512Kq.LIZ, c19780512Kq.LIZIZ);
            LIZ = c19780512Kq;
        }
        C19780512Kq c19780512Kq2 = LIZ;
        if (c19780512Kq2 == null) {
            Intrinsics.throwNpe();
        }
        return c19780512Kq2;
    }

    public static String LIZ(Context context, String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strNewString;
        C19780512Kq c19780512KqLIZIZ = LIZIZ(context);
        String str2 = c19780512KqLIZIZ.LIZ;
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(c19780512KqLIZIZ.LIZIZ.getBytes());
            SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            strNewString = StringUtils.newString(cipher.doFinal(Base64.decode(str, 0)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.l.livecontainer.met3.sct.saf4", "aesdec1", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.eWithThrowable("safetyUtil", "AESDecrypt ", e);
            strNewString = null;
        }
        Intrinsics.checkExpressionValueIsNotNull(strNewString, "SafetyUtil.AESDecrypt(key, iv, encrypted)");
        return strNewString;
    }
}
