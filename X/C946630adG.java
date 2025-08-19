package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0adG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C946630adG {

    @SerializedName("store_id")
    public String LIZ;

    @SerializedName("product_id")
    public String LIZIZ;

    @SerializedName("receive_address_id")
    public String LIZJ;

    @SerializedName("address_type")
    public Integer LIZLLL;

    @SerializedName("address_strategy_type")
    public String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C946630adG)) {
            return false;
        }
        C946630adG c946630adG = (C946630adG) obj;
        return Intrinsics.areEqual(this.LIZ, c946630adG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c946630adG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c946630adG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c946630adG.LIZLLL) && Intrinsics.areEqual(this.LJ, c946630adG.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HourArrivedVideoInfoStruct(storeId=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(", receiveAddressId=");
        sb.append(this.LIZJ);
        sb.append(", addressType=");
        sb.append(this.LIZLLL);
        sb.append(", addressStrategyType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public C946630adG() {
        this("", "", null, null, null);
    }

    public C946630adG(String str, String str2, String str3, Integer num, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
        this.LJ = str4;
    }
}
