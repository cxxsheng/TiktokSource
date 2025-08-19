package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DD0, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DD0 {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("images")
    public final List<ECUrlModel> LIZJ;

    @SerializedName("show_sku_id")
    public final Long LIZLLL;

    @SerializedName("status")
    public final Integer LJ;

    @SerializedName("sold_out")
    public final Boolean LJFF;

    @SerializedName("promotion_id")
    public final Long LJI;

    @SerializedName("promotion_source")
    public final Integer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DD0)) {
            return false;
        }
        C0DD0 c0dd0 = (C0DD0) obj;
        return Intrinsics.areEqual(this.LIZ, c0dd0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dd0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dd0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dd0.LIZLLL) && Intrinsics.areEqual(this.LJ, c0dd0.LJ) && Intrinsics.areEqual(this.LJFF, c0dd0.LJFF) && Intrinsics.areEqual(this.LJI, c0dd0.LJI) && Intrinsics.areEqual(this.LJII, c0dd0.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<ECUrlModel> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num2 = this.LJII;
        return iHashCode7 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseInfo(productId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", images=");
        sb.append(this.LIZJ);
        sb.append(", showSkuId=");
        sb.append(this.LIZLLL);
        sb.append(", status=");
        sb.append(this.LJ);
        sb.append(", soldOut=");
        sb.append(this.LJFF);
        sb.append(", promotionId=");
        sb.append(this.LJI);
        sb.append(", promotionSource=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECUrlModel> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final Long LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C0DD0() {
        this(null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0DD0(String str, String str2, List<? extends ECUrlModel> list, Long l, Integer num, Boolean bool, Long l2, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
        this.LIZLLL = l;
        this.LJ = num;
        this.LJFF = bool;
        this.LJI = l2;
        this.LJII = num2;
    }
}
