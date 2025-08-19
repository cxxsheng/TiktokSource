package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20201213uJ {

    @SerializedName("item_id")
    public String LIZ;

    @SerializedName("potential_risk_level")
    public int LIZIZ;

    @SerializedName("dy_q")
    public int LIZJ;

    @SerializedName("tag")
    public int LIZLLL;

    @SerializedName("authentication_token")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20201213uJ)) {
            return false;
        }
        C20201213uJ c20201213uJ = (C20201213uJ) obj;
        return Intrinsics.areEqual(this.LIZ, c20201213uJ.LIZ) && this.LIZIZ == c20201213uJ.LIZIZ && this.LIZJ == c20201213uJ.LIZJ && this.LIZLLL == c20201213uJ.LIZLLL && Intrinsics.areEqual(this.LJ, c20201213uJ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMVideoSafetyCheckRequest(aid=");
        sb.append(this.LIZ);
        sb.append(", riskLevel=");
        sb.append(this.LIZIZ);
        sb.append(", dyQ=");
        sb.append(this.LIZJ);
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(", authenticationToken=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20201213uJ() {
        this(null, 0, 0, 0, null);
    }

    public C20201213uJ(String str, int i, int i2, int i3, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str2;
    }
}
