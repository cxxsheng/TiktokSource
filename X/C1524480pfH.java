package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.service.security.ILynxSecurityService;

/* renamed from: X.0pfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1524480pfH {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILynxSecurityService.LynxTasmType.values().length];
        try {
            iArr[ILynxSecurityService.LynxTasmType.TYPE_TEMPLATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.api.par2.LynxSignVerifyCallerParams$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILynxSecurityService.LynxTasmType.TYPE_DYNAMIC_COMPONENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ar.api.par2.LynxSignVerifyCallerParams$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
