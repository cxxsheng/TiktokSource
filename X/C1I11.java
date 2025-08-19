package X;

import android.view.View;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I11, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I11 {
    public final int LIZ;
    public final AvailableWindowSize LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final int LJIIJ;
    public final WeakReference<View> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1I11)) {
            return false;
        }
        C1I11 c1i11 = (C1I11) obj;
        return this.LIZ == c1i11.LIZ && Intrinsics.areEqual(this.LIZIZ, c1i11.LIZIZ) && this.LIZJ == c1i11.LIZJ && this.LIZLLL == c1i11.LIZLLL && this.LJ == c1i11.LJ && this.LJFF == c1i11.LJFF && this.LJI == c1i11.LJI && this.LJII == c1i11.LJII && this.LJIIIIZZ == c1i11.LJIIIIZZ && this.LJIIIZ == c1i11.LJIIIZ && this.LJIIJ == c1i11.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1i11.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31;
        WeakReference<View> weakReference = this.LJIIJJI;
        return iHashCode + (weakReference == null ? 0 : weakReference.hashCode());
    }

    public final String toString() {
        return "WindowSizeUpdate(orientation=" + this.LIZ + ", windowSize=" + this.LIZIZ + ", screenMode=" + this.LIZJ + ", isScreenModeChanged=" + this.LIZLLL + ", isInMultiWindowMode=" + this.LJ + ", isVerticalSplit=" + this.LJFF + ", isHorizontalSplit=" + this.LJI + ", isFold=" + this.LJII + ", foldType=" + this.LJIIIIZZ + ", isFoldStatusChanged=" + this.LJIIIZ + ", foldStatus=" + this.LJIIJ + ", viewWR=" + this.LJIIJJI + ')';
    }

    public C1I11(int i, AvailableWindowSize windowSize, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i3, boolean z6, int i4, WeakReference<View> weakReference) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        this.LIZ = i;
        this.LIZIZ = windowSize;
        this.LIZJ = i2;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = z6;
        this.LJIIJ = i4;
        this.LJIIJJI = weakReference;
    }
}
