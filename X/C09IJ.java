package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntBannerItemType;

/* renamed from: X.09IJ, reason: invalid class name */
/* loaded from: classes45.dex */
public /* synthetic */ class C09IJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EntBannerItemType.values().length];
        try {
            iArr[EntBannerItemType.LONG_VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.mo.EntBannerItemTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EntBannerItemType.SERIES.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.new5.mo.EntBannerItemTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EntBannerItemType.LIVE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.lv.th.new5.mo.EntBannerItemTypeKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
