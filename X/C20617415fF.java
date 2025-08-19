package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.base.event.EventActionImpl;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.ArrayList;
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

/* renamed from: X.15fF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20617415fF implements InterfaceC328930CoC {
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

    public static Map LIZIZ(int i, InFeedProductV2 inFeedProductV2, List list) {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        Integer numLIZIZ;
        String strLIZ;
        String strLIZ2;
        String strLJ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Object objFirstOrNull;
        String str;
        List<InFeedUrlModel> listLIZIZ;
        InFeedUrlModel inFeedUrlModel;
        Integer urlType;
        String strLIZ3;
        C20617515fG c20617515fGLIZLLL;
        String strLIZLLL;
        String strOptString;
        String strOptString2;
        String string;
        JSONObject jSONObjectOrNull;
        String string2;
        JSONObject jSONObjectOrNull2;
        List<C15ZL> listLIZJ;
        C15ZL c15zl;
        C20617515fG c20617515fGLIZIZ;
        List<C15ZL> listLIZJ2;
        List<InFeedUrlModel> listLIZIZ2;
        ECUrlModel eCUrlModel;
        List<String> urlList;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null) {
            Pair[] pairArr = new Pair[13];
            pairArr[0] = TuplesKt.to("inflow_order", Integer.valueOf(i));
            C20619115fW respExtra = inFeedProductV2.getRespExtra();
            String strOptString3 = null;
            if (respExtra != null) {
                numLIZIZ = respExtra.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            pairArr[1] = TuplesKt.to("inflow_page_number", numLIZIZ);
            C20620015ff c20620015ffLIZ = c20618315fO.LIZ();
            if (c20620015ffLIZ != null) {
                strLIZ = c20620015ffLIZ.LIZ();
            } else {
                strLIZ = null;
            }
            pairArr[2] = TuplesKt.to("product_id", strLIZ);
            C20621115fq custom = inFeedProductV2.getCustom();
            if (custom != null) {
                strLIZ2 = custom.LIZ();
            } else {
                strLIZ2 = null;
            }
            pairArr[3] = TuplesKt.to("recommend_info", strLIZ2);
            C20619115fW respExtra2 = inFeedProductV2.getRespExtra();
            if (respExtra2 != null) {
                strLJ = respExtra2.LJ();
            } else {
                strLJ = null;
            }
            pairArr[4] = TuplesKt.to("request_id", strLJ);
            C20619715fc c20619715fcLJIIJ = c20618315fO.LJIIJ();
            if (c20619715fcLJIIJ != null && (jSONObject2 = ECHybridGsonUtilKt.toJSONObject(c20619715fcLJIIJ)) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            pairArr[5] = TuplesKt.to("price_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            C20617615fH c20617615fHLJIIJJI = c20618315fO.LJIIJJI();
            if (c20617615fHLJIIJJI != null && (jSONObject = ECHybridGsonUtilKt.toJSONObject(c20617615fHLJIIJJI)) != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            }
            pairArr[6] = TuplesKt.to("rec_reasons", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
            C20618815fT c20618815fTLJI = c20618315fO.LJI();
            if (c20618815fTLJI != null && (listLIZIZ2 = c20618815fTLJI.LIZIZ()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ2)) != null && (urlList = eCUrlModel.getUrlList()) != null) {
                objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
            } else {
                objFirstOrNull = null;
            }
            pairArr[7] = TuplesKt.to("uri", objFirstOrNull);
            C20618815fT c20618815fTLJI2 = c20618315fO.LJI();
            if (c20618815fTLJI2 != null && (listLIZJ2 = c20618815fTLJI2.LIZJ()) != null && !listLIZJ2.isEmpty()) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                C20618815fT c20618815fTLJI3 = c20618315fO.LJI();
                if (c20618815fTLJI3 != null && (listLIZIZ = c20618815fTLJI3.LIZIZ()) != null && (inFeedUrlModel = (InFeedUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null && (urlType = inFeedUrlModel.getUrlType()) != null && urlType.intValue() == 2) {
                    str = "34_long_pic";
                } else {
                    str = "11_pic";
                }
            }
            pairArr[8] = TuplesKt.to("main_pic_type", str);
            C20619715fc c20619715fcLJIIJ2 = c20618315fO.LJIIJ();
            if (c20619715fcLJIIJ2 == null || (c20617515fGLIZIZ = c20619715fcLJIIJ2.LIZIZ()) == null || (strLIZ3 = c20617515fGLIZIZ.LIZ()) == null) {
                C20619715fc c20619715fcLJIIJ3 = c20618315fO.LJIIJ();
                if (c20619715fcLJIIJ3 != null && (c20617515fGLIZLLL = c20619715fcLJIIJ3.LIZLLL()) != null) {
                    strLIZ3 = c20617515fGLIZLLL.LIZ();
                } else {
                    strLIZ3 = null;
                }
            }
            pairArr[9] = TuplesKt.to("price_type", strLIZ3);
            C20618815fT c20618815fTLJI4 = c20618315fO.LJI();
            if (c20618815fTLJI4 != null && (listLIZJ = c20618815fTLJI4.LIZJ()) != null && (c15zl = (C15ZL) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
                strLIZLLL = c15zl.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            pairArr[10] = TuplesKt.to("video_id", strLIZLLL);
            Map<String, Object> mapLJIJI = c20618315fO.LJIJI();
            if (mapLJIJI != null && (string2 = mapLJIJI.toString()) != null && (jSONObjectOrNull2 = ECHybridGsonUtilKt.toJSONObjectOrNull(string2)) != null) {
                strOptString = jSONObjectOrNull2.optString("standard_track_param");
            } else {
                strOptString = null;
            }
            pairArr[11] = TuplesKt.to("standard_track_param", strOptString);
            Map<String, Object> mapLJIJI2 = c20618315fO.LJIJI();
            if (mapLJIJI2 != null && (string = mapLJIJI2.toString()) != null && (jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(string)) != null) {
                strOptString3 = jSONObjectOrNull.optString("standard_product_marketing_param");
            }
            pairArr[12] = TuplesKt.to("standard_product_marketing_param", strOptString3);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            ArrayList arrayList = new ArrayList();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectOrNull3 = ECHybridGsonUtilKt.toJSONObjectOrNull((String) it.next());
                    if (jSONObjectOrNull3 != null && (strOptString2 = jSONObjectOrNull3.optString("tag_code")) != null && strOptString2.length() != 0) {
                        arrayList.add(strOptString2);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                mapMutableMapOf.put("tag_code_list", arrayList);
            }
            return mapMutableMapOf;
        }
        return new LinkedHashMap();
    }

    public final void LIZJ(final int i, final InFeedProductV2 inFeedProductV2, final String clickArea, final String str, final View view, final List<String> list) {
        String str2;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(view, "view");
        BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        bstItemBuilder.setBtm(str2);
        bstItemBuilder.setEvent("click_product");
        bstItemBuilder.setUniqueKey(inFeedProductV2);
        bstItemBuilder.setReporter(new IBstReporter() { // from class: X.15f1
            @Override // com.bytedance.android.bst.api.IBstReporter
            public final void report(String eventName, Map<Object, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(params, "params");
                C20617415fF c20617415fF = this.LIZ;
                int i2 = i;
                InFeedProductV2 inFeedProductV22 = inFeedProductV2;
                List<String> list2 = list;
                c20617415fF.getClass();
                Map<String, ? extends Object> mapLIZIZ = C20617415fF.LIZIZ(i2, inFeedProductV22, list2);
                ArrayList arrayList = new ArrayList(params.size());
                for (Map.Entry<Object, ? extends Object> entry : params.entrySet()) {
                    arrayList.add(TuplesKt.to(entry.getKey().toString(), entry.getValue()));
                }
                MapsKt__MapsKt.putAll(mapLIZIZ, arrayList);
                mapLIZIZ.put("click_area", clickArea);
                C20617415fF c20617415fF2 = this.LIZ;
                C342290DNg.LIZ(view, str, mapLIZIZ);
                c20617415fF2.LIZ(eventName, mapLIZIZ);
            }
        });
        BstItem bstItemBuild = bstItemBuilder.build();
        if (bstItemBuild != null) {
            BstSDK.INSTANCE.clickTrack(bstItemBuild);
        }
    }
}
