package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;

/* renamed from: X.0xVc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1826010xVc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AwemeListPanelParams.ShareFeedStatus.values().length];
        try {
            iArr[AwemeListPanelParams.ShareFeedStatus.SHARING_RECOMMEND.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.scr1.fra.FlsProfileAwemeListFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStatus.SHARING_PUBLISH.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fee4.scr1.fra.FlsProfileAwemeListFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStatus.SHARING_LIVE_LIST.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fee4.scr1.fra.FlsProfileAwemeListFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AwemeListPanelParams.ShareFeedStatus.SHARING_FAVORITE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fee4.scr1.fra.FlsProfileAwemeListFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
