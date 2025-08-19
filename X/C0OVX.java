package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0OVX, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0OVX extends BaseControllerListener<Object> {
    public final /* synthetic */ Function0 LIZ;
    public final /* synthetic */ Function0 LIZIZ;

    public C0OVX(Function0 function0, Function0 function02) {
        this.LIZ = function0;
        this.LIZIZ = function02;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.0OVY
                public int a = -1;

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                    this.c.LIZ.invoke();
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                    this.c.LIZIZ.invoke();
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
        if (animatable != null) {
            animatable.start();
        }
    }
}
