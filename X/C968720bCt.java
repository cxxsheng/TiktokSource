package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968720bCt {

    @SerializedName("loc_id")
    public final String LIZ;

    @SerializedName("tab_loc")
    public final String LIZIZ;

    @SerializedName("pos")
    public final int LIZJ;

    @SerializedName("badge_can_show")
    public final Boolean LIZLLL;

    @SerializedName("bubble_can_show")
    public final Boolean LJ;

    @SerializedName("status")
    public final C968570bCe LJFF;

    @SerializedName("component_display_queue")
    public final List<C1021350cZm> LJI;

    @SerializedName("component_verify_result")
    public final List<C972810bJU> LJII;

    @SerializedName("business_switch_on")
    public final boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968720bCt)) {
            return false;
        }
        C968720bCt c968720bCt = (C968720bCt) obj;
        return Intrinsics.areEqual(this.LIZ, c968720bCt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968720bCt.LIZIZ) && this.LIZJ == c968720bCt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c968720bCt.LIZLLL) && Intrinsics.areEqual(this.LJ, c968720bCt.LJ) && Intrinsics.areEqual(this.LJFF, c968720bCt.LJFF) && Intrinsics.areEqual(this.LJI, c968720bCt.LJI) && Intrinsics.areEqual(this.LJII, c968720bCt.LJII) && this.LJIIIIZZ == c968720bCt.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        C968570bCe c968570bCe = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c968570bCe == null ? 0 : c968570bCe.hashCode())) * 31;
        List<C1021350cZm> list = this.LJI;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<C972810bJU> list2 = this.LJII;
        return ((iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Component(tabId=");
        sb.append(this.LIZ);
        sb.append(", location=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(", canShowBadge=");
        sb.append(this.LIZLLL);
        sb.append(", canShowBubble=");
        sb.append(this.LJ);
        sb.append(", status=");
        sb.append(this.LJFF);
        sb.append(", componentDisplayQueue=");
        sb.append(this.LJI);
        sb.append(", componentVerifyResult=");
        sb.append(this.LJII);
        sb.append(", switchOn=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C972810bJU> LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C968720bCt(String tabId, String location, int i, Boolean bool, Boolean bool2, C968570bCe c968570bCe, List<C1021350cZm> list, List<C972810bJU> list2, boolean z) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(location, "location");
        this.LIZ = tabId;
        this.LIZIZ = location;
        this.LIZJ = i;
        this.LIZLLL = bool;
        this.LJ = bool2;
        this.LJFF = c968570bCe;
        this.LJI = list;
        this.LJII = list2;
        this.LJIIIIZZ = z;
    }
}
