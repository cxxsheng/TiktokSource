package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fr9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407200Fr9 {

    @SerializedName("reload")
    public List<String> LIZ;

    @SerializedName("update")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407200Fr9)) {
            return false;
        }
        C407200Fr9 c407200Fr9 = (C407200Fr9) obj;
        return Intrinsics.areEqual(this.LIZ, c407200Fr9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407200Fr9.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardBundleListData(reloadList=");
        sb.append(this.LIZ);
        sb.append(", updateList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C407200Fr9() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public C407200Fr9(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
