package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.043p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10786043p {
    public static void LIZ(final View view, final View view2) {
        final float f = 1.03f;
        final long j = 150;
        Intrinsics.checkNotNullParameter(view, "<this>");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.043o
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view3, MotionEvent motionEvent) {
                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                ViewPropertyAnimator viewPropertyAnimatorScaleX;
                ViewPropertyAnimator viewPropertyAnimatorScaleY;
                ViewPropertyAnimator duration;
                View view4;
                ViewPropertyAnimator viewPropertyAnimatorAnimate2;
                ViewPropertyAnimator viewPropertyAnimatorScaleX2;
                ViewPropertyAnimator viewPropertyAnimatorScaleY2;
                ViewPropertyAnimator duration2;
                int action = motionEvent.getAction();
                if (action != 0) {
                    if ((action == 1 || action == 3) && (view4 = view2) != null && (viewPropertyAnimatorAnimate2 = view4.animate()) != null && (viewPropertyAnimatorScaleX2 = viewPropertyAnimatorAnimate2.scaleX(1.0f)) != null && (viewPropertyAnimatorScaleY2 = viewPropertyAnimatorScaleX2.scaleY(1.0f)) != null && (duration2 = viewPropertyAnimatorScaleY2.setDuration(j)) != null) {
                        duration2.start();
                    }
                } else {
                    View view5 = view2;
                    if (view5 != null && (viewPropertyAnimatorAnimate = view5.animate()) != null && (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(f)) != null && (viewPropertyAnimatorScaleY = viewPropertyAnimatorScaleX.scaleY(f)) != null && (duration = viewPropertyAnimatorScaleY.setDuration(j)) != null) {
                        duration.start();
                    }
                }
                return view.onTouchEvent(motionEvent);
            }
        });
    }
}
