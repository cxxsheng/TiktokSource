package X;

/* renamed from: X.0OBN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OBN {
    public final synchronized C0OBM LIZ() {
        C0OBM c0obm;
        c0obm = C0OBM.LIZJ;
        if (c0obm == null) {
            synchronized (this) {
                c0obm = C0OBM.LIZJ;
                if (c0obm == null) {
                    c0obm = new C0OBM();
                    C0OBM.LIZJ = c0obm;
                }
            }
        }
        return c0obm;
    }
}
