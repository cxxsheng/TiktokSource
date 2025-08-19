package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kmp.common.context.DevicePlatform;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.03Ak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C841503Ak {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DevicePlatform.values().length];
        try {
            iArr[DevicePlatform.IOS.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.km.lau1.CoilInterceptorProviderImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DevicePlatform.ANDROID.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.km.lau1.CoilInterceptorProviderImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DevicePlatform.HARMONY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.km.lau1.CoilInterceptorProviderImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
