package X;

import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGM, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1IGM extends C1IG3 {
    public final C1IGQ LIZ;

    public void LIZIZ(Layer layer) {
        throw null;
    }

    public Layer LIZJ(NLEImage nLEImage) {
        throw null;
    }

    public C1IGM(C1IGQ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    @Override // X.C1IG3
    public final void LIZ(NLEImage nleImage) {
        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
        Layer layerLIZJ = LIZJ(nleImage);
        if (layerLIZJ != null) {
            layerLIZJ.LJIIJJI(this.LIZ.LIZIZ);
            layerLIZJ.LJIIL(this.LIZ.LIZJ);
            layerLIZJ.LJIIIZ(this.LIZ.LIZLLL);
            layerLIZJ.LJIIJ(this.LIZ.LJ);
            NLEImageSwigJNI.Layer_setRotate(layerLIZJ.LIZ, layerLIZJ, this.LIZ.LJFF);
        }
        LIZIZ(layerLIZJ);
        if (layerLIZJ != null) {
            nleImage.LJIILJJIL(layerLIZJ);
        }
    }
}
