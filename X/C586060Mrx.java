package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mrx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586060Mrx {

    @SerializedName("count")
    public final Integer LIZ;

    @SerializedName("dispersed")
    public final Boolean LIZIZ;

    @SerializedName("dispersed_interval")
    public final Long LIZJ;

    @SerializedName("offset")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586060Mrx)) {
            return false;
        }
        C586060Mrx c586060Mrx = (C586060Mrx) obj;
        return Intrinsics.areEqual(this.LIZ, c586060Mrx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c586060Mrx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c586060Mrx.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c586060Mrx.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECMallFeedPreBindOnLoadMoreSuccessPageConfig(count=");
        sb.append(this.LIZ);
        sb.append(", dispersed=");
        sb.append(this.LIZIZ);
        sb.append(", dispersedInterval=");
        sb.append(this.LIZJ);
        sb.append(", offset=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Long LIZJ() {
        return this.LIZJ;
    }

    public final Integer LIZLLL() {
        return this.LIZLLL;
    }

    public C586060Mrx() {
        this(null, null, null, null);
    }

    public C586060Mrx(Integer num, Boolean bool, Long l, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = bool;
        this.LIZJ = l;
        this.LIZLLL = num2;
    }
}
