package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NiJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605560NiJ {

    @SerializedName("vertical_img_url")
    public final String LIZ;

    @SerializedName("img_url")
    public final String LIZIZ;

    @SerializedName("sku_id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C605560NiJ)) {
            return false;
        }
        C605560NiJ c605560NiJ = (C605560NiJ) obj;
        return Intrinsics.areEqual(this.LIZ, c605560NiJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c605560NiJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c605560NiJ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SKUItem(verticalImgUrl=");
        sb.append(this.LIZ);
        sb.append(", imgUrl=");
        sb.append(this.LIZIZ);
        sb.append(", skuId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C605560NiJ() {
        this(null, null, null);
    }

    public C605560NiJ(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
