package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;

/* renamed from: X.0h0C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1191490h0C {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchVideoPlayExperienceState.values().length];
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FIRST_FRAME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_STOP.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER_TRAN_SUCCESS.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER_PLAY_SUCCESS.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER_PLAY_FAILED.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY_FIRST_FRAME.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY_FAILED.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceEvent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
