package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vaf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804660Vaf {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("scope")
    public final Integer LIZIZ;

    @SerializedName("denyKeys")
    public final Set<String> LIZJ;

    @SerializedName("allowApis")
    public final List<C635402Td> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C804660Vaf)) {
            return false;
        }
        C804660Vaf c804660Vaf = (C804660Vaf) obj;
        return Intrinsics.areEqual(this.LIZ, c804660Vaf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c804660Vaf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c804660Vaf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c804660Vaf.LIZLLL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Set<String> set = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (set == null ? 0 : set.hashCode())) * 31;
        List<C635402Td> list = this.LIZLLL;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeaderParamConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", scope=");
        sb.append(this.LIZIZ);
        sb.append(", denyKeys=");
        sb.append(this.LIZJ);
        sb.append(", allowApis=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C635402Td> LIZ() {
        return this.LIZLLL;
    }

    public final Set<String> LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZIZ;
    }

    public C804660Vaf() {
        this(Boolean.FALSE, null, SetsKt__SetsKt.emptySet(), null);
    }

    public C804660Vaf(Boolean bool, Integer num, Set<String> set, List<C635402Td> list) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = set;
        this.LIZLLL = list;
    }
}
