package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.ss.android.ugc.aweme.experiment.HomeSideBarLargeModeConfigExp;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0XFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C849930XFs implements InterfaceC849980XFx {
    public static final C849930XFs LIZ = new C849930XFs();

    public static float LJIIIIZZ() {
        return LJIIJ();
    }

    public static float LJIIJ() {
        return RangesKt___RangesKt.coerceAtLeast(LargeFontModeService.LIZ().getCurrentFontScale(), 1.0f);
    }

    @Override // X.InterfaceC849980XFx
    public final C829720WZz LIZIZ() {
        return LJIIIZ().LJI();
    }

    @Override // X.InterfaceC849980XFx
    public final C849960XFv LIZJ() {
        return LJIIIZ().LJIIL();
    }

    @Override // X.InterfaceC849980XFx
    public final C849970XFw LJ() {
        return LJIIIZ().LJIIIZ();
    }

    @Override // X.InterfaceC849980XFx
    public final C850000XFz LJII() {
        return LJIIIZ().LJIIJJI();
    }

    public static C849920XFr LJIIIZ() {
        Lazy lazy = HomeSideBarLargeModeConfigExp.LIZ;
        if (((Number) lazy.getValue()).intValue() != 0) {
            C849920XFr c849920XFr = C849940XFt.LIZ;
            float fLJIIJ = LJIIJ();
            int iIntValue = ((Number) lazy.getValue()).intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        if (iIntValue != 4) {
                            if (iIntValue != 5) {
                                C849920XFr c849920XFr2 = C849940XFt.LIZ;
                                if (fLJIIJ > c849920XFr2.LJ()) {
                                    return C849940XFt.LIZIZ;
                                }
                                return c849920XFr2;
                            }
                            if (fLJIIJ <= C849940XFt.LIZJ.LJ()) {
                                return C849940XFt.LIZ;
                            }
                            C849920XFr c849920XFr3 = C849940XFt.LIZLLL;
                            if (fLJIIJ <= c849920XFr3.LJ()) {
                                return c849920XFr3;
                            }
                            return C849940XFt.LJ;
                        }
                        if (fLJIIJ <= C849940XFt.LIZJ.LJ()) {
                            return C849940XFt.LIZ;
                        }
                        if (fLJIIJ <= C849940XFt.LIZLLL.LJ()) {
                            return C849940XFt.LJ;
                        }
                        return C849940XFt.LJ;
                    }
                    if (fLJIIJ <= C849940XFt.LIZJ.LJ()) {
                        return C849940XFt.LIZ;
                    }
                    C849920XFr c849920XFr4 = C849940XFt.LIZLLL;
                    c849920XFr4.getClass();
                    return c849920XFr4;
                }
                C849920XFr c849920XFr5 = C849940XFt.LIZJ;
                if (fLJIIJ <= c849920XFr5.LJ()) {
                    return c849920XFr5;
                }
                return C849940XFt.LIZIZ;
            }
            C849920XFr c849920XFr6 = C849940XFt.LIZJ;
            if (fLJIIJ <= c849920XFr6.LJ()) {
                return c849920XFr6;
            }
            C849920XFr c849920XFr7 = C849940XFt.LIZLLL;
            if (fLJIIJ <= c849920XFr7.LJ()) {
                return c849920XFr7;
            }
            return C849940XFt.LJ;
        }
        C849920XFr c849920XFr8 = C849940XFt.LIZ;
        float fLJIIJ2 = LJIIJ();
        C849920XFr c849920XFr9 = C849940XFt.LIZ;
        if (fLJIIJ2 <= c849920XFr9.LJ()) {
            return c849920XFr9;
        }
        return C849940XFt.LIZIZ;
    }

    @Override // X.InterfaceC849980XFx
    public final void LIZLLL(DuxBadgeView duxBadgeView) {
        if (duxBadgeView == null) {
            return;
        }
        C849950XFu c849950XFuLIZIZ = LJIIIZ().LIZIZ();
        int mode = duxBadgeView.getMode();
        if (mode != 1) {
            if (mode != 2) {
                if (mode == 3) {
                    duxBadgeView.LJJ(c849950XFuLIZIZ.LJ(), (int) c849950XFuLIZIZ.LJFF());
                    return;
                }
                return;
            }
            duxBadgeView.LJJ(c849950XFuLIZIZ.LIZIZ(), (int) c849950XFuLIZIZ.LIZJ());
            return;
        }
        duxBadgeView.setDotSize(MathKt__MathJVMKt.roundToInt(c849950XFuLIZIZ.LIZ()));
    }

    @Override // X.InterfaceC849980XFx
    public final void LIZ(TextView textView, float f) {
        if (textView != null) {
            textView.setTextSize(1, f);
        }
    }

    @Override // X.InterfaceC849980XFx
    public final void LJFF(float f, View view) {
        GradientDrawable gradientDrawable;
        Drawable background = null;
        if (view != null) {
            background = view.getBackground();
        }
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, f, view.getContext().getResources().getDisplayMetrics()));
            view.setBackground(gradientDrawable);
        }
    }

    @Override // X.InterfaceC849980XFx
    public final void LJI(float f, View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
