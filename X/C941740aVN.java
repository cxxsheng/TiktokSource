package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C941740aVN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BannerStyle.values().length];
        try {
            iArr[BannerStyle.TRIPTYCH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.dux_banner.PadLiveDuxBannerViewHolderFactory$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
