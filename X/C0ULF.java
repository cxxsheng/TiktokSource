package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout.MomentTopAdaptionStyle;

/* renamed from: X.0ULF, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MomentTopAdaptionStyle.values().length];
        try {
            iArr[MomentTopAdaptionStyle.SHOW_IN_PHOTO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.f.ui.tag.CloseFriendsTopSingleTagPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentTopAdaptionStyle.SHOW_ABOVE_PHOTO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.f.ui.tag.CloseFriendsTopSingleTagPresenter$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
