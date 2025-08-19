package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AAE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AAE {

    @SerializedName("log_id")
    public final String LIZ;

    @SerializedName("time")
    public final Long LIZIZ;

    @SerializedName("no_need_check")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0AAE)) {
            return false;
        }
        C0AAE c0aae = (C0AAE) obj;
        return Intrinsics.areEqual(this.LIZ, c0aae.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0aae.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0aae.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TraceInfo(logId=");
        sb.append(this.LIZ);
        sb.append(", time=");
        sb.append(this.LIZIZ);
        sb.append(", noNeedCheck=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0AAE() {
        this(null, null, null);
    }

    public C0AAE(String str, Long l, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = bool;
    }
}
