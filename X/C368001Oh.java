package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C368001Oh {

    @SerializedName("search_commodity_entrance_scene_list")
    public final Set<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C368001Oh) && Intrinsics.areEqual(this.LIZ, ((C368001Oh) obj).LIZ);
    }

    public final int hashCode() {
        Set<String> set = this.LIZ;
        if (set == null) {
            return 0;
        }
        return set.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchCommodityEntranceScene(enterFromList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public C368001Oh() {
        this(null);
    }

    public C368001Oh(Set<String> set) {
        this.LIZ = set;
    }
}
