package X;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;

/* renamed from: X.0vr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762440vr5 extends VEBaseAlgorithmParam {
    public String LIZ;
    public float LIZIZ;
    public float LIZJ;

    public C1762440vr5() {
        super(21, "MakeupOpacity", false);
    }

    @Override // com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public final TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setString("Path", this.LIZ);
        bundle.setFloat("MaleOpacity", this.LIZIZ);
        bundle.setFloat("FemaleOpacity", this.LIZJ);
        return bundle;
    }
}
