package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aVT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C941800aVT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BannerStyle.values().length];
        try {
            iArr[BannerStyle.TRIPTYCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.ban.DuxBanner$BannerOnPageChangeCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
