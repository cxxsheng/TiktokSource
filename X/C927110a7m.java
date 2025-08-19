package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a7m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927110a7m {
    public static final IAdSupportService LIZ = LiveAdSupportService.LJIJ();

    @JvmStatic
    public static final void LIZ(Aweme aweme, Room mRoom, Bundle bundle, int i) {
        String str;
        String string;
        String creativeIdStr;
        String logExtra;
        String string2;
        Integer numValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String couponToken;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Long adId;
        AwemeRawAd awemeRawAdLIZIZ5;
        AwemeRawAd awemeRawAdLIZIZ6;
        AwemeRawAd awemeRawAdLIZIZ7;
        AwemeRawAd awemeRawAdLIZIZ8;
        String logExtra2;
        String string3;
        String string4;
        Integer numValueOf2;
        String secRenQiBaoBuyerId;
        String secDouPlusBuyerId;
        AwemeRawAd awemeRawAdLIZIZ9;
        AwemeRawAd awemeRawAdLIZIZ10;
        String couponToken2;
        AwemeRawAd awemeRawAdLIZIZ11;
        Long adId2;
        Long creativeId;
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        AwemeRawAd awemeRawAdLIZIZ12 = null;
        String str2 = "";
        if (CommonAdDataBaseUtils.LJJJJL(aweme) && !CommonAdDataBaseUtils.LJJJJLI(aweme)) {
            if (aweme != null) {
                awemeRawAdLIZIZ8 = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ8 = null;
            }
            HashMap map = new HashMap();
            if (awemeRawAdLIZIZ8 == null || (logExtra2 = awemeRawAdLIZIZ8.getLogExtra()) == null) {
                logExtra2 = "";
            }
            map.put("log_extra", logExtra2);
            if (awemeRawAdLIZIZ8 == null || (creativeId = awemeRawAdLIZIZ8.getCreativeId()) == null || (string3 = creativeId.toString()) == null) {
                string3 = "";
            }
            map.put("value", string3);
            if (awemeRawAdLIZIZ8 == null || (adId2 = awemeRawAdLIZIZ8.getAdId()) == null || (string4 = adId2.toString()) == null) {
                string4 = "";
            }
            map.put("ad_id", string4);
            map.put("is_other_channel", "dou_plus");
            if (aweme != null && (awemeRawAdLIZIZ11 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
                numValueOf2 = Integer.valueOf(awemeRawAdLIZIZ11.getRit());
            } else {
                numValueOf2 = null;
            }
            map.put("rit", String.valueOf(numValueOf2));
            bundle.putBoolean("enter_from_dou_plus", true);
            bundle.putSerializable("live_douplus_log_extra", map);
            if (awemeRawAdLIZIZ8 == null || (secRenQiBaoBuyerId = awemeRawAdLIZIZ8.getSecRenQiBaoBuyerId()) == null) {
                secRenQiBaoBuyerId = "";
            }
            bundle.putString("ren_qi_bao_sec_buyer_id", secRenQiBaoBuyerId);
            if (awemeRawAdLIZIZ8 == null || (secDouPlusBuyerId = awemeRawAdLIZIZ8.getSecDouPlusBuyerId()) == null) {
                secDouPlusBuyerId = "";
            }
            bundle.putString("dou_plus_sec_buyer_id", secDouPlusBuyerId);
            if (aweme != null && (awemeRawAdLIZIZ10 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (couponToken2 = awemeRawAdLIZIZ10.getCouponToken()) != null) {
                str2 = couponToken2;
            }
            bundle.putString("live_ad_coupon_token", str2);
            if (i == 0) {
                if (aweme != null) {
                    awemeRawAdLIZIZ9 = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ9 = null;
                }
                bundle.putString("extra_room_business_extra", C928910aAg.LIZIZ(awemeRawAdLIZIZ9, null));
            }
            InterfaceC927250a80 interfaceC927250a80LIZIZ = C928880aAd.LIZ.LIZIZ();
            if (interfaceC927250a80LIZIZ != null) {
                long id = mRoom.getId();
                if (aweme != null) {
                    awemeRawAdLIZIZ12 = AwemeRawAdExtensions.LIZIZ(aweme);
                }
                interfaceC927250a80LIZIZ.putFeedRawAdStr(id, GsonUtil.toJson(awemeRawAdLIZIZ12));
                return;
            }
            return;
        }
        if (!LIZ.LIZ(aweme)) {
            return;
        }
        if (i == 0) {
            str = "homepage_hot";
        } else {
            str = "homepage_follow";
        }
        bundle.putString("enter_from_ad_type", CommonAdDataBaseUtils.LJJIII(aweme, str));
        bundle.putBoolean("enter_from_effect_ad", true);
        if (aweme == null || (awemeRawAdLIZIZ7 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (string = Integer.valueOf(awemeRawAdLIZIZ7.getLiveAdType()).toString()) == null) {
            string = "0";
        }
        bundle.putString("live_ad_type", string);
        HashMap map2 = new HashMap();
        if (aweme == null || (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ6.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        map2.put("value", creativeIdStr);
        if (aweme == null || (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtra = awemeRawAdLIZIZ5.getLogExtra()) == null) {
            logExtra = "";
        }
        map2.put("log_extra", logExtra);
        if (aweme == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (adId = awemeRawAdLIZIZ4.getAdId()) == null || (string2 = adId.toString()) == null) {
            string2 = "";
        }
        map2.put("ad_id", string2);
        map2.put("direct_live_ad", "direct_live_ad");
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            numValueOf = Integer.valueOf(awemeRawAdLIZIZ3.getRit());
        } else {
            numValueOf = null;
        }
        map2.put("rit", String.valueOf(numValueOf));
        map2.put("is_other_channel", "effective_ad");
        String strLJIL = CommonAdDataBaseUtils.LJIL(aweme);
        if (strLJIL == null) {
            strLJIL = "";
        }
        map2.put("IESLiveEffectAdTrackExtraServiceKey", strLJIL);
        bundle.putSerializable("live_effect_ad_log_extra_map", map2);
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (couponToken = awemeRawAdLIZIZ2.getCouponToken()) != null) {
            str2 = couponToken;
        }
        bundle.putString("live_ad_coupon_token", str2);
        if (i == 0) {
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            bundle.putString("extra_room_business_extra", C928910aAg.LIZIZ(awemeRawAdLIZIZ, null));
        }
        InterfaceC927250a80 interfaceC927250a80LIZIZ2 = C928880aAd.LIZ.LIZIZ();
        if (interfaceC927250a80LIZIZ2 == null) {
            return;
        }
        long id2 = mRoom.getId();
        if (aweme != null) {
            awemeRawAdLIZIZ12 = AwemeRawAdExtensions.LIZIZ(aweme);
        }
        interfaceC927250a80LIZIZ2.putFeedRawAdStr(id2, GsonUtil.toJson(awemeRawAdLIZIZ12));
    }
}
