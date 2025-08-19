package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4M, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4M {

    @SerializedName("tab_list")
    public final List<C0Z4G> LIZ;

    @SerializedName("color")
    public final C0Z4N LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z4M)) {
            return false;
        }
        C0Z4M c0z4m = (C0Z4M) obj;
        return Intrinsics.areEqual(this.LIZ, c0z4m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z4m.LIZIZ);
    }

    public final int hashCode() {
        List<C0Z4G> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C0Z4N c0z4n = this.LIZIZ;
        return iHashCode + (c0z4n != null ? c0z4n.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiscussFilterData(tabList=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0Z4N LIZ() {
        return this.LIZIZ;
    }

    public final List<C0Z4G> LIZIZ() {
        return this.LIZ;
    }

    public C0Z4M() {
        this(null, null);
    }

    public C0Z4M(List<C0Z4G> list, C0Z4N c0z4n) {
        this.LIZ = list;
        this.LIZIZ = c0z4n;
    }
}
