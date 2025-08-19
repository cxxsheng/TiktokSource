package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C367801Of {

    @SerializedName("search_commodity_not_reload_schema_list")
    public final Set<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C367801Of) && Intrinsics.areEqual(this.LIZ, ((C367801Of) obj).LIZ);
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
        sb.append("SearchCommodityReloadLynxSchemaConfig(schemaList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> LIZ() {
        return this.LIZ;
    }

    public C367801Of() {
        this(null);
    }

    public C367801Of(Set<String> set) {
        this.LIZ = set;
    }
}
