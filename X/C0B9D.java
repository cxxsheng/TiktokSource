package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B9D, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B9D {

    @SerializedName("support_shoot_way")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0B9D) && Intrinsics.areEqual(this.LIZ, ((C0B9D) obj).LIZ);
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
        sb.append("SupportShootWayConfigData(supportShootWay=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C0B9D() {
        this(CollectionsKt__CollectionsKt.mutableListOf("direct_shoot", "co_publish"));
    }

    public C0B9D(List<String> list) {
        this.LIZ = list;
    }
}
