package X;

import android.graphics.drawable.Animatable;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.079U, reason: invalid class name */
/* loaded from: classes34.dex */
public class C079U extends BaseControllerListener<Object> {
    public final /* synthetic */ C1862007Ax LIZ;

    public C079U(C1862007Ax c1862007Ax) {
        this.LIZ = c1862007Ax;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.079T
                public int a = -1;

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                    TextView textView;
                    SimpleDraweeView simpleDraweeView = this.c.LIZ.W;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(8);
                    }
                    LottieAnimationView lottieAnimationView = this.c.LIZ.f1242J;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setVisibility(0);
                    }
                    this.c.LIZ.LJIIJ(0);
                    C1862007Ax c1862007Ax = this.c.LIZ;
                    c1862007Ax.T = false;
                    if (c1862007Ax.L && (textView = c1862007Ax.K) != null) {
                        textView.setText(R.string.__res_0x7f118f76);
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i) {
                    if (i < this.a) {
                        animatable.stop();
                    }
                    this.a = i;
                }
            });
        }
    }
}
