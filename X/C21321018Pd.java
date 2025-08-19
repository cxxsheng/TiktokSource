package X;

/* renamed from: X.18Pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21321018Pd {
    public long LIZ;
    public volatile boolean LIZIZ;

    public final void LIZ() {
        if (this.LIZIZ || System.currentTimeMillis() - this.LIZ < 60000) {
            return;
        }
        this.LIZ = System.currentTimeMillis();
        this.LIZIZ = true;
        RunnableC436420GxB.LIZ(new RunnableC21320918Pc(new C21321618Pj(this)));
    }
}
