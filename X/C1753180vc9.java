package X;

import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMBigFontOptExp;
import com.ss.android.ugc.aweme.im.widget.ShadowLinearLayout;
import kotlin.Deprecated;

@Deprecated(message = "server支持官方群浮条新框架后删除")
/* renamed from: X.0vc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753180vc9 {
    public static final int LIZ = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 80.0f);

    public static int LIZ(int i) {
        float f;
        float f2;
        if (ABIMBigFontOptExp.LIZ()) {
            f = 56.0f;
        } else {
            f = 54.0f;
        }
        if (ABIMBigFontOptExp.LIZ()) {
            f2 = 36.0f;
        } else {
            f2 = 30.0f;
        }
        return (int) ((UIUtils.dip2Px(C1740710vI2.LIZJ(), f) * i) + UIUtils.dip2Px(C1740710vI2.LIZJ(), f2));
    }

    public static void LIZIZ(ShadowLinearLayout shadowLinearLayout) {
        int iDip2Px = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 54.0f);
        if (shadowLinearLayout != null && shadowLinearLayout.getLayoutParams().height != iDip2Px) {
            shadowLinearLayout.setPadding(shadowLinearLayout.getPaddingLeft(), 0, shadowLinearLayout.getPaddingRight(), (int) UIUtils.dip2Px(shadowLinearLayout.getContext(), 6.0f));
            ViewGroup.LayoutParams layoutParams = shadowLinearLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = iDip2Px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(shadowLinearLayout, layoutParams);
            }
            shadowLinearLayout.f = 0.0f;
            shadowLinearLayout.k = 0;
            shadowLinearLayout.requestLayout();
        }
    }

    public static void LIZLLL(ShadowLinearLayout shadowLinearLayout) {
        if (shadowLinearLayout != null && shadowLinearLayout.getLayoutParams().height != LIZ) {
            int iDip2Px = (int) UIUtils.dip2Px(shadowLinearLayout.getContext(), 8.0f);
            shadowLinearLayout.setPadding(shadowLinearLayout.getPaddingLeft(), iDip2Px, shadowLinearLayout.getPaddingRight(), (int) UIUtils.dip2Px(shadowLinearLayout.getContext(), 24.0f));
            ViewGroup.LayoutParams layoutParams = shadowLinearLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = (int) UIUtils.dip2Px(shadowLinearLayout.getContext(), 80.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(shadowLinearLayout, layoutParams);
            }
            shadowLinearLayout.f = iDip2Px;
            shadowLinearLayout.k = 31;
            shadowLinearLayout.requestLayout();
        }
    }

    public static void LIZJ(LinearLayout linearLayout, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.height = i;
            if (linearLayout instanceof ShadowLinearLayout) {
                linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), i2);
            } else {
                marginLayoutParams.bottomMargin = i2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams);
        }
    }
}
