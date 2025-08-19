package X;

import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2282901EHd {
    public final View LIZ;
    public final ObjectAnimator LIZIZ;

    public C2282901EHd(View cursorView) {
        Intrinsics.checkNotNullParameter(cursorView, "cursorView");
        this.LIZ = cursorView;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(cursorView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(2);
        this.LIZIZ = objectAnimatorOfFloat;
    }
}
