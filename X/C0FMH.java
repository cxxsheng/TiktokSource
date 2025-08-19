package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0FMH, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FMH implements InterfaceC372280Ebv {
    public final Function1<C393140FMv, Boolean> LIZ;
    public final ParcelableSnapshotMutableState LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC372280Ebv
    public final int LIZ() {
        return ((C393140FMv) this.LIZIZ.getValue()).LIZ;
    }

    public C0FMH(Function1 function1, int i) {
        this.LIZ = function1;
        C393140FMv c393140FMv = new C393140FMv(i);
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ(c393140FMv, C385960Exz.LIZ);
    }
}
