package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "仅用于搜索内点击发起搜索的view的OnTouchListener,内含埋点逻辑慎用")
/* renamed from: X.08Fi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2128308Fi extends AbstractViewOnTouchListenerC2128208Fh {
    public long a;

    @Override // X.AbstractViewOnTouchListenerC2128208Fh
    public final Animator LIZLLL(View view) {
        long j;
        Intrinsics.checkNotNullParameter(view, "view");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.5f, 1.0f);
        if (C3256017z.LIZ) {
            j = 0;
        } else {
            j = 150;
        }
        objectAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        return objectAnimatorOfFloat;
    }
}
