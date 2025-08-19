package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LargeFontSmallScreenOptExp;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C342401El {
    public static final void LIZ(Keva keva) {
        boolean z;
        Intrinsics.checkNotNullParameter(keva, "keva");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.lim2", "g", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (ABManager.getInstance().getIntValue(true, "limit_system_font_scale", 31744, 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        keva.storeBoolean("limitSystemFontScale", z);
        keva.storeBoolean("large_font_scale_map_optimize_ab", C154800bn.LIZ);
        keva.storeBoolean("system_font_scale_classify", AnonymousClass0118.LIZ);
        keva.storeInt("system_large_font_scale_classify", ABManager.getInstance().getIntValue(true, "system_large_font_scale_classify", 31744, 1));
        keva.storeBoolean("large_font_mode_opt_ab", C342501Em.LIZ);
        keva.storeInt("large_font_homepage_zoom_type", C342501Em.LIZIZ);
        keva.storeInt("large_font_min_height_dp", C342501Em.LIZJ);
        Lazy lazy = LargeFontSmallScreenOptExp.LIZIZ;
        keva.storeInt("small_screen_device_scale_limit_ab", ((C343501Ew) lazy.getValue()).LIZLLL());
        keva.storeInt("scale_limit_screen_size_dp", ((C343501Ew) lazy.getValue()).LIZIZ());
        keva.storeInt("scale_limit_screen_size_height_dp", ((C343501Ew) lazy.getValue()).LIZ());
    }
}
