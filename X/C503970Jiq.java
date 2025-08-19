package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jiq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503970Jiq {

    @SerializedName("publish")
    public final List<List<Integer>> LIZ;

    @SerializedName("consume")
    public final List<List<Integer>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C503970Jiq)) {
            return false;
        }
        C503970Jiq c503970Jiq = (C503970Jiq) obj;
        return Intrinsics.areEqual(this.LIZ, c503970Jiq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c503970Jiq.LIZIZ);
    }

    public final int hashCode() {
        List<List<Integer>> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<List<Integer>> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionPanelStoryListConfig(publishConfig=");
        sb.append(this.LIZ);
        sb.append(", consumeConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<List<Integer>> LIZ() {
        return this.LIZIZ;
    }

    public final List<List<Integer>> LIZIZ() {
        return this.LIZ;
    }

    public C503970Jiq() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C503970Jiq(List<? extends List<Integer>> list, List<? extends List<Integer>> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
