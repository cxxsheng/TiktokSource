package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;

/* renamed from: X.1Akd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public /* synthetic */ class C2192481Akd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShowFeedDiversionBottomBarScene.values().length];
        try {
            iArr[ShowFeedDiversionBottomBarScene.PROMOTION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set1.MiniLunaBottomBarSettingsStruct$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShowFeedDiversionBottomBarScene.RECOMMEND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set1.MiniLunaBottomBarSettingsStruct$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShowFeedDiversionBottomBarScene.FOLLOW_MUSICIAN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set1.MiniLunaBottomBarSettingsStruct$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShowFeedDiversionBottomBarScene.DAILY_PLAYLIST.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.set1.MiniLunaBottomBarSettingsStruct$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShowFeedDiversionBottomBarScene.FEED_SOCIAL_RELATION_PLAYLIST.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.set1.MiniLunaBottomBarSettingsStruct$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
