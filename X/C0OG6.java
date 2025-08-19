package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OG6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OG6 {

    @SerializedName("navigation")
    public final C0OG5 LIZ;

    @SerializedName("entries")
    public final List<C619130OAa> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OG6)) {
            return false;
        }
        C0OG6 c0og6 = (C0OG6) obj;
        return Intrinsics.areEqual(this.LIZ, c0og6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0og6.LIZIZ);
    }

    public final int hashCode() {
        C0OG5 c0og5 = this.LIZ;
        int iHashCode = (c0og5 == null ? 0 : c0og5.hashCode()) * 31;
        List<C619130OAa> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageHeader(navigation=");
        sb.append(this.LIZ);
        sb.append(", entries=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C619130OAa> LIZ() {
        return this.LIZIZ;
    }

    public final C0OG5 LIZIZ() {
        return this.LIZ;
    }

    public C0OG6() {
        this(null, null);
    }

    public C0OG6(C0OG5 c0og5, List<C619130OAa> list) {
        this.LIZ = c0og5;
        this.LIZIZ = list;
    }
}
