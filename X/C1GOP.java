package X;

/* renamed from: X.1GOP, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1GOP implements C1GOO {
    public C2335661GOb LIZ;

    public abstract C1GOU LIZIZ(C1GOU c1gou);

    public C1GNM LIZJ(C1GNM c1gnm) {
        return c1gnm;
    }

    public C1GOP(C2335661GOb c2335661GOb) {
        this.LIZ = c2335661GOb;
    }

    @Override // X.C1GOO
    public C1GNM LIZ(C1GOQ c1goq) {
        C1GNM c1gnmLIZ = c1goq.LIZ(LIZIZ(c1goq.getRequest()));
        LIZJ(c1gnmLIZ);
        return c1gnmLIZ;
    }
}
