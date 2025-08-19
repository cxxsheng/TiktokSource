package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.1GyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353831GyI implements InterfaceC2353891GyO, Animator.AnimatorListener {
    public DelegateAnimatorListener _d_p;
    public final Interpolator a = new AccelerateDecelerateInterpolator();
    public final C2353861GyL b = new C2353861GyL();
    public Animator c;
    public final RecyclerView d;
    public final /* synthetic */ ViewOnTouchListenerC2353821GyH e;

    @Override // X.InterfaceC2353891GyO
    public final boolean LIZ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return true;
    }

    @Override // X.InterfaceC2353891GyO
    public final boolean LIZIZ() {
        return true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    public final void LIZLLL() {
        ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH = this.e;
        RecyclerView recyclerView = this.d;
        C2353861GyL c2353861GyL = this.b;
        viewOnTouchListenerC2353821GyH.getClass();
        c2353861GyL.LIZ = View.TRANSLATION_X;
        c2353861GyL.LIZIZ = recyclerView.getTranslationX();
        c2353861GyL.LIZJ = recyclerView.getWidth();
        float fAbs = Math.abs(this.b.LIZIZ);
        C2353861GyL c2353861GyL2 = this.b;
        float f = (fAbs / c2353861GyL2.LIZJ) * LivePhotoEditExperiments.DEFAULT;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.d, (Property<RecyclerView, Float>) c2353861GyL2.LIZ, this.e.e.LIZIZ);
        objectAnimatorOfFloat.setDuration(RangesKt___RangesKt.coerceAtLeast((int) f, CameraPositionSearchWaitTime.DEFAULT));
        objectAnimatorOfFloat.setInterpolator(this.a);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, this);
        objectAnimatorOfFloat.start();
        this.c = objectAnimatorOfFloat;
    }

    public C2353831GyI(ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH) {
        this.e = viewOnTouchListenerC2353821GyH;
        this.d = viewOnTouchListenerC2353821GyH.f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewOnTouchListenerC2353821GyH viewOnTouchListenerC2353821GyH = this.e;
        viewOnTouchListenerC2353821GyH.a = viewOnTouchListenerC2353821GyH.b;
        Animator animator = this.c;
        if (animator != null) {
            animator.removeAllListeners();
        }
        this.c = null;
    }
}
