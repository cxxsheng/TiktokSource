package X;

import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0d1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038500d1R {
    public static final boolean LIZ() {
        return LargeFontModeService.LIZ().enableLargeFontCommentHotSwitch();
    }

    public static final float LIZIZ(float f) {
        if (LIZ()) {
            return LargeFontModeService.LIZ().getSpecialDipSize(f, UGCMonitor.EVENT_COMMENT);
        }
        return LargeFontModeService.LIZ().getSpecialDipSize(f);
    }

    public static void LIZJ(DuxTextView duxTextView, float f) {
        if (duxTextView != null) {
            duxTextView.setTextSize(1, RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.15f) * f);
        }
    }
}
