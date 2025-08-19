package X;

import Y.AObjectS505S0100000_26;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.FilterGradientBgOptimize;
import com.ss.android.ugc.aweme.discover.widget.EdgeTransparentView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gbw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176450gbw {
    public final FragmentActivity LIZ;
    public final View LIZIZ;
    public final LiveData<Boolean> LIZJ;
    public final Function0<Integer> LIZLLL;
    public final Function0<Integer> LJ;
    public final EdgeTransparentView LJFF;
    public final Lazy LJI;
    public LiveData<Boolean> LJII;

    public final void LIZ(MutableLiveData multiColumnIconViewShow) {
        Intrinsics.checkNotNullParameter(multiColumnIconViewShow, "multiColumnIconViewShow");
        this.LJII = multiColumnIconViewShow;
        multiColumnIconViewShow.observe(this.LIZ, new C513800Jyh(new ALambdaS910S0100000_26(this, 97)));
    }

    public final void LIZIZ(boolean z, boolean z2) {
        boolean z3;
        float f;
        EdgeTransparentView edgeTransparentView = this.LJFF;
        if (edgeTransparentView != null && FilterGradientBgOptimize.LIZ()) {
            if (!z && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            int iIntValue = this.LJ.invoke().intValue();
            if (z) {
                if (iIntValue == 0) {
                    iIntValue = ((Number) this.LJI.getValue()).intValue();
                }
            } else {
                iIntValue = 0;
            }
            float fIntValue = iIntValue + this.LIZLLL.invoke().intValue();
            if (fIntValue != edgeTransparentView.getDrawOffset()) {
                edgeTransparentView.setDrawOffset(fIntValue);
                edgeTransparentView.LIZ();
            }
            if (z3) {
                f = edgeTransparentView.c;
            } else {
                f = 0.0f;
            }
            edgeTransparentView.d = f;
            edgeTransparentView.invalidate();
        }
    }

    public C1176450gbw(FragmentActivity activity, View view, MutableLiveData filterViewShownLiveData, AObjectS505S0100000_26 multiColumnIconWidth, AObjectS505S0100000_26 filterViewWidth) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(filterViewShownLiveData, "filterViewShownLiveData");
        Intrinsics.checkNotNullParameter(multiColumnIconWidth, "multiColumnIconWidth");
        Intrinsics.checkNotNullParameter(filterViewWidth, "filterViewWidth");
        this.LIZ = activity;
        this.LIZIZ = view;
        this.LIZJ = filterViewShownLiveData;
        this.LIZLLL = multiColumnIconWidth;
        this.LJ = filterViewWidth;
        this.LJFF = (EdgeTransparentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zu2);
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, CameraPositionSearchWaitTime.DEFAULT));
        filterViewShownLiveData.observe(activity, new C513800Jyh(new ALambdaS910S0100000_26(this, 96)));
    }
}
