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

/* renamed from: X.0Mhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnAttachStateChangeListenerC579660Mhd extends C579590MhW implements View.OnAttachStateChangeListener, InterfaceC1703340uJl {
    public final CircleProgressView j;
    public final DmtTextView k;
    public ValueAnimator l;

    @Override // X.C579590MhW
    public final void LIZ() {
        CircleProgressView circleProgressView;
        super.LIZ();
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        ValueAnimator valueAnimator = this.l;
        if (valueAnimator != null && !valueAnimator.isRunning() && (circleProgressView = this.j) != null && circleProgressView.getVisibility() == 0) {
            DmtTextView dmtTextView2 = this.k;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(4);
            }
            ValueAnimator valueAnimator2 = this.l;
            if (valueAnimator2 != null) {
                valueAnimator2.start();
                return;
            }
            return;
        }
        CircleProgressView circleProgressView2 = this.j;
        if (circleProgressView2 == null) {
            return;
        }
        circleProgressView2.setVisibility(8);
    }

    @Override // X.C579590MhW
    public final void LIZIZ() {
        int i;
        super.LIZIZ();
        Message message = this.a;
        if (message == null) {
            return;
        }
        int msgStatus = message.getMsgStatus();
        if (msgStatus != 0 && msgStatus != 1) {
            return;
        }
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f114a83));
            dmtTextView.setVisibility(0);
        }
        View view = this.e;
        if (!this.b && this.c) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        CircleProgressView circleProgressView = this.j;
        if (circleProgressView != null) {
            circleProgressView.setVisibility(0);
        }
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (this.l != null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((float) 0.75d, 1.1f);
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS198S0100000_13(this, 27));
            valueAnimatorOfFloat.setDuration(50L);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Mhf
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    CircleProgressView circleProgressView2 = this.a.j;
                    if (circleProgressView2 != null) {
                        circleProgressView2.setVisibility(8);
                    }
                    DmtTextView dmtTextView2 = this.a.k;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(8);
                    }
                }
            });
        } else {
            valueAnimatorOfFloat = null;
        }
        this.l = valueAnimatorOfFloat;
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
                LIZ();
            }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        Activity activity = ViewUtils.getActivity(this.k);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            C579690Mhg.LIZ(fragmentActivity).Yk1(fragmentActivity, this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(v, "v");
        Activity activity = ViewUtils.getActivity(this.k);
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
            C579690Mhg.LIZ(fragmentActivity).Zk1(this);
        }
    }

    public ViewOnAttachStateChangeListenerC579660Mhd(View view, ImageView imageView, DmtTextView dmtTextView, CircleProgressView circleProgressView) {
        super(view, imageView, circleProgressView);
        this.j = circleProgressView;
        this.k = dmtTextView;
        if (dmtTextView != null) {
            dmtTextView.addOnAttachStateChangeListener(this);
        }
    }
}
