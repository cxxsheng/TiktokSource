package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.preload.WebPreloadBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0psi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1532810psi {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WebPreloadBridge.Strategy.values().length];
        try {
            iArr[WebPreloadBridge.Strategy.OnlyPreCreate.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.pre1.WebPreloadBridge$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WebPreloadBridge.Strategy.PreConnect.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.se.pre1.WebPreloadBridge$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WebPreloadBridge.Strategy.LoadUriOnIdle.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.se.pre1.WebPreloadBridge$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WebPreloadBridge.Strategy.LoadUriRightNow.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.bul.se.pre1.WebPreloadBridge$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
