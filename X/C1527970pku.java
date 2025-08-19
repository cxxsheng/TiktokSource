package X;

import com.bytedance.android.anniex.lite.flow.base.dispatch.FlowTaskType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1527970pku {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FlowTaskType.values().length];
        try {
            iArr[FlowTaskType.EnginePreloadTask.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.lit.flo.AnnieXDefaultPreloadStrategyProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FlowTaskType.RouterInitTask.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ann1.lit.flo.AnnieXDefaultPreloadStrategyProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
