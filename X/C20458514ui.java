package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.executor.ExecutorSupplierConfig;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14ui, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20458514ui {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.values().length];
        try {
            iArr[ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.IO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.ex.ABFrescoExecutorPriorityOpt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.DECODE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ima.ex.ABFrescoExecutorPriorityOpt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.BACKGROUND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ima.ex.ABFrescoExecutorPriorityOpt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ExecutorSupplierConfig.ExecutorTransformer.ExecutorType.LIGHT_WEIGHT_BACKGROUND.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ima.ex.ABFrescoExecutorPriorityOpt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
