package X;

import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ArP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279960ArP {
    public static boolean LIZ() {
        String logExtra = LiveAdLog.inst().getLogExtra();
        Intrinsics.checkNotNullExpressionValue(logExtra, "getLogExtra(...)");
        if (logExtra.length() > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        try {
            if (new JSONObject(LiveAdLog.inst().getLogExtra()).optInt("system_origin") == 15) {
                return true;
            }
            return false;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.api.ut.ope156", "isdousofad", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }
}
