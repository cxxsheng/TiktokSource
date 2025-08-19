package X;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gk4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181490gk4 extends C1181500gk5 {
    public volatile boolean e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1181490gk4(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.C1180380giH, X.AbstractC673860QOn
    public final void LIZLLL(C673850QOm target, long j) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.e) {
            return;
        }
        synchronized (this) {
            if (this.e) {
                return;
            }
            this.e = true;
            super.LIZLLL(target, j);
        }
    }
}
