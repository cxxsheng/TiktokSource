package X;

import android.graphics.drawable.Animatable;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21397418hl extends AbstractC21397518hm {
    public int LIZ = -1;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ Function0<Unit> LIZJ;
    public final /* synthetic */ Function0<Unit> LIZLLL;
    public final /* synthetic */ boolean LJ;

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            new WeakReference(animatable);
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
            animatedDrawable2.setLoopCount(1);
            final Function0<Unit> function0 = this.LIZJ;
            final Function0<Unit> function02 = this.LIZLLL;
            final boolean z = this.LJ;
            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.18hk
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                    ((AnimatedDrawable2) animatable).stop();
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStart(AnimatedDrawable2 drawable2) {
                    Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    function0.invoke();
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 drawable2) {
                    Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    function02.invoke();
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 drawable2, int i) {
                    Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    if (i < this.LIZ || i >= drawable2.getFrameCount() - 1) {
                        if (z) {
                            ((AnimatedDrawable2) animatable).jumpToFrame(drawable2.getFrameCount() - 1);
                        }
                        ((AnimatedDrawable2) animatable).stop();
                    }
                    this.LIZ = i;
                }
            });
        }
        if (this.LIZIZ && animatable != null) {
            animatable.start();
        }
    }

    public C21397418hl(Function0 function0, Function0 function02, boolean z, boolean z2) {
        this.LIZIZ = z;
        this.LIZJ = function0;
        this.LIZLLL = function02;
        this.LJ = z2;
        new WeakReference(null);
    }
}
