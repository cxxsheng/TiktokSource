package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.social.utils.PrivateTabViewModel;

/* renamed from: X.10MX, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10MX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PrivateTabViewModel.EntranceStatus.values().length];
        try {
            iArr[PrivateTabViewModel.EntranceStatus.ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.PrivateMergeGuideFragment$onViewCreated$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivateTabViewModel.EntranceStatus.SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.PrivateMergeGuideFragment$onViewCreated$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivateTabViewModel.EntranceStatus.HIDE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.so.PrivateMergeGuideFragment$onViewCreated$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivateTabViewModel.EntranceStatus.REQUESTING.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.so.PrivateMergeGuideFragment$onViewCreated$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivateTabViewModel.EntranceStatus.RETRY.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.so.PrivateMergeGuideFragment$onViewCreated$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
