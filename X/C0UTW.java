package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTW {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final List<C386401Vj> LJ;
    public final Number LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTW)) {
            return false;
        }
        C0UTW c0utw = (C0UTW) obj;
        return Intrinsics.areEqual(this.LIZ, c0utw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0utw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0utw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0utw.LIZLLL) && Intrinsics.areEqual(this.LJ, c0utw.LJ) && Intrinsics.areEqual(this.LJFF, c0utw.LJFF);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<C386401Vj> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Number number = this.LJFF;
        return iHashCode5 + (number != null ? number.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SaasOpenCityPanelCustomStyle(hide_history=");
        sb.append(this.LIZ);
        sb.append(", hide_hot_city=");
        sb.append(this.LIZIZ);
        sb.append(", custom_hint=");
        sb.append(this.LIZJ);
        sb.append(", only_show_l2=");
        sb.append(this.LIZLLL);
        sb.append(", quick_access_list=");
        sb.append(this.LJ);
        sb.append(", channel_type=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTW(Boolean bool, Boolean bool2, String str, Boolean bool3, List<C386401Vj> list, Number number) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = str;
        this.LIZLLL = bool3;
        this.LJ = list;
        this.LJFF = number;
    }
}
