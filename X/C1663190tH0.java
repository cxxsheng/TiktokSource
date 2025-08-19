package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;

/* renamed from: X.0tH0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663190tH0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(View view, CommonHorizonParams commonHorizonParams, int i, int i2, int i3, int i4) {
        C1662900tGX c1662900tGX;
        float f = (i * 1.0f) / (i2 * 1.0f);
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = commonHorizonParams.LIZ(C1662900tGX.LIZLLL);
        if ((interfaceC1659940tBlLIZ instanceof C1662900tGX) && (c1662900tGX = (C1662900tGX) interfaceC1659940tBlLIZ) != null) {
            if (f >= c1662900tGX.LIZ / c1662900tGX.LIZIZ) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.width = i3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    float f2 = i3 / f;
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.height = (int) f2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.height = i4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams3);
                float f3 = i4 * f;
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if (layoutParams4 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    marginLayoutParams4.width = (int) f3;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams4);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }

    public static void LIZ(View view, CommonHorizonParams commonHorizonParams, int i, int i2, int i3, int i4) {
        C1662900tGX c1662900tGX;
        float f = 1.0f;
        float f2 = (i * 1.0f) / (i2 * 1.0f);
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = commonHorizonParams.LIZ(C1662900tGX.LIZLLL);
        if ((interfaceC1659940tBlLIZ instanceof C1662900tGX) && (c1662900tGX = (C1662900tGX) interfaceC1659940tBlLIZ) != null) {
            int i5 = c1662900tGX.LIZ;
            int i6 = c1662900tGX.LIZIZ;
            float f3 = i5;
            float f4 = i6;
            if (f2 > f3 / f4) {
                int i7 = i4 - i6;
                int i8 = c1662900tGX.LIZJ - i6;
                if (i7 < 0) {
                    i7 = 0;
                }
                float f5 = 1 - (i7 / i8);
                if (f5 <= 0.0f) {
                    f = 0.0f;
                } else if (f5 < 1.0f) {
                    f = f5;
                }
                float f6 = (((f4 * f2) - f3) * f) + f3;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.width = (int) f6;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    float f7 = f6 / f2;
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if (layoutParams2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        marginLayoutParams2.height = (int) f7;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (layoutParams3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                marginLayoutParams3.width = i3;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams3);
                float f8 = i3 / f2;
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if (layoutParams4 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    marginLayoutParams4.height = (int) f8;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams4);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
    }
}
