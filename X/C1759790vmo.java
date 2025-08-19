package X;

import com.ss.android.ttve.model.VETrackParams;
import java.util.ArrayList;

/* renamed from: X.0vmo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1759790vmo {
    public final VETrackParams LIZ = new VETrackParams();

    public final void LIZIZ() {
        VETrackParams vETrackParams = this.LIZ;
        if (vETrackParams.d == null) {
            vETrackParams.d = new ArrayList();
        }
        this.LIZ.d.add(0);
    }

    public final void LIZLLL() {
        VETrackParams vETrackParams = this.LIZ;
        if (vETrackParams.f == null) {
            vETrackParams.f = new ArrayList();
        }
        ((ArrayList) this.LIZ.f).add(Double.valueOf(1.0d));
    }

    public final void LJ() {
        VETrackParams vETrackParams = this.LIZ;
        if (vETrackParams.b == null) {
            vETrackParams.b = new ArrayList();
        }
        ((ArrayList) this.LIZ.b).add(0);
    }

    public final void LIZ(String str) {
        VETrackParams vETrackParams = this.LIZ;
        if (vETrackParams.a == null) {
            vETrackParams.a = new ArrayList();
        }
        this.LIZ.a.add(str);
    }

    public final void LIZJ(int i) {
        VETrackParams vETrackParams = this.LIZ;
        if (vETrackParams.e == null) {
            vETrackParams.e = new ArrayList();
        }
        this.LIZ.e.add(Integer.valueOf(i));
    }

    public final void LJFF(int i) {
        VETrackParams vETrackParams = this.LIZ;
        if (vETrackParams.c == null) {
            vETrackParams.c = new ArrayList();
        }
        ((ArrayList) this.LIZ.c).add(Integer.valueOf(i));
    }
}
