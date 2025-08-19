package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0REB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0REB {

    @SerializedName("sidebar_list")
    public final List<String> LIZ;

    @SerializedName("exposed_count")
    public final Integer LIZIZ;

    @SerializedName("permanent_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0REB)) {
            return false;
        }
        C0REB c0reb = (C0REB) obj;
        return Intrinsics.areEqual(this.LIZ, c0reb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0reb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0reb.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordToolbarSettingsList(sidebarList=");
        sb.append(this.LIZ);
        sb.append(", exposedCount=");
        sb.append(this.LIZIZ);
        sb.append(", permanentList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public C0REB() {
        this(null, 0, null);
    }

    public C0REB(List<String> list, Integer num, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = num;
        this.LIZJ = list2;
    }
}
