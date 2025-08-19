package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07LQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07LQ extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ Function0<Unit> LIZ;
    public final /* synthetic */ Function0<Unit> LIZIZ;
    public final /* synthetic */ Function0<Unit> LIZJ;
    public final /* synthetic */ boolean LIZLLL;
    public final /* synthetic */ Function2<Integer, Integer, Unit> LJ;

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        super.onFailure(str, th);
        this.LIZ.invoke();
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
        if (animatable instanceof AnimatedDrawable2) {
            final Function0<Unit> function0 = this.LIZIZ;
            final Function0<Unit> function02 = this.LIZJ;
            final boolean z = this.LIZLLL;
            final Function2<Integer, Integer, Unit> function2 = this.LJ;
            ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.07LP
                public int a = -1;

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
                    if (i < this.a) {
                        if (z) {
                            ((AnimatedDrawable2) animatable).jumpToFrame(drawable2.getFrameCount() - 1);
                        }
                        ((AnimatedDrawable2) animatable).stop();
                    }
                    function2.invoke(Integer.valueOf(i), Integer.valueOf(drawable2.getFrameCount()));
                    this.a = i;
                }
            });
        }
        if (animatable != null) {
            animatable.start();
        }
    }

    public C07LQ(Function0 function0, Function0 function02, Function0 function03, Function2 function2, boolean z) {
        this.LIZ = function0;
        this.LIZIZ = function02;
        this.LIZJ = function03;
        this.LIZLLL = z;
        this.LJ = function2;
    }
}
