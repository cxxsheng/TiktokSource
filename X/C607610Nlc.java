package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nlc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C607610Nlc {

    @SerializedName("recommend_text")
    public String LIZ;

    @SerializedName("store_name")
    public String LIZIZ;

    @SerializedName("store_url")
    public String LIZJ;

    @SerializedName("store_product_count")
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C607610Nlc)) {
            return false;
        }
        C607610Nlc c607610Nlc = (C607610Nlc) obj;
        return Intrinsics.areEqual(this.LIZ, c607610Nlc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c607610Nlc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c607610Nlc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c607610Nlc.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowStoreEntranceDTO(recommendText=");
        sb.append(this.LIZ);
        sb.append(", storeName=");
        sb.append(this.LIZIZ);
        sb.append(", storeUrl=");
        sb.append(this.LIZJ);
        sb.append(", storeProductCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C607610Nlc() {
        this(null, null, null, null);
    }

    public C607610Nlc(String str, String str2, String str3, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = num;
    }
}
