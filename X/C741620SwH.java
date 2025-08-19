package X;

/* renamed from: X.0SwH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741620SwH {
    public boolean LIZ;
    public final /* synthetic */ C2182511ANa LIZIZ;

    public final long LIZIZ() {
        if (this.LIZIZ.LJJIFFI != null) {
            return r0.getCurPosition();
        }
        return 0L;
    }

    public final long LIZJ() {
        return this.LIZIZ.LJJIFFI.LJJJJLI((int) LIZIZ());
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ.LIZ.getVideoEditorType() == 13) {
            if (LIZIZ() >= this.LIZIZ.LJJIFFI.getDuration()) {
                return true;
            }
            return false;
        }
        if (LIZIZ() == this.LIZIZ.LJJIFFI.getDuration()) {
            return true;
        }
        return false;
    }

    public C741620SwH(C2182511ANa c2182511ANa) {
        this.LIZIZ = c2182511ANa;
    }

    public final long LIZ(long j) {
        return this.LIZIZ.LJJIFFI.LJJIJL((int) j);
    }
}
