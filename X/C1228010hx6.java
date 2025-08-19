package X;

import android.app.Activity;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hx6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228010hx6 {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    public final void LIZ(Activity activity, String enterFrom, InterfaceC1228050hxA listener) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZ && !this.LIZIZ) {
            if (!this.LIZJ) {
                if (activity != null) {
                    if (Build.VERSION.SDK_INT >= 30) {
                        activity.setTranslucent(true);
                    } else {
                        C1228040hx9.LIZ(activity, null);
                    }
                }
                this.LIZIZ = true;
                listener.LIZ();
                return;
            }
            this.LIZ = true;
            C1228040hx9.LIZ(activity, new C1228020hx7(System.currentTimeMillis(), this, activity, enterFrom, listener));
        }
    }
}
