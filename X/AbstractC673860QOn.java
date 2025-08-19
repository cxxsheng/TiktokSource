package X;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC673860QOn implements InterfaceC1017790cU2 {
    public final Activity a;

    public abstract void LIZLLL(C673850QOm c673850QOm, long j);

    public final C673850QOm LJ() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new C673850QOm(this, simpleName);
    }

    public AbstractC673860QOn(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }
}
