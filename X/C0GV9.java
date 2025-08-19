package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GV9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GV9 {
    public final List<C0GV4> LIZ;
    public final C0GV4 LIZIZ;
    public final List<C421110GWk> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C0GQU LJFF;
    public final C0GV8 LJI;
    public final List<C421110GWk> LJII;
    public final C0GVA LJIIIIZZ;
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GV9)) {
            return false;
        }
        C0GV9 c0gv9 = (C0GV9) obj;
        return Intrinsics.areEqual(this.LIZ, c0gv9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0gv9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0gv9.LIZJ) && this.LIZLLL == c0gv9.LIZLLL && this.LJ == c0gv9.LJ && Intrinsics.areEqual(this.LJFF, c0gv9.LJFF) && Intrinsics.areEqual(this.LJI, c0gv9.LJI) && Intrinsics.areEqual(this.LJII, c0gv9.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0gv9.LJIIIIZZ) && this.LJIIIZ == c0gv9.LJIIIZ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0GV4 c0gv4 = this.LIZIZ;
        int iHashCode2 = (((((((((((((iHashCode + (c0gv4 == null ? 0 : c0gv4.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        C0GVA c0gva = this.LJIIIIZZ;
        return ((iHashCode2 + (c0gva != null ? c0gva.hashCode() : 0)) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AICreationCreateStates(effectList=");
        sb.append(this.LIZ);
        sb.append(", selectedArtStyle=");
        sb.append(this.LIZIZ);
        sb.append(", selectedKeywords=");
        sb.append(this.LIZJ);
        sb.append(", showLoading=");
        sb.append(this.LIZLLL);
        sb.append(", showError=");
        sb.append(this.LJ);
        sb.append(", mob=");
        sb.append(this.LJFF);
        sb.append(", businessRouteParams=");
        sb.append(this.LJI);
        sb.append(", allCustomKeywords=");
        sb.append(this.LJII);
        sb.append(", customKeywordsToBeModified=");
        sb.append(this.LJIIIIZZ);
        sb.append(", topMargin=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C0GV9 LIZ(C0GV9 c0gv9, List list, C0GV3 c0gv3, List list2, boolean z, boolean z2, List list3, C0GVA c0gva, int i) {
        C0GQU mob;
        int i2;
        boolean z3 = z2;
        boolean z4 = z;
        List selectedKeywords = list2;
        C0GVA c0gva2 = c0gva;
        C0GV4 c0gv4 = c0gv3;
        List allCustomKeywords = list3;
        List effectList = list;
        if ((i & 1) != 0) {
            effectList = c0gv9.LIZ;
        }
        if ((i & 2) != 0) {
            c0gv4 = c0gv9.LIZIZ;
        }
        if ((i & 4) != 0) {
            selectedKeywords = c0gv9.LIZJ;
        }
        if ((i & 8) != 0) {
            z4 = c0gv9.LIZLLL;
        }
        if ((i & 16) != 0) {
            z3 = c0gv9.LJ;
        }
        C0GV8 businessRouteParams = null;
        if ((i & 32) != 0) {
            mob = c0gv9.LJFF;
        } else {
            mob = null;
        }
        if ((i & 64) != 0) {
            businessRouteParams = c0gv9.LJI;
        }
        if ((i & 128) != 0) {
            allCustomKeywords = c0gv9.LJII;
        }
        if ((i & 256) != 0) {
            c0gva2 = c0gv9.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            i2 = c0gv9.LJIIIZ;
        } else {
            i2 = 0;
        }
        c0gv9.getClass();
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(selectedKeywords, "selectedKeywords");
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(businessRouteParams, "businessRouteParams");
        Intrinsics.checkNotNullParameter(allCustomKeywords, "allCustomKeywords");
        return new C0GV9(effectList, c0gv4, selectedKeywords, z4, z3, mob, businessRouteParams, allCustomKeywords, c0gva2, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GV9(List<? extends C0GV4> effectList, C0GV4 c0gv4, List<C421110GWk> selectedKeywords, boolean z, boolean z2, C0GQU mob, C0GV8 businessRouteParams, List<C421110GWk> allCustomKeywords, C0GVA c0gva, int i) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        Intrinsics.checkNotNullParameter(selectedKeywords, "selectedKeywords");
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(businessRouteParams, "businessRouteParams");
        Intrinsics.checkNotNullParameter(allCustomKeywords, "allCustomKeywords");
        this.LIZ = effectList;
        this.LIZIZ = c0gv4;
        this.LIZJ = selectedKeywords;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = mob;
        this.LJI = businessRouteParams;
        this.LJII = allCustomKeywords;
        this.LJIIIIZZ = c0gva;
        this.LJIIIZ = i;
    }
}
