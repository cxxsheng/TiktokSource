package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384940m2D {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    @SerializedName("id")
    public final String LIZJ;

    @SerializedName("status")
    public final String LIZLLL;

    @SerializedName("keyword")
    public final String LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJFF;

    @SerializedName("sec_uid")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1384940m2D)) {
            return false;
        }
        C1384940m2D c1384940m2D = (C1384940m2D) obj;
        return Intrinsics.areEqual(this.LIZ, c1384940m2D.LIZ) && this.LIZIZ == c1384940m2D.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1384940m2D.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1384940m2D.LIZLLL) && Intrinsics.areEqual(this.LJ, c1384940m2D.LJ) && Intrinsics.areEqual(this.LJFF, c1384940m2D.LJFF) && Intrinsics.areEqual(this.LJI, c1384940m2D.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnMentionResponse(name=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", status=");
        sb.append(this.LIZLLL);
        sb.append(", keyword=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(", uid=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJI;
    }

    public C1384940m2D() {
        this(null, 0, null, "success", null, null, null);
    }

    public C1384940m2D(String str, int i, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
