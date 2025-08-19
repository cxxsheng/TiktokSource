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

/* renamed from: X.0V4H, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V4H extends C1348700l5l {
    @Override // X.C1348700l5l
    public final void LJJJ(VideoItemParams videoItemParams) {
        ViewGroup.LayoutParams layoutParams;
        View viewLJJIJL = getQuery().LJIIJ(R.id.ii7).LJJIJL();
        AppCompatTextView appCompatTextView = (AppCompatTextView) getQuery().LJIIJ(R.id.ik__res_0x7f0a3b4c).LJJIJL();
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) getQuery().LJIIJ(R.id.ids).LJJIJL();
        int i = C775310UMs.LIZ[EntertainmentLargeFontAdaptationExp.LIZ().ordinal()];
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
            if (viewLJJIJL != null && (layoutParams = viewLJJIJL.getLayoutParams()) != null) {
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 21, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
    }
}
