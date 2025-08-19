package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Io, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C607902Io {

    @SerializedName("header")
    public final List<String> LIZ;

    @SerializedName("params")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607902Io)) {
            return false;
        }
        C607902Io c607902Io = (C607902Io) obj;
        return Intrinsics.areEqual(this.LIZ, c607902Io.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607902Io.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlackKeyConfig(header=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C607902Io() {
        this(null, null);
    }

    public C607902Io(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
