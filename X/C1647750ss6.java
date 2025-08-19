package X;

/* renamed from: X.0ss6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1647750ss6 implements InterfaceC21119317e0 {
    public volatile int LIZ;
    public volatile long LIZIZ;
    public volatile int LIZJ;
    public volatile long LIZLLL;

    @Override // X.InterfaceC21119317e0
    public final void LIZ(long j) {
        this.LIZJ++;
        this.LIZLLL += System.currentTimeMillis() - j;
    }

    @Override // X.InterfaceC21119317e0
    public final void LIZIZ(long j) {
        this.LIZ++;
        this.LIZIZ += System.currentTimeMillis() - j;
    }
}
