package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.pad.framework.VerticalScale;

/* renamed from: X.0ULC, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VerticalScale.values().length];
        try {
            iArr[VerticalScale.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uis1.pad1.man15.v2.LargeScreenRightSizeHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalScale.NORMAL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.mai1.uis1.pad1.man15.v2.LargeScreenRightSizeHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalScale.LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.pla1.bu.mai1.uis1.pad1.man15.v2.LargeScreenRightSizeHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalScale.HUGE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.pla1.bu.mai1.uis1.pad1.man15.v2.LargeScreenRightSizeHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
