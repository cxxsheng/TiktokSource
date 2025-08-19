package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.process.manager.base.ProcessType;

/* renamed from: X.0Ipv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public /* synthetic */ class C482880Ipv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ProcessType.values().length];
        try {
            iArr[ProcessType.Host.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.pro3.man.InteractLaunchInfoPool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ProcessType.MiniAppX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.int4.pro3.man.InteractLaunchInfoPool$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
