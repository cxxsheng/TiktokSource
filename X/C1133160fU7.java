package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fU7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133160fU7 {

    @SerializedName("countdown_seconds")
    public final Integer LIZ;

    @SerializedName("start_time")
    public final Integer LIZIZ;

    @SerializedName("frequency_control")
    public final C1126490fJM LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133160fU7)) {
            return false;
        }
        C1133160fU7 c1133160fU7 = (C1133160fU7) obj;
        return Intrinsics.areEqual(this.LIZ, c1133160fU7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1133160fU7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1133160fU7.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        C1126490fJM c1126490fJM = this.LIZJ;
        return iHashCode2 + (c1126490fJM != null ? c1126490fJM.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Countdown(countdownSeconds=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", frequencyControl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1133160fU7() {
        this(null, null, null);
    }

    public C1133160fU7(Integer num, Integer num2, C1126490fJM c1126490fJM) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = c1126490fJM;
    }
}
