package androidx.core.graphics.drawable;

import X.AbstractC1789160wYB;
import android.content.res.ColorStateList;
import android.os.Parcelable;

/* loaded from: classes30.dex */
public class IconCompatParcelizer {
    public static IconCompat read(AbstractC1789160wYB abstractC1789160wYB) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.mType = abstractC1789160wYB.LJIIIZ(iconCompat.mType, 1);
        byte[] bArrLJFF = iconCompat.mData;
        if (abstractC1789160wYB.LJII(2)) {
            bArrLJFF = abstractC1789160wYB.LJFF();
        }
        iconCompat.mData = bArrLJFF;
        Parcelable parcelableLJIIJ = iconCompat.mParcelable;
        if (abstractC1789160wYB.LJII(3)) {
            parcelableLJIIJ = abstractC1789160wYB.LJIIJ();
        }
        iconCompat.mParcelable = parcelableLJIIJ;
        iconCompat.mInt1 = abstractC1789160wYB.LJIIIZ(iconCompat.mInt1, 4);
        iconCompat.mInt2 = abstractC1789160wYB.LJIIIZ(iconCompat.mInt2, 5);
        Parcelable parcelableLJIIJ2 = iconCompat.mTintList;
        if (abstractC1789160wYB.LJII(6)) {
            parcelableLJIIJ2 = abstractC1789160wYB.LJIIJ();
        }
        iconCompat.mTintList = (ColorStateList) parcelableLJIIJ2;
        String strLJIIJJI = iconCompat.mTintModeStr;
        if (abstractC1789160wYB.LJII(7)) {
            strLJIIJJI = abstractC1789160wYB.LJIIJJI();
        }
        iconCompat.mTintModeStr = strLJIIJJI;
        String strLJIIJJI2 = iconCompat.mString1;
        if (abstractC1789160wYB.LJII(8)) {
            strLJIIJJI2 = abstractC1789160wYB.LJIIJJI();
        }
        iconCompat.mString1 = strLJIIJJI2;
        iconCompat.onPostParceling();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, AbstractC1789160wYB abstractC1789160wYB) {
        abstractC1789160wYB.getClass();
        iconCompat.onPreParceling(false);
        int i = iconCompat.mType;
        if (-1 != i) {
            abstractC1789160wYB.LJIJ(i, 1);
        }
        byte[] bArr = iconCompat.mData;
        if (bArr != null) {
            abstractC1789160wYB.LJIILIIL(2);
            abstractC1789160wYB.LJIILL(bArr);
        }
        Parcelable parcelable = iconCompat.mParcelable;
        if (parcelable != null) {
            abstractC1789160wYB.LJIILIIL(3);
            abstractC1789160wYB.LJIJI(parcelable);
        }
        int i2 = iconCompat.mInt1;
        if (i2 != 0) {
            abstractC1789160wYB.LJIJ(i2, 4);
        }
        int i3 = iconCompat.mInt2;
        if (i3 != 0) {
            abstractC1789160wYB.LJIJ(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.mTintList;
        if (colorStateList != null) {
            abstractC1789160wYB.LJIILIIL(6);
            abstractC1789160wYB.LJIJI(colorStateList);
        }
        String str = iconCompat.mTintModeStr;
        if (str != null) {
            abstractC1789160wYB.LJIILIIL(7);
            abstractC1789160wYB.LJIJJ(str);
        }
        String str2 = iconCompat.mString1;
        if (str2 != null) {
            abstractC1789160wYB.LJIILIIL(8);
            abstractC1789160wYB.LJIJJ(str2);
        }
    }
}
