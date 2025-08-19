package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CmJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327760CmJ {

    @SerializedName("status")
    public final String LIZ;

    @SerializedName("action_type")
    public final String LIZIZ;

    @SerializedName("shop_id")
    public final String LIZJ;

    @SerializedName("store_id")
    public final String LIZLLL;

    @SerializedName("cart_list")
    public List<C327750CmI> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C327760CmJ)) {
            return false;
        }
        C327760CmJ c327760CmJ = (C327760CmJ) obj;
        return Intrinsics.areEqual(this.LIZ, c327760CmJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c327760CmJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c327760CmJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c327760CmJ.LIZLLL) && Intrinsics.areEqual(this.LJ, c327760CmJ.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<C327750CmI> list = this.LJ;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateShopCartListResponse(status=");
        sb.append(this.LIZ);
        sb.append(", actionType=");
        sb.append(this.LIZIZ);
        sb.append(", shopId=");
        sb.append(this.LIZJ);
        sb.append(", storeId=");
        sb.append(this.LIZLLL);
        sb.append(", cartList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C327750CmI> LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C327760CmJ() {
        this(null, null, null, null, null);
    }

    public C327760CmJ(String str, String str2, String str3, String str4, List<C327750CmI> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = list;
    }
}
