package X;

import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import java.util.List;

/* renamed from: X.0TTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751690TTw extends C0TU4 {
    public int LJFF;
    public final List<EditVideoSegment> LJI;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_movie";
    }

    @Override // X.C0TU4
    public final void LJFF() {
        throw null;
    }

    @Override // X.C0TU4
    public final void LJII() {
        throw null;
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return C751570TTk.LIZIZ(this.LJI);
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA c0tua) {
        super.LJI(c0tua);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new ACallableS405S0100000_18(this, 10)).continueWith(new AContinuationS304S0200000_18(this, c0tua, 13));
    }

    public C751690TTw(Application application, List<EditVideoSegment> list) {
        super(application);
        this.LJI = list;
    }

    public static void LJIIIIZZ(C751690TTw c751690TTw, C0TUA c0tua, Task task) {
        c751690TTw.getClass();
        c0tua.LIZ(task.isCompleted());
        super.LJII();
        super.LJFF();
    }
}
