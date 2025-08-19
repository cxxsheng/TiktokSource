package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YuJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893280YuJ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Fragment LIZLLL;
    public final Context LJ;
    public final InterfaceC889500YoD LJFF;
    public final boolean LJI;
    public C891890Ys4 LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Integer LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C893280YuJ)) {
            return false;
        }
        C893280YuJ c893280YuJ = (C893280YuJ) obj;
        return Intrinsics.areEqual(this.LIZ, c893280YuJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c893280YuJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c893280YuJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c893280YuJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c893280YuJ.LJ) && Intrinsics.areEqual(this.LJFF, c893280YuJ.LJFF) && this.LJI == c893280YuJ.LJI && Intrinsics.areEqual(this.LJII, c893280YuJ.LJII) && this.LJIIIIZZ == c893280YuJ.LJIIIIZZ && this.LJIIIZ == c893280YuJ.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c893280YuJ.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        C891890Ys4 c891890Ys4 = this.LJII;
        int iHashCode3 = (((((iHashCode2 + (c891890Ys4 == null ? 0 : c891890Ys4.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Integer num = this.LJIIJ;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "DynamicDocumentFactoryData(identity=" + this.LIZ + ", labelName=" + this.LIZIZ + ", scene=" + this.LIZJ + ", fragment=" + this.LIZLLL + ", context=" + this.LJ + ", hostControllerDelegate=" + this.LJFF + ", layoutNeedMatchParent=" + this.LJI + ", logHandler=" + this.LJII + ", useServerRank=" + this.LJIIIIZZ + ", ensureLynxInitializedWhileCreate=" + this.LJIIIZ + ", containerWidth=" + this.LJIIJ + ')';
    }

    public C893280YuJ(String str, String labelName, String str2, Fragment fragment, Context context, InterfaceC889500YoD hostControllerDelegate, boolean z, boolean z2, Integer num, int i) {
        boolean z3;
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        if ((i & 64) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 256) != 0 ? false : z;
        z2 = (i & 512) != 0 ? true : z2;
        num = (i & 1024) != 0 ? null : num;
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostControllerDelegate, "hostControllerDelegate");
        this.LIZ = str;
        this.LIZIZ = labelName;
        this.LIZJ = str2;
        this.LIZLLL = fragment;
        this.LJ = context;
        this.LJFF = hostControllerDelegate;
        this.LJI = z3;
        this.LJII = null;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = num;
    }
}
