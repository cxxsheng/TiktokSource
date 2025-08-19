package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844440xzL {

    @SerializedName("private_share_info")
    public final C1847420y49 LIZ;

    @SerializedName("group_share_info")
    public final C1844460xzN LIZIZ;

    @SerializedName("biz_status_code")
    public final Long LIZJ;

    @SerializedName("toast")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1844440xzL)) {
            return false;
        }
        C1844440xzL c1844440xzL = (C1844440xzL) obj;
        return Intrinsics.areEqual(this.LIZ, c1844440xzL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1844440xzL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1844440xzL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1844440xzL.LIZLLL);
    }

    public final int hashCode() {
        C1847420y49 c1847420y49 = this.LIZ;
        int iHashCode = (c1847420y49 == null ? 0 : c1847420y49.hashCode()) * 31;
        C1844460xzN c1844460xzN = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1844460xzN == null ? 0 : c1844460xzN.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveShareResponse(privateShareInfo=");
        sb.append(this.LIZ);
        sb.append(", groupShareInfo=");
        sb.append(this.LIZIZ);
        sb.append(", bizStatusCode=");
        sb.append(this.LIZJ);
        sb.append(", toast=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final C1844460xzN LIZIZ() {
        return this.LIZIZ;
    }

    public final C1847420y49 LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1844440xzL() {
        this(null, null, -1L, null);
    }

    public C1844440xzL(C1847420y49 c1847420y49, C1844460xzN c1844460xzN, Long l, String str) {
        this.LIZ = c1847420y49;
        this.LIZIZ = c1844460xzN;
        this.LIZJ = l;
        this.LIZLLL = str;
    }
}
