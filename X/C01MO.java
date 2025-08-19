package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MO, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MO {

    @SerializedName("general")
    public final List<List<Integer>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01MO) && Intrinsics.areEqual(this.LIZ, ((C01MO) obj).LIZ);
    }

    public final int hashCode() {
        List<List<Integer>> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionPanelAwemeListConfig(generalConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<Integer>> LIZ() {
        return this.LIZ;
    }

    public C01MO() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01MO(List<? extends List<Integer>> list) {
        this.LIZ = list;
    }
}
