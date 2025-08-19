package X;

import android.view.View;
import androidx.core.view.ViewCompat;

/* renamed from: X.1CHN, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CHN {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;

    public final int hashCode() {
        int iFloatToIntBits;
        int iFloatToIntBits2;
        int iFloatToIntBits3;
        int iFloatToIntBits4;
        int iFloatToIntBits5;
        int iFloatToIntBits6;
        int iFloatToIntBits7;
        float f = this.LIZ;
        int iFloatToIntBits8 = 0;
        if (f != 0.0f) {
            iFloatToIntBits = Float.floatToIntBits(f);
        } else {
            iFloatToIntBits = 0;
        }
        int i = iFloatToIntBits * 31;
        float f2 = this.LIZIZ;
        if (f2 != 0.0f) {
            iFloatToIntBits2 = Float.floatToIntBits(f2);
        } else {
            iFloatToIntBits2 = 0;
        }
        int i2 = (i + iFloatToIntBits2) * 31;
        float f3 = this.LIZJ;
        if (f3 != 0.0f) {
            iFloatToIntBits3 = Float.floatToIntBits(f3);
        } else {
            iFloatToIntBits3 = 0;
        }
        int i3 = (i2 + iFloatToIntBits3) * 31;
        float f4 = this.LIZLLL;
        if (f4 != 0.0f) {
            iFloatToIntBits4 = Float.floatToIntBits(f4);
        } else {
            iFloatToIntBits4 = 0;
        }
        int i4 = (i3 + iFloatToIntBits4) * 31;
        float f5 = this.LJ;
        if (f5 != 0.0f) {
            iFloatToIntBits5 = Float.floatToIntBits(f5);
        } else {
            iFloatToIntBits5 = 0;
        }
        int i5 = (i4 + iFloatToIntBits5) * 31;
        float f6 = this.LJFF;
        if (f6 != 0.0f) {
            iFloatToIntBits6 = Float.floatToIntBits(f6);
        } else {
            iFloatToIntBits6 = 0;
        }
        int i6 = (i5 + iFloatToIntBits6) * 31;
        float f7 = this.LJI;
        if (f7 != 0.0f) {
            iFloatToIntBits7 = Float.floatToIntBits(f7);
        } else {
            iFloatToIntBits7 = 0;
        }
        int i7 = (i6 + iFloatToIntBits7) * 31;
        float f8 = this.LJII;
        if (f8 != 0.0f) {
            iFloatToIntBits8 = Float.floatToIntBits(f8);
        }
        return i7 + iFloatToIntBits8;
    }

    public C1CHN(View view) {
        this.LIZ = view.getTranslationX();
        this.LIZIZ = view.getTranslationY();
        this.LIZJ = ViewCompat.getTranslationZ(view);
        this.LIZLLL = view.getScaleX();
        this.LJ = view.getScaleY();
        this.LJFF = view.getRotationX();
        this.LJI = view.getRotationY();
        this.LJII = view.getRotation();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1CHN)) {
            return false;
        }
        C1CHN c1chn = (C1CHN) obj;
        if (c1chn.LIZ != this.LIZ || c1chn.LIZIZ != this.LIZIZ || c1chn.LIZJ != this.LIZJ || c1chn.LIZLLL != this.LIZLLL || c1chn.LJ != this.LJ || c1chn.LJFF != this.LJFF || c1chn.LJI != this.LJI || c1chn.LJII != this.LJII) {
            return false;
        }
        return true;
    }
}
