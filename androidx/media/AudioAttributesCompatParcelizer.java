package androidx.media;

import X.AbstractC1789160wYB;
import X.InterfaceC1789180wYD;
import X.InterfaceC1789210wYG;

/* loaded from: classes30.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(AbstractC1789160wYB abstractC1789160wYB) throws Throwable {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        InterfaceC1789180wYD interfaceC1789180wYDLJIIL = audioAttributesCompat.LIZ;
        if (abstractC1789160wYB.LJII(1)) {
            interfaceC1789180wYDLJIIL = abstractC1789160wYB.LJIIL();
        }
        audioAttributesCompat.LIZ = (InterfaceC1789210wYG) interfaceC1789180wYDLJIIL;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, AbstractC1789160wYB abstractC1789160wYB) throws Throwable {
        abstractC1789160wYB.getClass();
        InterfaceC1789210wYG interfaceC1789210wYG = audioAttributesCompat.LIZ;
        abstractC1789160wYB.LJIILIIL(1);
        abstractC1789160wYB.LJIJJLI(interfaceC1789210wYG);
    }
}
