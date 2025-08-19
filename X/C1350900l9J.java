package X;

import com.ss.android.ugc.aweme.profile.model.FollowStatus;

/* renamed from: X.0l9J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350900l9J implements InterfaceC1351000l9T {
    public InterfaceC1350940l9N LIZ;
    public final InterfaceC19319110bK LIZIZ;
    public int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public int LJI;
    public boolean LJIIIIZZ;
    public int LJFF = 6;
    public int LJII = -1;

    public final void LIZ() {
        int i;
        InterfaceC1350940l9N interfaceC1350940l9N;
        if (this.LIZJ != 0) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = i ^ 1;
        if (this.LIZIZ != null && (interfaceC1350940l9N = this.LIZ) != null) {
            interfaceC1350940l9N.showFollowingStatus();
            InterfaceC19319110bK interfaceC19319110bK = this.LIZIZ;
            C19358810hj c19358810hj = new C19358810hj();
            c19358810hj.LIZJ(this.LIZLLL);
            c19358810hj.LIZIZ(this.LJ);
            C19358710hi c19358710hi = c19358810hj.LIZ;
            c19358710hi.LIZJ = i2;
            c19358710hi.LJIJ = this.LJII;
            c19358710hi.LIZLLL = this.LJFF;
            c19358710hi.LJ = this.LJI;
            interfaceC19319110bK.LJIIZILJ(c19358810hj.LIZ());
        }
    }

    public C1350900l9J(InterfaceC1350940l9N interfaceC1350940l9N, int i, String str, String str2) {
        this.LIZ = interfaceC1350940l9N;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = str2;
        InterfaceC19319110bK interfaceC19319110bKLIZJ = C19471010zp.LIZIZ.LIZJ();
        this.LIZIZ = interfaceC19319110bKLIZJ;
        boolean z = true;
        if (i != 1 && i != 2) {
            z = false;
        }
        this.LJIIIIZZ = z;
        interfaceC19319110bKLIZJ.LJIIIZ(new InterfaceC19359610hr() { // from class: X.0l9L
            @Override // X.InterfaceC19359610hr
            public final void onFollowFail(Exception exc) {
                InterfaceC1350940l9N interfaceC1350940l9N2 = this.a.LIZ;
                if (interfaceC1350940l9N2 != null) {
                    interfaceC1350940l9N2.showFollowFailStatus(exc);
                }
            }

            @Override // X.InterfaceC19359610hr
            public final void onFollowSuccess(FollowStatus followStatus) {
                InterfaceC1350940l9N interfaceC1350940l9N2 = this.a.LIZ;
                if (interfaceC1350940l9N2 != null) {
                    interfaceC1350940l9N2.showFollowOKStatus(followStatus);
                }
                this.a.LJIIIIZZ = true;
            }
        });
    }
}
