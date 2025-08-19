package X;

import Y.ARunnableS7S0100100_22;
import org.json.JSONObject;

/* renamed from: X.0aKc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C935070aKc implements InterfaceC935650aLY {
    public final /* synthetic */ C935100aKf LIZ;

    @Override // X.InterfaceC935650aLY
    public final void LIZ(int i, long j, long j2) {
    }

    public C935070aKc(C935100aKf c935100aKf) {
        this.LIZ = c935100aKf;
    }

    @Override // X.InterfaceC935650aLY
    public final void LIZIZ(double d, JSONObject jSONObject) throws NumberFormatException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C935100aKf c935100aKf = this.LIZ;
        long j = jCurrentTimeMillis - c935100aKf.LIZLLL;
        c935100aKf.LJ.LJIIIIZZ(d, jSONObject);
        C935100aKf c935100aKf2 = this.LIZ;
        c935100aKf2.LJ.LJI(c935100aKf2.LIZ.stop());
        this.LIZ.LJ.LJII(j);
        this.LIZ.LIZIZ.runOnUIThread(new ARunnableS7S0100100_22(this, j, 1));
    }
}
