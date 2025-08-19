package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;

/* renamed from: X.10LP, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10LP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AwemeListPanelParams.ShareFeedStreamType.values().length];
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.RECOMMEND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ope6.FeedShareOperatorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fee4.ope6.FeedShareOperatorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.FAVORITE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fee4.ope6.FeedShareOperatorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.LIVE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fee4.ope6.FeedShareOperatorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.CHALLENGE_LIST.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.fee4.ope6.FeedShareOperatorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.MEDIA_LIST.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.fee4.ope6.FeedShareOperatorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.SEARCH_LIST.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.fee4.ope6.FeedShareOperatorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO.ordinal()] = 8;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.fee4.ope6.FeedShareOperatorManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
