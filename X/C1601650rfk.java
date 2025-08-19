package X;

/* renamed from: X.0rfk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1601650rfk<T> extends AbstractC1601660rfl {
    public AbstractC1601740rft LIZJ;
    public final T LIZLLL;
    public final InterfaceC1601690rfo<T> LJ;

    @Override // X.AbstractC1601660rfl
    public void LIZLLL() {
        AbstractC1601740rft abstractC1601740rft = this.LIZJ;
        if (abstractC1601740rft != null) {
            abstractC1601740rft.LIZLLL();
        }
    }

    @Override // X.AbstractC1601660rfl
    public void LJFF() {
        AbstractC1601740rft abstractC1601740rft = this.LIZJ;
        if (abstractC1601740rft != null) {
            abstractC1601740rft.LJFF();
        }
    }

    @Override // X.AbstractC1601660rfl
    public void LJ() {
        T t2 = this.LIZLLL;
        if (t2 != null) {
            this.LJ.LIZIZ(LIZJ(), t2);
            AbstractC1601740rft abstractC1601740rft = this.LIZJ;
            if (abstractC1601740rft != null) {
                abstractC1601740rft.LIZLLL();
            }
            AbstractC1601750rfu abstractC1601750rfuLIZ = this.LJ.LIZ();
            if (abstractC1601750rfuLIZ != null) {
                abstractC1601750rfuLIZ.LIZ = LIZJ();
                abstractC1601750rfuLIZ.LJ();
            } else {
                abstractC1601750rfuLIZ = null;
            }
            this.LIZJ = abstractC1601750rfuLIZ;
        }
    }

    public C1601650rfk(T t2, InterfaceC1601690rfo<T> interfaceC1601690rfo) {
        this.LIZLLL = t2;
        this.LJ = interfaceC1601690rfo;
    }
}
