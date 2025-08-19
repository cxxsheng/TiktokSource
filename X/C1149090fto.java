package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149090fto {

    @SerializedName("amount")
    public final int LIZ;

    @SerializedName("amount_type")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    @SerializedName("aggr_info")
    public final C412390FzW LIZLLL;

    @SerializedName("hide_toast")
    public final boolean LJ;

    @SerializedName("cool_down_time")
    public final int LJFF;

    @SerializedName("error_toast")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1149090fto)) {
            return false;
        }
        C1149090fto c1149090fto = (C1149090fto) obj;
        return this.LIZ == c1149090fto.LIZ && Intrinsics.areEqual(this.LIZIZ, c1149090fto.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1149090fto.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1149090fto.LIZLLL) && this.LJ == c1149090fto.LJ && this.LJFF == c1149090fto.LJFF && Intrinsics.areEqual(this.LJI, c1149090fto.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C412390FzW c412390FzW = this.LIZLLL;
        int iHashCode3 = (((((iHashCode2 + (c412390FzW == null ? 0 : c412390FzW.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + this.LJFF) * 31;
        String str3 = this.LJI;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitationAdOneMoreData(amount=");
        sb.append(this.LIZ);
        sb.append(", amountType=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", aggrInfo=");
        sb.append(this.LIZLLL);
        sb.append(", hideToast=");
        sb.append(this.LJ);
        sb.append(", coolDownTime=");
        sb.append(this.LJFF);
        sb.append(", errorToast=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C412390FzW LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LJ;
    }

    public C1149090fto() {
        this(0, null, null, null, false, -1, null);
    }

    public C1149090fto(int i, String str, String str2, C412390FzW c412390FzW, boolean z, int i2, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c412390FzW;
        this.LJ = z;
        this.LJFF = i2;
        this.LJI = str3;
    }
}
