package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11li, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19638311li implements DetailPageViewItemProps {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final boolean LJI;
    public final Float LJII;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19638311li)) {
            return false;
        }
        C19638311li c19638311li = (C19638311li) obj;
        return Intrinsics.areEqual(this.LIZ, c19638311li.LIZ) && this.LIZIZ == c19638311li.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19638311li.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19638311li.LIZLLL) && this.LJ == c19638311li.LJ && this.LJFF == c19638311li.LJFF && this.LJI == c19638311li.LJI && Intrinsics.areEqual((Object) this.LJII, (Object) c19638311li.LJII);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 37;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Float f = this.LJII;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaApplySignUpButtonItemProps(ID=");
        sb.append(this.LIZ);
        sb.append(", isApplied=");
        sb.append(this.LIZIZ);
        sb.append(", applyUrl=");
        sb.append(this.LIZJ);
        sb.append(", planId=");
        sb.append(this.LIZLLL);
        sb.append(", supportPlatform=");
        sb.append(this.LJ);
        sb.append(", convertButtonTheme=");
        sb.append(this.LJFF);
        sb.append(", isLoading=");
        sb.append(this.LJI);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19673111rK
    public final boolean LIZIZ(InterfaceC19673111rK item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return Intrinsics.areEqual(item, this);
    }

    public static C19638311li LIZJ(C19638311li c19638311li, boolean z, Float f, int i) {
        String ID;
        String applyUrl;
        boolean z2;
        int i2;
        boolean z3;
        Float f2 = f;
        boolean z4 = z;
        String planId = null;
        if ((i & 1) != 0) {
            ID = c19638311li.LIZ;
        } else {
            ID = null;
        }
        if ((i & 2) != 0) {
            z4 = c19638311li.LIZIZ;
        }
        if ((i & 4) != 0) {
            applyUrl = c19638311li.LIZJ;
        } else {
            applyUrl = null;
        }
        if ((i & 8) != 0) {
            planId = c19638311li.LIZLLL;
        }
        if ((i & 16) != 0) {
            z2 = c19638311li.LJ;
        } else {
            z2 = false;
        }
        if ((i & 32) != 0) {
            i2 = c19638311li.LJFF;
        } else {
            i2 = 0;
        }
        if ((i & 64) != 0) {
            z3 = c19638311li.LJI;
        } else {
            z3 = false;
        }
        if ((i & 128) != 0) {
            f2 = c19638311li.LJII;
        }
        c19638311li.getClass();
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(applyUrl, "applyUrl");
        Intrinsics.checkNotNullParameter(planId, "planId");
        return new C19638311li(ID, z4, applyUrl, planId, z2, i2, z3, f2);
    }

    public C19638311li(String ID, boolean z, String applyUrl, String planId, boolean z2, int i, boolean z3, Float f) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(applyUrl, "applyUrl");
        Intrinsics.checkNotNullParameter(planId, "planId");
        this.LIZ = ID;
        this.LIZIZ = z;
        this.LIZJ = applyUrl;
        this.LIZLLL = planId;
        this.LJ = z2;
        this.LJFF = i;
        this.LJI = z3;
        this.LJII = f;
    }
}
