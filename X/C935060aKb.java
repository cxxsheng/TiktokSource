package X;

import Y.ARunnableS7S0100100_22;
import org.json.JSONObject;

/* renamed from: X.0aKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C935060aKb implements InterfaceC935650aLY {
    public final /* synthetic */ C935050aKa LIZ;

    @Override // X.InterfaceC935650aLY
    public final void LIZ(int i, long j, long j2) {
    }

    public C935060aKb(C935050aKa c935050aKa) {
        this.LIZ = c935050aKa;
    }

    @Override // X.InterfaceC935650aLY
    public final void LIZIZ(double d, JSONObject jSONObject) throws NumberFormatException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C935050aKa c935050aKa = this.LIZ;
        long j = jCurrentTimeMillis - c935050aKa.LJ;
        c935050aKa.LJFF.LJIIIIZZ(d, jSONObject);
        C935050aKa c935050aKa2 = this.LIZ;
        c935050aKa2.LJFF.LJI(c935050aKa2.LIZ.stop());
        this.LIZ.LJFF.LJII(j);
        this.LIZ.LIZIZ.runOnUIThread(new ARunnableS7S0100100_22(this, j, 2));
    }
}
