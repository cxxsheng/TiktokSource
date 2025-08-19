package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307631FEg {

    @SerializedName("repeat_count")
    public final Integer LIZ;

    @SerializedName("exit_mode")
    public final Integer LIZIZ;

    @SerializedName("exit_min_duration")
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2307631FEg)) {
            return false;
        }
        C2307631FEg c2307631FEg = (C2307631FEg) obj;
        return Intrinsics.areEqual(this.LIZ, c2307631FEg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2307631FEg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2307631FEg.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        return iHashCode2 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabLottiePlayConfig(repeatCount=");
        sb.append(this.LIZ);
        sb.append(", exitMode=");
        sb.append(this.LIZIZ);
        sb.append(", exitMinDuration=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C2307631FEg() {
        this(null, null, null);
    }

    public C2307631FEg(Integer num, Integer num2, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
    }
}
