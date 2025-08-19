package X;

import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.vesdk.VEImage;

/* renamed from: X.0SD4, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SD4 extends C0SD2 {
    public final C0SD9 LIZ() {
        VEImage vEImage = new VEImage(null, null, 7);
        Boolean bool = this.LIZ;
        if (bool != null) {
            TEImageInterface.enableOpenGL3(bool.booleanValue());
        }
        C0SD5 c0sd5 = this.LIZIZ;
        if (c0sd5 != null) {
            int i = c0sd5.LIZ;
            int i2 = c0sd5.LIZIZ;
            boolean z = this.LJIIIIZZ;
            VEImage.VEImageInstanceType vEImageInstanceType = this.LIZLLL;
            if (vEImageInstanceType == null) {
                vEImageInstanceType = VEImage.VEImageInstanceType.VEImageInstanceTypeNormalPublish;
            }
            VEImage.LJII(vEImage, i, i2, z, vEImageInstanceType, this.LJIIJ, 8);
        }
        Boolean bool2 = this.LIZJ;
        if (bool2 != null) {
            boolean zBooleanValue = bool2.booleanValue();
            TEImageInterface tEImageInterface = vEImage.LJIIIZ;
            if (tEImageInterface != null) {
                tEImageInterface.enableMmap(zBooleanValue);
            }
        }
        Boolean bool3 = this.LJ;
        if (bool3 != null) {
            boolean zBooleanValue2 = bool3.booleanValue();
            TEImageInterface tEImageInterface2 = vEImage.LJIIIZ;
            if (tEImageInterface2 != null) {
                tEImageInterface2.enableRenderAutomation(zBooleanValue2);
            }
        }
        C0SD5 c0sd52 = this.LJFF;
        if (c0sd52 != null) {
            int i3 = c0sd52.LIZ;
            int i4 = c0sd52.LIZIZ;
            TEImageInterface tEImageInterface3 = vEImage.LJIIIZ;
            if (tEImageInterface3 != null) {
                tEImageInterface3.initOffScreenSurface(i3, i4);
            }
        }
        return new C1777600wFX(vEImage, this.LJI, this.LJII);
    }
}
