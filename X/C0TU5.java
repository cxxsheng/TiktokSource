package X;

import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import java.util.List;

/* renamed from: X.0TU5, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TU5 extends C0TU4 {
    public int LJFF;
    public final EditPreviewInfo LJI;

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_upload";
    }

    @Override // X.C0TU4
    public final void LJFF() {
        throw null;
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        return C751570TTk.LIZIZ(this.LJI.getVideoList());
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA c0tua) {
        super.LJI(c0tua);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new ACallableS405S0100000_18(this, 8)).continueWith(new AContinuationS304S0200000_18(this, c0tua, 11));
    }

    public C0TU5(Application application, EditPreviewInfo editPreviewInfo) {
        super(application);
        this.LJI = editPreviewInfo;
    }

    public static void LJIIIIZZ(C0TU5 c0tu5, C0TUA c0tua, Task task) {
        c0tu5.getClass();
        c0tua.LIZ(task.isCompleted());
        c0tu5.LJII();
        super.LJFF();
    }
}
