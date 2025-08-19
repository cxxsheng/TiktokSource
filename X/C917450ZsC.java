package X;

import android.graphics.drawable.Animatable;
import com.bytedance.android.live.core.log.ALogger;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imageformat.ImageFormat;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZsC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C917450ZsC extends BaseControllerListener<Object> {
    public int LIZ = -1;
    public final /* synthetic */ boolean LIZIZ;
    public final /* synthetic */ Function0<Unit> LIZJ;
    public final /* synthetic */ Function0<Unit> LIZLLL;

    public C917450ZsC(boolean z, Function0<Unit> function0, Function0<Unit> function02) {
        this.LIZIZ = z;
        this.LIZJ = function0;
        this.LIZLLL = function02;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            if (this.LIZIZ) {
                AnimatedDrawable2 animatable2 = (AnimatedDrawable2) animatable;
                Intrinsics.checkNotNullParameter(animatable2, "animatable");
                animatable2.setPrivateFrameSchedulerFactory(new InterfaceC1877650yqu() { // from class: X.0yqs
                    @Override // X.InterfaceC1877650yqu
                    public final InterfaceC1890990zCQ LIZ(AnimationBackend animationBackend, Object obj2, int i, ImageFormat imageFormat) {
                        return new C1890170zB6(animationBackend);
                    }
                });
            }
            AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
            final int frameCount = animatedDrawable2.getFrameCount();
            final Function0<Unit> function0 = this.LIZJ;
            final Function0<Unit> function02 = this.LIZLLL;
            animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ZsB
                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                    super.onAnimationRepeat(animatedDrawable22);
                    if (animatedDrawable22 != null) {
                        animatedDrawable22.stop();
                    }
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
                    if (i < this.LIZ || i >= frameCount - 1) {
                        ((AnimatedDrawable2) animatable).stop();
                    }
                    this.LIZ = i;
                }
            });
        }
    }
}
