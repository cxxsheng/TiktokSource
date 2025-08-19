package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QI {

    @SerializedName("following_category_item_config")
    public final List<C01QJ> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01QI) && Intrinsics.areEqual(this.LIZ, ((C01QI) obj).LIZ);
    }

    public final int hashCode() {
        List<C01QJ> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowingCategoryConfig(itemConfig=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C01QJ> LIZ() {
        return this.LIZ;
    }

    public C01QI() {
        this(null);
    }

    public C01QI(List<C01QJ> list) {
        this.LIZ = list;
    }
}
