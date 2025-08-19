package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0NPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597560NPb extends BaseControllerListener<ImageInfo> {
    public int LIZ;
    public boolean LIZIZ;
    public final /* synthetic */ C0NPX LIZJ;
    public final /* synthetic */ C0NPW LIZLLL;
    public final /* synthetic */ BaseAnimationListener LJ;
    public final /* synthetic */ Function1<String, Unit> LJFF;

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
            animatedDrawable2.setAnimationBackend(new C1339930krc(animatedDrawable2.getAnimationBackend(), this.LIZJ.LJIILLIIL - this.LIZ));
            final BaseAnimationListener baseAnimationListener = this.LJ;
            final C0NPW c0npw = this.LIZLLL;
            final C0NPX c0npx = this.LIZJ;
            animatedDrawable2.setAnimationListener(new AnimationListener() { // from class: X.0NPc
                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationReset(AnimatedDrawable2 animatedDrawable22) {
                    BaseAnimationListener baseAnimationListener2 = baseAnimationListener;
                    if (baseAnimationListener2 != null) {
                        baseAnimationListener2.onAnimationReset(animatedDrawable22);
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                    BaseAnimationListener baseAnimationListener2 = baseAnimationListener;
                    if (baseAnimationListener2 != null) {
                        baseAnimationListener2.onAnimationStart(animatedDrawable22);
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                    this.LIZ++;
                    BaseAnimationListener baseAnimationListener2 = baseAnimationListener;
                    if (baseAnimationListener2 != null) {
                        baseAnimationListener2.onAnimationRepeat(animatedDrawable22);
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                    C0NPW.LIZJ(c0npw, c0npx);
                    C0NPW c0npw2 = c0npw;
                    c0npw2.b = null;
                    c0npw2.getLottieView().setController(null);
                    BaseAnimationListener baseAnimationListener2 = baseAnimationListener;
                    if (baseAnimationListener2 != null) {
                        baseAnimationListener2.onAnimationStop(animatedDrawable22);
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                    BaseAnimationListener baseAnimationListener2 = baseAnimationListener;
                    if (baseAnimationListener2 != null) {
                        baseAnimationListener2.onAnimationFrame(animatedDrawable22, i);
                    }
                }
            });
            animatedDrawable2.start();
            C0NPW c0npw2 = this.LIZLLL;
            c0npw2.b = animatedDrawable2;
            c0npw2.a.set(true);
            this.LIZLLL.getImageView().setVisibility(8);
            this.LIZLLL.getTextView().setVisibility(8);
            this.LIZLLL.getLottieView().setVisibility(0);
            if (!this.LIZIZ) {
                String str2 = this.LIZJ.LIZJ;
                if (str2 != null) {
                    this.LJFF.invoke(str2);
                }
                this.LIZIZ = true;
            }
        }
    }

    public C597560NPb(C0NPX c0npx, C0NPW c0npw, C0NPM c0npm, Function1 function1) {
        this.LIZJ = c0npx;
        this.LIZLLL = c0npw;
        this.LJ = c0npm;
        this.LJFF = function1;
    }
}
