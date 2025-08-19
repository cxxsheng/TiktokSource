package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.share.bulletservcie.CardType;
import com.ss.android.ugc.aweme.poi.share.bulletservcie.LifeImShareInfoManager;
import com.ss.android.ugc.aweme.share.CommandShareParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.trade.goods.entity.GroupbuyCoverUrl;
import com.ss.android.ugc.aweme.trade.goods.entity.ImExtraParams;
import com.ss.android.ugc.aweme.trade.goods.entity.ImExtraTrackParams;
import com.ss.android.ugc.aweme.trade.goods.entity.UrlMapWithSize;
import com.ss.android.ugc.aweme.trade.goods.share.GoodsSharePackage;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.web.share.model.WebShareInfo;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20686815qR {
    public static C20687315qW LIZ(C20687115qU shareInfo, C20688115qe buttonInfo) {
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(buttonInfo, "buttonInfo");
        return new C20687315qW(shareInfo, buttonInfo.LJIIIIZZ(), buttonInfo.LIZ(), buttonInfo.LJIIIZ(), buttonInfo.LJ(), buttonInfo.LJFF(), null);
    }

    public static String LIZIZ(String str, Map map) throws JSONException {
        boolean z;
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("common_extra");
        if (queryParameter == null || queryParameter.length() == 0) {
            z2 = true;
        }
        if (z2) {
            return str;
        }
        Intrinsics.checkNotNull(uri);
        Uri uriRemoveQueryParameterSafely = SchemaUtilsKt.removeQueryParameterSafely(uri, "common_extra");
        try {
            JSONObject jSONObject = new JSONObject(queryParameter);
            String strOptString = new JSONObject(jSONObject.optString("life_extra_info")).optString("life_share_ext");
            PoiMobUtils.LIZ.getClass();
            String strLIZIZ = PoiMobUtils.LIZIZ(strOptString, map);
            if (strLIZIZ != null) {
                strOptString = strLIZIZ;
            }
            Uri.Builder builderBuildUpon = uriRemoveQueryParameterSafely.buildUpon();
            JSONObject jSONObject2 = new JSONObject();
            if (strOptString == null) {
                strOptString = "";
            }
            jSONObject2.put("life_share_ext", C18S2.LIZIZ(strOptString, true));
            jSONObject.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            builderBuildUpon.appendQueryParameter("common_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            str = builderBuildUpon.toString();
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.sha.goo21", "palifshext1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return str;
        }
    }

    @JvmStatic
    public static GoodsSharePackage LIZJ(Context context, WebShareInfo shareInfo, String urlForIm, C20687315qW infoWrapper, Map map, String str, String traceSessionId, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str2;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        String enterFrom;
        String enterMethod;
        String orderId;
        String str3;
        String str4;
        Object obj10;
        Object obj11;
        boolean z;
        Object objCreateFailure;
        String str5;
        JSONObject jSONObjectOptJSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        String str6 = str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
        Intrinsics.checkNotNullParameter(urlForIm, "urlForIm");
        Intrinsics.checkNotNullParameter(infoWrapper, "infoWrapper");
        Intrinsics.checkNotNullParameter(traceSessionId, "traceSessionId");
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("web");
        builder.LIZIZ = "web";
        String title = shareInfo.getTitle();
        String str7 = "";
        if (title == null) {
            title = "";
        }
        builder.LIZJ = title;
        String desc = shareInfo.getDesc();
        if (desc == null) {
            desc = "";
        }
        builder.LIZLLL = desc;
        String strLIZIZ = LIZIZ(C1280360jJX.LIZ(shareInfo.getUrl()), map);
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        builder.LJ = strLIZIZ;
        String urlV2 = shareInfo.getUrlV2();
        if (urlV2 == null) {
            urlV2 = "";
        }
        builder.LJFF = urlV2;
        String urlV2Version = shareInfo.getUrlV2Version();
        if (urlV2Version == null) {
            urlV2Version = "";
        }
        builder.LJI = urlV2Version;
        GoodsSharePackage goodsSharePackage = new GoodsSharePackage(builder, infoWrapper.LIZIZ, map);
        Bundle extras = goodsSharePackage.getExtras();
        extras.putString("schema_type", "45");
        extras.putString("panel_name", "share_3row_panel");
        extras.putString("app_name", context.getString(R.string.app_name));
        extras.putString("thumb_url", shareInfo.getImage());
        extras.putString("url_for_im_share", LIZIZ(urlForIm, map));
        extras.putString("tips", shareInfo.getTips());
        extras.putString("aweType", infoWrapper.LIZJ);
        String str8 = "{}";
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        extras.putString("extra_data", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (map == null || (str2 = (String) map.get("enter_from")) == null) {
            str2 = "";
        }
        extras.putString("enter_from", str2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("share_content_type", "share_poi_goods");
        FragmentBundleDataDelegateKt.put(extras, "mob_param_send_message_response", linkedHashMap);
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("log_params")) != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) != null) {
            str8 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        }
        extras.putString("business_log_params", str8);
        extras.putString("session_id", traceSessionId);
        if (map != null && (str5 = (String) map.get("poi_enter_id")) != null) {
            extras.putString("poi_enter_id", str5);
        }
        String str9 = infoWrapper.LJ;
        if (str9 != null && str9.length() != 0) {
            Intrinsics.checkNotNull(str9);
            CommandShareParams commandShareParams = (CommandShareParams) GsonUtil.fromJson(str9, CommandShareParams.class);
            PoiMobUtils poiMobUtils = PoiMobUtils.LIZ;
            String lifeShareExt = commandShareParams.getLifeShareExt();
            poiMobUtils.getClass();
            goodsSharePackage.d = PoiMobUtils.LIZIZ(lifeShareExt, map);
            CommandShareParams commandShareParams2 = new CommandShareParams();
            commandShareParams2.setObjectId(commandShareParams.getObjectId());
            commandShareParams2.setExtraParams(commandShareParams.getExtraParams());
            commandShareParams2.setSchemaType(45);
            commandShareParams2.setObjectNames(commandShareParams.getObjectNames());
            if (str6 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("activity_id", str6);
                String shareUrl = commandShareParams.getShareUrl();
                if (shareUrl != null && shareUrl.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    Uri uri = Uri.parse(shareUrl);
                    if (Intrinsics.areEqual(uri.getScheme(), "aweme") && Intrinsics.areEqual(uri.getHost(), "webview")) {
                        try {
                            objCreateFailure = URLDecoder.decode(uri.getQueryParameter("url"), "UTF-8");
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.sha.goo21", "pashurfosc", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                            objCreateFailure = shareUrl;
                        }
                        shareUrl = (String) objCreateFailure;
                    }
                }
                List<String> list = C028L.LIZ;
                String strLIZ = C028L.LIZ(LIZIZ(shareUrl, map), linkedHashMap2, null, 12);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aweme://webview/?url=");
                sb.append(URLEncoder.encode(strLIZ, "UTF-8"));
                commandShareParams2.setShareUrl(StringBuilderCache.release(sb));
            }
            extras.putSerializable("extra_command_share_params", commandShareParams2);
        }
        ImExtraParams imExtraParams = infoWrapper.LJFF;
        if (imExtraParams != null) {
            JSONObject jSONObject2 = new JSONObject();
            if (map != null) {
                obj = map.get("poi_id");
            } else {
                obj = null;
            }
            jSONObject2.put("poi_id", obj);
            if (map != null) {
                obj2 = map.get("poi_backend_type");
            } else {
                obj2 = null;
            }
            jSONObject2.put("poi_backend_type", obj2);
            if (map != null) {
                obj3 = map.get("poi_device_samecity");
            } else {
                obj3 = null;
            }
            jSONObject2.put("poi_device_samecity", obj3);
            if (map != null) {
                obj4 = map.get("product_id");
            } else {
                obj4 = null;
            }
            jSONObject2.put("product_id", obj4);
            if (map != null) {
                obj5 = map.get("service_type");
            } else {
                obj5 = null;
            }
            jSONObject2.put("service_type", obj5);
            if (map != null) {
                obj6 = map.get("supplier_id");
            } else {
                obj6 = null;
            }
            jSONObject2.put("supplier_id", obj6);
            if (map == null || (obj7 = map.get("city_info")) == null) {
                obj7 = "";
            }
            jSONObject2.put("city_code", obj7);
            if (map == null || (obj8 = map.get("product_type")) == null) {
                obj8 = "";
            }
            jSONObject2.put("product_type", obj8);
            if (map == null || (obj9 = map.get("product_bizline")) == null) {
                obj9 = "";
            }
            jSONObject2.put("product_bizline", obj9);
            ImExtraTrackParams trackParams = imExtraParams.getTrackParams();
            if (trackParams == null || (enterFrom = trackParams.getEnterFrom()) == null) {
                enterFrom = "";
            }
            jSONObject2.put("enter_from", enterFrom);
            ImExtraTrackParams trackParams2 = imExtraParams.getTrackParams();
            if (trackParams2 == null || (enterMethod = trackParams2.getEnterMethod()) == null) {
                enterMethod = "";
            }
            jSONObject2.put("enter_method", enterMethod);
            ImExtraTrackParams trackParams3 = imExtraParams.getTrackParams();
            if (trackParams3 == null || (orderId = trackParams3.getOrderId()) == null) {
                orderId = "";
            }
            jSONObject2.put("order_id", orderId);
            jSONObject2.put("life_share_ext", goodsSharePackage.d);
            if (map != null) {
                str3 = (String) map.get("poi_enter_page");
            } else {
                str3 = null;
            }
            if (C041T.LIZ(str3)) {
                if (map != null) {
                    obj11 = map.get("poi_enter_page");
                } else {
                    obj11 = null;
                }
                jSONObject2.put("poi_enter_page", obj11);
            }
            if (map != null) {
                str4 = (String) map.get("detail_enter_page");
            } else {
                str4 = null;
            }
            if (C041T.LIZ(str4)) {
                if (map != null) {
                    obj10 = map.get("detail_enter_page");
                } else {
                    obj10 = null;
                }
                jSONObject2.put("detail_enter_page", obj10);
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("groupbuy_goods_name", imExtraParams.getGoodsName());
            jSONObject3.put("groupbuy_type", imExtraParams.getGoodsType());
            jSONObject3.put("groupbuy_discount_price", imExtraParams.getDiscountPrice());
            jSONObject3.put("groupbuy_price", imExtraParams.getGoodsPrice());
            jSONObject3.put("groupbuy_track_params", jSONObject2);
            jSONObject3.put("share_source", imExtraParams.getShareSource());
            List<GroupbuyCoverUrl> coverUrls = imExtraParams.getCoverUrls();
            if (coverUrls != null) {
                ArrayList arrayList = new ArrayList();
                for (GroupbuyCoverUrl groupbuyCoverUrl : coverUrls) {
                    UrlMapWithSize urlMapWithSize = groupbuyCoverUrl.getUrlMapWithSize();
                    if (urlMapWithSize != null && urlMapWithSize.getCoverUrl400() != null) {
                        arrayList.add(groupbuyCoverUrl.getUrlMapWithSize().getCoverUrl400());
                    } else {
                        String url = groupbuyCoverUrl.getUrl();
                        if (url == null) {
                            url = "";
                        }
                        arrayList.add(url);
                    }
                }
                jSONObject3.put("groupbuy_cover_urls", new JSONArray((Collection) arrayList));
            }
            extras.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
        }
        extras.putSerializable(IImFetchBulletDataCallback.class.getCanonicalName(), C1489400okh.class);
        String image = shareInfo.getImage();
        goodsSharePackage.c = image;
        FrescoHelper.LJIJJ(image, null);
        CardType cardType = CardType.Goods;
        if (str6 == null) {
            str6 = "";
        }
        Pair[] pairArr = new Pair[1];
        JSONObject jSONObject4 = new JSONObject();
        JSONObject jSONObject5 = new JSONObject();
        String str10 = goodsSharePackage.d;
        if (str10 != null) {
            str7 = str10;
        }
        jSONObject5.put("life_share_ext", str7);
        pairArr[0] = TuplesKt.to("common_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject5))));
        LifeImShareInfoManager.LIZIZ(cardType, goodsSharePackage, traceSessionId, str6, MapsKt__MapsKt.hashMapOf(pairArr));
        return goodsSharePackage;
    }
}
