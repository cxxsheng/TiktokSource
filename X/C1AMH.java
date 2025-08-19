package X;

/* renamed from: X.1AMH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AMH implements InterfaceC546680LPj {
    public final /* synthetic */ C1AME LIZ;
    public final /* synthetic */ boolean LIZIZ;

    @Override // X.InterfaceC546680LPj
    public final void onFailed() {
        this.LIZ.d.LIZ();
    }

    @Override // X.InterfaceC546680LPj
    public final void LIZ(int i) {
        this.LIZ.d.LIZ();
        if (this.LIZIZ) {
            this.LIZ.LLJJIJIIJIL().LIZJ.LIZLLL();
            C1AMJ c1amj = this.LIZ.LLJJIJIIJIL().LJ;
            if (c1amj != null) {
                c1amj.playVideo();
            }
        }
    }

    public C1AMH(C1AME c1ame, boolean z) {
        this.LIZ = c1ame;
        this.LIZIZ = z;
    }
}
