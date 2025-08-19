package X;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam;

/* renamed from: X.0vml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1759760vml extends VEBaseAlgorithmParam {
    public int LIZ;

    public C1759760vml() {
        super(0, "FaceDetect", false);
        this.LIZ = 30;
    }

    @Override // com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("interval", this.LIZ);
        bundle.setBool("is image mode", false);
        bundle.setBool("is fast mode", false);
        return bundle;
    }

    public C1759760vml(int i, String str) {
        super(i, str, false);
        this.LIZ = 30;
    }
}
