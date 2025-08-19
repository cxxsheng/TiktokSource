package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MM {

    @SerializedName("all_has_privileges")
    public Boolean LIZ;

    @SerializedName("has_privileges_item_list")
    public List<Pair<String, String>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01MM)) {
            return false;
        }
        C01MM c01mm = (C01MM) obj;
        return Intrinsics.areEqual(this.LIZ, c01mm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01mm.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<Pair<String, String>> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivilegeDetail(allHasRight=");
        sb.append(this.LIZ);
        sb.append(", privilegeItemList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C01MM() {
        this(null, null);
    }

    public C01MM(Boolean bool, List<Pair<String, String>> list) {
        this.LIZ = bool;
        this.LIZIZ = list;
    }
}
