package X;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.18S2, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18S2 {
    @JvmStatic
    public static final String LIZ(String str) {
        if (str == null) {
            return str;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.trimEnd(StringsKt__StringsKt.trimStart(str, '\"'), '\"'), "\\", "", false, 4, (Object) null);
        try {
            new JSONObject(strReplace$default);
            return strReplace$default;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.poi70", "chifenc3", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return LIZIZ(strReplace$default, false);
        }
    }

    @JvmStatic
    public static final String LIZIZ(String srcStr, boolean z) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strLJIILL;
        PoiSetting poiSettingLIZ;
        String strLJIILJJIL;
        int i;
        Intrinsics.checkNotNullParameter(srcStr, "srcStr");
        PoiSetting poiSettingLIZ2 = C16KL.LIZ();
        if (poiSettingLIZ2 != null && (strLJIILL = poiSettingLIZ2.LJIILL()) != null && (poiSettingLIZ = C16KL.LIZ()) != null && (strLJIILJJIL = poiSettingLIZ.LJIILJJIL()) != null) {
            try {
                Charset charset = Charsets.UTF_8;
                byte[] bytes = strLJIILL.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, "AES");
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                byte[] bytes2 = strLJIILJJIL.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bytes2);
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                cipher.init(i, secretKeySpec, ivParameterSpec);
                if (z) {
                    byte[] bytes3 = srcStr.getBytes(charset);
                    Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
                    return Base64.encodeToString(cipher.doFinal(bytes3), 0);
                }
                byte[] bArrDoFinal = cipher.doFinal(Base64.decode(StringsKt__StringsJVMKt.replace$default(srcStr, " ", "+", false, 4, (Object) null), 0));
                Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
                return StringsKt__StringsJVMKt.decodeToString(bArrDoFinal);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.poi70", "enc1ordec1con2waes", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return srcStr;
    }
}
