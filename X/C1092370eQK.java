package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.experiment.LongPressNotInterestingReason;

/* renamed from: X.0eQK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public /* synthetic */ class C1092370eQK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LongPressNotInterestingReason.values().length];
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_AUTHOR_IN_MENU.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.act1.notintersting.NotInterestingCommonFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_AUTHOR_IN_PLACE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ui.mas1.act1.notintersting.NotInterestingCommonFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_MUSIC_IN_MENU.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.ui.mas1.act1.notintersting.NotInterestingCommonFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_MUSIC_IN_PLACE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.f.ui.mas1.act1.notintersting.NotInterestingCommonFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_TAG_IN_MENU.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.f.ui.mas1.act1.notintersting.NotInterestingCommonFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LongPressNotInterestingReason.DISLIKE_TAG_IN_PLACE.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.f.ui.mas1.act1.notintersting.NotInterestingCommonFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
