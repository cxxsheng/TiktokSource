package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.core.log.ALogger;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zs8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917410Zs8 extends AbstractC917420Zs9 {
    public int LIZ = -1;
    public boolean LIZIZ;
    public final /* synthetic */ Function0<Unit> LIZJ;
    public final /* synthetic */ Function0<Unit> LIZLLL;

    public C917410Zs8(Function0<Unit> function0, Function0<Unit> function02) {
        this.LIZJ = function0;
        this.LIZLLL = function02;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
            animatedDrawable2.setLoopCount(1);
            final int frameCount = animatedDrawable2.getFrameCount();
            final Function0<Unit> function0 = this.LIZJ;
            final Function0<Unit> function02 = this.LIZLLL;
            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ZsA
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                    super.onAnimationRepeat(animatedDrawable22);
                    if (animatedDrawable22 != null) {
                        animatedDrawable22.stop();
                    }
                    this.LIZ = -1;
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                    super.onAnimationStart(animatedDrawable22);
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                    super.onAnimationStop(animatedDrawable22);
                    Function0<Unit> function03 = function02;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 drawable2, int i) {
                    Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    ALogger.i("renaoyingwebp", String.valueOf(i));
                    C917410Zs8 c917410Zs8 = this;
                    if (i >= c917410Zs8.LIZ && i < frameCount - 1) {
                        c917410Zs8.LIZ = i;
                    } else {
                        ((AnimatedDrawable2) animatable).stop();
                        this.LIZ = -1;
                    }
                }
            });
            if (this.LIZIZ) {
                animatedDrawable2.start();
                this.LIZIZ = false;
            }
        }
    }
}
