package X;

import com.bytedance.android.ec.host.api.hybrid.IECAnnieCardComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0N8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593250N8m {
    public static final void LIZ(IECAnnieCardComponent iECAnnieCardComponent, String eventName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (iECAnnieCardComponent != null) {
            try {
                iECAnnieCardComponent.sendJsEvent(eventName, new JSONObject(params));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ma.mul.cha1.hy.UtilKt", "sendJSEvent", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "IECAnnieCardComponent?.sendJSEvent");
            }
        }
    }
}
