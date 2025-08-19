package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C426701eY {

    @SerializedName("time_ranges")
    public final List<C0IU2> LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C426701eY)) {
            return false;
        }
        C426701eY c426701eY = (C426701eY) obj;
        return Intrinsics.areEqual(this.LIZ, c426701eY.LIZ) && this.LIZIZ == c426701eY.LIZIZ;
    }

    public final int hashCode() {
        List<C0IU2> list = this.LIZ;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedLongPressHapticConfig(timeRanges=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C0IU2> LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C426701eY() {
        this(null, 0);
    }

    public C426701eY(List<C0IU2> list, int i) {
        this.LIZ = list;
        this.LIZIZ = i;
    }
}
