package X;

import android.os.Bundle;
import org.json.JSONObject;

/* renamed from: X.13hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20122613hd {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final double LIZJ;
    public boolean LIZLLL;
    public final int LJ;
    public final int LJFF;
    public JSONObject LJI;
    public boolean LJII;
    public final Bundle LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public double LJIILL;
    public double LJIILLIIL;
    public double LJIIZILJ;
    public double LJIJ;
    public double LJIJI;
    public double LJIJJ;
    public final boolean LJIJJLI;
    public int LJIL;

    public C20122613hd() {
        this(false, false, 0.0d, false, 0, 0, null, false, null, false, 8388607);
    }

    public final String toString() {
        return "AdaptResult(hasHighValueTxt=" + this.LIZ + ", isCropped=" + this.LIZIZ + ", cropRatio=" + this.LIZJ + ", isAdapted=" + this.LIZLLL + ", adaptWidth=" + this.LJ + ", adaptHeight=" + this.LJFF + ", scoreInfo=" + this.LJI + ", isAdaptedWithPlayer=" + this.LJII + ", gaussianParams=" + this.LJIIIIZZ + ", videoWidth=" + this.LJIIIZ + ", videoHeight=" + this.LJIIJ + ", txtLeftTopX=" + this.LJIIJJI + ", txtLeftTopY=" + this.LJIIL + ", txtRightBotX=" + this.LJIILIIL + ", txtRightBotY=" + this.LJIILJJIL + ", txtCropRatio=" + this.LJIILL + ", faceLeftTopX=" + this.LJIILLIIL + ", faceLeftTopY=" + this.LJIIZILJ + ", faceRightBotX=" + this.LJIJ + ", faceRightBotY=" + this.LJIJI + ", faceCropRatio=" + this.LJIJJ + ", notAdaptReason=" + this.LJIL + ')';
    }

    public C20122613hd(boolean z, boolean z2, double d, boolean z3, int i, int i2, JSONObject jSONObject, boolean z4, Bundle bundle, boolean z5, int i3) {
        boolean z6 = z3;
        int i4 = i;
        int i5 = i2;
        JSONObject jSONObject2 = jSONObject;
        boolean z7 = z4;
        boolean z8 = z5;
        z = (i3 & 1) != 0 ? false : z;
        z2 = (i3 & 2) != 0 ? false : z2;
        d = (i3 & 4) != 0 ? 0.0d : d;
        z6 = (i3 & 8) != 0 ? false : z6;
        i4 = (i3 & 16) != 0 ? 0 : i4;
        i5 = (i3 & 32) != 0 ? 0 : i5;
        jSONObject2 = (i3 & 64) != 0 ? null : jSONObject2;
        z7 = (i3 & 128) != 0 ? false : z7;
        Bundle bundle2 = (i3 & 256) == 0 ? bundle : null;
        z8 = (i3 & 2097152) != 0 ? false : z8;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = d;
        this.LIZLLL = z6;
        this.LJ = i4;
        this.LJFF = i5;
        this.LJI = jSONObject2;
        this.LJII = z7;
        this.LJIIIIZZ = bundle2;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = 0;
        this.LJIIL = 0;
        this.LJIILIIL = 0;
        this.LJIILJJIL = 0;
        this.LJIILL = 0.0d;
        this.LJIILLIIL = 0.0d;
        this.LJIIZILJ = 0.0d;
        this.LJIJ = 0.0d;
        this.LJIJI = 0.0d;
        this.LJIJJ = 0.0d;
        this.LJIJJLI = z8;
        this.LJIL = 0;
    }
}
