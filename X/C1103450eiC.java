package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabLoadMoreStatus;

/* renamed from: X.0eiC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1103450eiC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SocialTabLoadMoreStatus.values().length];
        try {
            iArr[SocialTabLoadMoreStatus.LOADING_MORE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.tab.fra1.com.SocialTabCommonComponent$initPageStatusObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocialTabLoadMoreStatus.LOADING_MORE_ERROR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fa.tab.fra1.com.SocialTabCommonComponent$initPageStatusObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocialTabLoadMoreStatus.LOADING_FINISH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fa.tab.fra1.com.SocialTabCommonComponent$initPageStatusObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SocialTabLoadMoreStatus.NORMAL.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fa.tab.fra1.com.SocialTabCommonComponent$initPageStatusObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
