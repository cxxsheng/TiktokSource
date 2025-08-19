package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02PF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02PF {
    public static final void LIZ(String key, Object value, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            jSONObject.put(key, value);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.lin47.mon.lin48", "se", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("LinkRoomFightFullLinkMonitorV2", e);
        }
    }
}
