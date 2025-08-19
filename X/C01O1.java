package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01O1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01O1 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("block_model")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01O1)) {
            return false;
        }
        C01O1 c01o1 = (C01O1) obj;
        return this.LIZ == c01o1.LIZ && Intrinsics.areEqual(this.LIZIZ, c01o1.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScreenAdaptUseWindowMetricsConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", blockModelList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C01O1() {
        this(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public C01O1(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
