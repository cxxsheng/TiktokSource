package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C941790aVS {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BannerStyle.values().length];
        try {
            iArr[BannerStyle.TRIPTYCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.ban.DuxBanner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BannerStyle.FILL.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.ban.DuxBanner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BannerStyle.INDENT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.du.ban.DuxBanner$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
