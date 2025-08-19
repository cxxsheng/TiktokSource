package X;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15fI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20617715fI implements InterfaceC328930CoC {
    public static final /* synthetic */ int c = 0;
    public final /* synthetic */ EventActionImpl a = new EventActionImpl();
    public final Set<InFeedProductV2> b = new LinkedHashSet();

    public final void LIZ(String actionName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.LIZJ(actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final void X91(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.a.X91(value);
    }

    @Override // X.InterfaceC328930CoC
    public final void doEventAction(String actionName, Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.doEventAction(actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final void initEventContext(Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.initEventContext(params);
    }

    @Override // X.InterfaceC328930CoC
    public final void nk0(PageFinder pageFinder, String actionName, Map params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.nk0(pageFinder, actionName, params);
    }

    @Override // X.InterfaceC328930CoC
    public final Map<String, Object> getEventParams() {
        return this.a.LIZLLL();
    }

    public final void LIZLLL(boolean z) {
        doEventAction("ec_perf_load_more_mall_inner_feed_immersion", TuplesKt.to("show_loadmore", Integer.valueOf(z ? 1 : 0)), TuplesKt.to("inner_type", 0));
    }

    public static Map LIZIZ(int i, InFeedProductV2 inFeedProductV2, InFeedQueryParam inFeedQueryParam, List list) {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strRelease;
        String strLIZ;
        String strLIZ2;
        String strLJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String outflowEcomType;
        Object objFirstOrNull;
        String str;
        String str2;
        Integer numLJI;
        String strLJII;
        Integer numLIZIZ;
        String strLIZ3;
        C20617515fG c20617515fGLIZLLL;
        String strLIZ4;
        String str3;
        String strLIZLLL;
        String strLIZ5;
        String strOptString5;
        C15ZN c15znLIZLLL;
        String strLIZJ;
        C15ZN c15znLIZLLL2;
        List<C15ZL> listLIZJ;
        C15ZL c15zl;
        C20617515fG c20617515fGLIZIZ;
        List<C596270NKc> listLIZ;
        C596270NKc c596270NKc;
        List<C596270NKc> listLIZ2;
        C596270NKc c596270NKc2;
        List<C15ZL> listLIZJ2;
        List<InFeedUrlModel> listLIZIZ;
        InFeedUrlModel inFeedUrlModel;
        Integer urlType;
        List<InFeedUrlModel> listLIZIZ2;
        ECUrlModel eCUrlModel;
        List<String> urlList;
        JSONObject jSONObject;
        List<C2237308iu> listLIZ3;
        C2237308iu c2237308iu;
        String strLIZIZ;
        JSONObject jSONObjectOrNull;
        if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
            C20621315fs c20621315fsLJIILLIIL = c20618315fO.LJIILLIIL();
            if (c20621315fsLJIILLIIL != null && (listLIZ3 = c20621315fsLJIILLIIL.LIZ()) != null && (c2237308iu = (C2237308iu) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ3)) != null && (strLIZIZ = c2237308iu.LIZIZ()) != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(strLIZIZ)) != null) {
                strOptString = jSONObjectOrNull.optString("ActivityId");
                strOptString2 = jSONObjectOrNull.optString("ActivityType");
                strOptString3 = jSONObjectOrNull.optString("discount_label_type");
                strOptString4 = jSONObjectOrNull.optString("discount_label_sub_type");
            } else {
                strOptString = null;
                strOptString2 = null;
                strOptString3 = null;
                strOptString4 = null;
            }
            String str4 = "";
            if (!C337620D5h.LIZJ(strOptString3) || !C337620D5h.LIZJ(strOptString4)) {
                strRelease = "";
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strOptString3);
                sb.append(':');
                sb.append(strOptString4);
                strRelease = StringBuilderCache.release(sb);
            }
            Pair[] pairArr = new Pair[21];
            pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
            C20620015ff c20620015ffLIZ = c20618315fO.LIZ();
            if (c20620015ffLIZ != null) {
                strLIZ = c20620015ffLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            pairArr[1] = TuplesKt.to("product_id", strLIZ);
            C20621115fq custom = inFeedProductV2.getCustom();
            if (custom != null) {
                strLIZ2 = custom.LIZ();
            } else {
                strLIZ2 = null;
            }
            pairArr[2] = TuplesKt.to("recommend_info", strLIZ2);
            C20619115fW respExtra = inFeedProductV2.getRespExtra();
            if (respExtra != null) {
                strLJ = respExtra.LJ();
            } else {
                strLJ = null;
            }
            pairArr[3] = TuplesKt.to("request_id", strLJ);
            C20619715fc c20619715fcLJIIJ = c20618315fO.LJIIJ();
            if (c20619715fcLJIIJ != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(c20619715fcLJIIJ)) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            pairArr[4] = TuplesKt.to("price_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (inFeedQueryParam == null || (outflowEcomType = inFeedQueryParam.getOutflowEcomType()) == null) {
                outflowEcomType = "";
            }
            pairArr[5] = TuplesKt.to("outflow_ecom_type", outflowEcomType);
            C20618815fT c20618815fTLJI = c20618315fO.LJI();
            if (c20618815fTLJI != null && (listLIZIZ2 = c20618815fTLJI.LIZIZ()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ2)) != null && (urlList = eCUrlModel.getUrlList()) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
            } else {
                objFirstOrNull = null;
            }
            pairArr[6] = TuplesKt.to("uri", objFirstOrNull);
            C20618815fT c20618815fTLJI2 = c20618315fO.LJI();
            if (c20618815fTLJI2 != null && (listLIZIZ = c20618815fTLJI2.LIZIZ()) != null && (inFeedUrlModel = (InFeedUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null && (urlType = inFeedUrlModel.getUrlType()) != null && urlType.intValue() == 2) {
                str = "34_long_pic";
            } else {
                str = "11_pic";
            }
            pairArr[7] = TuplesKt.to("prod_pic_type", str);
            C20618815fT c20618815fTLJI3 = c20618315fO.LJI();
            if (c20618815fTLJI3 != null && (listLIZJ2 = c20618815fTLJI3.LIZJ()) != null && !listLIZJ2.isEmpty()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            pairArr[8] = TuplesKt.to("is_show_main_video", str2);
            C20617615fH c20617615fHLJIIJJI = c20618315fO.LJIIJJI();
            if (c20617615fHLJIIJJI != null && (listLIZ2 = c20617615fHLJIIJJI.LIZ()) != null && (c596270NKc2 = (C596270NKc) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ2)) != null) {
                numLJI = c596270NKc2.LJI();
            } else {
                numLJI = null;
            }
            pairArr[9] = TuplesKt.to("reason_type", numLJI);
            C20617615fH c20617615fHLJIIJJI2 = c20618315fO.LJIIJJI();
            if (c20617615fHLJIIJJI2 != null && (listLIZ = c20617615fHLJIIJJI2.LIZ()) != null && (c596270NKc = (C596270NKc) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                strLJII = c596270NKc.LJII();
            } else {
                strLJII = null;
            }
            pairArr[10] = TuplesKt.to("reason_name", strLJII);
            C20619215fX c20619215fXLJIIL = c20618315fO.LJIIL();
            if (c20619215fXLJIIL != null) {
                numLIZIZ = c20619215fXLJIIL.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            pairArr[11] = TuplesKt.to("history_sale_cnt", numLIZIZ);
            C20619715fc c20619715fcLJIIJ2 = c20618315fO.LJIIJ();
            if (c20619715fcLJIIJ2 == null || (c20617515fGLIZIZ = c20619715fcLJIIJ2.LIZIZ()) == null || (strLIZ3 = c20617515fGLIZIZ.LIZ()) == null) {
                C20619715fc c20619715fcLJIIJ3 = c20618315fO.LJIIJ();
                if (c20619715fcLJIIJ3 != null && (c20617515fGLIZLLL = c20619715fcLJIIJ3.LIZLLL()) != null) {
                    strLIZ3 = c20617515fGLIZLLL.LIZ();
                } else {
                    strLIZ3 = null;
                }
            }
            pairArr[12] = TuplesKt.to("price_type", strLIZ3);
            pairArr[13] = TuplesKt.to("discount_label_info", strRelease);
            pairArr[14] = TuplesKt.to("discount_activity_type", strOptString2);
            pairArr[15] = TuplesKt.to("discount_activity_id", strOptString);
            C20617815fJ c20617815fJLJIIIZ = c20618315fO.LJIIIZ();
            if (c20617815fJLJIIIZ == null || (strLIZ4 = c20617815fJLJIIIZ.LIZ()) == null) {
                strLIZ4 = "";
            }
            pairArr[16] = TuplesKt.to("send_from_text", strLIZ4);
            C20618815fT c20618815fTLJI4 = c20618315fO.LJI();
            if (c20618815fTLJI4 != null && c20618815fTLJI4.LIZJ() != null) {
                str3 = "video_playback";
            } else {
                C20618815fT c20618815fTLJI5 = c20618315fO.LJI();
                if (c20618815fTLJI5 == null || c20618815fTLJI5.LIZLLL() == null) {
                    str3 = "";
                } else {
                    str3 = "live_playback";
                }
            }
            pairArr[17] = TuplesKt.to("main_pic_type", str3);
            C20618815fT c20618815fTLJI6 = c20618315fO.LJI();
            if (c20618815fTLJI6 != null && (listLIZJ = c20618815fTLJI6.LIZJ()) != null && (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
                strLIZLLL = c15zl.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            pairArr[18] = TuplesKt.to("video_id", strLIZLLL);
            C20618815fT c20618815fTLJI7 = c20618315fO.LJI();
            if (c20618815fTLJI7 == null || (c15znLIZLLL2 = c20618815fTLJI7.LIZLLL()) == null || (strLIZ5 = c15znLIZLLL2.LIZ()) == null) {
                strLIZ5 = "";
            }
            pairArr[19] = TuplesKt.to("anchor_id", strLIZ5);
            C20618815fT c20618815fTLJI8 = c20618315fO.LJI();
            if (c20618815fTLJI8 != null && (c15znLIZLLL = c20618815fTLJI8.LIZLLL()) != null && (strLIZJ = c15znLIZLLL.LIZJ()) != null) {
                str4 = strLIZJ;
            }
            pairArr[20] = TuplesKt.to("room_id", str4);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            StringBuilder sb2 = new StringBuilder();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectOrNull2 = ECHybridGsonUtilKt.toJSONObjectOrNull((String) it.next());
                    if (jSONObjectOrNull2 != null) {
                        strOptString5 = jSONObjectOrNull2.optString("tag_code");
                    } else {
                        strOptString5 = null;
                    }
                    if (C337620D5h.LIZJ(strOptString5)) {
                        sb2.append(strOptString5);
                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
            if (sb2.length() > 0) {
                sb2.delete(sb2.length() - 1, sb2.length());
                mapMutableMapOf.put("tag_code_list", sb2.toString());
            }
            return mapMutableMapOf;
        }
        return new LinkedHashMap();
    }

    public final void LIZJ(int i, InFeedProductV2 inFeedProductV2, String clickArea, String str, C20616515f6 view, InFeedQueryParam inFeedQueryParam, List list) {
        String videoId;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(view, "view");
        Map<String, ? extends Object> mapLIZIZ = LIZIZ(i, inFeedProductV2, inFeedQueryParam, list);
        mapLIZIZ.put("click_area", clickArea);
        mapLIZIZ.put("is_live_product", 0);
        if (i == 0) {
            String videoId2 = null;
            if (inFeedQueryParam != null) {
                videoId = inFeedQueryParam.getVideoId();
            } else {
                videoId = null;
            }
            if (C337620D5h.LIZJ(videoId)) {
                if (inFeedQueryParam != null) {
                    videoId2 = inFeedQueryParam.getVideoId();
                }
                mapLIZIZ.put("feed_video_id", videoId2);
            }
        }
        C342290DNg.LIZ(view, str, mapLIZIZ);
        LIZ("click_product", mapLIZIZ);
    }
}
