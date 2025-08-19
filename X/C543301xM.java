package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01xM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C543301xM {
    public static final long LIZ = TimeUnit.DAYS.toMillis(3);
    public static final Keva LIZIZ;
    public static long LIZJ;
    public static int LIZLLL;

    static {
        Keva repo = Keva.getRepo(UGCMonitor.EVENT_COMMENT);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }

    public static final boolean LIZ() {
        Keva keva = LIZIZ;
        boolean z = keva.getBoolean("keyboard_can_dismiss", true);
        if (keva.getLong("keyboard_can_dismiss_expire_time", 0L) < System.currentTimeMillis()) {
            keva.storeBoolean("keyboard_can_dismiss", true);
            return true;
        }
        if (z) {
            return z;
        }
        try {
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("wont_dismiss_type", "by_local"));
            CrashlyticsWrapper.log("comment_keyboard_wont_dismiss", "by_local");
            Intrinsics.checkNotNull(mapHashMapOf, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
            ApmAgent.monitorCommonLog("comment_keyboard_wont_dismiss", new JSONObject(mapHashMapOf));
            return z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com4.ke.ut.com194", "upmo", "java/lang/Throwable", ProfileManager.VERSION);
            return z;
        }
    }

    @JvmStatic
    public static final void LIZIZ(boolean z) {
        long j;
        if (z) {
            j = 500;
        } else {
            j = 240;
        }
        if (System.currentTimeMillis() - LIZJ < j) {
            LIZLLL++;
        }
        if (LIZLLL >= 2) {
            Keva keva = LIZIZ;
            keva.storeBoolean("keyboard_can_dismiss", false);
            keva.storeLong("keyboard_can_dismiss_expire_time", System.currentTimeMillis() + LIZ);
        }
    }
}
