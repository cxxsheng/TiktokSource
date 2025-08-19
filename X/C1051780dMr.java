package X;

/* renamed from: X.0dMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051780dMr extends AbstractC1051800dMt {
    public final C1051680dMh LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public String LIZLLL;

    @Override // X.AbstractC1051800dMt
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1051800dMt
    public final String LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC1051800dMt
    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1051780dMr() {
        this(null);
    }

    public C1051780dMr(C1051680dMh c1051680dMh) {
        String str;
        this.LIZ = c1051680dMh;
        this.LIZIZ = 2;
        if (c1051680dMh != null) {
            str = c1051680dMh.LIZIZ;
        } else {
            str = null;
        }
        this.LIZJ = str;
        this.LIZLLL = c1051680dMh != null ? c1051680dMh.getParentCommentId() : null;
    }
}
