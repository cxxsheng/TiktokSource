package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WY2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WY2 {

    @SerializedName("light")
    public final List<String> LIZ;

    @SerializedName("dark")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WY2)) {
            return false;
        }
        C0WY2 c0wy2 = (C0WY2) obj;
        return Intrinsics.areEqual(this.LIZ, c0wy2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wy2.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconConfig(lightImg=");
        sb.append(this.LIZ);
        sb.append(", darkImg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C0WY2() {
        this(null, null);
    }

    public C0WY2(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
