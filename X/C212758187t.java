package X;

import com.google.common.cache.LongAddables;

/* renamed from: X.187t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212758187t implements InterfaceC2333611GGe {
    public final InterfaceC212759187u LIZ = LongAddables.LIZ();
    public final InterfaceC212759187u LIZIZ = LongAddables.LIZ();
    public final InterfaceC212759187u LIZJ = LongAddables.LIZ();
    public final InterfaceC212759187u LIZLLL = LongAddables.LIZ();
    public final InterfaceC212759187u LJ = LongAddables.LIZ();
    public final InterfaceC212759187u LJFF = LongAddables.LIZ();

    @Override // X.InterfaceC2333611GGe
    public final void LIZJ() {
        this.LJFF.increment();
    }

    @Override // X.InterfaceC2333611GGe
    public final C212757187s LIZIZ() {
        return new C212757187s(this.LIZ.sum(), this.LIZIZ.sum(), this.LIZJ.sum(), this.LIZLLL.sum(), this.LJ.sum(), this.LJFF.sum());
    }

    @Override // X.InterfaceC2333611GGe
    public final void LIZ(int i) {
        this.LIZ.add(i);
    }

    @Override // X.InterfaceC2333611GGe
    public final void LJ(int i) {
        this.LIZIZ.add(i);
    }

    @Override // X.InterfaceC2333611GGe
    public final void LIZLLL(long j) {
        this.LIZJ.increment();
        this.LJ.add(j);
    }

    @Override // X.InterfaceC2333611GGe
    public final void LJFF(long j) {
        this.LIZLLL.increment();
        this.LJ.add(j);
    }

    public final void LJI(InterfaceC2333611GGe interfaceC2333611GGe) {
        C212757187s c212757187sLIZIZ = interfaceC2333611GGe.LIZIZ();
        this.LIZ.add(c212757187sLIZIZ.LIZ);
        this.LIZIZ.add(c212757187sLIZIZ.LIZIZ);
        this.LIZJ.add(c212757187sLIZIZ.LIZJ);
        this.LIZLLL.add(c212757187sLIZIZ.LIZLLL);
        this.LJ.add(c212757187sLIZIZ.LJ);
        this.LJFF.add(c212757187sLIZIZ.LJFF);
    }
}
