package X;

import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TU6, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TU6 extends C0TU4 {
    public final List<String> LJFF;
    public final int LJI;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_movie";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return C751570TTk.LIZ(this.LJFF);
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new ACallableS405S0100000_18(this, 16)).continueWith(new AContinuationS304S0200000_18(listener, this, 19));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TU6(Application application, List<String> list, int i) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.LJFF = list;
        this.LJI = i;
    }
}
