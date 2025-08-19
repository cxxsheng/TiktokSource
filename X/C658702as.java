package X;

import android.view.Choreographer;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.02as, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C658702as {
    public final int LIZ;
    public final AbstractC660702bC LIZIZ;
    public final Choreographer LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;

    public void LIZ() {
    }

    public boolean LIZIZ() {
        return true;
    }

    public final void LIZJ(long j, int i) {
        AbstractC660702bC abstractC660702bC = this.LIZIZ;
        int i2 = this.LIZ;
        abstractC660702bC.getClass();
        C661402bJ c661402bJLIZ = C661402bJ.LIZ();
        if (!((ArrayList) c661402bJLIZ.LJ).isEmpty()) {
            Iterator it = ((ArrayList) c661402bJLIZ.LJ).iterator();
            while (it.hasNext()) {
                ((InterfaceC659002av) it.next()).LIZ();
            }
        }
    }

    public C658702as(int i, Choreographer choreographer, AbstractC660702bC abstractC660702bC) {
        this.LIZ = i;
        this.LIZIZ = abstractC660702bC;
        this.LIZJ = choreographer;
    }
}
