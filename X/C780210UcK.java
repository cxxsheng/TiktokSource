package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780210UcK {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("interval")
    public final int LIZIZ;

    @SerializedName("threads")
    public final String LIZJ;

    @SerializedName("threadSamplingRate")
    public final float LIZLLL;

    @SerializedName("minInterval")
    public final int LJ;

    @SerializedName("samplingRate")
    public final float LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780210UcK)) {
            return false;
        }
        C780210UcK c780210UcK = (C780210UcK) obj;
        return this.LIZ == c780210UcK.LIZ && this.LIZIZ == c780210UcK.LIZIZ && Intrinsics.areEqual(this.LIZJ, c780210UcK.LIZJ) && Float.compare(this.LIZLLL, c780210UcK.LIZLLL) == 0 && this.LJ == c780210UcK.LJ && Float.compare(this.LJFF, c780210UcK.LJFF) == 0;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return ((((((i + (str == null ? 0 : str.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ) * 31) + Float.floatToIntBits(this.LJFF);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadReportConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", intervalTime=");
        sb.append(this.LIZIZ);
        sb.append(", threads=");
        sb.append(this.LIZJ);
        sb.append(", threadSamplingRate=");
        sb.append(this.LIZLLL);
        sb.append(", minIntervalTime=");
        sb.append(this.LJ);
        sb.append(", samplingRate=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final float LIZLLL() {
        return this.LJFF;
    }

    public final float LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C780210UcK() {
        this(false, 60, null, 0.0f, 5, 1.0f);
    }

    public C780210UcK(boolean z, int i, String str, float f, int i2, float f2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = f;
        this.LJ = i2;
        this.LJFF = f2;
    }
}
