package X;

import com.bytedance.apm6.foundation.context.ApmContext;

/* renamed from: X.0jN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1282550jN4 {
    public boolean LIZ;
    public final C1282510jN0 LIZIZ = new C1282510jN0();
    public C1282330jMi LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public boolean LJFF;

    public final synchronized boolean LIZ() {
        return this.LIZLLL;
    }

    public final synchronized void LIZIZ(C1282330jMi c1282330jMi) {
        if (c1282330jMi == null) {
            return;
        }
        if (!ApmContext.LJIIIIZZ() && !c1282330jMi.LJFF) {
            return;
        }
        this.LIZJ = c1282330jMi;
        if (this.LJFF) {
            if (!this.LIZ) {
                this.LIZ = true;
                this.LIZLLL = true;
                this.LIZIZ.LIZ(c1282330jMi);
            }
            return;
        }
        if (c1282330jMi.LIZ) {
            this.LIZ = true;
            this.LIZLLL = true;
            this.LIZIZ.LIZ(c1282330jMi);
        } else {
            this.LIZ = false;
            this.LIZIZ.LIZIZ();
        }
    }
}
