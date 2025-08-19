package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.12BI, reason: invalid class name */
/* loaded from: classes35.dex */
public /* synthetic */ class C12BI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoginType.values().length];
        try {
            iArr[LoginType.QQ.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.bus2.tx.OpenMicroAppCode$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoginType.WECHAT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.g.cl.bus2.tx.OpenMicroAppCode$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
