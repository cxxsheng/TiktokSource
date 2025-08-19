package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038M, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C038M {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("preload_tabs")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C038M)) {
            return false;
        }
        C038M c038m = (C038M) obj;
        return Intrinsics.areEqual(this.LIZ, c038m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c038m.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HSSTabPreloadConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", preloadTabList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C038M() {
        this(null, null);
    }

    public C038M(Boolean bool, List<String> list) {
        this.LIZ = bool;
        this.LIZIZ = list;
    }
}
