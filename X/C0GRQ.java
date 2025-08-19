package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationScene;

/* renamed from: X.0GRQ, reason: invalid class name */
/* loaded from: classes2.dex */
public /* synthetic */ class C0GRQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AICreationScene.TabDataStatus.values().length];
        try {
            iArr[AICreationScene.TabDataStatus.LOADING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.aic.AICreationScene$initObserver$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AICreationScene.TabDataStatus.SUCCESS.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.ga.rec1.aic.AICreationScene$initObserver$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AICreationScene.TabDataStatus.FAILURE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.ga.rec1.aic.AICreationScene$initObserver$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
