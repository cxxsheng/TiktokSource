package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.125y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197423125y {

    @SerializedName("stutterRatio")
    public final Float LIZ;

    @SerializedName("bitRate")
    public final Float LIZIZ;

    @SerializedName("hasGoBack")
    public final boolean LIZJ;

    @SerializedName("networkLevel")
    public final Integer LIZLLL;

    @SerializedName("rtt")
    public final Integer LJ;

    @SerializedName("lossRate")
    public final float LJFF;

    @SerializedName("decodeFps")
    public final int LJI;

    @SerializedName("renderFps")
    public final int LJII;

    @SerializedName("rx_cellular_KBitrate")
    public final int LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C197423125y)) {
            return false;
        }
        C197423125y c197423125y = (C197423125y) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c197423125y.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c197423125y.LIZIZ) && this.LIZJ == c197423125y.LIZJ && Intrinsics.areEqual(this.LIZLLL, c197423125y.LIZLLL) && Intrinsics.areEqual(this.LJ, c197423125y.LJ) && Float.compare(this.LJFF, c197423125y.LJFF) == 0 && this.LJI == c197423125y.LJI && this.LJII == c197423125y.LJII && this.LJIIIIZZ == c197423125y.LJIIIIZZ;
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        return ((((((((iHashCode3 + (num2 != null ? num2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PerformanceDetectData(stutterRatio=");
        sb.append(this.LIZ);
        sb.append(", bitRate=");
        sb.append(this.LIZIZ);
        sb.append(", hasGoBack=");
        sb.append(this.LIZJ);
        sb.append(", networkLevel=");
        sb.append(this.LIZLLL);
        sb.append(", rtt=");
        sb.append(this.LJ);
        sb.append(", lossRate=");
        sb.append(this.LJFF);
        sb.append(", decodeFps=");
        sb.append(this.LJI);
        sb.append(", renderFps=");
        sb.append(this.LJII);
        sb.append(", rxCellularKBit=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Float LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final float LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final Integer LJI() {
        return this.LJ;
    }

    public final int LJII() {
        return this.LJIIIIZZ;
    }

    public final Float LJIIIIZZ() {
        return this.LIZ;
    }

    public C197423125y(Float f, Float f2, boolean z, Integer num, Integer num2, float f3, int i, int i2, int i3) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = z;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = f3;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
    }
}
