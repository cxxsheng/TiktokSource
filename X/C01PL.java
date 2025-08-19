package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PL {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("check_stage")
    public final Integer LIZIZ;

    @SerializedName("tab_white_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01PL)) {
            return false;
        }
        C01PL c01pl = (C01PL) obj;
        return this.LIZ == c01pl.LIZ && Intrinsics.areEqual(this.LIZIZ, c01pl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01pl.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        return ((i + (num == null ? 0 : num.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleInterceptorConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", checkStage=");
        sb.append(this.LIZIZ);
        sb.append(", tabWhiteList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C01PL() {
        this(false, null, CollectionsKt__CollectionsKt.emptyList());
    }

    public C01PL(boolean z, Integer num, List<String> tabWhiteList) {
        Intrinsics.checkNotNullParameter(tabWhiteList, "tabWhiteList");
        this.LIZ = z;
        this.LIZIZ = num;
        this.LIZJ = tabWhiteList;
    }
}
