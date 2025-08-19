package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingTopRightStatus;

/* renamed from: X.0GOA, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GOA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnifyAIGCLoadingTopRightStatus.values().length];
        try {
            iArr[UnifyAIGCLoadingTopRightStatus.VISIBLE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$initObserver$28$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCLoadingTopRightStatus.ALPHA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$initObserver$28$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCLoadingTopRightStatus.GONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$initObserver$28$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
