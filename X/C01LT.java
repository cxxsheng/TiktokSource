package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LT {

    @SerializedName("white_list")
    public final List<Integer> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LT) && Intrinsics.areEqual(this.LIZ, ((C01LT) obj).LIZ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizMessageMobData(whiteList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> LIZ() {
        return this.LIZ;
    }

    public C01LT() {
        this(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 9999, 1006, 103}));
    }

    public C01LT(List<Integer> list) {
        this.LIZ = list;
    }
}
