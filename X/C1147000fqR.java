package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147000fqR {

    @SerializedName("toast")
    public final String LIZ;

    @SerializedName("amount")
    public final long LIZIZ;

    @SerializedName("amount_type")
    public final String LIZJ;

    @SerializedName("button_text")
    public final String LIZLLL;

    @SerializedName("schema")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1147000fqR)) {
            return false;
        }
        C1147000fqR c1147000fqR = (C1147000fqR) obj;
        return Intrinsics.areEqual(this.LIZ, c1147000fqR.LIZ) && this.LIZIZ == c1147000fqR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1147000fqR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1147000fqR.LIZLLL) && Intrinsics.areEqual(this.LJ, c1147000fqR.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolTaskData(toast=");
        sb.append(this.LIZ);
        sb.append(", amount=");
        sb.append(this.LIZIZ);
        sb.append(", amountType=");
        sb.append(this.LIZJ);
        sb.append(", buttonText=");
        sb.append(this.LIZLLL);
        sb.append(", schema=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1147000fqR(String str, long j, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
