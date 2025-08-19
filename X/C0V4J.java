package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.EntertainmentLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.playlet.inject.FontMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0V4J, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V4J extends C1348700l5l {
    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        ViewGroup.LayoutParams layoutParams;
        AppCompatTextView appCompatTextView = (AppCompatTextView) getQuery().LJIIJ(R.id.vz6).LJJIJL();
        View viewLJJIJL = getQuery().LJIIJ(R.id._0ox_res_0x7f0aadbd).LJJIJL();
        View viewLJJIJL2 = getQuery().LJIIJ(R.id.uqu).LJJIJL();
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) getQuery().LJIIJ(R.id.j3q).LJJIJL();
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) getQuery().LJIIJ(R.id._8d_res_0x7f0a05b4).LJJIJL();
        AppCompatTextView appCompatTextView4 = (AppCompatTextView) getQuery().LJIIJ(R.id._8j_res_0x7f0a05ba).LJJIJL();
        AppCompatTextView appCompatTextView5 = (AppCompatTextView) getQuery().LJIIJ(R.id._3t8_res_0x7f0ac18c).LJJIJL();
        FontMode fontModeLIZ = EntertainmentLargeFontAdaptationExp.LIZ();
        int[] iArr = C775320UMt.LIZ;
        int i = iArr[fontModeLIZ.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (viewLJJIJL != null) {
                ViewGroup.LayoutParams layoutParams2 = viewLJJIJL.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                ViewGroup.LayoutParams layoutParams3 = viewLJJIJL.getLayoutParams();
                if (layoutParams3 != null) {
                    layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextSize(1, 16.0f);
            }
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextSize(1, 16.0f);
            }
            if (appCompatTextView4 != null) {
                appCompatTextView4.setTextSize(1, 16.0f);
            }
            if (appCompatTextView5 != null) {
                appCompatTextView5.setTextSize(1, 16.0f);
            }
            if (viewLJJIJL2 != null && (layoutParams = viewLJJIJL2.getLayoutParams()) != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        int i2 = iArr[EntertainmentLargeFontAdaptationExp.LIZ().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (appCompatTextView != null) {
                        appCompatTextView.setTextSize(1, 20.0f);
                        if (appCompatTextView != null) {
                            ViewGroup.LayoutParams layoutParams4 = appCompatTextView.getLayoutParams();
                            if (layoutParams4 != null) {
                                layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            }
                            appCompatTextView.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            return;
                        }
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (appCompatTextView == null) {
                return;
            }
            appCompatTextView.setTextSize(1, 17.0f);
            if (appCompatTextView == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams5 = appCompatTextView.getLayoutParams();
            if (layoutParams5 != null) {
                layoutParams5.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            appCompatTextView.setLineHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }
}
