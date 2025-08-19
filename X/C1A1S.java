package X;

import android.hardware.Sensor;

/* renamed from: X.1A1S, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A1S {
    public C1A1V LIZ;

    public final void LIZ() {
        Sensor sensor;
        C1A1V c1a1v = this.LIZ;
        if (c1a1v != null && (sensor = c1a1v.LJ) != null && !c1a1v.LIZJ) {
            C1A1R.LIZ(c1a1v.LIZIZ, c1a1v.LJFF, sensor, c1a1v.LIZLLL);
            Sensor sensor2 = c1a1v.LJII;
            if (sensor2 != null) {
                C1A1R.LIZ(c1a1v.LIZIZ, c1a1v.LJIIIIZZ, sensor2, c1a1v.LIZLLL);
            }
            c1a1v.LIZJ = true;
        }
    }

    public final void LIZIZ() {
        C1A1V c1a1v = this.LIZ;
        if (c1a1v != null && c1a1v.LJ != null && c1a1v.LIZJ) {
            c1a1v.LIZIZ.unregisterListener(c1a1v.LJFF);
            if (c1a1v.LJII != null) {
                c1a1v.LIZIZ.unregisterListener(c1a1v.LJIIIIZZ);
            }
            c1a1v.LIZJ = false;
        }
    }
}
