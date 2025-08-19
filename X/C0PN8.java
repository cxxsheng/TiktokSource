package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PN8, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PN8 {

    @SerializedName("x")
    public final Double LIZ;

    @SerializedName("y")
    public final Double LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PN8)) {
            return false;
        }
        C0PN8 c0pn8 = (C0PN8) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c0pn8.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c0pn8.LIZIZ);
    }

    public final int hashCode() {
        Double d = this.LIZ;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.LIZIZ;
        return iHashCode + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HamletCestPositionStruct(x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZ() {
        return this.LIZ;
    }

    public final Double LIZIZ() {
        return this.LIZIZ;
    }

    public C0PN8() {
        this(null, null);
    }

    public C0PN8(Double d, Double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }
}
