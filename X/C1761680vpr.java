package X;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.lens.VEBaseRecorderLensParams;

/* renamed from: X.0vpr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761680vpr extends VEBaseRecorderLensParams {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ = 1;
    public final int LIZLLL = 2;
    public final float LJ = 1.0f;
    public final float LJFF = 1.0f;
    public float LJI = 65.0f;

    public C1761680vpr() {
        this.algorithmFlag = 33;
    }

    @Override // com.ss.android.vesdk.lens.VEBaseRecorderLensParams, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public final TEBundle getBundle() {
        boolean z;
        TEBundle bundle = super.getBundle();
        bundle.setString("ModelPath", this.LIZ);
        bundle.setString("KernelBinPath", this.LIZIZ);
        bundle.setInt("NumThread", this.LIZLLL);
        bundle.setInt("BackendType", this.LIZJ);
        bundle.setInt("RunType", 4);
        bundle.setFloat("Threshold", this.LJI);
        bundle.setBool("Enable", this.enable);
        bundle.setFloat("Alpha", this.LJ);
        bundle.setFloat("Beta", this.LJFF);
        if (this.resultCallback != null) {
            z = true;
        } else {
            z = false;
        }
        bundle.setBool("EnableResult", z);
        return bundle;
    }
}
