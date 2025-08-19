package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0upW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723030upW {

    @SerializedName("daily_activity_goods_card")
    public final String LIZ;

    @SerializedName("shop_coupon_card")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1723030upW) {
            return CheckNpe.checkEqual(((C1723030upW) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EcShopCardMsgBlockSettingInfo:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1723030upW() {
        this(ProfileManager.VERSION, ProfileManager.VERSION);
    }

    public C1723030upW(String dailyActivityGoodsCard, String shopCouponCard) {
        Intrinsics.checkNotNullParameter(dailyActivityGoodsCard, "dailyActivityGoodsCard");
        Intrinsics.checkNotNullParameter(shopCouponCard, "shopCouponCard");
        this.LIZ = dailyActivityGoodsCard;
        this.LIZIZ = shopCouponCard;
    }
}
