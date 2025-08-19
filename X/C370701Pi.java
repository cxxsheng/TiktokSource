package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C370701Pi {

    @SerializedName("price_range")
    public final List<Integer> LIZ;

    @SerializedName("url_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C370701Pi)) {
            return false;
        }
        C370701Pi c370701Pi = (C370701Pi) obj;
        return Intrinsics.areEqual(this.LIZ, c370701Pi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c370701Pi.LIZIZ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrayBaseImageConfig(priceRange=");
        sb.append(this.LIZ);
        sb.append(", urlList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C370701Pi() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C370701Pi(List<Integer> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
