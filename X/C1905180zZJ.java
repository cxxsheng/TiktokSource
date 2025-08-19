package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.cube.api.config.CubeCreateThreadStrategy;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1905180zZJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CubeCreateThreadStrategy.values().length];
        try {
            iArr[CubeCreateThreadStrategy.ON_UI_THREAD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.ExtFunctionKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CubeCreateThreadStrategy.ON_IO_THREAD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.lo.cu.ExtFunctionKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
