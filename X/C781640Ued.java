package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ued, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781640Ued {

    @SerializedName("strategy")
    public Integer LIZ;

    @SerializedName("preload_count")
    public Integer LIZIZ;

    @SerializedName("preload_at_once")
    public Boolean LIZJ;

    @SerializedName("preload_tabs")
    public List<String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781640Ued)) {
            return false;
        }
        C781640Ued c781640Ued = (C781640Ued) obj;
        return Intrinsics.areEqual(this.LIZ, c781640Ued.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781640Ued.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781640Ued.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c781640Ued.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<String> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomeTabLayoutPreloadConfig(strategy=");
        sb.append(this.LIZ);
        sb.append(", preloadCount=");
        sb.append(this.LIZIZ);
        sb.append(", preloadAtOnce=");
        sb.append(this.LIZJ);
        sb.append(", preloadTabs=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZ;
    }

    public C781640Ued() {
        this(null, -1, Boolean.FALSE, null);
    }

    public C781640Ued(Integer num, Integer num2, Boolean bool, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = bool;
        this.LIZLLL = list;
    }
}
