package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;

/* renamed from: X.10B3, reason: invalid class name */
/* loaded from: classes33.dex */
public /* synthetic */ class C10B3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PadChannelSectionType.values().length];
        try {
            iArr[PadChannelSectionType.BANNER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.sec4.MiniGameDuxBannerSection$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadChannelSectionType.RADIUS_BANNER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.cha1.gam.sec4.MiniGameDuxBannerSection$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadChannelSectionType.THREE_BANNER.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pad.cha1.gam.sec4.MiniGameDuxBannerSection$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
