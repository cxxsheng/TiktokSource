package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IAdsPaymentStatusUtilsService;
import com.ss.android.ugc.aweme.payment.experiment.SubscribeVideoSupportListenSetting;
import com.ss.android.ugc.aweme.payment.service.AdsPaymentStatusUtilsService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ApplyCouponStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.MarketingHint;
import com.ss.ugc.aweme.MarketingInfo;
import com.ss.ugc.aweme.SeriesStructV2;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692800u2l {
    public static final boolean LIZJ(Aweme aweme) {
        ContentChargeStruct contentChargeStruct;
        if (aweme != null && (contentChargeStruct = aweme.chargeInfo) != null) {
            return contentChargeStruct.isDeviceOver;
        }
        return false;
    }

    public static final boolean LJI(Aweme aweme) {
        SeriesStructV2 seriesStructV2;
        if (aweme != null && (seriesStructV2 = aweme.seriesInfo) != null && seriesStructV2.reCreationMatchedStartPlayInfo != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZ(Aweme aweme) {
        EntertainmentProductStruct entertainmentProductStruct;
        MarketingInfo marketingInfo;
        ApplyCouponStruct applyCouponStruct;
        if (aweme != null && (entertainmentProductStruct = aweme.entertainmentProductInfo) != null && (marketingInfo = entertainmentProductStruct.marketInfo) != null && (applyCouponStruct = marketingInfo.applyCoupon) != null) {
            return applyCouponStruct.canApplyCoupon;
        }
        return false;
    }

    public static final boolean LIZIZ(EntertainmentProductStruct entertainmentProductStruct) {
        MarketingHint marketingHint;
        String str;
        MarketingInfo marketingInfo = entertainmentProductStruct.marketInfo;
        if (marketingInfo != null && (marketingHint = marketingInfo.marketingHint) != null && (str = marketingHint.hintText) != null && !TextUtils.isEmpty(str)) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(Aweme aweme) {
        if (aweme == null || !C1693090u3E.LJII(aweme) || C1693080u3D.LJIIIZ(aweme) || C1693090u3E.LJIIIZ(aweme)) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(Aweme aweme) {
        Integer numValueOf;
        EntertainmentProductStruct entertainmentProductStruct;
        if (aweme != null && (entertainmentProductStruct = aweme.entertainmentProductInfo) != null) {
            numValueOf = Integer.valueOf(entertainmentProductStruct.hasRechargeCardBalance);
        } else {
            numValueOf = null;
        }
        return Intrinsics.areEqual((Object) numValueOf, (Object) 1);
    }

    public static final boolean LIZLLL(Aweme aweme) {
        if ((aweme == null || !C1693080u3D.LJIIL(aweme)) && !C1693080u3D.LIZJ(aweme)) {
            return true;
        }
        IAdsPaymentStatusUtilsService iAdsPaymentStatusUtilsServiceLIZ = AdsPaymentStatusUtilsService.LIZ();
        if (iAdsPaymentStatusUtilsServiceLIZ != null && iAdsPaymentStatusUtilsServiceLIZ.LJI(aweme)) {
            return true;
        }
        if (aweme != null && C1693080u3D.LJIIL(aweme) && aweme.adChargeConfig == null) {
            return true;
        }
        return false;
    }

    public static final boolean LJII(Aweme aweme) {
        String uid;
        User author;
        if (C1693080u3D.LJIJ(aweme)) {
            if (!C1695730u7U.LJJIJIIJI(aweme) && !C1693090u3E.LJIIJ(aweme)) {
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
                if (aweme != null && (author = aweme.getAuthor()) != null) {
                    uid = author.getUid();
                } else {
                    uid = null;
                }
                if (!iAccountUserServiceUserService.isMe(uid)) {
                    return false;
                }
            }
            Lazy lazy = SubscribeVideoSupportListenSetting.LIZ;
            if (((Boolean) SubscribeVideoSupportListenSetting.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
