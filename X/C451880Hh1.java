package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.push.pull.PullScene;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Hh1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public /* synthetic */ class C451880Hh1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PullScene.values().length];
        LIZ = iArr;
        try {
            iArr[PullScene.SCENE_COLD_LAUNCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.pul.sup.im.PullStrategyRequestServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PullScene.SCENE_SWITCH_TO_BACKGROUND.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.pul.sup.im.PullStrategyRequestServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[PullScene.SCENE_SWITCH_TO_FOREGROUND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.pul.sup.im.PullStrategyRequestServiceImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
