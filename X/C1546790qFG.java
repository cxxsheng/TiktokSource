package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0qFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1546790qFG {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AbsBulletMonitorCallback.ErrStage.values().length];
        try {
            iArr[AbsBulletMonitorCallback.ErrStage.Container.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsBulletMonitorCallback.ErrStage.Plugin.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsBulletMonitorCallback.ErrStage.RL.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbsBulletMonitorCallback.ErrStage.Engine.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.bul.se.mon.DefaultBulletMonitorCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
