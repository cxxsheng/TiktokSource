package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C782502uq {

    @SerializedName("search_category_list")
    public final List<C15WW> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C782502uq) && Intrinsics.areEqual(this.LIZ, ((C782502uq) obj).LIZ);
    }

    public final int hashCode() {
        List<C15WW> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterType(filterCategoryList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C15WW> LIZ() {
        return this.LIZ;
    }

    public C782502uq() {
        this(null);
    }

    public C782502uq(List<C15WW> list) {
        this.LIZ = list;
    }
}
