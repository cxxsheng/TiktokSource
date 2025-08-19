package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PK {
    public final Object LIZ;
    public final Object LIZIZ;

    @SerializedName("switch_version")
    public final Long LIZJ;

    @SerializedName("biz_data")
    public final C427001eb LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01PK)) {
            return false;
        }
        C01PK c01pk = (C01PK) obj;
        return Intrinsics.areEqual(this.LIZ, c01pk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01pk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01pk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01pk.LIZLLL);
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        C427001eb c427001eb = this.LIZLLL;
        return iHashCode3 + (c427001eb != null ? c427001eb.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewerOneOffItem(items=");
        sb.append(this.LIZ);
        sb.append(", coupons=");
        sb.append(this.LIZIZ);
        sb.append(", switchVersion=");
        sb.append(this.LIZJ);
        sb.append(", bizData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01PK() {
        this(null, null, null, null);
    }

    public C01PK(Object obj, Object obj2, Long l, C427001eb c427001eb) {
        this.LIZ = obj;
        this.LIZIZ = obj2;
        this.LIZJ = l;
        this.LIZLLL = c427001eb;
    }
}
