package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C371601Pr {

    @SerializedName("perf_metric_duration")
    public final int LIZ;

    @SerializedName("shop_list")
    public final Map<String, Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C371601Pr)) {
            return false;
        }
        C371601Pr c371601Pr = (C371601Pr) obj;
        return this.LIZ == c371601Pr.LIZ && Intrinsics.areEqual(this.LIZIZ, c371601Pr.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, Integer> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopPreviewPerfConfig(perfMetricDuration=");
        sb.append(this.LIZ);
        sb.append(", shopList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C371601Pr() {
        this(0, null);
    }

    public C371601Pr(int i, Map<String, Integer> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
