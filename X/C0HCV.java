package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.server.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HCV, reason: invalid class name */
/* loaded from: classes3.dex */
public /* synthetic */ class C0HCV {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NetworkUtils.NetworkType.values().length];
        try {
            iArr[NetworkUtils.NetworkType.WIFI.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.eco.pig.ne.DefaultFrontierImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NetworkUtils.NetworkType.MOBILE_2G.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.eco.pig.ne.DefaultFrontierImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NetworkUtils.NetworkType.MOBILE_3G.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.eco.pig.ne.DefaultFrontierImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[NetworkUtils.NetworkType.MOBILE_4G.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.eco.pig.ne.DefaultFrontierImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
