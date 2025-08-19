package com.airbnb.lottie.model.layer;

import X.C1HXO;
import X.C1HXU;
import X.C2366021Hcr;
import X.C2366901HeH;
import X.C2367121Hed;
import X.C2367481HfD;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.Mask;
import java.util.List;
import java.util.Locale;

/* loaded from: classes49.dex */
public final class Layer {
    public final List<C1HXO> LIZ;
    public final LottieComposition LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final LayerType LJ;
    public final long LJFF;
    public final String LJI;
    public final List<Mask> LJII;
    public final C2366021Hcr LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final float LJIIL;
    public final float LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final C2367481HfD LJIILLIIL;
    public final C1HXU LJIIZILJ;
    public final C2366901HeH LJIJ;
    public final List<C2367121Hed<Float>> LJIJI;
    public final MatteType LJIJJ;

    public enum LayerType {
        PreComp,
        Solid,
        Image,
        Null,
        Shape,
        Text,
        Unknown
    }

    public enum MatteType {
        None,
        Add,
        Invert,
        Unknown
    }

    public final String toString() {
        return LIZ("");
    }

    public final String LIZ(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(this.LIZJ);
        sb.append("\n");
        Layer layerLayerModelForId = this.LIZIZ.layerModelForId(this.LJFF);
        if (layerLayerModelForId != null) {
            sb.append("\t\tParents: ");
            sb.append(layerLayerModelForId.LIZJ);
            Layer layerLayerModelForId2 = this.LIZIZ.layerModelForId(layerLayerModelForId.LJFF);
            while (layerLayerModelForId2 != null) {
                sb.append("->");
                sb.append(layerLayerModelForId2.LIZJ);
                layerLayerModelForId2 = this.LIZIZ.layerModelForId(layerLayerModelForId2.LJFF);
            }
            sb.append(str);
            sb.append("\n");
        }
        if (!this.LJII.isEmpty()) {
            sb.append(str);
            sb.append("\tMasks: ");
            sb.append(this.LJII.size());
            sb.append("\n");
        }
        if (this.LJIIIZ != 0 && this.LJIIJ != 0) {
            sb.append(str);
            sb.append("\tBackground: ");
            sb.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Integer.valueOf(this.LJIIJJI)));
        }
        if (!this.LIZ.isEmpty()) {
            sb.append(str);
            sb.append("\tShapes:\n");
            for (C1HXO c1hxo : this.LIZ) {
                sb.append(str);
                sb.append("\t\t");
                sb.append(c1hxo);
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public Layer(List<C1HXO> list, LottieComposition lottieComposition, String str, long j, LayerType layerType, long j2, String str2, List<Mask> list2, C2366021Hcr c2366021Hcr, int i, int i2, int i3, float f, float f2, int i4, int i5, C2367481HfD c2367481HfD, C1HXU c1hxu, List<C2367121Hed<Float>> list3, MatteType matteType, C2366901HeH c2366901HeH) {
        this.LIZ = list;
        this.LIZIZ = lottieComposition;
        this.LIZJ = str;
        this.LIZLLL = j;
        this.LJ = layerType;
        this.LJFF = j2;
        this.LJI = str2;
        this.LJII = list2;
        this.LJIIIIZZ = c2366021Hcr;
        this.LJIIIZ = i;
        this.LJIIJ = i2;
        this.LJIIJJI = i3;
        this.LJIIL = f;
        this.LJIILIIL = f2;
        this.LJIILJJIL = i4;
        this.LJIILL = i5;
        this.LJIILLIIL = c2367481HfD;
        this.LJIIZILJ = c1hxu;
        this.LJIJI = list3;
        this.LJIJJ = matteType;
        this.LJIJ = c2366901HeH;
    }
}
