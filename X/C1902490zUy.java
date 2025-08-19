package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902490zUy {
    /* JADX WARN: Type inference failed for: r0v4, types: [X.07LU] */
    public static C07LU LIZ(final Function0 onStart, final Function0 onEnd, final Function1 function1, final Function0 function0, int i) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        if ((i & 8) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        return new BaseControllerListener<Object>() { // from class: X.07LU
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, final Animatable animatable) {
                if (animatable instanceof AnimatedDrawable2) {
                    final Function0<Unit> function02 = onStart;
                    final Function0<Unit> function03 = onEnd;
                    final Function1<Integer, Unit> function12 = function1;
                    ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.07LT
                        public int a = -1;

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable2) {
                            function02.invoke();
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable2) {
                            function03.invoke();
                        }

                        @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable2, int i2) {
                            if (i2 < this.a) {
                                ((AnimatedDrawable2) animatable).stop();
                            }
                            Function1<Integer, Unit> function13 = function12;
                            if (function13 != null) {
                                function13.invoke(Integer.valueOf(i2));
                            }
                            this.a = i2;
                        }
                    });
                }
                if (animatable != null) {
                    animatable.start();
                }
            }
        };
    }
}
