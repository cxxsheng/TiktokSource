package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16PE, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16PE {

    @SerializedName("deliver")
    public final C16PD LIZ;

    @SerializedName("trip")
    public final C16PD LIZIZ;

    @SerializedName("general")
    public final C16PD LIZJ;

    @SerializedName("food")
    public final C16PD LIZLLL;

    @SerializedName("default")
    public final C16PD LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16PE)) {
            return false;
        }
        C16PE c16pe = (C16PE) obj;
        return Intrinsics.areEqual(this.LIZ, c16pe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16pe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16pe.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16pe.LIZLLL) && Intrinsics.areEqual(this.LJ, c16pe.LJ);
    }

    public final int hashCode() {
        C16PD c16pd = this.LIZ;
        int iHashCode = (c16pd == null ? 0 : c16pd.hashCode()) * 31;
        C16PD c16pd2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c16pd2 == null ? 0 : c16pd2.hashCode())) * 31;
        C16PD c16pd3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c16pd3 == null ? 0 : c16pd3.hashCode())) * 31;
        C16PD c16pd4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c16pd4 == null ? 0 : c16pd4.hashCode())) * 31;
        C16PD c16pd5 = this.LJ;
        return iHashCode4 + (c16pd5 != null ? c16pd5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WholeProcessOptStrategy(deliver=");
        sb.append(this.LIZ);
        sb.append(", trip=");
        sb.append(this.LIZIZ);
        sb.append(", general=");
        sb.append(this.LIZJ);
        sb.append(", food=");
        sb.append(this.LIZLLL);
        sb.append(", default=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C16PD LIZ() {
        return this.LJ;
    }

    public final C16PD LIZIZ() {
        return this.LIZ;
    }

    public final C16PD LIZJ() {
        return this.LIZLLL;
    }

    public final C16PD LIZLLL() {
        return this.LIZJ;
    }

    public final C16PD LJ() {
        return this.LIZIZ;
    }

    public C16PE() {
        this(null, null, null, null, null);
    }

    public C16PE(C16PD c16pd, C16PD c16pd2, C16PD c16pd3, C16PD c16pd4, C16PD c16pd5) {
        this.LIZ = c16pd;
        this.LIZIZ = c16pd2;
        this.LIZJ = c16pd3;
        this.LIZLLL = c16pd4;
        this.LJ = c16pd5;
    }
}
