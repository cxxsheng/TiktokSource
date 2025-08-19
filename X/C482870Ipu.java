package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.manager.base.ProcessType;

/* renamed from: X.0Ipu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C482870Ipu {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProcessType.values().length];
        try {
            iArr[ProcessType.Host.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.man.MiniGameLaunchInfoPool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProcessType.MiniGame.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.pro3.man.MiniGameLaunchInfoPool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProcessType.MiniAppX.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.mi.me.m.pro3.man.MiniGameLaunchInfoPool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
