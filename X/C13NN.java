package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13NN, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NN {

    @SerializedName("pred_weight")
    public final float LIZ;

    @SerializedName("rec_weight")
    public final float LIZIZ;

    @SerializedName("resolution_weight")
    public final float LIZJ;

    @SerializedName("enable")
    public final int LIZLLL;

    @SerializedName("range")
    public final float[] LJ;

    @SerializedName("threshold")
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13NN)) {
            return false;
        }
        C13NN c13nn = (C13NN) obj;
        return Float.compare(this.LIZ, c13nn.LIZ) == 0 && Float.compare(this.LIZIZ, c13nn.LIZIZ) == 0 && Float.compare(this.LIZJ, c13nn.LIZJ) == 0 && this.LIZLLL == c13nn.LIZLLL && Intrinsics.areEqual(this.LJ, c13nn.LJ) && this.LJFF == c13nn.LJFF;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31;
        float[] fArr = this.LJ;
        return ((iFloatToIntBits + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecodeComplexityConfig(predWeight=");
        sb.append(this.LIZ);
        sb.append(", recWeight=");
        sb.append(this.LIZIZ);
        sb.append(", resolutionWeight=");
        sb.append(this.LIZJ);
        sb.append(", enable=");
        sb.append(this.LIZLLL);
        sb.append(", range=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(", threshold=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ() {
        return this.LIZ;
    }

    public final float[] LIZIZ() {
        return this.LJ;
    }

    public final float LIZJ() {
        return this.LIZIZ;
    }

    public final float LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        if (this.LIZLLL == 1) {
            return true;
        }
        return false;
    }

    public C13NN() {
        this(0.0f, 0.0f, 0.0f, 0, null, 2000000);
    }

    public C13NN(float f, float f2, float f3, int i, float[] fArr, int i2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = i;
        this.LJ = fArr;
        this.LJFF = i2;
    }
}
