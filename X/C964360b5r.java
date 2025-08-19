package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964360b5r {

    @SerializedName("light_config")
    public final C964350b5q LIZ;

    @SerializedName("dark_config")
    public final C964350b5q LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964360b5r)) {
            return false;
        }
        C964360b5r c964360b5r = (C964360b5r) obj;
        return Intrinsics.areEqual(this.LIZ, c964360b5r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964360b5r.LIZIZ);
    }

    public final int hashCode() {
        C964350b5q c964350b5q = this.LIZ;
        int iHashCode = (c964350b5q == null ? 0 : c964350b5q.hashCode()) * 31;
        C964350b5q c964350b5q2 = this.LIZIZ;
        return iHashCode + (c964350b5q2 != null ? c964350b5q2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotDynamicTabBackgroundConfig(lightConfig=");
        sb.append(this.LIZ);
        sb.append(", darkConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C964350b5q LIZ() {
        return this.LIZIZ;
    }

    public final C964350b5q LIZIZ() {
        return this.LIZ;
    }

    public C964360b5r() {
        this(null, null);
    }

    public C964360b5r(C964350b5q c964350b5q, C964350b5q c964350b5q2) {
        this.LIZ = c964350b5q;
        this.LIZIZ = c964350b5q2;
    }
}
