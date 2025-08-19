package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01O2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01O2 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("unsupport_schema")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01O2)) {
            return false;
        }
        C01O2 c01o2 = (C01O2) obj;
        return this.LIZ == c01o2.LIZ && Intrinsics.areEqual(this.LIZIZ, c01o2.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouteGuardConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", unsupportSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C01O2() {
        this(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public C01O2(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
