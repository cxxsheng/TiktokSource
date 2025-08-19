package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964310b5m {

    @SerializedName("size")
    public final C959300axh LIZ;

    @SerializedName("url")
    public final C964320b5n LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964310b5m)) {
            return false;
        }
        C964310b5m c964310b5m = (C964310b5m) obj;
        return Intrinsics.areEqual(this.LIZ, c964310b5m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964310b5m.LIZIZ);
    }

    public final int hashCode() {
        C959300axh c959300axh = this.LIZ;
        int iHashCode = (c959300axh == null ? 0 : c959300axh.hashCode()) * 31;
        C964320b5n c964320b5n = this.LIZIZ;
        return iHashCode + (c964320b5n != null ? c964320b5n.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Icon(size=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C959300axh LIZ() {
        return this.LIZ;
    }

    public final C964320b5n LIZIZ() {
        return this.LIZIZ;
    }

    public C964310b5m() {
        this(null, null);
    }

    public C964310b5m(C959300axh c959300axh, C964320b5n c964320b5n) {
        this.LIZ = c959300axh;
        this.LIZIZ = c964320b5n;
    }
}
