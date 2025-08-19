package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.JvmStatic;
import kotlin.ranges.RangesKt___RangesKt;

@ABKey("comment_large_font_mode_fit_exp")
/* renamed from: X.0d1S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038510d1S {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "comment_large_font_mode_fit_exp", 31744, 0);

    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZ != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LIZ() {
        if (LIZ == 1 && LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT) == 1.3f) {
            return 4;
        }
        return 5;
    }

    public static float LIZIZ(float f, float f2) {
        float specialFontScale = LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT);
        if (LIZJ()) {
            return f * RangesKt___RangesKt.coerceAtMost(specialFontScale, f2);
        }
        return LargeFontModeService.LIZ().getSpecialDipSize(f, UGCMonitor.EVENT_COMMENT);
    }
}
