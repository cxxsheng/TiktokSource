package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;

/* renamed from: X.0h0D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1191500h0D {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchVideoPlayExperienceState.values().length];
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER_TRAN_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER_TRAN_FAILED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER_PLAY_SUCCESS.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER_PLAY_FAILED.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.CLICK_TO_INNER_PLAY_CANCEL.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY_SUCCESS.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY_FIRST_FRAME.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY_FAILED.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY_CANCEL.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.INNER_SCROLL_PLAY_STOP.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.ALBUM_START_LOAD.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.ALBUM_LOAD_SUCCESS.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.ALBUM_LOAD_FAILED.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FIRST_FRAME.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_SUCCESS.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_FAILED.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_CANCEL.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchVideoPlayExperienceState.OUTER_SCROLL_PLAY_STOP.ordinal()] = 21;
        } catch (NoSuchFieldError e21) {
            CatcherTrace.reportThrowable(e21, "c.s.a.u.aw.d.met2.vi.SearchVideoPlayExperienceTracker$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
