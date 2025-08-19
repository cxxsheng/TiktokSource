package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;

/* renamed from: X.10LQ, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10LQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AwemeListPanelParams.ShareFeedStreamType.values().length];
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.RECOMMEND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.api.mo.StartShareParam$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fee4.api.mo.StartShareParam$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.FAVORITE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fee4.api.mo.StartShareParam$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.CHALLENGE_LIST.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fee4.api.mo.StartShareParam$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.MEDIA_LIST.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.fee4.api.mo.StartShareParam$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStreamType.LONG_VIDEO.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.fee4.api.mo.StartShareParam$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
