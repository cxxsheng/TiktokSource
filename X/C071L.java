package X;

/* renamed from: X.071L, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C071L {
    public final C071K LIZ() {
        C071K c071k = C071K.LIZLLL;
        if (c071k == null) {
            synchronized (this) {
                c071k = C071K.LIZLLL;
                if (c071k == null) {
                    c071k = new C071K();
                    C071K.LIZLLL = c071k;
                }
            }
        }
        return c071k;
    }
}
