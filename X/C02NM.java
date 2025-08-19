package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02NM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02NM {

    @SerializedName("cursor")
    public final Long LIZ;

    @SerializedName("count")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02NM)) {
            return false;
        }
        C02NM c02nm = (C02NM) obj;
        return Intrinsics.areEqual(this.LIZ, c02nm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02nm.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Page(cursor=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02NM() {
        this(null, null);
    }

    public C02NM(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
