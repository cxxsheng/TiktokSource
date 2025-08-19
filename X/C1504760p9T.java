package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0p9T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1504760p9T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IBridgeMethod.Access.values().length];
        try {
            iArr[IBridgeMethod.Access.PUBLIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBridgeMethod.Access.PROTECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IBridgeMethod.Access.PRIVATE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.bul.ki.web.im.DefaultWebKitDelegate$setJsBridge$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
