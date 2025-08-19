package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.ss.android.ugc.aweme.interaction.api.service.LargeFontRule;
import com.ss.android.ugc.aweme.interaction.tag.exp.FamiliarRecommendLabelLargeFontV3AdaptationExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10vq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19446310vq implements InterfaceC1383690m0C {
    public static final C19446310vq LIZ = new C19446310vq();

    @Override // X.InterfaceC1383690m0C
    public final boolean LIZ() {
        if (LargeFontModeService.LIZ().getFontMode().getFontScale() > FontMode.StandardFont100.getFontScale()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1383690m0C
    public final boolean LJ() {
        Lazy lazy = FamiliarRecommendLabelLargeFontV3AdaptationExp.LIZ;
        if (((Boolean) FamiliarRecommendLabelLargeFontV3AdaptationExp.LIZ.getValue()).booleanValue() && C21620319cc.LIZIZ.LJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1383690m0C
    public final int LJFF(int i, LargeFontRule largeFontRule) {
        Integer numLIZJ = LIZJ(Integer.valueOf(i), largeFontRule);
        if (numLIZJ != null) {
            return numLIZJ.intValue();
        }
        return i;
    }

    @Override // X.InterfaceC1383690m0C
    public final Integer LIZJ(Integer num, LargeFontRule largeFontRule) {
        int i;
        float fMin;
        if (num == null) {
            return null;
        }
        num.intValue();
        if (num.intValue() <= 0) {
            return null;
        }
        if (!LIZ()) {
            return num;
        }
        if (largeFontRule == null) {
            i = -1;
        } else {
            i = C19446410vr.LIZ[largeFontRule.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        fMin = 2.0f;
                    } else {
                        fMin = FontMode.LargeFont160.getFontScale();
                    }
                } else {
                    fMin = FontMode.LargeFont130.getFontScale();
                }
            } else {
                fMin = FontMode.LargeFont115.getFontScale();
            }
        } else {
            fMin = 1.05f;
        }
        Context topActivity = ActivityStack.getTopActivity();
        if (topActivity == null) {
            topActivity = ApplicationHolder.getApplication();
        }
        if (UIUtils.getScreenWidth(topActivity) <= C689430QuI.LIZ(360) || UIUtils.getScreenHeight(topActivity) <= C689430QuI.LIZ(725)) {
            fMin = Math.min(fMin, FontMode.LargeFont115.getFontScale());
        }
        return Integer.valueOf(MathKt__MathJVMKt.roundToInt(num.intValue() * Math.min(LargeFontModeService.LIZ().getFontMode().getFontScale(), fMin)));
    }

    @Override // X.InterfaceC1383690m0C
    public final void LIZIZ(View view, Integer num, LargeFontRule largeFontRule) {
        Integer numLIZJ;
        TextView textView;
        if (LIZ() && num != null && (numLIZJ = LIZJ(num, largeFontRule)) != null) {
            int iIntValue = numLIZJ.intValue();
            if ((view instanceof TextView) && (textView = (TextView) view) != null) {
                textView.setTextSize(1, iIntValue);
            }
        }
    }

    @Override // X.InterfaceC1383690m0C
    public final void LIZLLL(View view, Integer num, Integer num2, LargeFontRule largeFontRule) {
        Integer numValueOf;
        Integer numValueOf2 = null;
        if (num != null) {
            numValueOf = Integer.valueOf(DimensUtilKt.LIZIZ(num));
        } else {
            numValueOf = null;
        }
        if (num2 != null) {
            numValueOf2 = Integer.valueOf(DimensUtilKt.LIZIZ(num2));
        }
        LJI(view, numValueOf, numValueOf2, largeFontRule);
    }

    public final void LJI(View view, Integer num, Integer num2, LargeFontRule largeFontRule) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        if (!LIZ() || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        boolean z = false;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(0, 0);
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = layoutParams.width;
        }
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = layoutParams.height;
        }
        Integer numLIZJ = LIZJ(Integer.valueOf(iIntValue), largeFontRule);
        if (numLIZJ != null && layoutParams.width != (iIntValue4 = numLIZJ.intValue())) {
            layoutParams.width = iIntValue4;
            z = true;
        }
        Integer numLIZJ2 = LIZJ(Integer.valueOf(iIntValue2), largeFontRule);
        if (numLIZJ2 != null && layoutParams.height != (iIntValue3 = numLIZJ2.intValue())) {
            layoutParams.height = iIntValue3;
        } else if (!z) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }
}
