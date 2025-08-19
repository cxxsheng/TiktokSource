package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1A2i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C2177131A2i {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[NetworkUtils.NetworkType.values().length];
        LIZ = iArr;
        try {
            iArr[NetworkUtils.NetworkType.MOBILE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.log.MiddlewareLiveLogger$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[NetworkUtils.NetworkType.MOBILE_2G.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.log.MiddlewareLiveLogger$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[NetworkUtils.NetworkType.MOBILE_3G.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.log.MiddlewareLiveLogger$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[NetworkUtils.NetworkType.MOBILE_4G.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.log.MiddlewareLiveLogger$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[NetworkUtils.NetworkType.WIFI.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.log.MiddlewareLiveLogger$5", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
