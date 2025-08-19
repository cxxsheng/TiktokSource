package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;

/* renamed from: X.0GNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C418780GNl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UnifyAIGCEditLoadingState.values().length];
        try {
            iArr[UnifyAIGCEditLoadingState.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingState.LOADING_SHORT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingState.LOADING_MEDIUM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingState.LOADING_LONG.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingState$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
