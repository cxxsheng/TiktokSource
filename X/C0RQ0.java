package X;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.ss.android.ugc.asve.recorder.camera.ICameraController;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RQ0, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RQ0 implements C1HRJ, C1HRF {
    public final IEffectController LIZ;
    public final ICameraController LIZIZ;
    public final C0RQ0 LIZJ;

    @Override // X.C1HRJ
    public final C0RQ0 LJII() {
        return this.LIZJ;
    }

    @Override // X.C1HRF
    public final void LJI(float f) {
        this.LIZIZ.LLIL(f);
    }

    @Override // X.C1HRF
    public final void LIZJ(float[] quaternion, double d) {
        Intrinsics.checkNotNullParameter(quaternion, "quaternion");
        this.LIZIZ.LLJZ(quaternion, d);
    }

    @Override // X.C1HRJ
    public final void LJJ(double[] wRbs, double d) {
        Intrinsics.checkNotNullParameter(wRbs, "wRbs");
        this.LIZ.LJJ(wRbs, d);
    }

    public C0RQ0(IEffectController effectController, ICameraController cameraController) {
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        this.LIZ = effectController;
        this.LIZIZ = cameraController;
        this.LIZJ = this;
    }

    @Override // X.C1HRU
    public final Sensor LJIIIIZZ(SensorManager sensorManager, int i, C1HRR c1hrr) {
        TokenCert tokenCertLIZ = null;
        if (sensorManager == null) {
            return null;
        }
        SensorEntry.Companion companion = SensorEntry.Companion;
        if (c1hrr != null) {
            tokenCertLIZ = C1HRQ.LIZ(c1hrr);
        }
        return companion.getDefaultSensor(sensorManager, i, tokenCertLIZ);
    }

    @Override // X.C1HRJ
    public final void LJ(boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ.LJ(z, z2, z3, z4);
    }

    @Override // X.C1HRJ
    public final void LIZIZ(double d, double d2, double d3, double d4) {
        this.LIZ.LIZIZ(d, d2, d3, d4);
    }

    @Override // X.C1HRJ
    public final void LIZLLL(double d, double d2, double d3, double d4) {
        this.LIZ.LIZLLL(d, d2, d3, d4);
    }

    @Override // X.C1HRJ
    public final void LJFF(double d, double d2, double d3, double d4) {
        this.LIZ.LJFF(d, d2, d3, d4);
    }
}
