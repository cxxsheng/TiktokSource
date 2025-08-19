package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0peh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1524120peh {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ArgusVerifyAction.values().length];
        try {
            iArr[ArgusVerifyAction.BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.ar.ba.ArgusMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ArgusVerifyAction.REWRITE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.ar.ba.ArgusMonitor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
