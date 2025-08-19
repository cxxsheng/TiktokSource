package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qBl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544620qBl {

    @SerializedName("url_list")
    public final List<String> LIZ;

    @SerializedName("schema_list")
    public final List<String> LIZIZ;

    @SerializedName("host_list")
    public final List<String> LIZJ;

    @SerializedName("path_list")
    public final List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1544620qBl)) {
            return false;
        }
        C1544620qBl c1544620qBl = (C1544620qBl) obj;
        return Intrinsics.areEqual(this.LIZ, c1544620qBl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1544620qBl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1544620qBl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1544620qBl.LIZLLL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LIZLLL;
        return iHashCode3 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MatchRule(urlList=");
        sb.append(this.LIZ);
        sb.append(", schemaList=");
        sb.append(this.LIZIZ);
        sb.append(", hostList=");
        sb.append(this.LIZJ);
        sb.append(", pathList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZ;
    }

    public C1544620qBl(List<String> list, List<String> list2, List<String> list3, List<String> list4) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
    }
}
