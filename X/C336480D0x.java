package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336480D0x {

    @SerializedName("sku_schema")
    public final String LIZ;

    @SerializedName("ultimate_buy_schema")
    public final String LIZIZ;

    @SerializedName("ultimate_params_from_sku")
    public final List<C02UQ> LIZJ;

    @SerializedName("order_schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C336480D0x)) {
            return false;
        }
        C336480D0x c336480D0x = (C336480D0x) obj;
        return Intrinsics.areEqual(this.LIZ, c336480D0x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c336480D0x.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c336480D0x.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c336480D0x.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<C02UQ> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemaUnion(skuSchema=");
        sb.append(this.LIZ);
        sb.append(", ultimateBuySchema=");
        sb.append(this.LIZIZ);
        sb.append(", ultimateUpdateParams=");
        sb.append(this.LIZJ);
        sb.append(", orderSchema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final List<C02UQ> LIZLLL() {
        return this.LIZJ;
    }

    public C336480D0x() {
        this(null, null, null, null);
    }

    public C336480D0x(String str, String str2, List<C02UQ> list, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = str3;
    }
}
