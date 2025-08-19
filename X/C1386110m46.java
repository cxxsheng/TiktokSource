package X;

import android.graphics.Typeface;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m46, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386110m46 {
    public View LIZ;
    public long LIZIZ;
    public Integer LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;
    public int LJII;
    public float LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public String LJIIL;
    public Float LJIILIIL;
    public Integer LJIILJJIL;
    public Float LJIILL;
    public Typeface LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public final boolean LJIJJ;
    public final boolean LJIJJLI;
    public InterfaceC1386140m49 LJIL;
    public InterfaceC1386190m4E LJJ;
    public InterfaceC1386200m4F LJJI;
    public int LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public int LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public float LJJIJIL;
    public Float LJJIJL;
    public Float LJJIJLIJ;

    public C1386110m46() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1386110m46)) {
            return false;
        }
        C1386110m46 c1386110m46 = (C1386110m46) obj;
        return Intrinsics.areEqual(this.LIZ, c1386110m46.LIZ) && this.LIZIZ == c1386110m46.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1386110m46.LIZJ) && this.LIZLLL == c1386110m46.LIZLLL && this.LJ == c1386110m46.LJ && this.LJFF == c1386110m46.LJFF && this.LJI == c1386110m46.LJI && this.LJII == c1386110m46.LJII && Float.compare(this.LJIIIIZZ, c1386110m46.LJIIIIZZ) == 0 && this.LJIIIZ == c1386110m46.LJIIIZ && this.LJIIJ == c1386110m46.LJIIJ && this.LJIIJJI == c1386110m46.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1386110m46.LJIIL) && Intrinsics.areEqual((Object) this.LJIILIIL, (Object) c1386110m46.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1386110m46.LJIILJJIL) && Intrinsics.areEqual((Object) this.LJIILL, (Object) c1386110m46.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1386110m46.LJIILLIIL) && this.LJIIZILJ == c1386110m46.LJIIZILJ && this.LJIJ == c1386110m46.LJIJ && this.LJIJI == c1386110m46.LJIJI && this.LJIJJ == c1386110m46.LJIJJ && this.LJIJJLI == c1386110m46.LJIJJLI && Intrinsics.areEqual(this.LJIL, c1386110m46.LJIL) && Intrinsics.areEqual(this.LJJ, c1386110m46.LJJ) && Intrinsics.areEqual(this.LJJI, c1386110m46.LJJI) && this.LJJIFFI == c1386110m46.LJJIFFI && this.LJJII == c1386110m46.LJJII && this.LJJIII == c1386110m46.LJJIII && this.LJJIIJ == c1386110m46.LJJIIJ && this.LJJIIJZLJL == c1386110m46.LJJIIJZLJL && this.LJJIIZ == c1386110m46.LJJIIZ && this.LJJIIZI == c1386110m46.LJJIIZI && this.LJJIJ == c1386110m46.LJJIJ && this.LJJIJIIJI == c1386110m46.LJJIJIIJI && this.LJJIJIIJIL == c1386110m46.LJJIJIIJIL && Float.compare(this.LJJIJIL, c1386110m46.LJJIJIL) == 0 && Intrinsics.areEqual((Object) this.LJJIJL, (Object) c1386110m46.LJJIJL) && Intrinsics.areEqual((Object) this.LJJIJLIJ, (Object) c1386110m46.LJJIJLIJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = view == null ? 0 : view.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (((((((((((((((((((i + (num == null ? 0 : num.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI) * 31) + this.LJII) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31;
        String str = this.LJIIL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Float f = this.LJIILIIL;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num2 = this.LJIILJJIL;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f2 = this.LJIILL;
        int iHashCode6 = (iHashCode5 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Typeface typeface = this.LJIILLIIL;
        int iHashCode7 = (((((((((((iHashCode6 + (typeface == null ? 0 : typeface.hashCode())) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31;
        InterfaceC1386140m49 interfaceC1386140m49 = this.LJIL;
        int iHashCode8 = (iHashCode7 + (interfaceC1386140m49 == null ? 0 : interfaceC1386140m49.hashCode())) * 31;
        InterfaceC1386190m4E interfaceC1386190m4E = this.LJJ;
        int iHashCode9 = (iHashCode8 + (interfaceC1386190m4E == null ? 0 : interfaceC1386190m4E.hashCode())) * 31;
        InterfaceC1386200m4F interfaceC1386200m4F = this.LJJI;
        int iHashCode10 = (((((((((((((((((((((((iHashCode9 + (interfaceC1386200m4F == null ? 0 : interfaceC1386200m4F.hashCode())) * 31) + this.LJJIFFI) * 31) + (this.LJJII ? 1231 : 1237)) * 31) + (this.LJJIII ? 1231 : 1237)) * 31) + (this.LJJIIJ ? 1231 : 1237)) * 31) + (this.LJJIIJZLJL ? 1231 : 1237)) * 31) + (this.LJJIIZ ? 1231 : 1237)) * 31) + this.LJJIIZI) * 31) + (this.LJJIJ ? 1231 : 1237)) * 31) + (this.LJJIJIIJI ? 1231 : 1237)) * 31) + (this.LJJIJIIJIL ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJJIJIL)) * 31;
        Float f3 = this.LJJIJL;
        int iHashCode11 = (iHashCode10 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.LJJIJLIJ;
        return iHashCode11 + (f4 != null ? f4.hashCode() : 0);
    }

    public final String toString() {
        return "PopoverConfig(customView=" + this.LIZ + ", autoDismissDelayMillis=" + this.LIZIZ + ", bgColor=" + this.LIZJ + ", useDefaultView=" + this.LIZLLL + ", outSideTouchable=" + this.LJ + ", needArrow=" + this.LJFF + ", xOffset=" + this.LJI + ", yOffset=" + this.LJII + ", arrowOffset=" + this.LJIIIIZZ + ", gravity=" + this.LJIIIZ + ", width=" + this.LJIIJ + ", height=" + this.LJIIJJI + ", bubbleText=" + this.LJIIL + ", bubbleTextSize=" + this.LJIILIIL + ", bubbleTextColor=" + this.LJIILJJIL + ", bubbleTextPadding=" + this.LJIILL + ", bubbleTextType=" + this.LJIILLIIL + ", enableAutoDismiss=" + this.LJIIZILJ + ", hideVirtualKey=" + this.LJIJ + ", focusable=" + this.LJIJI + ", touchable=" + this.LJIJJ + ", outTouchable=" + this.LJIJJLI + ", clickListener=" + this.LJIL + ", dismissListener=" + this.LJJ + ", showListener=" + this.LJJI + ", showScene=" + this.LJJIFFI + ", transparentBg=" + this.LJJII + ", showAsDropDown=" + this.LJJIII + ", openOptimize=" + this.LJJIIJ + ", needShadow=" + this.LJJIIJZLJL + ", showElevationShadow=" + this.LJJIIZ + ", shadowColor=" + this.LJJIIZI + ", needOverShoot=" + this.LJJIJ + ", limitLargeFontScale=" + this.LJJIJIIJI + ", onClickMaintain=" + this.LJJIJIIJIL + ", shadowRadius=" + this.LJJIJIL + ", shadowDx=" + this.LJJIJL + ", shadowDy=" + this.LJJIJLIJ + ')';
    }

    public C1386110m46(int i) {
        this.LIZ = null;
        this.LIZIZ = PageSessionHandleDelay.DEFAULT;
        this.LIZJ = null;
        this.LIZLLL = true;
        this.LJ = false;
        this.LJFF = true;
        this.LJI = 0;
        this.LJII = 0;
        this.LJIIIIZZ = 0.0f;
        this.LJIIIZ = 48;
        this.LJIIJ = -1;
        this.LJIIJJI = -1;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = true;
        this.LJIJ = false;
        this.LJIJI = false;
        this.LJIJJ = false;
        this.LJIJJLI = false;
        this.LJIL = null;
        this.LJJ = null;
        this.LJJI = null;
        this.LJJIFFI = -1;
        this.LJJII = false;
        this.LJJIII = false;
        this.LJJIIJ = false;
        this.LJJIIJZLJL = false;
        this.LJJIIZ = false;
        this.LJJIIZI = ViewCompat.MEASURED_STATE_MASK;
        this.LJJIJ = false;
        this.LJJIJIIJI = false;
        this.LJJIJIIJIL = false;
        this.LJJIJIL = 2.0f;
        this.LJJIJL = null;
        this.LJJIJLIJ = null;
    }
}
