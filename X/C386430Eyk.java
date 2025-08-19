package X;

import X.AbstractC386260EyT;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Eyk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386430Eyk<T, V extends AbstractC386260EyT> {
    public final InterfaceC386270EyU<T, V> LIZ;
    public final T LIZIZ;
    public final long LIZJ;
    public final Function0<Unit> LIZLLL;
    public final ParcelableSnapshotMutableState LJ;
    public V LJFF;
    public long LJI;
    public long LJII;
    public final ParcelableSnapshotMutableState LJIIIIZZ;

    public final T LIZIZ() {
        return this.LJ.getValue();
    }

    public final void LIZ() {
        this.LJIIIIZZ.setValue(Boolean.FALSE);
        this.LIZLLL.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C386430Eyk(Object obj, InterfaceC386270EyU interfaceC386270EyU, AbstractC386260EyT abstractC386260EyT, long j, Object obj2, long j2, Function0 function0) {
        this.LIZ = interfaceC386270EyU;
        this.LIZIZ = obj2;
        this.LIZJ = j2;
        this.LIZLLL = function0;
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(obj, C385960Exz.LIZ);
        this.LJFF = (V) C386210EyO.LIZ(abstractC386260EyT);
        this.LJI = j;
        this.LJII = Long.MIN_VALUE;
        Boolean bool = Boolean.TRUE;
        C388910F6o.LJIILIIL();
        this.LJIIIIZZ = C388910F6o.LJ(bool, C385960Exz.LIZ);
    }
}
