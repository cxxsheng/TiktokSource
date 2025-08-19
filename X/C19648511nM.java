package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19648511nM implements DetailPageViewItemProps {
    public final String LIZ;
    public final C19626811jr LIZIZ;
    public final IUniversalBtnConfig LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final String LJIIIIZZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19648511nM)) {
            return false;
        }
        C19648511nM c19648511nM = (C19648511nM) obj;
        return Intrinsics.areEqual(this.LIZ, c19648511nM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19648511nM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19648511nM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19648511nM.LIZLLL) && Intrinsics.areEqual(this.LJ, c19648511nM.LJ) && Intrinsics.areEqual(this.LJFF, c19648511nM.LJFF) && Intrinsics.areEqual(this.LJI, c19648511nM.LJI) && Intrinsics.areEqual(this.LJII, c19648511nM.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19648511nM.LJIIIIZZ);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 47;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19626811jr c19626811jr = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19626811jr == null ? 0 : c19626811jr.hashCode())) * 31;
        IUniversalBtnConfig iUniversalBtnConfig = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (iUniversalBtnConfig == null ? 0 : iUniversalBtnConfig.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        return iHashCode8 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewBuyProps(ID=");
        sb.append(this.LIZ);
        sb.append(", commonParams=");
        sb.append(this.LIZIZ);
        sb.append(", style=");
        sb.append(this.LIZJ);
        sb.append(", propId=");
        sb.append(this.LIZLLL);
        sb.append(", propBuySchema=");
        sb.append(this.LJ);
        sb.append(", goodsType=");
        sb.append(this.LJFF);
        sb.append(", propType=");
        sb.append(this.LJI);
        sb.append(", purchasePlatform=");
        sb.append(this.LJII);
        sb.append(", autoAction=");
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

    public C19648511nM(String ID, C19626811jr c19626811jr, UniversalBtnConfig universalBtnConfig, String str, String str2, Integer num, Integer num2, Integer num3, String str3) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = c19626811jr;
        this.LIZJ = universalBtnConfig;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIIZZ = str3;
    }
}
