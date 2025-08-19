package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IPC, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPC {
    public final JSONObject LIZ = new JSONObject();

    public final void LIZ(Object error, String key) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(error, "error");
        try {
            this.LIZ.put(key, error.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.mob.saa1.er.saa8", "aer", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
