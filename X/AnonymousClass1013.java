package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.DynamicConfigHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1013, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class AnonymousClass1013 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DynamicConfigHelper.ModifyOutputReason.values().length];
        try {
            iArr[DynamicConfigHelper.ModifyOutputReason.REASON_BY_PEAK_PERIOD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.h.pe.DynamicConfigHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DynamicConfigHelper.ModifyOutputReason.REASON_BY_FEATURE_MANAGER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.h.pe.DynamicConfigHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
