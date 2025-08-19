package X;

import android.os.Bundle;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jtf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302760jtf {
    public static C1617950s62 LIZ(MatchShareParam matchShareParam) {
        if (C1618010s68.LIZ.getValue().booleanValue()) {
            C1617950s62 c1617950s62 = new C1617950s62();
            c1617950s62.c = matchShareParam;
            return c1617950s62;
        }
        Bundle bundle = new Bundle();
        if (matchShareParam != null) {
            try {
                bundle.putString("MATCH_PARAMS", GsonHelper.get().toJson(matchShareParam, MatchShareParam.class));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.por.por11", "gporshfr", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("match_live_share", e);
            }
        }
        C1617950s62 c1617950s622 = new C1617950s62();
        c1617950s622.setArguments(bundle);
        return c1617950s622;
    }
}
