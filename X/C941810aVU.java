package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aVU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C941810aVU {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BannerStyle.values().length];
        try {
            iArr[BannerStyle.TRIPTYCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.ban.DuxBanner$adapter$2$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
