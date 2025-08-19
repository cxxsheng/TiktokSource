package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.sdk.InitState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UNM, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UNM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InitState.values().length];
        try {
            iArr[InitState.INIT_START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.i.co.sd.SDKManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InitState.INIT_END.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.i.co.sd.SDKManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InitState.DEFAULT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.i.co.sd.SDKManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
