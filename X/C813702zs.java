package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C813702zs {

    @SerializedName("ignore_id")
    public List<String> LIZ;

    @SerializedName("ignore_enterFrom")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C813702zs)) {
            return false;
        }
        C813702zs c813702zs = (C813702zs) obj;
        return Intrinsics.areEqual(this.LIZ, c813702zs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c813702zs.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(ignoreId=");
        sb.append(this.LIZ);
        sb.append(", ignoreEnterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C813702zs() {
        this(null, null);
    }

    public C813702zs(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
