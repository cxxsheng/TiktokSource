package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01P4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01P4 {

    @SerializedName("schema_container")
    public List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01P4) && Intrinsics.areEqual(this.LIZ, ((C01P4) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageCardAdvanceConfig(schemaContainer=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C01P4() {
        this(null);
    }

    public C01P4(List<String> list) {
        this.LIZ = list;
    }
}
