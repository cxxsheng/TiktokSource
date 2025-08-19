package androidx.media;

import X.AbstractC1789160wYB;
import X.C1789190wYE;
import android.media.AudioAttributes;
import android.os.Parcelable;

/* loaded from: classes30.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static C1789190wYE read(AbstractC1789160wYB abstractC1789160wYB) {
        C1789190wYE c1789190wYE = new C1789190wYE();
        Parcelable parcelableLJIIJ = c1789190wYE.LIZ;
        if (abstractC1789160wYB.LJII(1)) {
            parcelableLJIIJ = abstractC1789160wYB.LJIIJ();
        }
        c1789190wYE.LIZ = (AudioAttributes) parcelableLJIIJ;
        c1789190wYE.LIZIZ = abstractC1789160wYB.LJIIIZ(c1789190wYE.LIZIZ, 2);
        return c1789190wYE;
    }

    public static void write(C1789190wYE c1789190wYE, AbstractC1789160wYB abstractC1789160wYB) {
        abstractC1789160wYB.getClass();
        AudioAttributes audioAttributes = c1789190wYE.LIZ;
        abstractC1789160wYB.LJIILIIL(1);
        abstractC1789160wYB.LJIJI(audioAttributes);
        abstractC1789160wYB.LJIJ(c1789190wYE.LIZIZ, 2);
    }
}
