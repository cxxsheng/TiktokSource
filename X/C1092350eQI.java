package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;

/* renamed from: X.0eQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1092350eQI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongPressNotInterestingReason.values().length];
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_LIVE_CONTENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_LIVE_ANCHOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_LIVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_DISLIKE_IN_PLACE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_DISLIKE_IN_MENU.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_AUTHOR_IN_PLACE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_MUSIC_IN_PLACE.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_TAG_IN_PLACE.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_AUTHOR_IN_MENU.ordinal()] = 9;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_MUSIC_IN_MENU.ordinal()] = 10;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_TAG_IN_MENU.ordinal()] = 11;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_DISLIKE_LIVE_IN_PLACE.ordinal()] = 12;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_DISLIKE_LIVE_IN_MENU.ordinal()] = 13;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_LIVE_AUTHOR_IN_PLACE.ordinal()] = 14;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_LIVE_CONTENT_IN_PLACE.ordinal()] = 15;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_REDUCE_LIVE_IN_PLACE.ordinal()] = 16;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_LIVE_AUTHOR_IN_MENU.ordinal()] = 17;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_LIVE_CONTENT_IN_MENU.ordinal()] = 18;
        } catch (NoSuchFieldError e18) {
            CatcherTrace.reportThrowable(e18, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_REDUCE_LIVE_IN_MENU.ordinal()] = 19;
        } catch (NoSuchFieldError e19) {
            CatcherTrace.reportThrowable(e19, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_NO_REASON_IN_MENU.ordinal()] = 20;
        } catch (NoSuchFieldError e20) {
            CatcherTrace.reportThrowable(e20, "c.s.a.u.aw.f.ex.LongPressNotInterestingReasonHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
