package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LRT, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LRT {

    @SerializedName("no_click_fc_config")
    public final C0LR2 LIZ;

    @SerializedName("natural_day_count_fc_config")
    public final C0LRU LIZIZ;

    @SerializedName("max_count_min_interval_fc_config")
    public final C0LR3 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LRT)) {
            return false;
        }
        C0LRT c0lrt = (C0LRT) obj;
        return Intrinsics.areEqual(this.LIZ, c0lrt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0lrt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0lrt.LIZJ);
    }

    public final int hashCode() {
        C0LR2 c0lr2 = this.LIZ;
        int iHashCode = (c0lr2 == null ? 0 : c0lr2.hashCode()) * 31;
        C0LRU c0lru = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c0lru == null ? 0 : c0lru.hashCode())) * 31;
        C0LR3 c0lr3 = this.LIZJ;
        return iHashCode2 + (c0lr3 != null ? c0lr3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WrapperFreqCtrlConfig(noClickFc=");
        sb.append(this.LIZ);
        sb.append(", naturalDayCountFc=");
        sb.append(this.LIZIZ);
        sb.append(", maxCountMinIntervalFc=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0LR3 LIZ() {
        return this.LIZJ;
    }

    public final C0LRU LIZIZ() {
        return this.LIZIZ;
    }

    public final C0LR2 LIZJ() {
        return this.LIZ;
    }

    public C0LRT() {
        this(null, null, null);
    }

    public C0LRT(C0LR2 c0lr2, C0LRU c0lru, C0LR3 c0lr3) {
        this.LIZ = c0lr2;
        this.LIZIZ = c0lru;
        this.LIZJ = c0lr3;
    }
}
