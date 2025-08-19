package X;

import com.bytedance.android.shopping.api.mall.model.MallCategoryTabGuideIcon;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NPX {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;
    public final String LJII;
    public final C0NPY LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final Integer LJIILJJIL;
    public final String LJIILL;
    public final int LJIILLIIL;
    public final boolean LJIIZILJ;
    public final MallCategoryTabGuideIcon LJIJ;
    public final Set<String> LJIJI;
    public final Map<String, C593050N7s> LJIJJ;
    public final Map<String, Boolean> LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NPX)) {
            return false;
        }
        C0NPX c0npx = (C0NPX) obj;
        return this.LIZ == c0npx.LIZ && this.LIZIZ == c0npx.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0npx.LIZJ) && this.LIZLLL == c0npx.LIZLLL && this.LJ == c0npx.LJ && Float.compare(this.LJFF, c0npx.LJFF) == 0 && Float.compare(this.LJI, c0npx.LJI) == 0 && Intrinsics.areEqual(this.LJII, c0npx.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0npx.LJIIIIZZ) && this.LJIIIZ == c0npx.LJIIIZ && this.LJIIJ == c0npx.LJIIJ && this.LJIIJJI == c0npx.LJIIJJI && this.LJIIL == c0npx.LJIIL && this.LJIILIIL == c0npx.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c0npx.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0npx.LJIILL) && this.LJIILLIIL == c0npx.LJIILLIIL && this.LJIIZILJ == c0npx.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c0npx.LJIJ) && Intrinsics.areEqual(this.LJIJI, c0npx.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c0npx.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c0npx.LJIJJLI);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (((((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + Float.floatToIntBits(this.LJI)) * 31) + this.LJII.hashCode()) * 31;
        C0NPY c0npy = this.LJIIIIZZ;
        int iHashCode2 = (((((((((((iHashCode + (c0npy == null ? 0 : c0npy.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL) * 31;
        Integer num = this.LJIILJJIL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJIILL;
        int iHashCode4 = (((((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJIILLIIL) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        MallCategoryTabGuideIcon mallCategoryTabGuideIcon = this.LJIJ;
        int iHashCode5 = (iHashCode4 + (mallCategoryTabGuideIcon == null ? 0 : mallCategoryTabGuideIcon.hashCode())) * 31;
        Set<String> set = this.LJIJI;
        int iHashCode6 = (iHashCode5 + (set == null ? 0 : set.hashCode())) * 31;
        Map<String, C593050N7s> map = this.LJIJJ;
        int iHashCode7 = (iHashCode6 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Boolean> map2 = this.LJIJJLI;
        return iHashCode7 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        return "TabItemModel(isCacheData=" + this.LIZ + ", isDarkTheme=" + this.LIZIZ + ", tabId=" + this.LIZJ + ", textColor=" + this.LIZLLL + ", selectedTextColor=" + this.LJ + ", textSize=" + this.LJFF + ", selectedTextSize=" + this.LJI + ", title=" + this.LJII + ", tabIcon=" + this.LJIIIIZZ + ", titleViewContainerMarginBottom=" + this.LJIIIZ + ", selectedBottomLineRes=" + this.LJIIJ + ", selectedBottomLineColor=" + this.LJIIJJI + ", selectedImageHeight=" + this.LJIIL + ", unselectedImageHeight=" + this.LJIILIIL + ", lottieType=" + this.LJIILJJIL + ", lottieUrl=" + this.LJIILL + ", lottieRepeatCount=" + this.LJIILLIIL + ", selected=" + this.LJIIZILJ + ", avatarGuideIcon=" + this.LJIJ + ", enteredTabSet=" + this.LJIJI + ", tabNodeMap=" + this.LJIJJ + ", tabRedBadgeShowMap=" + this.LJIJJLI + ')';
    }

    public C0NPX(boolean z, boolean z2, String str, int i, int i2, float f, float f2, String title, C0NPY c0npy, int i3, int i4, int i5, int i6, int i7, String str2, int i8, boolean z3, MallCategoryTabGuideIcon mallCategoryTabGuideIcon, Set set, Map map, Map map2) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = str;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = f;
        this.LJI = f2;
        this.LJII = title;
        this.LJIIIIZZ = c0npy;
        this.LJIIIZ = i3;
        this.LJIIJ = i4;
        this.LJIIJJI = i5;
        this.LJIIL = i6;
        this.LJIILIIL = i7;
        this.LJIILJJIL = null;
        this.LJIILL = str2;
        this.LJIILLIIL = i8;
        this.LJIIZILJ = z3;
        this.LJIJ = mallCategoryTabGuideIcon;
        this.LJIJI = set;
        this.LJIJJ = map;
        this.LJIJJLI = map2;
    }
}
