package X;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;

/* renamed from: X.0vpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761670vpq extends VEBaseRecorderLensParams {
    public float[] LIZJ;
    public final int LIZ = 15;
    public final float LIZIZ = 0.5f;
    public int LIZLLL = 15;
    public float LJ = 0.7f;
    public float LJFF = 0.8f;

    public C1761670vpq() {
        this.algorithmFlag = 34;
    }

    @Override // com.ss.android.vesdk.lens.VEBaseRecorderLensParams, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public final TEBundle getBundle() {
        boolean z;
        TEBundle bundle = super.getBundle();
        bundle.setInt("BufferSize", this.LIZ);
        bundle.setFloat("Threshold", this.LIZIZ);
        bundle.setInt("StableFrameCount", this.LIZLLL);
        bundle.setFloat("LowStableThreshold", this.LJ);
        bundle.setFloat("HighStableThreshold", this.LJFF);
        bundle.setBool("Enable", this.enable);
        bundle.setFloatArray("DeltaRotationMatrix", this.LIZJ);
        if (this.resultCallback != null) {
            z = true;
        } else {
            z = false;
        }
        bundle.setBool("EnableResult", z);
        return bundle;
    }
}
