package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01du, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422701du {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("ratio")
    public final Map<Integer, Integer> LIZIZ;

    @SerializedName("threshold")
    public int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C422701du)) {
            return false;
        }
        C422701du c422701du = (C422701du) obj;
        return this.LIZ == c422701du.LIZ && Intrinsics.areEqual(this.LIZIZ, c422701du.LIZIZ) && this.LIZJ == c422701du.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<Integer, Integer> map = this.LIZIZ;
        return ((i + (map == null ? 0 : map.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedWarnBackChooseBestVideoConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", ratio=");
        sb.append(this.LIZIZ);
        sb.append(", threshold=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final Map<Integer, Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C422701du() {
        this(0, MapsKt__MapsKt.mapOf(TuplesKt.to(1, 0), TuplesKt.to(2, 50), TuplesKt.to(3, 50)), 1);
    }

    public C422701du(int i, Map<Integer, Integer> map, int i2) {
        this.LIZ = i;
        this.LIZIZ = map;
        this.LIZJ = i2;
    }
}
