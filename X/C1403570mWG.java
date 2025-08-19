package X;

import Y.AUListenerS192S0100000_4;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mWG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403570mWG extends AbstractC1403370mVw {
    public View e;
    public int f;
    public int g;
    public ValueAnimator h;

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onCreate(Bundle bundle) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403570mWG(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        this.f = ViewCompat.MEASURED_STATE_MASK;
        this.g = ViewCompat.MEASURED_STATE_MASK;
    }

    public final void LLII(int i) {
        this.f = i;
        View view = this.e;
        if (view != null) {
            view.setBackgroundColor(i);
        }
        IMomentCameraFragment iMomentCameraFragmentLIZIZ = LJIILJJIL().LIZIZ().LIZIZ(this.c);
        if (iMomentCameraFragmentLIZIZ != null) {
            iMomentCameraFragmentLIZIZ.setViewBackgroundColor(i);
        }
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJIILIIL().P30().observe(lifecycleOwner, new C2278008pT(new ALambdaS913S0100000_29(this, 229)));
        LJJLI().r30().observe(lifecycleOwner, new C2278008pT(new ALambdaS913S0100000_29(this, 227)));
        LJIILIIL().gE0().observe(lifecycleOwner, new C2278008pT(new ALambdaS913S0100000_29(this, 228)));
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
    }

    public final void LLIFFJFJJ(int i, int i2) {
        ValueAnimator valueAnimator;
        if (i == i2) {
            ValueAnimator valueAnimator2 = this.h;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                ValueAnimator valueAnimator3 = this.h;
                if (valueAnimator3 != null) {
                    valueAnimator3.cancel();
                }
                LLII(i2);
                return;
            }
            return;
        }
        if (this.g == i2) {
            return;
        }
        this.g = i2;
        ValueAnimator valueAnimator4 = this.h;
        if (valueAnimator4 != null && valueAnimator4.isRunning() && (valueAnimator = this.h) != null) {
            valueAnimator.cancel();
        }
        Fragment fragment = getFragment();
        if (fragment != null && !fragment.isResumed()) {
            LLII(i2);
            return;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
        this.h = valueAnimatorOfObject;
        if (valueAnimatorOfObject != null) {
            valueAnimatorOfObject.setDuration(250L);
        }
        ValueAnimator valueAnimator5 = this.h;
        if (valueAnimator5 != null) {
            valueAnimator5.addUpdateListener(new AUListenerS192S0100000_4(this, 59));
        }
        ValueAnimator valueAnimator6 = this.h;
        if (valueAnimator6 != null) {
            valueAnimator6.start();
        }
    }
}
