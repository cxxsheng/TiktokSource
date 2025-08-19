package X;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338330kp2 implements C1EDQ {
    public final Activity LIZ = AppMonitor.INSTANCE.getCurrentActivity();

    @Override // X.C1EDQ
    public final ObjectAnimator LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.LIZ == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 0.97f, 1.0f);
        objectAnimatorOfFloat.setDuration(260L);
        return objectAnimatorOfFloat;
    }

    @Override // X.C1EDQ
    public final ObjectAnimator LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.LIZ == null) {
            return null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(v, "alpha", 1.0f, 0.97f);
        objectAnimatorOfFloat.setDuration(260L);
        return objectAnimatorOfFloat;
    }
}
