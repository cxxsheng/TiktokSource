package X;

import java.io.File;

/* renamed from: X.1G6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331111G6o extends AbstractC2331131G6q<C2307731FEq> {
    public final C2273931Dsi LIZIZ;
    public boolean LIZJ;

    public C2331111G6o(C2331091G6m c2331091G6m) {
        super(c2331091G6m);
        this.LIZIZ = new C2273931Dsi();
    }

    public final void LIZ(C2307731FEq c2307731FEq) {
        synchronized (this) {
            if (this.LIZJ) {
                return;
            }
            C2273931Dsi c2273931Dsi = this.LIZIZ;
            File fileLIZ = c2307731FEq.LIZ();
            c2273931Dsi.getClass();
            C2273931Dsi.LIZ(fileLIZ);
            this.LIZJ = true;
        }
    }
}
