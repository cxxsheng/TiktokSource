package X;

import android.animation.ValueAnimator;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.view.growth.NumberSlipTextView;

/* renamed from: X.15Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20551215Nb extends C20551915Ni {
    public static final /* synthetic */ int e = 0;
    public final NumberSlipTextView b;
    public ValueAnimator c;
    public ValueAnimator d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C20551915Ni
    public final void onDestroy() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20551215Nb(NumberSlipTextView numberSlipTextView) {
        LifecycleOwner lifecycleOwnerLIZJ;
        Context context;
        if (numberSlipTextView != null && (context = numberSlipTextView.getContext()) != null) {
            lifecycleOwnerLIZJ = C0FXG.LIZJ(context);
        } else {
            lifecycleOwnerLIZJ = null;
        }
        super(lifecycleOwnerLIZJ);
        this.b = numberSlipTextView;
    }
}
