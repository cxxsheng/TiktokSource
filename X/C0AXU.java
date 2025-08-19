package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AXU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXU {

    @SerializedName("default_quality")
    public final C0AXT LIZ;

    @SerializedName("qualities")
    public final List<C0AXT> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AXU)) {
            return false;
        }
        C0AXU c0axu = (C0AXU) obj;
        return Intrinsics.areEqual(this.LIZ, c0axu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0axu.LIZIZ);
    }

    public final int hashCode() {
        C0AXT c0axt = this.LIZ;
        int iHashCode = (c0axt == null ? 0 : c0axt.hashCode()) * 31;
        List<C0AXT> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Options(defaultQuality=");
        sb.append(this.LIZ);
        sb.append(", qualities=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0AXT LIZ() {
        return this.LIZ;
    }

    public C0AXU() {
        this(null, null);
    }

    public C0AXU(C0AXT c0axt, List<C0AXT> list) {
        this.LIZ = c0axt;
        this.LIZIZ = list;
    }
}
