package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126580fJV {

    @SerializedName("delay_show_seconds")
    public final long LIZ;

    @SerializedName("frequency_daily")
    public final int LIZIZ;

    @SerializedName("bubble")
    public final C1125860fIL LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1126580fJV)) {
            return false;
        }
        C1126580fJV c1126580fJV = (C1126580fJV) obj;
        return this.LIZ == c1126580fJV.LIZ && this.LIZIZ == c1126580fJV.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1126580fJV.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31;
        C1125860fIL c1125860fIL = this.LIZJ;
        return i + (c1125860fIL == null ? 0 : c1125860fIL.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigBonusRecord(delayShowSeconds=");
        sb.append(this.LIZ);
        sb.append(", frequencyDaily=");
        sb.append(this.LIZIZ);
        sb.append(", bigBonusBubble=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1125860fIL LIZ() {
        return this.LIZJ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1126580fJV() {
        this(0L, 1, null);
    }

    public C1126580fJV(long j, int i, C1125860fIL c1125860fIL) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = c1125860fIL;
    }
}
