package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;

/* renamed from: X.0oy1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1497660oy1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IDLXBridgeMethod.Access.values().length];
        try {
            iArr[IDLXBridgeMethod.Access.PRIVATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.xb.mix1.XBridgeMixManager$transformerIDLToBaseStatefulMethod$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.PROTECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ann.xb.mix1.XBridgeMixManager$transformerIDLToBaseStatefulMethod$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.PUBLIC.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.ann.xb.mix1.XBridgeMixManager$transformerIDLToBaseStatefulMethod$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IDLXBridgeMethod.Access.SECURE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.ann.xb.mix1.XBridgeMixManager$transformerIDLToBaseStatefulMethod$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
