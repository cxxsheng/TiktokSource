package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Xn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C392001Xn {

    @SerializedName("period_beginning")
    public final Long LIZ;

    @SerializedName("lead_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C392001Xn)) {
            return false;
        }
        C392001Xn c392001Xn = (C392001Xn) obj;
        return Intrinsics.areEqual(this.LIZ, c392001Xn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c392001Xn.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FinishTiming(periodBeginning=");
        sb.append(this.LIZ);
        sb.append(", leadTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public C392001Xn() {
        this(null, null);
    }

    public C392001Xn(Long l, Long l2) {
        this.LIZ = l;
        this.LIZIZ = l2;
    }
}
