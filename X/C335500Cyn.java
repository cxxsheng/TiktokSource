package X;

import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335500Cyn {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("promotion_id")
    public final String LIZIZ;

    @SerializedName("promotion_v3")
    public final PackParsedDTO LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C335500Cyn)) {
            return false;
        }
        C335500Cyn c335500Cyn = (C335500Cyn) obj;
        return Intrinsics.areEqual(this.LIZ, c335500Cyn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c335500Cyn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c335500Cyn.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PackParsedDTO packParsedDTO = this.LIZJ;
        return iHashCode2 + (packParsedDTO != null ? packParsedDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductItem(productId=");
        sb.append(this.LIZ);
        sb.append(", promotionId=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PackParsedDTO LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C335500Cyn() {
        this(null, null, null);
    }

    public C335500Cyn(String str, String str2, PackParsedDTO packParsedDTO) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = packParsedDTO;
    }
}
