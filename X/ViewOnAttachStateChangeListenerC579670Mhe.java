package X;

import Y.AUListenerS198S0100000_13;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.im.sdk.widget.CircleProgressView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Mhe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnAttachStateChangeListenerC579670Mhe extends C579630Mha implements View.OnAttachStateChangeListener, InterfaceC1703340uJl {
    public final CircleProgressView h;
    public final DmtTextView i;
    public ValueAnimator j;

    @Override // X.C579630Mha
    public final void LIZIZ() {
        CircleProgressView circleProgressView;
        super.LIZIZ();
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        ValueAnimator valueAnimator = this.j;
        if (valueAnimator != null && !valueAnimator.isRunning() && (circleProgressView = this.h) != null && circleProgressView.getVisibility() == 0) {
            CircleProgressView circleProgressView2 = this.h;
            if (circleProgressView2 != null) {
                circleProgressView2.setVisibility(4);
            }
            ValueAnimator valueAnimator2 = this.j;
            if (valueAnimator2 != null) {
                valueAnimator2.start();
                return;
            }
            return;
        }
        CircleProgressView circleProgressView3 = this.h;
        if (circleProgressView3 == null) {
            return;
        }
        circleProgressView3.setVisibility(8);
    }

    @Override // X.C579630Mha
    public final void LIZJ() {
        super.LIZJ();
        Message message = this.a;
        if (message == null) {
            return;
        }
        int msgStatus = message.getMsgStatus();
        if (msgStatus != 0 && msgStatus != 1) {
            return;
        }
        DmtTextView dmtTextView = this.i;
        if (dmtTextView != null) {
            dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f114a83));
            dmtTextView.setVisibility(0);
        }
        CircleProgressView circleProgressView = this.h;
        if (circleProgressView != null) {
            circleProgressView.setVisibility(0);
        }
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (this.j != null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((float) 0.75d, 1.1f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 26));
        valueAnimatorOfFloat.setDuration(50L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Mhh
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                CircleProgressView circleProgressView2 = this.a.h;
                if (circleProgressView2 != null) {
                    circleProgressView2.setVisibility(8);
                }
                CircleProgressView circleProgressView3 = this.a.h;
                if (circleProgressView3 != null) {
                    circleProgressView3.setVisibility(8);
                }
            }
        });
        this.j = valueAnimatorOfFloat;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        onSpotReadStateChanged((C1706820uPN) obj);
    }

    @Override // X.InterfaceC1703340uJl
    public final void onSpotReadStateChanged(C1706820uPN c1706820uPN) {
        String uuid;
        if (c1706820uPN != null) {
            String uuid2 = c1706820uPN.LIZ.getUuid();
            Message message = this.a;
            if (message != null) {
                uuid = message.getUuid();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid2, uuid) && c1706820uPN.LIZIZ == 0) {
                LIZIZ();
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        Activity activity = ViewUtils.getActivity(this.i);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            C579690Mhg.LIZ(fragmentActivity).Yk1(fragmentActivity, this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        Activity activity = ViewUtils.getActivity(this.i);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            C579690Mhg.LIZ(fragmentActivity).Zk1(this);
        }
    }

    public ViewOnAttachStateChangeListenerC579670Mhe(View view, ImageView imageView, DmtTextView dmtTextView, CircleProgressView circleProgressView) {
        super(view, imageView, circleProgressView);
        this.h = circleProgressView;
        this.i = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.addOnAttachStateChangeListener(this);
        }
    }
}
