package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.android.shopping.api.address.AddressUtil;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.pitaya.ISoftAdLiveLandingService;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.SoftAdLiveLandingServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0a7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927140a7p {
    @JvmStatic
    public static final void LIZ(Aweme aweme, Bundle bundle, String str, boolean z, boolean z2) {
        Room roomLIZ;
        boolean z3;
        ISoftAdLiveLandingService iSoftAdLiveLandingServiceLIZJ;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        String softAdEcomAvatarSchema;
        String strOptString;
        String strLIZ;
        JSONObject jSONObjectOrNull;
        IAddressService iAddressService;
        JSONObject jSONObjectOrNull2;
        String adEcomLiveParams;
        String adEcomLiveParams2;
        LabelInfo labelInfo;
        String extra;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(str) && !z) {
            jSONObject.put("coupon_id", str);
        }
        if (!TextUtils.isEmpty(str) && z) {
            jSONObject.put("product_id", str);
            jSONObject.put("pop_goods_detail", 1);
            jSONObject.put("should_not_show_panel", 1);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("ecom_group_type", "live");
            jSONObject2.put("ecom_entrance_form", "feed_live_card");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("outer_and_entrance_info_params", jSONObject2);
            jSONObject.put("tracker_params", jSONObject3);
            bundle.putString("pop_type", "ecom_list_panel");
        }
        String str2 = null;
        if (aweme != null) {
            roomLIZ = AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        if (roomLIZ != null && (labelInfo = roomLIZ.assistLabel) != null && (extra = labelInfo.getExtra()) != null) {
            try {
                jSONObject.put("favorite_product_id", new JSONObject(extra).optString("ecom_favorite_product_id"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mob.fee146", "prcom7par", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (aweme != null && aweme.isAd()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3 && z2) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ2 != null) {
                adEcomLiveParams = awemeRawAdLIZIZ2.getAdEcomLiveParams();
            } else {
                adEcomLiveParams = null;
            }
            if (!TextUtils.isEmpty(adEcomLiveParams)) {
                try {
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ3 != null) {
                        adEcomLiveParams2 = awemeRawAdLIZIZ3.getAdEcomLiveParams();
                    } else {
                        adEcomLiveParams2 = null;
                    }
                    JSONObject jSONObject4 = new JSONObject(adEcomLiveParams2);
                    Iterator<String> itKeys = jSONObject4.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject.put(next, jSONObject4.get(next));
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mob.fee146", "prcom7par", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
        if (C920200Zwd.LIZ) {
            if (roomLIZ != null) {
                str2 = roomLIZ.itemExplicitInfo;
            }
            JSONObject jSONObjectOrNull3 = AnchorV3ParamKt.toJSONObjectOrNull(str2);
            if (jSONObjectOrNull3 != null && (strOptString = jSONObjectOrNull3.optString("hourly_arrived_live_info")) != null && (strLIZ = C927150a7q.LIZ(strOptString)) != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(strLIZ)) != null) {
                String strLIZ2 = C927150a7q.LIZ(jSONObjectOrNull.optString("store_id"));
                if (strLIZ2 != null) {
                    if (jSONObject.length() <= 0 && (jSONObjectOrNull2 = AnchorV3ParamKt.toJSONObjectOrNull(bundle.getString("ecom_live_params"))) != null) {
                        Iterator<String> itKeys2 = jSONObjectOrNull2.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            jSONObject.put(next2, jSONObjectOrNull2.opt(next2));
                        }
                    }
                    jSONObject.put("store_id", strLIZ2);
                }
                String strLIZ3 = C927150a7q.LIZ(jSONObjectOrNull.optString("receive_address_id"));
                int iOptInt = jSONObjectOrNull.optInt("address_type", -1);
                String strLIZ4 = C927150a7q.LIZ(jSONObjectOrNull.optString("address_strategy_type"));
                if (strLIZ3 != null && (iAddressService = (IAddressService) ECSdk.INSTANCE.getService(IAddressService.class)) != null) {
                    iAddressService.setAddress(AddressUtil.INSTANCE.buildAddress(strLIZ3, iOptInt, strLIZ4), 1, true, null, null);
                }
            }
        }
        if (aweme != null && AwemeAdRankUtilsKt.LIZIZ(aweme) && (iSoftAdLiveLandingServiceLIZJ = SoftAdLiveLandingServiceImpl.LIZJ()) != null && iSoftAdLiveLandingServiceLIZJ.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && (softAdEcomAvatarSchema = awemeAdData.getSoftAdEcomAvatarSchema()) != null) {
            try {
                JSONObject jSONObject5 = new JSONObject(softAdEcomAvatarSchema);
                Iterator<String> itKeys3 = jSONObject5.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    Intrinsics.checkNotNull(next3, "null cannot be cast to non-null type kotlin.String");
                    String str3 = next3;
                    jSONObject.put(str3, jSONObject5.optString(str3));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mob.fee146", "prcom7par", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (jSONObject.length() > 0) {
            bundle.putString("ecom_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
    }
}
