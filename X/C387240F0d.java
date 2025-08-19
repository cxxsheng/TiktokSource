package X;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;

/* renamed from: X.0F0d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387240F0d implements InterfaceC372130Ebg, InterfaceC372150Ebi, C0F2S {
    public final Object LIZ;
    public final C0FAS LIZIZ;
    public final ParcelableSnapshotMutableIntState LIZJ = C0F07.LIZ(-1);
    public final ParcelableSnapshotMutableIntState LIZLLL = C0F07.LIZ(0);
    public final ParcelableSnapshotMutableState LJ;
    public final ParcelableSnapshotMutableState LJFF;

    @Override // X.C0F2S
    public final Object getKey() {
        return this.LIZ;
    }

    public final int LIZ() {
        return this.LIZLLL.LJFF();
    }

    @Override // X.C0F2S
    public final int getIndex() {
        return this.LIZJ.LJFF();
    }

    @Override // X.InterfaceC372130Ebg
    public final C387240F0d LIZJ() {
        C387240F0d c387240F0dLIZJ;
        if (LIZ() == 0) {
            this.LIZIZ.a.add(this);
            InterfaceC372130Ebg interfaceC372130Ebg = (InterfaceC372130Ebg) this.LJFF.getValue();
            if (interfaceC372130Ebg != null) {
                c387240F0dLIZJ = interfaceC372130Ebg.LIZJ();
            } else {
                c387240F0dLIZJ = null;
            }
            this.LJ.setValue(c387240F0dLIZJ);
        }
        this.LIZLLL.LJ(LIZ() + 1);
        return this;
    }

    @Override // X.InterfaceC372150Ebi
    public final void release() {
        if (LIZ() > 0) {
            this.LIZLLL.LJ(LIZ() - 1);
            if (LIZ() == 0) {
                this.LIZIZ.a.remove(this);
                InterfaceC372150Ebi interfaceC372150Ebi = (InterfaceC372150Ebi) this.LJ.getValue();
                if (interfaceC372150Ebi != null) {
                    interfaceC372150Ebi.release();
                }
                this.LJ.setValue(null);
                return;
            }
            return;
        }
        "Release should only be called once".toString();
        throw new IllegalStateException("Release should only be called once");
    }

    public C387240F0d(Object obj, C0FAS c0fas) {
        this.LIZ = obj;
        this.LIZIZ = c0fas;
        C388910F6o.LJIILIIL();
        this.LJ = C388910F6o.LJ(null, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJFF = C388910F6o.LJ(null, C385960Exz.LIZ);
    }
}
