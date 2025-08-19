package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.wavepublish.cloudcompile.CloudCompileManager;

/* renamed from: X.0TbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C754010TbA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CloudCompileManager.CompileStage.values().length];
        try {
            iArr[CloudCompileManager.CompileStage.WAIT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.cloudcompile.CloudCompileManager$collectMobParams$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CloudCompileManager.CompileStage.CLOUD_COMPILE_DONE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.wa.cloudcompile.CloudCompileManager$collectMobParams$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CloudCompileManager.CompileStage.AUTH_CHECK_DONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.wa.cloudcompile.CloudCompileManager$collectMobParams$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
