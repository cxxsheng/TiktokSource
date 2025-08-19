package X;

import android.text.TextUtils;
import androidx.arch.core.util.Function;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18XD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18XD {
    public static <I, O> O LIZ(String str, String str2, Function<I, O> function) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        O oApply = function.apply(null);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str2, System.currentTimeMillis() - jCurrentTimeMillis);
                C21343218Xr.LIZJ().LJFF(str, jSONObject);
                return oApply;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.ut.MonitorUtil", "du", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return oApply;
    }
}
