package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.InStoreCoupon;
import com.ss.android.ugc.aweme.poi.model.InStoreCouponMerchantUserInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CFR, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CFR {

    @SerializedName(Scene.SCENE_SERVICE)
    public final Integer LIZ;

    @SerializedName("followUid")
    public final String LIZIZ;

    @SerializedName("merchantId")
    public final String LIZJ;

    @SerializedName("playId")
    public final String LIZLLL;

    @SerializedName("materialId")
    public final String LJ;

    @SerializedName("lifeScanLogExtra")
    public final String LJFF;

    @SerializedName("extraInfo")
    public final String LJI;

    @SerializedName("benefitInfoList")
    public final List<InStoreCoupon> LJII;

    @SerializedName("merchantInfo")
    public final InStoreCouponMerchantUserInfo LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1CFR)) {
            return false;
        }
        C1CFR c1cfr = (C1CFR) obj;
        return Intrinsics.areEqual(this.LIZ, c1cfr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1cfr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1cfr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1cfr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1cfr.LJ) && Intrinsics.areEqual(this.LJFF, c1cfr.LJFF) && Intrinsics.areEqual(this.LJI, c1cfr.LJI) && Intrinsics.areEqual(this.LJII, c1cfr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1cfr.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        List<InStoreCoupon> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        InStoreCouponMerchantUserInfo inStoreCouponMerchantUserInfo = this.LJIIIIZZ;
        return iHashCode8 + (inStoreCouponMerchantUserInfo != null ? inStoreCouponMerchantUserInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OfflineHybridCouponData(scene=");
        sb.append(this.LIZ);
        sb.append(", followUid=");
        sb.append(this.LIZIZ);
        sb.append(", merChantId=");
        sb.append(this.LIZJ);
        sb.append(", playId=");
        sb.append(this.LIZLLL);
        sb.append(", materialId=");
        sb.append(this.LJ);
        sb.append(", lifeScanExtra=");
        sb.append(this.LJFF);
        sb.append(", extraInfo=");
        sb.append(this.LJI);
        sb.append(", benefitInfoList=");
        sb.append(this.LJII);
        sb.append(", merChantInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1CFR() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1CFR(Integer num, String str, String str2, String str3, String str4, String str5, String str6, List<InStoreCoupon> list, InStoreCouponMerchantUserInfo inStoreCouponMerchantUserInfo) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = list;
        this.LJIIIIZZ = inStoreCouponMerchantUserInfo;
    }
}
