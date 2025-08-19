package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0p9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1504710p9O {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IDLXBridgeMethod.Access.values().length];
        try {
            iArr[IDLXBridgeMethod.Access.PUBLIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.car.br.ECXBridge2MethodFinder$XBridge2ToXBridge3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.PRIVATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.hy.car.br.ECXBridge2MethodFinder$XBridge2ToXBridge3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.PROTECT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.hy.car.br.ECXBridge2MethodFinder$XBridge2ToXBridge3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.SECURE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.e.hy.car.br.ECXBridge2MethodFinder$XBridge2ToXBridge3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
