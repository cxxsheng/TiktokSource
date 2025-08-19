package X;

/* renamed from: X.1IVH, reason: invalid class name */
/* loaded from: classes50.dex */
public class C1IVH {
    public int LIZ;
    public int LIZIZ;
    public final C1IVE LIZJ = C1IVD.LIZ;

    public C1IVH() {
        C20049013Px.LJ().LIZJ(new C13CV() { // from class: X.1IVI
            @Override // X.C13CV
            public final void onChange() {
                C1IVH c1ivh = this.LIZ;
                c1ivh.getClass();
                int iLIZLLL = C20049013Px.LIZLLL();
                c1ivh.LIZIZ++;
                if (iLIZLLL >= c1ivh.LIZJ.LIZJ()) {
                    c1ivh.LIZ++;
                } else {
                    c1ivh.LIZ = 0;
                }
            }
        });
    }
}
