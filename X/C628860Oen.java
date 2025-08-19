package X;

import com.ss.android.ttvecamera.cameraalgorithm.TECameraAlgorithmParam;
import com.ss.android.ttvecamera.cameraalgorithm.TERhythmicMotionParam;

/* renamed from: X.0Oen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628860Oen extends AbstractC629150OfG {
    public float[] LIZ = new float[3];
    public float LIZIZ = 0.0f;
    public float LIZJ = 0.0f;
    public boolean LIZLLL;
    public boolean LJ;

    @Override // X.AbstractC629150OfG
    public final TECameraAlgorithmParam LIZ() {
        TERhythmicMotionParam tERhythmicMotionParam = new TERhythmicMotionParam();
        tERhythmicMotionParam.cropList = this.LIZ;
        tERhythmicMotionParam.maxAlpha = this.LIZIZ;
        tERhythmicMotionParam.maxVelocity = this.LIZJ;
        return tERhythmicMotionParam;
    }
}
