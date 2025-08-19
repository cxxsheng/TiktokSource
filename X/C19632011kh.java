package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11kh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19632011kh implements DetailPageViewItemProps {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Float LJIIIIZZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19632011kh)) {
            return false;
        }
        C19632011kh c19632011kh = (C19632011kh) obj;
        return Intrinsics.areEqual(this.LIZ, c19632011kh.LIZ) && this.LIZIZ == c19632011kh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19632011kh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19632011kh.LIZLLL) && this.LJ == c19632011kh.LJ && this.LJFF == c19632011kh.LJFF && this.LJI == c19632011kh.LJI && this.LJII == c19632011kh.LJII && Intrinsics.areEqual((Object) this.LJIIIIZZ, (Object) c19632011kh.LJIIIIZZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 39;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        Float f = this.LJIIIIZZ;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BetaApplyDownloadButtonItemProps(ID=");
        sb.append(this.LIZ);
        sb.append(", isQualified=");
        sb.append(this.LIZIZ);
        sb.append(", openScheme=");
        sb.append(this.LIZJ);
        sb.append(", planId=");
        sb.append(this.LIZLLL);
        sb.append(", supportPlatform=");
        sb.append(this.LJ);
        sb.append(", convertButtonTheme=");
        sb.append(this.LJFF);
        sb.append(", autoDownload=");
        sb.append(this.LJI);
        sb.append(", autoOpen=");
        sb.append(this.LJII);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LJIIIIZZ);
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

    public C19632011kh(String ID, boolean z, String openScheme, String planId, boolean z2, int i, boolean z3, boolean z4, Float f) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        Intrinsics.checkNotNullParameter(openScheme, "openScheme");
        Intrinsics.checkNotNullParameter(planId, "planId");
        this.LIZ = ID;
        this.LIZIZ = z;
        this.LIZJ = openScheme;
        this.LIZLLL = planId;
        this.LJ = z2;
        this.LJFF = i;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = f;
    }
}
