package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855780yHd {

    @SerializedName("day")
    public final Long LIZ;

    @SerializedName("count")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1855780yHd)) {
            return false;
        }
        C1855780yHd c1855780yHd = (C1855780yHd) obj;
        return Intrinsics.areEqual(this.LIZ, c1855780yHd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1855780yHd.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactSharePanelShow(day=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZ;
    }

    public C1855780yHd() {
        this(null, null);
    }

    public static C1855780yHd LIZ(C1855780yHd c1855780yHd, Integer num) {
        return new C1855780yHd(c1855780yHd.LIZ, num);
    }

    public C1855780yHd(Long l, Integer num) {
        this.LIZ = l;
        this.LIZIZ = num;
    }
}
