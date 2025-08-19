package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.feed.ui.tag.CloseFriendsTopTagContainerPresenter;

/* renamed from: X.1FAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public /* synthetic */ class C2306551FAc {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CloseFriendsTopTagContainerPresenter.Companion.MomentTagType.values().length];
        try {
            iArr[CloseFriendsTopTagContainerPresenter.Companion.MomentTagType.MOMENT_TYPE_TAG.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.f.ui.tag.NewMomentFeedTopTagContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CloseFriendsTopTagContainerPresenter.Companion.MomentTagType.MOMENT_SCOPE_TAG.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.f.ui.tag.NewMomentFeedTopTagContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CloseFriendsTopTagContainerPresenter.Companion.MomentTagType.MOMENT_SOURCE_TAG.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.clo.f.ui.tag.NewMomentFeedTopTagContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CloseFriendsTopTagContainerPresenter.Companion.MomentTagType.MOMENT_PUBLISH_TIME_TAG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.clo.f.ui.tag.NewMomentFeedTopTagContainerPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
