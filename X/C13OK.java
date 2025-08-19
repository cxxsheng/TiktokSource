package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/* renamed from: X.13OK, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13OK implements InterfaceC20043313Ns {

    @SerializedName("param_a")
    public double LIZ;

    @SerializedName("param_b")
    public double LIZIZ;

    @SerializedName("param_c")
    public double LIZJ;

    @SerializedName("param_d")
    public double LIZLLL;

    @SerializedName("min_bitrate")
    public double LJ;

    @SerializedName("curve_name")
    public String LJFF = "none";

    @Override // X.InterfaceC20043313Ns
    public final String LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC20043313Ns
    public final double LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20043313Ns
    public final double LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20043313Ns
    public final double LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20043313Ns
    public final double LJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC20043313Ns
    public final double getMinBitrate() {
        return this.LJ;
    }

    public final int hashCode() {
        return Objects.hash(Double.valueOf(this.LIZ), Double.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Double.valueOf(this.LJ));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoBitrateSet{firstParam=");
        sb.append(this.LIZ);
        sb.append(", secondParam=");
        sb.append(this.LIZIZ);
        sb.append(", thirdParam=");
        sb.append(this.LIZJ);
        sb.append(", fourthParam=");
        sb.append(this.LIZLLL);
        sb.append(", minBitrate=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(String str) {
        this.LJFF = str;
    }

    public final void LJI(double d) {
        this.LIZ = d;
    }

    public final void LJII(double d) {
        this.LIZLLL = d;
    }

    public final void LJIIIIZZ(double d) {
        this.LJ = d;
    }

    public final void LJIIIZ(double d) {
        this.LIZIZ = d;
    }

    public final void LJIIJ(double d) {
        this.LIZJ = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C13OK.class != obj.getClass()) {
            return false;
        }
        C13OK c13ok = (C13OK) obj;
        if (Double.compare(c13ok.LIZ, this.LIZ) == 0 && Double.compare(c13ok.LIZIZ, this.LIZIZ) == 0 && Double.compare(c13ok.LIZJ, this.LIZJ) == 0 && Double.compare(c13ok.LIZLLL, this.LIZLLL) == 0 && Double.compare(c13ok.LJ, this.LJ) == 0) {
            return true;
        }
        return false;
    }
}
