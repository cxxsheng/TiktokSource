package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QB {

    @SerializedName("enable_v2")
    public final Integer LIZ;

    @SerializedName("check_enable")
    public final Integer LIZIZ;

    @SerializedName("ignore_keys")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01QB)) {
            return false;
        }
        C01QB c01qb = (C01QB) obj;
        return Intrinsics.areEqual(this.LIZ, c01qb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01qb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01qb.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2PreHomepageApiConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", checkEnable=");
        sb.append(this.LIZIZ);
        sb.append(", ignoreKeys=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C01QB() {
        this(0, 0, CollectionsKt__CollectionsKt.emptyList());
    }

    public C01QB(Integer num, Integer num2, List<String> list) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = list;
    }
}
