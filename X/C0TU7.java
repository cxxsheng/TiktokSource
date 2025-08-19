package X;

import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import java.util.List;

/* renamed from: X.0TU7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TU7 extends C0TU4 {
    public final List<String> LJFF;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_movie";
    }

    @Override // X.C0TU4
    public final void LJFF() {
        super.LJFF();
    }

    @Override // X.C0TU4
    public final void LJII() {
        super.LJII();
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return C751570TTk.LIZ(this.LJFF);
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA c0tua) {
        super.LJI(c0tua);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new ACallableS405S0100000_18(this, 15)).continueWith(new AContinuationS304S0200000_18(c0tua, this, 18));
    }

    public C0TU7(Application application, List<String> list) {
        super(application);
        this.LJFF = list;
    }
}
