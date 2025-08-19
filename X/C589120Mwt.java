package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589120Mwt {

    @SerializedName("item_type")
    public Integer LIZ;

    @SerializedName("load_num")
    public Integer LIZIZ;

    @SerializedName("lynx_schema")
    public String LIZJ;

    @SerializedName("schema_name")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C589120Mwt)) {
            return false;
        }
        C589120Mwt c589120Mwt = (C589120Mwt) obj;
        return Intrinsics.areEqual(this.LIZ, c589120Mwt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c589120Mwt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c589120Mwt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c589120Mwt.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreCreateLynxConfig(itemType=");
        sb.append(this.LIZ);
        sb.append(", loadNum=");
        sb.append(this.LIZIZ);
        sb.append(", lynxSchema=");
        sb.append(this.LIZJ);
        sb.append(", schemaName=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C589120Mwt() {
        this(null, null, null, null);
    }

    public C589120Mwt(Integer num, Integer num2, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
