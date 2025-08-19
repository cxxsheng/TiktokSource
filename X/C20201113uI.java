package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20201113uI {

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

    @SerializedName("author_id")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20201113uI)) {
            return false;
        }
        C20201113uI c20201113uI = (C20201113uI) obj;
        return Intrinsics.areEqual(this.LIZ, c20201113uI.LIZ) && this.LIZIZ == c20201113uI.LIZIZ && this.LIZJ == c20201113uI.LIZJ && this.LIZLLL == c20201113uI.LIZLLL && Intrinsics.areEqual(this.LJ, c20201113uI.LJ) && Intrinsics.areEqual(this.LJFF, c20201113uI.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSafetyCheckRequest(aid=");
        sb.append(this.LIZ);
        sb.append(", riskLevel=");
        sb.append(this.LIZIZ);
        sb.append(", dyQ=");
        sb.append(this.LIZJ);
        sb.append(", tag=");
        sb.append(this.LIZLLL);
        sb.append(", authenticationToken=");
        sb.append(this.LJ);
        sb.append(", author_id=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C20201113uI() {
        this(null, 0, 0, 0, null, null);
    }

    public C20201113uI(String str, int i, int i2, int i3, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
