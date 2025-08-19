package X;

import com.bytedance.android.live.core.utils.GlobalHandler;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913230ZlO {
    public static final void LIZ(AnimatedDrawable2 animatedDrawable2, final Function0<Unit> onStart, final Function0<Unit> onEnd) {
        Intrinsics.checkNotNullParameter(animatedDrawable2, "<this>");
        Intrinsics.checkNotNullParameter(onStart, "onStart");
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        animatedDrawable2.setAnimationListener(new BaseAnimationListener() { // from class: X.0ZlN
            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                final Function0<Unit> function0 = onStart;
                GlobalHandler.LJFF(new Runnable() { // from class: X.0JZj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }

            @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
            public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                final Function0<Unit> function0 = onEnd;
                GlobalHandler.LJFF(new Runnable() { // from class: X.0JZk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
            }
        });
    }
}
