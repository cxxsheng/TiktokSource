package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.desc.VideoDescConstants$Status;

/* renamed from: X.0hpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1223480hpn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VideoDescConstants$Status.values().length];
        try {
            iArr[VideoDescConstants$Status.RENDER_FINISH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lon11.f.mod1.pre.DescExpandWithAnimPresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoDescConstants$Status.COLLAPSE_START.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lon11.f.mod1.pre.DescExpandWithAnimPresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoDescConstants$Status.COLLAPSED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lon11.f.mod1.pre.DescExpandWithAnimPresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoDescConstants$Status.EXPAND_START.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.lon11.f.mod1.pre.DescExpandWithAnimPresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VideoDescConstants$Status.EXPANDED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.lon11.f.mod1.pre.DescExpandWithAnimPresenter$observeVM$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
