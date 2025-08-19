package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.CollectTabViewModel;

/* renamed from: X.10MW, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10MW {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CollectTabViewModel.CollectPosition.values().length];
        try {
            iArr[CollectTabViewModel.CollectPosition.PROFILE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ui.CollectMergeGuideFragment$onViewCreated$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CollectTabViewModel.CollectPosition.ALL_FUNCTION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab.ui.CollectMergeGuideFragment$onViewCreated$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
