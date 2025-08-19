package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.module.stream.AiStreamExternalState;

/* renamed from: X.0hMM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1205230hMM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AiStreamExternalState.values().length];
        try {
            iArr[AiStreamExternalState.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.loa5.TopOneLoadingTipsModule$aiStreamListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiStreamExternalState.STREAMING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.loa5.TopOneLoadingTipsModule$aiStreamListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiStreamExternalState.PAUSE_FINISHED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.loa5.TopOneLoadingTipsModule$aiStreamListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiStreamExternalState.TIMEOUT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.loa5.TopOneLoadingTipsModule$aiStreamListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiStreamExternalState.NETWORK_ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.loa5.TopOneLoadingTipsModule$aiStreamListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AiStreamExternalState.GENERATE_FINISHED.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.loa5.TopOneLoadingTipsModule$aiStreamListener$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
