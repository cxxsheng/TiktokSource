package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GAS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GAS {

    @SerializedName("data")
    public C0GGN LIZ;

    @SerializedName("err_no")
    public int LIZIZ;

    @SerializedName("err_tips")
    public String LIZJ;

    @SerializedName("status_code")
    public int LIZLLL;

    @SerializedName("message")
    public String LJ;

    @SerializedName("prompts")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GAS)) {
            return false;
        }
        C0GAS c0gas = (C0GAS) obj;
        return Intrinsics.areEqual(this.LIZ, c0gas.LIZ) && this.LIZIZ == c0gas.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0gas.LIZJ) && this.LIZLLL == c0gas.LIZLLL && Intrinsics.areEqual(this.LJ, c0gas.LJ) && Intrinsics.areEqual(this.LJFF, c0gas.LJFF);
    }

    public final int hashCode() {
        C0GGN c0ggn = this.LIZ;
        int iHashCode = (((c0ggn == null ? 0 : c0ggn.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OriginalTaskDoneResponse(data=");
        sb.append(this.LIZ);
        sb.append(", errNo=");
        sb.append(this.LIZIZ);
        sb.append(", errTips=");
        sb.append(this.LIZJ);
        sb.append(", statusCode=");
        sb.append(this.LIZLLL);
        sb.append(", message=");
        sb.append(this.LJ);
        sb.append(", prompts=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0GAS() {
        this(null, 0, null, 0, null, null);
    }

    public C0GAS(C0GGN c0ggn, int i, String str, int i2, String str2, String str3) {
        this.LIZ = c0ggn;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = i2;
        this.LJ = str2;
        this.LJFF = str3;
    }
}
