package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2recommend.experiment.FilterPolicy;

/* renamed from: X.1AA1, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AA1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FilterPolicy.values().length];
        try {
            iArr[FilterPolicy.FILTER_POLICY_IMMEDIATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.se.C2RecFeedMotionEventFilterHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FilterPolicy.FILTER_POLICY_IGNORE_FIRST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2r.se.C2RecFeedMotionEventFilterHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
