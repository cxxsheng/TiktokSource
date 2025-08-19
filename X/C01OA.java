package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OA {

    @SerializedName("algo_status_code")
    public final Integer LIZ;

    @SerializedName("algo_status_message")
    public final String LIZIZ;

    @SerializedName("data")
    public final C365801Nl LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C01OB LIZLLL;

    @SerializedName("message")
    public final String LJ;

    @SerializedName("rpc_gateway_status_code")
    public final Integer LJFF;

    @SerializedName("rpc_gateway_status_message")
    public final String LJI;

    @SerializedName("status_code")
    public final Integer LJII;

    @SerializedName("status_msg")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OA)) {
            return false;
        }
        C01OA c01oa = (C01OA) obj;
        return Intrinsics.areEqual(this.LIZ, c01oa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01oa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01oa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01oa.LIZLLL) && Intrinsics.areEqual(this.LJ, c01oa.LJ) && Intrinsics.areEqual(this.LJFF, c01oa.LJFF) && Intrinsics.areEqual(this.LJI, c01oa.LJI) && Intrinsics.areEqual(this.LJII, c01oa.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c01oa.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C365801Nl c365801Nl = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c365801Nl == null ? 0 : c365801Nl.hashCode())) * 31;
        C01OB c01ob = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c01ob == null ? 0 : c01ob.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str4 = this.LJIIIIZZ;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplitTextResp(algo_status_code=");
        sb.append(this.LIZ);
        sb.append(", algo_status_message=");
        sb.append((Object) this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(", message=");
        sb.append((Object) this.LJ);
        sb.append(", rpc_gateway_status_code=");
        sb.append(this.LJFF);
        sb.append(", rpc_gateway_status_message=");
        sb.append((Object) this.LJI);
        sb.append(", status_code=");
        sb.append(this.LJII);
        sb.append(", status_msg=");
        sb.append((Object) this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C365801Nl LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public C01OA(Integer num, String str, C365801Nl c365801Nl, C01OB c01ob, String str2, Integer num2, String str3, Integer num3, String str4) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c365801Nl;
        this.LIZLLL = c01ob;
        this.LJ = str2;
        this.LJFF = num2;
        this.LJI = str3;
        this.LJII = num3;
        this.LJIIIIZZ = str4;
    }
}
