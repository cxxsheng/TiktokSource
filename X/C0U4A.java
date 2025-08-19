package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Animatable;
import android.widget.LinearLayout;
import com.bytedance.keva.Keva;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.preview.view.NleImagePreview;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0U4A, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U4A extends BaseControllerListener<ImageInfo> {
    public final int LIZ = 3;
    public final /* synthetic */ NleImagePreview LIZIZ;
    public final /* synthetic */ Ref.IntRef LIZJ;

    public C0U4A(NleImagePreview nleImagePreview, Ref.IntRef intRef) {
        this.LIZIZ = nleImagePreview;
        this.LIZJ = intRef;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        final NleImagePreview nleImagePreview = this.LIZIZ;
        nleImagePreview.o = animatable;
        if (animatable != null) {
            final Ref.IntRef intRef = this.LIZJ;
            Runnable runnable = new Runnable() { // from class: X.0U49
                public CallbackRunnable _d_p;
                public final /* synthetic */ long e = 2013;

                @Override // java.lang.Runnable
                public final void run() {
                    animatable.start();
                    NleImagePreview nleImagePreview2 = nleImagePreview;
                    nleImagePreview2.p = true;
                    Object value = nleImagePreview2.s.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((Keva) value).storeBoolean("has_show_gesture_guide", true);
                    nleImagePreview2.f12465t = true;
                    Ref.IntRef intRef2 = intRef;
                    int i = intRef2.element + 1;
                    intRef2.element = i;
                    if (i <= this.LIZ) {
                        nleImagePreview.q.postDelayed(this, this.e);
                        return;
                    }
                    final LinearLayout linearLayout = nleImagePreview.f12464m;
                    if (linearLayout != null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, "alpha", 1.0f, 0.0f);
                        objectAnimatorOfFloat.setDuration(300L);
                        Intrinsics.checkNotNull(objectAnimatorOfFloat);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.07m5
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                linearLayout.setVisibility(8);
                            }
                        });
                        objectAnimatorOfFloat.start();
                    }
                    animatable.stop();
                    LinearLayout linearLayout2 = nleImagePreview.f12464m;
                    if (linearLayout2 != null) {
                        linearLayout2.setVisibility(8);
                    }
                    nleImagePreview.p = false;
                }
            };
            LinearLayout linearLayout = nleImagePreview.f12464m;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            nleImagePreview.q.post(runnable);
        }
    }
}
