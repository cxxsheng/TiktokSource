package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19631311ka implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19630911kW LIZIZ;
    public final C19630711kU LIZJ;
    public final C19626811jr LIZLLL;
    public final UniversalBtnConfig LJ;
    public final UniversalBtnConfig LJFF;
    public final UniversalBtnConfig LJI;
    public final UniversalBtnConfig LJII;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19631311ka)) {
            return false;
        }
        C19631311ka c19631311ka = (C19631311ka) obj;
        return Intrinsics.areEqual(this.LIZ, c19631311ka.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19631311ka.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19631311ka.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19631311ka.LIZLLL) && Intrinsics.areEqual(this.LJ, c19631311ka.LJ) && Intrinsics.areEqual(this.LJFF, c19631311ka.LJFF) && Intrinsics.areEqual(this.LJI, c19631311ka.LJI) && Intrinsics.areEqual(this.LJII, c19631311ka.LJII);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 44;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19630911kW c19630911kW = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19630911kW == null ? 0 : c19630911kW.hashCode())) * 31;
        C19630711kU c19630711kU = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c19630711kU == null ? 0 : c19630711kU.hashCode())) * 31;
        C19626811jr c19626811jr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig = this.LJ;
        int iHashCode5 = (iHashCode4 + (universalBtnConfig == null ? 0 : universalBtnConfig.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (universalBtnConfig2 == null ? 0 : universalBtnConfig2.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (universalBtnConfig3 == null ? 0 : universalBtnConfig3.hashCode())) * 31;
        UniversalBtnConfig universalBtnConfig4 = this.LJII;
        return iHashCode7 + (universalBtnConfig4 != null ? universalBtnConfig4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewCloudPlayProps(ID=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", commonData=");
        sb.append(this.LIZLLL);
        sb.append(", nowPlayStyle=");
        sb.append(this.LJ);
        sb.append(", samePlayStyle=");
        sb.append(this.LJFF);
        sb.append(", teamPlayStyle=");
        sb.append(this.LJI);
        sb.append(", interactionPlayStyle=");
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

    public C19631311ka(String ID, C19630911kW c19630911kW, C19630711kU c19630711kU, C19626811jr c19626811jr, UniversalBtnConfig universalBtnConfig, UniversalBtnConfig universalBtnConfig2, UniversalBtnConfig universalBtnConfig3, UniversalBtnConfig universalBtnConfig4) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19630911kW;
        this.LIZJ = c19630711kU;
        this.LIZLLL = c19626811jr;
        this.LJ = universalBtnConfig;
        this.LJFF = universalBtnConfig2;
        this.LJI = universalBtnConfig3;
        this.LJII = universalBtnConfig4;
    }
}
