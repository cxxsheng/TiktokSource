package X;

import android.widget.TextView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0d1Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038490d1Q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(TextView textView, float f, float f2) {
        if (textView != null) {
            textView.setTextSize(1, f * RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), f2));
        }
    }
}
