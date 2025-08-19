package X;

import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19679711sO implements DetailPageViewItemProps {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final float LJII;

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps
    public final String LIZ() {
        return "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19679711sO)) {
            return false;
        }
        C19679711sO c19679711sO = (C19679711sO) obj;
        return Intrinsics.areEqual(this.LIZ, c19679711sO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19679711sO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19679711sO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19679711sO.LIZLLL) && Intrinsics.areEqual(this.LJ, c19679711sO.LJ) && Intrinsics.areEqual(this.LJFF, c19679711sO.LJFF) && Intrinsics.areEqual(this.LJI, c19679711sO.LJI) && Float.compare(this.LJII, c19679711sO.LJII) == 0;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, X.InterfaceC19673111rK
    public final int getType() {
        return 53;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LJII);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MapPlayEntranceProps(ID=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(", mainIcon=");
        sb.append(this.LIZLLL);
        sb.append(", subIcon=");
        sb.append(this.LJ);
        sb.append(", subTitle=");
        sb.append(this.LJFF);
        sb.append(", buttonText=");
        sb.append(this.LJI);
        sb.append(", dialogOffset=");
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

    public C19679711sO(String ID, String str, String str2, String str3, String str4, String str5, String str6, float f) {
        Intrinsics.checkNotNullParameter(ID, "ID");
        this.LIZ = ID;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = f;
    }
}
