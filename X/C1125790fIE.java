package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125790fIE {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("data")
    public final C1126590fJW LIZIZ;

    @SerializedName("err_tips")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125790fIE)) {
            return false;
        }
        C1125790fIE c1125790fIE = (C1125790fIE) obj;
        return this.LIZ == c1125790fIE.LIZ && Intrinsics.areEqual(this.LIZIZ, c1125790fIE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1125790fIE.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1126590fJW c1126590fJW = this.LIZIZ;
        int iHashCode = (i + (c1126590fJW == null ? 0 : c1126590fJW.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinBigAwardTaskResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(", prompts=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1126590fJW LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1125790fIE() {
        this(0, null, null);
    }

    public C1125790fIE(int i, C1126590fJW c1126590fJW, String str) {
        this.LIZ = i;
        this.LIZIZ = c1126590fJW;
        this.LIZJ = str;
    }
}
