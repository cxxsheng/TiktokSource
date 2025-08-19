package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OR {

    @SerializedName("search_commodity_no_free_commission_scene_list")
    public final Set<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01OR) && Intrinsics.areEqual(this.LIZ, ((C01OR) obj).LIZ);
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
        sb.append("SearchCommodityNoFreeCommissionSceneConfig(enterFromList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public C01OR() {
        this(null);
    }

    public C01OR(Set<String> set) {
        this.LIZ = set;
    }
}
