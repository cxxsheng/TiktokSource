package X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VGN, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VGN {
    public final View LIZ;
    public final ObjectAnimator LIZIZ;

    public C0VGN(View cursorView) {
        Intrinsics.checkNotNullParameter(cursorView, "cursorView");
        this.LIZ = cursorView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cursorView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        this.LIZIZ = objectAnimatorOfFloat;
        C0VEN c0ven = C0VEN.LIZIZ;
        Context context = cursorView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Integer num = c0ven.LJIIIIZZ(context).LIZ;
        if (num != null) {
            cursorView.setBackgroundColor(num.intValue());
        }
    }
}
