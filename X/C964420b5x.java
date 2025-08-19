package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964420b5x {

    @SerializedName("color")
    public final C964330b5o LIZ;

    @SerializedName("corner_radius")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964420b5x)) {
            return false;
        }
        C964420b5x c964420b5x = (C964420b5x) obj;
        return Intrinsics.areEqual(this.LIZ, c964420b5x.LIZ) && this.LIZIZ == c964420b5x.LIZIZ;
    }

    public final int hashCode() {
        C964330b5o c964330b5o = this.LIZ;
        return ((c964330b5o == null ? 0 : c964330b5o.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Container(color=");
        sb.append(this.LIZ);
        sb.append(", cornerRadius=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C964330b5o LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C964420b5x() {
        this(null, -1);
    }

    public C964420b5x(C964330b5o c964330b5o, int i) {
        this.LIZ = c964330b5o;
        this.LIZIZ = i;
    }
}
