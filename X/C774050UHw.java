package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.landing.optimize.EffectiveConditionAction;

/* renamed from: X.0UHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774050UHw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EffectiveConditionAction.values().length];
        try {
            iArr[EffectiveConditionAction.CLICK_CARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.lan2.opt.C2LandingOptimizeStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectiveConditionAction.EXIT_C2_IN_SPECIFIC_MODE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2r.lan2.opt.C2LandingOptimizeStrategy$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
