package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@ABKey("hs_feed_preload_optimize_config")
/* renamed from: X.0i56, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232970i56 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ;
    public static final int LIZLLL;

    @JvmStatic
    public static final synchronized boolean LIZ() {
        return LIZ;
    }

    static {
        int intValue = 0;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "hs_feed_preload_optimize_config", 31744, 0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.HSFeedPreloadOptimizeConfig", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZLLL = intValue;
    }
}
