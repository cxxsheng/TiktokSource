package X;

import com.bytedance.android.ec.adapter.api.strategy.FeatureType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Zks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final /* synthetic */ class C912910Zks {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeatureType.values().length];
        try {
            iArr[FeatureType.STATIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.ada.im.str.ECStrategyServiceKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeatureType.MONITOR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.ada.im.str.ECStrategyServiceKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeatureType.DYNAMIC_MONITOR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.ada.im.str.ECStrategyServiceKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeatureType.DYNAMIC.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.ada.im.str.ECStrategyServiceKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
