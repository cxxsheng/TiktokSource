package X;

import com.bytedance.android.xrsdk.api.callback.INetworkStateChangeCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xJ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1818230xJ4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[INetworkStateChangeCallback.NetworkType.values().length];
        try {
            iArr[INetworkStateChangeCallback.NetworkType.MOBILE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.bu.guarantee.XrGuaranteeService$xrNetworkCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[INetworkStateChangeCallback.NetworkType.WIFI.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.bu.guarantee.XrGuaranteeService$xrNetworkCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[INetworkStateChangeCallback.NetworkType.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.x.bu.guarantee.XrGuaranteeService$xrNetworkCallBack$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
