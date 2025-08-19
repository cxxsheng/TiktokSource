package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4N, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z4N {

    @SerializedName("light")
    public final C0Z4O LIZ;

    @SerializedName("dark")
    public final C0Z4O LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z4N)) {
            return false;
        }
        C0Z4N c0z4n = (C0Z4N) obj;
        return Intrinsics.areEqual(this.LIZ, c0z4n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z4n.LIZIZ);
    }

    public final int hashCode() {
        C0Z4O c0z4o = this.LIZ;
        int iHashCode = (c0z4o == null ? 0 : c0z4o.hashCode()) * 31;
        C0Z4O c0z4o2 = this.LIZIZ;
        return iHashCode + (c0z4o2 != null ? c0z4o2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiscussColor(light=");
        sb.append(this.LIZ);
        sb.append(", dark=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0Z4O LIZ() {
        return this.LIZIZ;
    }

    public final C0Z4O LIZIZ() {
        return this.LIZ;
    }

    public C0Z4N() {
        this(null, null);
    }

    public C0Z4N(C0Z4O c0z4o, C0Z4O c0z4o2) {
        this.LIZ = c0z4o;
        this.LIZIZ = c0z4o2;
    }
}
