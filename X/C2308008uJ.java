package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2308008uJ extends LandscapeFragmentBasePresenter {
    public float u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2308008uJ(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = 1.0f;
    }

    public final void LLLIILIL(boolean z) {
        int iIntValue;
        float fApplyDimension;
        Integer value = LLJZ().V0.getValue();
        boolean z2 = false;
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = 0;
        }
        if (!z) {
            z2 = this.b;
        }
        float f = 1.0f;
        if (LLJZ().Bl1()) {
            if (iIntValue != 1) {
                if (iIntValue == 2 || iIntValue != 5) {
                    fApplyDimension = TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                } else {
                    fApplyDimension = TypedValue.applyDimension(1, 340, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                }
            } else {
                fApplyDimension = TypedValue.applyDimension(1, 377, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
            AhaUtil.Companion.getClass();
            int iLIZJ = C853520XTn.LIZJ();
            C2298008sh c2298008shLIZIZ = C2297808sf.LIZIZ(getQContext().activity());
            float f2 = c2298008shLIZIZ.LIZ - fApplyDimension;
            float f3 = iLIZJ;
            float fLIZ = (f2 - f3) - C23573095k.LIZ(24.0f);
            int iLIZLLL = C2297808sf.LIZLLL(getQContext().activity());
            if (iLIZLLL > 0) {
                float f4 = fLIZ / iLIZLLL;
                if (f4 > 0.0f && f4 <= 1.0f) {
                    getView().setPivotX((f3 / f4) - C2297808sf.LIZJ(getQContext().activity()));
                    getView().setPivotY(c2298008shLIZIZ.LIZIZ / 2.0f);
                    f = f4;
                }
            }
            this.u = f;
            LLLIL(f, 350L, z2);
            return;
        }
        LLLIL(1.0f, 300L, z2);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        LLJZ().V0.observe(getQContext().lifecycleOwner(), new C1172804bb(new ALambdaS888S0100000_4(this, 501)), false);
        LLJZ().b1.observe(getQContext().lifecycleOwner(), new C1172804bb(new ALambdaS888S0100000_4(this, 502)), false);
        LLLIILIL(true);
    }

    public final void LLLIL(float f, long j, boolean z) {
        if (!Float.isInfinite(f) && !Float.isNaN(f) && f > 0.0f && f <= 1.0f) {
            if (z) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(getView().getScaleX(), f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 125));
                valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.4f, 0.0f, 0.2f, 1.0f));
                valueAnimatorOfFloat.setDuration(j);
                valueAnimatorOfFloat.start();
                return;
            }
            getView().setScaleX(f);
            getView().setScaleY(f);
        }
    }
}
