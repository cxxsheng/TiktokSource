package X;

import com.bytedance.ies.android.base.runtime.depend.AbsMonitorDepend;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pNh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1513580pNh {
    @JvmStatic
    public static final void LIZ(Throwable throwable) throws JSONException {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
        if (iMonitorDepend instanceof AbsMonitorDepend) {
            new JSONObject().put("business_type", "live_ad");
            JSONObject jSONObject = new JSONObject();
            String message = throwable.getMessage();
            if (message == null) {
                message = null;
            }
            jSONObject.put("throwable", message);
            ((AbsMonitorDepend) iMonitorDepend).monitorEvent("LiveAdExceptionMonitor", null, null, jSONObject);
        }
    }
}
