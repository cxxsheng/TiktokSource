package X;

/* renamed from: X.1AMK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AMK implements InterfaceC546680LPj {
    public final /* synthetic */ C1AM3 LIZ;

    @Override // X.InterfaceC546680LPj
    public final void onFailed() {
        this.LIZ.LIZJ.LJIIIIZZ(0L);
        this.LIZ.LJIIIZ(false);
    }

    public C1AMK(C1AM3 c1am3) {
        this.LIZ = c1am3;
    }

    @Override // X.InterfaceC546680LPj
    public final void LIZ(int i) {
        boolean z;
        C1AM3 c1am3 = this.LIZ;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        c1am3.LJIIIZ(z);
    }
}
