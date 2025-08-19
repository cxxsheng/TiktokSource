package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ksV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340480ksV {

    @SerializedName("frame_count")
    public int LIZ;

    @SerializedName("duration")
    public int LIZIZ;

    @SerializedName("anchor_text")
    public String LIZJ;

    @SerializedName("friend_use_count")
    public int LIZLLL;

    @SerializedName("user_count")
    public int LJ;

    @SerializedName("ctr")
    public double LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1340480ksV)) {
            return false;
        }
        C1340480ksV c1340480ksV = (C1340480ksV) obj;
        return this.LIZ == c1340480ksV.LIZ && this.LIZIZ == c1340480ksV.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1340480ksV.LIZJ) && this.LIZLLL == c1340480ksV.LIZLLL && this.LJ == c1340480ksV.LJ && Double.compare(this.LJFF, c1340480ksV.LJFF) == 0;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJFF);
        return iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolsDoubleLineInfo(frameCount=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", anchorText=");
        sb.append(this.LIZJ);
        sb.append(", friendUseCount=");
        sb.append(this.LIZLLL);
        sb.append(", userCount=");
        sb.append(this.LJ);
        sb.append(", ctr=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJ;
    }

    public C1340480ksV() {
        this(-1, -1, "", -1, -1, -1.0d);
    }

    public C1340480ksV(int i, int i2, String str, int i3, int i4, double d) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = d;
    }
}
