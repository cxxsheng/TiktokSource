package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@ABKey("preload_feed_params_opt_ab")
/* renamed from: X.00pE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C238100pE {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "preload_feed_params_opt_ab", 31744, false);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.PreloadFeedParamsOptAB", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
