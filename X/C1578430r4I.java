package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578430r4I {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("style_config")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1578430r4I)) {
            return false;
        }
        C1578430r4I c1578430r4I = (C1578430r4I) obj;
        return Intrinsics.areEqual(this.LIZ, c1578430r4I.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1578430r4I.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2BottomTabEntranceCacheConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", cacheSize=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C1578430r4I() {
        this(null, null);
    }

    public C1578430r4I(Boolean bool, Integer num) {
        this.LIZ = bool;
        this.LIZIZ = num;
    }
}
