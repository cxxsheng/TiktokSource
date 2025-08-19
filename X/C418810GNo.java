package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingNoticeBtnState;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCLoadingSceneType;

/* renamed from: X.0GNo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public /* synthetic */ class C418810GNo {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;

    static {
        int[] iArr = new int[UnifyAIGCEditLoadingState.values().length];
        try {
            iArr[UnifyAIGCEditLoadingState.LOADING_SHORT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingState.LOADING_MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingState.LOADING_LONG.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingState.ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UnifyAIGCEditLoadingState.CANCEL.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[UnifyAIGCLoadingNoticeBtnState.values().length];
        try {
            iArr2[UnifyAIGCLoadingNoticeBtnState.VISIBLE.ordinal()] = 1;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[UnifyAIGCLoadingNoticeBtnState.ENABLE.ordinal()] = 2;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[UnifyAIGCLoadingNoticeBtnState.DISABLE.ordinal()] = 3;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[UnifyAIGCLoadingNoticeBtnState.GONE.ordinal()] = 4;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[UnifyAIGCLoadingSceneType.values().length];
        try {
            iArr3[UnifyAIGCLoadingSceneType.AIGC_IMMERSIVE.ordinal()] = 1;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[UnifyAIGCLoadingSceneType.AIGC_EXPOSE.ordinal()] = 2;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[UnifyAIGCLoadingSceneType.AIGC_RECORD.ordinal()] = 3;
        } catch (NoSuchFieldError e12) {
            CatcherTrace.reportThrowable(e12, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
        int[] iArr4 = new int[UnifyAIGCEditLoadingRetryState.values().length];
        try {
            iArr4[UnifyAIGCEditLoadingRetryState.RETRY.ordinal()] = 1;
        } catch (NoSuchFieldError e13) {
            CatcherTrace.reportThrowable(e13, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[UnifyAIGCEditLoadingRetryState.REUPLOAD.ordinal()] = 2;
        } catch (NoSuchFieldError e14) {
            CatcherTrace.reportThrowable(e14, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[UnifyAIGCEditLoadingRetryState.NULL.ordinal()] = 3;
        } catch (NoSuchFieldError e15) {
            CatcherTrace.reportThrowable(e15, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[UnifyAIGCEditLoadingRetryState.PROGRESSING.ordinal()] = 4;
        } catch (NoSuchFieldError e16) {
            CatcherTrace.reportThrowable(e16, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr4[UnifyAIGCEditLoadingRetryState.CANCEL.ordinal()] = 5;
        } catch (NoSuchFieldError e17) {
            CatcherTrace.reportThrowable(e17, "c.s.a.u.aw.aig.loa5.UnifyAIGCEditLoadingScene$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZLLL = iArr4;
    }
}
