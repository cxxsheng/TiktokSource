package X;

import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.algorithm.VEBachAlgorithmParam;

/* renamed from: X.0vqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762190vqg extends VEBachAlgorithmParam {
    public int LJI = 10;
    public float LJII = 0.15f;
    public int LJIIIIZZ = 3000;
    public float LJIIIZ = 0.2f;
    public float LJIIJ = 0.33f;
    public boolean LJIIJJI = true;
    public final float LJIIL = 0.239f;
    public final float LJIILIIL = 0.617f;
    public final float LJIILJJIL = 0.164f;
    public final float LJIILL = 0.836f;
    public float LJIILLIIL = 0.5f;
    public final float LJIIZILJ = 3.0f;
    public float LJIJ = Float.MIN_VALUE;
    public boolean LJIJI;

    public C1762190vqg() {
        setAlgorithmName("qrCodeDetect");
        setAlgorithmType(13);
    }

    @Override // com.ss.android.vesdk.algorithm.VEBachAlgorithmParam, com.ss.android.vesdk.algorithm.VEBaseAlgorithmParam
    public final TEBundle getBundle() {
        TEBundle bundle = super.getBundle();
        bundle.setInt("detectFrameRate", this.LJI);
        bundle.setFloat("threshold", this.LJII);
        bundle.setInt("notQRCodeTimeOut", this.LJIIIIZZ);
        bundle.setFloat("needZoomFactorToFrameHeight", this.LJIIIZ);
        bundle.setFloat("maxFactorToFrameHeight", this.LJIIJ);
        bundle.setBool("enableZoomBehavior", this.LJIIJJI);
        bundle.setFloat("top", this.LJIIL);
        bundle.setFloat("bottom", this.LJIILIIL);
        bundle.setFloat("left", this.LJIILJJIL);
        bundle.setFloat("right", this.LJIILL);
        bundle.setFloat("percent", this.LJIILLIIL);
        bundle.setFloat("maxZoomFactor", this.LJIIZILJ);
        bundle.setFloat("Zoom", this.LJIJ);
        bundle.setBool("isZoomByUser", this.LJIJI);
        return bundle;
    }
}
