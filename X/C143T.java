package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.skylight.container.SkylightNegativeFeedbackHelper;

/* renamed from: X.143T, reason: invalid class name */
/* loaded from: classes36.dex */
public /* synthetic */ class C143T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SkylightNegativeFeedbackHelper.UserAction.values().length];
        try {
            iArr[SkylightNegativeFeedbackHelper.UserAction.CLOSE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sky.con.SkylightNegativeFeedbackHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SkylightNegativeFeedbackHelper.UserAction.SLIDE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.sky.con.SkylightNegativeFeedbackHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SkylightNegativeFeedbackHelper.UserAction.REFRESH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.sky.con.SkylightNegativeFeedbackHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
