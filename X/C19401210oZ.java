package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment;

/* renamed from: X.10oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C19401210oZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProfileGuideBottomSheetDialogFragment.QuitToastType.values().length];
        try {
            iArr[ProfileGuideBottomSheetDialogFragment.QuitToastType.GIVE_UP_TYPE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.ProfileGuideFillUniqueIdDialogFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileGuideBottomSheetDialogFragment.QuitToastType.CANCEL_TYPE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.gu.ProfileGuideFillUniqueIdDialogFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProfileGuideBottomSheetDialogFragment.QuitToastType.SLIDE_DOWN_TYPE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pr.gu.ProfileGuideFillUniqueIdDialogFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
