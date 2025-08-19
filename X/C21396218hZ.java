package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.drawee.view.SimpleDraweeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18hZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21396218hZ {
    public final SimpleDraweeView LIZ;
    public final View LIZIZ;
    public final Fragment LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final boolean LJIILIIL;
    public final InterfaceC21396718he LJIILJJIL;
    public final Function1<Integer, Unit> LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21396218hZ)) {
            return false;
        }
        C21396218hZ c21396218hZ = (C21396218hZ) obj;
        return Intrinsics.areEqual(this.LIZ, c21396218hZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21396218hZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21396218hZ.LIZJ) && this.LIZLLL == c21396218hZ.LIZLLL && this.LJ == c21396218hZ.LJ && this.LJFF == c21396218hZ.LJFF && this.LJI == c21396218hZ.LJI && this.LJII == c21396218hZ.LJII && this.LJIIIIZZ == c21396218hZ.LJIIIIZZ && this.LJIIIZ == c21396218hZ.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c21396218hZ.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c21396218hZ.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c21396218hZ.LJIIL) && this.LJIILIIL == c21396218hZ.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c21396218hZ.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c21396218hZ.LJIILL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31;
        String str = this.LJIIL;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31;
        InterfaceC21396718he interfaceC21396718he = this.LJIILJJIL;
        return ((iHashCode2 + (interfaceC21396718he != null ? interfaceC21396718he.hashCode() : 0)) * 31) + this.LJIILL.hashCode();
    }

    public final String toString() {
        return "AdTurnaroundsModel(view=" + this.LIZ + ", maskView=" + this.LIZIZ + ", fragment=" + this.LIZJ + ", type=" + this.LIZLLL + ", ignoreTransition=" + this.LJ + ", acrossActivity=" + this.LJFF + ", playAnimatorComplete=" + this.LJI + ", transferTime=" + this.LJII + ", totalTime=" + this.LJIIIIZZ + ", transferStartFrame=" + this.LJIIIZ + ", resRootPath=" + this.LJIIJ + ", imagePath=" + this.LJIIJJI + ", name=" + this.LJIIL + ", enableSound=" + this.LJIILIIL + ", depend=" + this.LJIILJJIL + ", openCallback=" + this.LJIILL + ')';
    }

    public C21396218hZ(SimpleDraweeView view, View maskView, Fragment fragment, int i, boolean z, boolean z2, boolean z3, int i2, int i3, int i4, String resRootPath, String imagePath, String str, boolean z4, C21394718hK c21394718hK, Function1 openCallback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(resRootPath, "resRootPath");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(openCallback, "openCallback");
        this.LIZ = view;
        this.LIZIZ = maskView;
        this.LIZJ = fragment;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = z3;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
        this.LJIIJ = resRootPath;
        this.LJIIJJI = imagePath;
        this.LJIIL = str;
        this.LJIILIIL = z4;
        this.LJIILJJIL = c21394718hK;
        this.LJIILL = openCallback;
    }
}
