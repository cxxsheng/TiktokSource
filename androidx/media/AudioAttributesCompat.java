package androidx.media;

import X.InterfaceC1789180wYD;
import X.InterfaceC1789210wYG;
import android.util.SparseIntArray;

/* loaded from: classes30.dex */
public class AudioAttributesCompat implements InterfaceC1789180wYD {
    public static final /* synthetic */ int LIZIZ = 0;
    public InterfaceC1789210wYG LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        return this.LIZ.toString();
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesCompat audioAttributesCompat = (AudioAttributesCompat) obj;
        InterfaceC1789210wYG interfaceC1789210wYG = this.LIZ;
        if (interfaceC1789210wYG == null) {
            if (audioAttributesCompat.LIZ != null) {
                return false;
            }
            return true;
        }
        return interfaceC1789210wYG.equals(audioAttributesCompat.LIZ);
    }
}
