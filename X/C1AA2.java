package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.c2recommend.experiment.FilterPolicy;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AA2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AA2 {

    @SerializedName("policy")
    public final int LIZ;

    @SerializedName("interval_times")
    public final Integer[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1AA2)) {
            return false;
        }
        C1AA2 c1aa2 = (C1AA2) obj;
        return this.LIZ == c1aa2.LIZ && Intrinsics.areEqual(this.LIZIZ, c1aa2.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Integer[] numArr = this.LIZIZ;
        return i + (numArr == null ? 0 : Arrays.hashCode(numArr));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterConfig(policy=");
        sb.append(this.LIZ);
        sb.append(", intervalTimes=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer[] LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C1AA2() {
        this(FilterPolicy.FILTER_POLICY_NONE.getPolicy(), null);
    }

    public C1AA2(int i, Integer[] numArr) {
        this.LIZ = i;
        this.LIZIZ = numArr;
    }
}
