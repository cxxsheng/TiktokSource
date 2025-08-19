package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2080807yl {

    @SerializedName("check_type_op")
    public final String LIZ;

    @SerializedName("key")
    public final String LIZIZ;

    @SerializedName("optional")
    public final Boolean LIZJ;

    @SerializedName("rules")
    public final List<Object> LIZLLL;

    @SerializedName("url_map_name")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2080807yl)) {
            return false;
        }
        C2080807yl c2080807yl = (C2080807yl) obj;
        return Intrinsics.areEqual(this.LIZ, c2080807yl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2080807yl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2080807yl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2080807yl.LIZLLL) && Intrinsics.areEqual(this.LJ, c2080807yl.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Object> list = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJ;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportParam(checkTypeOp=");
        sb.append(this.LIZ);
        sb.append(", key=");
        sb.append(this.LIZIZ);
        sb.append(", optional=");
        sb.append(this.LIZJ);
        sb.append(", rules=");
        sb.append(this.LIZLLL);
        sb.append(", urlMapName=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public C2080807yl(String str, String str2, Boolean bool, List<Object> list, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = list;
        this.LJ = str3;
    }
}
