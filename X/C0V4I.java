package X;

import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.exp.EntertainmentLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.NoWhenBranchMatchedException;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0V4I, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V4I extends C1348700l5l {
    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        ViewGroup.LayoutParams layoutParams;
        View viewLJJIJL = getQuery().LJIIJ(R.id.s8__res_0x7f0a7e67).LJJIJL();
        AppCompatTextView appCompatTextView = (AppCompatTextView) getQuery().LJIIJ(R.id.s6j).LJJIJL();
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) getQuery().LJIIJ(R.id.esf).LJJIJL();
        AppCompatTextView appCompatTextView3 = (AppCompatTextView) getQuery().LJIIJ(R.id._1t7_res_0x7f0ab4ee).LJJIJL();
        int i = C775340UMv.LIZ[EntertainmentLargeFontAdaptationExp.LIZ().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            if (appCompatTextView != null) {
                appCompatTextView.setTextSize(1, 14.0f);
            }
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextSize(1, 14.0f);
            }
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextSize(1, 14.0f);
            }
            if (viewLJJIJL != null && (layoutParams = viewLJJIJL.getLayoutParams()) != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
    }
}
