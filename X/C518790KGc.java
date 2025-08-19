package X;

import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KGc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518790KGc {
    public static void LIZ(DitoDataCenter ditoDataCenter, String key, String str) {
        Intrinsics.checkNotNullParameter(ditoDataCenter, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!TextUtils.isEmpty(str)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("key", key);
                jSONObject.put("value", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.plu.dit29", "ufppro1", "org/json/JSONException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                ditoDataCenter.LJJJJZ(1, "dito_fps_update_property").setValue(jSONObject);
            } else {
                ditoDataCenter.LJJJJZ(1, "dito_fps_update_property").postValue(jSONObject);
            }
        }
    }
}
