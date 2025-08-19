package X;

import com.bytedance.android.livesdk.interactivity.zdanmaku.layout.danmakuline.IHeatChangeController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1598950rbO {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IHeatChangeController.DanmakuHeat.values().length];
        try {
            iArr[IHeatChangeController.DanmakuHeat.LOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.bar.ut.sho34.CommonTextDanmakuShooterWithHeat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IHeatChangeController.DanmakuHeat.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.int.bar.ut.sho34.CommonTextDanmakuShooterWithHeat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IHeatChangeController.DanmakuHeat.HIGH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.int.bar.ut.sho34.CommonTextDanmakuShooterWithHeat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IHeatChangeController.DanmakuHeat.HIGH_MAX.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.int.bar.ut.sho34.CommonTextDanmakuShooterWithHeat$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
