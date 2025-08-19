package X;

import android.hardware.Camera;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0wBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774940wBF implements Camera.PreviewCallback {
    public InterfaceC1775110wBW a;
    public C1775060wBR b;
    public final /* synthetic */ C1774870wB8 c;

    public C1774940wBF(C1774870wB8 c1774870wB8) {
        this.c = c1774870wB8;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        C1775060wBR c1775060wBR = this.b;
        InterfaceC1775110wBW interfaceC1775110wBW = this.a;
        if (c1775060wBR != null && interfaceC1775110wBW != null) {
            C1775270wBm c1775270wBm = new C1775270wBm(bArr, c1775060wBR.a, c1775060wBR.b, camera.getParameters().getPreviewFormat(), this.c.LJIIJ);
            C1775100wBV c1775100wBV = (C1775100wBV) interfaceC1775110wBW;
            synchronized (c1775100wBV.LIZ.LJII) {
                C1775230wBi c1775230wBi = c1775100wBV.LIZ;
                if (c1775230wBi.LJI) {
                    c1775230wBi.LIZJ.obtainMessage(R.id._5gr_res_0x7f0acc09, c1775270wBm).sendToTarget();
                }
            }
        }
    }
}
