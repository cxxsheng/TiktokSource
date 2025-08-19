package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.bean.ArgusLynxViewAspect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.service.security.ILynxSecurityService;

/* renamed from: X.0pfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1524460pfF {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[ArgusLynxViewAspect.values().length];
        try {
            iArr[ArgusLynxViewAspect.ABOUT_TO_LOAD_TEMPLATE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.aspect.eventCenter.LynxViewContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[ILynxSecurityService.LynxTasmType.values().length];
        try {
            iArr2[ILynxSecurityService.LynxTasmType.TYPE_TEMPLATE.ordinal()] = 1;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ar.aspect.eventCenter.LynxViewContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[ILynxSecurityService.LynxTasmType.TYPE_DYNAMIC_COMPONENT.ordinal()] = 2;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.ar.aspect.eventCenter.LynxViewContext$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
