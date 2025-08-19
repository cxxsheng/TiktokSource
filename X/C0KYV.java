package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.network.RequestMethod;

/* renamed from: X.0KYV, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0KYV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestMethod.values().length];
        try {
            iArr[RequestMethod.GET.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.ru.ut.XNetworkRequestImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestMethod.POST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.ru.ut.XNetworkRequestImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestMethod.PUT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sd.xb.cn.ru.ut.XNetworkRequestImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestMethod.DELETE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.sd.xb.cn.ru.ut.XNetworkRequestImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RequestMethod.DOWNLOAD.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.sd.xb.cn.ru.ut.XNetworkRequestImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
