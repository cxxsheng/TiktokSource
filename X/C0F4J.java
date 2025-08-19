package X;

/* renamed from: X.0F4J, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F4J {
    public static final /* synthetic */ C0F4J LIZ = new C0F4J();
    public static final C0F4H LIZIZ = new C0F4O() { // from class: X.0F4H
        @Override // X.C0F4O
        public final long LIZ(long j, long j2) {
            float fMax = Math.max(C387000Ezf.LIZLLL(j2) / C387000Ezf.LIZLLL(j), C387000Ezf.LIZIZ(j2) / C387000Ezf.LIZIZ(j));
            return C0F4R.LIZ(fMax, fMax);
        }
    };
    public static final C0F4I LIZJ = new C0F4O() { // from class: X.0F4I
        @Override // X.C0F4O
        public final long LIZ(long j, long j2) {
            float fMin = Math.min(C387000Ezf.LIZLLL(j2) / C387000Ezf.LIZLLL(j), C387000Ezf.LIZIZ(j2) / C387000Ezf.LIZIZ(j));
            return C0F4R.LIZ(fMin, fMin);
        }
    };
    public static final C0F4E LIZLLL;
    public static final C0F4L LJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0F4H] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0F4I] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0F4E] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0F4L] */
    static {
        new C0F4O() { // from class: X.0F4M
            @Override // X.C0F4O
            public final long LIZ(long j, long j2) {
                float fLIZIZ = C387000Ezf.LIZIZ(j2) / C387000Ezf.LIZIZ(j);
                return C0F4R.LIZ(fLIZIZ, fLIZIZ);
            }
        };
        new C0F4O() { // from class: X.0F4N
            @Override // X.C0F4O
            public final long LIZ(long j, long j2) {
                float fLIZLLL = C387000Ezf.LIZLLL(j2) / C387000Ezf.LIZLLL(j);
                return C0F4R.LIZ(fLIZLLL, fLIZLLL);
            }
        };
        LIZLLL = new C0F4O() { // from class: X.0F4E
            @Override // X.C0F4O
            public final long LIZ(long j, long j2) {
                if (C387000Ezf.LIZLLL(j) <= C387000Ezf.LIZLLL(j2) && C387000Ezf.LIZIZ(j) <= C387000Ezf.LIZIZ(j2)) {
                    return C0F4R.LIZ(1.0f, 1.0f);
                }
                float fMin = Math.min(C387000Ezf.LIZLLL(j2) / C387000Ezf.LIZLLL(j), C387000Ezf.LIZIZ(j2) / C387000Ezf.LIZIZ(j));
                return C0F4R.LIZ(fMin, fMin);
            }
        };
        LJ = new C0F4O() { // from class: X.0F4L
            @Override // X.C0F4O
            public final long LIZ(long j, long j2) {
                return C0F4R.LIZ(C387000Ezf.LIZLLL(j2) / C387000Ezf.LIZLLL(j), C387000Ezf.LIZIZ(j2) / C387000Ezf.LIZIZ(j));
            }
        };
    }
}
