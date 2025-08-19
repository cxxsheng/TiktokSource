package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341161Gdr {

    @SerializedName("total_show_times")
    public final int LIZ;

    @SerializedName("period")
    public final Long LIZIZ;

    @SerializedName("is_natural_time")
    public final int LIZJ;

    @SerializedName("can_cancel_show")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2341161Gdr)) {
            return false;
        }
        C2341161Gdr c2341161Gdr = (C2341161Gdr) obj;
        return this.LIZ == c2341161Gdr.LIZ && Intrinsics.areEqual(this.LIZIZ, c2341161Gdr.LIZIZ) && this.LIZJ == c2341161Gdr.LIZJ && this.LIZLLL == c2341161Gdr.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Long l = this.LIZIZ;
        return ((((i + (l == null ? 0 : l.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShowStrategy(totalShowTimes=");
        sb.append(this.LIZ);
        sb.append(", period=");
        sb.append(this.LIZIZ);
        sb.append(", isNaturalTime=");
        sb.append(this.LIZJ);
        sb.append(", canCancelShow=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public C2341161Gdr() {
        this(0, null, 1, 0);
    }

    public C2341161Gdr(int i, Long l, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = l;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
