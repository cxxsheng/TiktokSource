package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.generalpost.loading.GeneralPostLoadingStatus;

/* renamed from: X.0LLP, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0LLP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GeneralPostLoadingStatus.values().length];
        try {
            iArr[GeneralPostLoadingStatus.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.generalpost.loa5.GeneralPostLoadingScene$initObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GeneralPostLoadingStatus.LOADING_TO_SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.generalpost.loa5.GeneralPostLoadingScene$initObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GeneralPostLoadingStatus.FAIL_AND_RETRY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.generalpost.loa5.GeneralPostLoadingScene$initObserver$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
