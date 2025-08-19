package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01pV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C494601pV {
    public static final void LIZ(String str, String str2, JSONObject jSONObject) throws JSONException {
        try {
            if (!jSONObject.has(str)) {
                jSONObject.putOpt(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.mon.int87", "safpuifnot1exi1", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("InteractivityTraceMonitor", e);
        }
    }
}
