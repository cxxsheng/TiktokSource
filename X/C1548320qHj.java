package X;

import com.bytedance.android.ec.model.hybrid.IECBridgeMethod;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0qHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1548320qHj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IECBridgeMethod.Access.values().length];
        try {
            iArr[IECBridgeMethod.Access.PUBLIC.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.ada.im.ada2.bro1.ExternalHybridServiceAdapter$getExternalJsBridgeMethodInjectorAdapter$1$liveBridgeMethodNeedActivityResultAdapter$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IECBridgeMethod.Access.PROTECT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.ada.im.ada2.bro1.ExternalHybridServiceAdapter$getExternalJsBridgeMethodInjectorAdapter$1$liveBridgeMethodNeedActivityResultAdapter$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IECBridgeMethod.Access.PRIVATE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.e.ada.im.ada2.bro1.ExternalHybridServiceAdapter$getExternalJsBridgeMethodInjectorAdapter$1$liveBridgeMethodNeedActivityResultAdapter$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
