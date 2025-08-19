package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120910fAM {

    @SerializedName("start_time")
    public long LIZ;

    @SerializedName("end_time")
    public long LIZIZ;

    @SerializedName("show_time")
    public int LIZJ;

    @SerializedName("bubble_text")
    public String LIZLLL;

    @SerializedName("version")
    public int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1120910fAM)) {
            return false;
        }
        C1120910fAM c1120910fAM = (C1120910fAM) obj;
        return this.LIZ == c1120910fAM.LIZ && this.LIZIZ == c1120910fAM.LIZIZ && this.LIZJ == c1120910fAM.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1120910fAM.LIZLLL) && this.LJ == c1120910fAM.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return ((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadTabBubbleConfig(startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(", showTime=");
        sb.append(this.LIZJ);
        sb.append(", bubbleText=");
        sb.append(this.LIZLLL);
        sb.append(", version=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C1120910fAM() {
        this(0L, 0L, 0, null, 0);
    }

    public C1120910fAM(long j, long j2, int i, String str, int i2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = i;
        this.LIZLLL = str;
        this.LJ = i2;
    }
}
