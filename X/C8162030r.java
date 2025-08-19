package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.030r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8162030r {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8162030r)) {
            return false;
        }
        C8162030r c8162030r = (C8162030r) obj;
        return this.LIZ == c8162030r.LIZ && Intrinsics.areEqual(this.LIZIZ, c8162030r.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2BffConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C8162030r() {
        this(0, "dito");
    }

    public C8162030r(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
