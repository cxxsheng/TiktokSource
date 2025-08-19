package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeLargeFontOptExp;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.10wD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19448610wD {
    public static FontMode LIZ;
    public static LargeFontRule LIZIZ;

    public static LargeFontRule LIZ() {
        LargeFontRule largeFontRule;
        if (LIZIZ == null) {
            FontMode fontMode = LargeFontModeService.LIZ().getFontMode();
            if (SocialNoticeLargeFontOptExp.LIZ()) {
                if (fontMode.getModeLevel() < FontMode.LargeFont115.getModeLevel()) {
                    largeFontRule = LargeFontRule.NONE;
                } else {
                    largeFontRule = LargeFontRule.MAX_115;
                }
            } else if (fontMode.getModeLevel() < FontMode.LargeFont115.getModeLevel()) {
                largeFontRule = LargeFontRule.NONE;
            } else if (fontMode.getModeLevel() < FontMode.LargeFont130.getModeLevel()) {
                largeFontRule = LargeFontRule.MAX_105;
            } else {
                largeFontRule = LargeFontRule.MAX_115;
            }
            LIZIZ = largeFontRule;
        }
        return LIZIZ;
    }

    public static int LJFF(int i) {
        return C19452010wl.LIZIZ.LIZIZ().LJFF(i, LIZ());
    }

    public static void LIZIZ(View view) {
        int iRoundToInt;
        if (!C19452010wl.LIZIZ.LIZIZ().LIZ()) {
            return;
        }
        if (LIZ == null) {
            LIZ = LargeFontModeService.LIZ().getFontMode();
        }
        FontMode fontMode = LIZ;
        if (fontMode == null) {
            return;
        }
        if (fontMode.getModeLevel() < FontMode.LargeFont115.getModeLevel()) {
            iRoundToInt = 0;
        } else if (fontMode.getModeLevel() < FontMode.LargeFont130.getModeLevel()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (view != null) {
            view.setPadding(RangesKt___RangesKt.coerceAtLeast(view.getPaddingLeft() - iRoundToInt, 0), RangesKt___RangesKt.coerceAtLeast(view.getPaddingTop() - iRoundToInt, 0), RangesKt___RangesKt.coerceAtLeast(view.getPaddingRight() - iRoundToInt, 0), RangesKt___RangesKt.coerceAtLeast(view.getPaddingBottom() - iRoundToInt, 0));
        }
    }

    public static void LIZJ(View view, Integer num) {
        C19452010wl.LIZIZ.LIZIZ().LIZIZ(view, num, LIZ());
    }

    public static void LIZLLL(View view, Integer num) {
        int iIntValue;
        TextView textView;
        if (C19452010wl.LIZIZ.LIZIZ().LIZ() && num != null) {
            if (LIZ == null) {
                LIZ = LargeFontModeService.LIZ().getFontMode();
            }
            FontMode fontMode = LIZ;
            if (fontMode == null) {
                return;
            }
            if (fontMode.getModeLevel() < FontMode.LargeFont115.getModeLevel()) {
                iIntValue = num.intValue();
            } else if (fontMode.getModeLevel() < FontMode.LargeFont130.getModeLevel()) {
                iIntValue = num.intValue() + 2;
            } else {
                iIntValue = num.intValue() + 3;
            }
            if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                textView.setTextSize(1, iIntValue);
            }
        }
    }

    public static void LJ(View view, Integer num, Integer num2) {
        C19452010wl.LIZIZ.LIZIZ().LIZLLL(view, num, num2, LIZ());
    }
}
