package X;

import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668790Q5a {
    public static final void LIZ(final AnimatedDrawable2 animatedDrawable2, final Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(animatedDrawable2, "<this>");
        animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0Q5b
            public int a = -1;

            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationStop(AnimatedDrawable2 drawable) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }

            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationFrame(AnimatedDrawable2 drawable, int i) {
                Intrinsics.checkNotNullParameter(drawable, "drawable");
                if (i < this.a) {
                    animatedDrawable2.stop();
                }
                this.a = i;
            }
        });
    }
}
