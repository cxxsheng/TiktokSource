package X;

/* renamed from: X.0Nwn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614540Nwn {
    public final synchronized C614550Nwo LIZ() {
        C614550Nwo c614550Nwo;
        c614550Nwo = C614550Nwo.LIZJ;
        if (c614550Nwo == null) {
            synchronized (this) {
                c614550Nwo = C614550Nwo.LIZJ;
                if (c614550Nwo == null) {
                    c614550Nwo = new C614550Nwo();
                    C614550Nwo.LIZJ = c614550Nwo;
                }
            }
        }
        return c614550Nwo;
    }
}
