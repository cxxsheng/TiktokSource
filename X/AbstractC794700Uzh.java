package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0Uzh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC794700Uzh {
    public Map<String, String> LIZ;

    public static C794710Uzi LJFF(C0V19 c0v19) {
        JSONObject jSONObject;
        C794710Uzi c794710Uzi = new C794710Uzi();
        c794710Uzi.LJIIIZ = c0v19;
        c794710Uzi.LJIIIIZZ = 4;
        c794710Uzi.LIZJ = String.valueOf(c0v19.error);
        c794710Uzi.LIZLLL = c0v19.errorMsg;
        T t2 = c0v19.LIZ;
        if (t2 != 0 && (jSONObject = t2.LIZLLL) != null) {
            c794710Uzi.LJI = jSONObject.optJSONObject("data");
        }
        return c794710Uzi;
    }

    public static void LJI(C0V1C c0v1c) throws NumberFormatException {
        if (c0v1c instanceof C0V1B) {
            C0V1B c0v1b = (C0V1B) c0v1c;
            if (c0v1b.LJIIIIZZ != 1) {
            }
            try {
                if (!TextUtils.isEmpty(c0v1b.LIZJ)) {
                    Integer.parseInt(c0v1b.LIZJ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.OnekeyBaseAdapter", "handleAuthorizeErrorResponse", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
