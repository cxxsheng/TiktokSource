package X;

/* renamed from: X.1HtF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2376181HtF {
    public final C2376151HtC LIZ;
    public final /* synthetic */ C2376141HtB LIZIZ;

    public C2376181HtF(C2376141HtB c2376141HtB, AbstractC2376131HtA abstractC2376131HtA) {
        this.LIZIZ = c2376141HtB;
        C2376151HtC c2376151HtC = c2376141HtB.d.get(abstractC2376131HtA);
        this.LIZ = c2376151HtC;
        if (c2376151HtC == null) {
            C2376151HtC c2376151HtC2 = new C2376151HtC(abstractC2376131HtA);
            this.LIZ = c2376151HtC2;
            c2376141HtB.d.put(abstractC2376131HtA, c2376151HtC2);
            c2376141HtB.e.add(c2376151HtC2);
        }
    }
}
