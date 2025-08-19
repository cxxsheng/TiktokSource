package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardDislikeDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0cIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1010780cIj {
    public static final C1010780cIj LIZ = new C1010780cIj();

    public static List LJ(SimplePoiInfoStruct poiInfo) {
        Intrinsics.checkNotNullParameter(poiInfo, "poiInfo");
        ArrayList arrayList = new ArrayList();
        if (poiInfo.getCost() > 0.0d) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("人均¥");
            sb.append((int) poiInfo.getCost());
            arrayList.add(StringBuilderCache.release(sb));
        }
        if (poiInfo.getRecommendedScore() > 0.0f) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((int) (poiInfo.getRecommendedScore() * 100));
            sb2.append("%用户推荐");
            arrayList.add(StringBuilderCache.release(sb2));
        }
        String poiRankDesc = poiInfo.getPoiRankDesc();
        if (poiRankDesc != null) {
            arrayList.add(poiRankDesc);
        }
        return arrayList;
    }

    public static void LIZ(TextView textView, String str) {
        if (textView == null) {
            return;
        }
        if (str != null && str.length() != 0) {
            textView.setVisibility(0);
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
    }

    public static void LIZLLL(SmartImageView imgView, UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(imgView, "imgView");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.callerId("feed_shop_card_recommend_dish");
        lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(C997880bxv.LIZJ("#0D161823"));
        lightenImageRequestBuilderLoad.into(imgView);
        lightenImageRequestBuilderLoad.display();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.poi.model.PoiBundle LIZIZ(com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct r4, java.lang.String r5, boolean r6) {
        /*
            java.lang.String r0 = "poiInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "area"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            X.167a r3 = new X.167a
            r3.<init>()
            java.lang.String r0 = "homepage_hot"
            r3.LJIILIIL = r0
            int r1 = r5.hashCode()
            r0 = -1545204544(0xffffffffa3e60cc0, float:-2.494205E-17)
            if (r1 == r0) goto L6c
            r0 = 264013544(0xfbc86e8, float:1.8590195E-29)
            if (r1 == r0) goto L61
            r0 = 1685980385(0x647e04e1, float:1.8743298E22)
            if (r1 != r0) goto L77
            java.lang.String r0 = "click_title"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L77
            java.lang.String r0 = "life_offline_poi_click_title"
        L30:
            r3.LJJJJIZL = r0
            java.lang.String r0 = r4.getPoiId()
            r3.LJII = r0
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_NEARBY
            r0 = 0
            org.json.JSONObject r2 = X.C997300bwz.LIZ(r0, r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            java.lang.String r1 = X.C547560LSt.LIZ(r0)
            java.lang.String r0 = "has_poi_struct_module"
            r2.put(r0, r1)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            java.lang.String r0 = "life_extra_info"
            r4.put(r0, r1)
            r3.LJJLIIIJLJLI = r4
            com.ss.android.ugc.aweme.poi.model.PoiBundle r0 = r3.LJI()
            return r0
        L61:
            java.lang.String r0 = "click_detail"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L77
            java.lang.String r0 = "life_offline_poi_click_detail"
            goto L30
        L6c:
            java.lang.String r0 = "click_rec_dish"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L77
            java.lang.String r0 = "life_offline_poi_click_rec_dish"
            goto L30
        L77:
            java.lang.String r0 = ""
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1010780cIj.LIZIZ(com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct, java.lang.String, boolean):com.ss.android.ugc.aweme.poi.model.PoiBundle");
    }

    public static String LIZJ(SimplePoiInfoStruct simplePoiInfoStruct, String spuId, boolean z) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://poi/goodsdetail").buildUpon().appendQueryParameter("activity_id", spuId).appendQueryParameter("detail_enter_page", "homepage_hot").appendQueryParameter("detail_enter_method", "life_offline_poi_click_groupbuy").appendQueryParameter("popup", ProfileManager.VERSION);
        if (simplePoiInfoStruct != null) {
            builderAppendQueryParameter.appendQueryParameter("poi_id", simplePoiInfoStruct.getPoiId());
            builderAppendQueryParameter.appendQueryParameter("poi_backend_type", simplePoiInfoStruct.getPoiBackendType());
            LIZ.getClass();
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            HashMap<String, String> map = new HashMap<>();
            String distance = simplePoiInfoStruct.getDistance();
            if (distance == null) {
                distance = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            Double doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(distance);
            if (doubleOrNull != null) {
                dDoubleValue = doubleOrNull.doubleValue();
            } else {
                dDoubleValue = -1.0d;
            }
            map.put("poi_device_distance_m", String.valueOf((long) dDoubleValue));
            JSONObject jSONObjectLIZ = C997300bwz.LIZ(null, NearbyPageType.TAB_NEARBY);
            jSONObjectLIZ.put("has_poi_struct_module", C547560LSt.LIZ(Boolean.valueOf(z)));
            map.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
            builderAppendQueryParameter.appendQueryParameter("trace_session_id", iPoiServiceLLJJJJLIIL.generateSession(map));
        }
        String string = builderAppendQueryParameter.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LJFF(Context context, Aweme aweme, InterfaceC1010840cIp interfaceC1010840cIp) {
        String aid;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(R.string.__res_0x7f11619b);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = context.getString(R.string.__res_0x7f11619c);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = context.getString(R.string.__res_0x7f11619d);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = context.getString(R.string.__res_0x7f116198);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = context.getString(R.string.__res_0x7f116199);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        final C1010800cIl c1010800cIl = new C1010800cIl(context, aweme, C547560LSt.LJFF(aid), interfaceC1010840cIp);
        c1010800cIl.LIZ(0, string, string4);
        c1010800cIl.LIZ(1, string2, string5);
        c1010800cIl.LJI.add(new C1010810cIm(c1010800cIl.LIZJ, string3, c1010800cIl.LIZ, c1010800cIl.LJ, c1010800cIl.LIZLLL));
        ArrayList<InterfaceC1010880cIt> arrayList = c1010800cIl.LJI;
        if (arrayList != null && !arrayList.isEmpty()) {
            PoiMallCardDislikeDialog poiMallCardDislikeDialog = c1010800cIl.LJFF;
            ArrayList<InterfaceC1010880cIt> arrayList2 = c1010800cIl.LJI;
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator<InterfaceC1010880cIt> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(it.next().LIZ());
            }
            poiMallCardDislikeDialog.setData(arrayList3);
            poiMallCardDislikeDialog.setDismissListener(new InterfaceC836150WkM() { // from class: X.0cIo
                @Override // X.InterfaceC836150WkM
                public final void dismiss() {
                    InterfaceC1010840cIp interfaceC1010840cIp2 = c1010800cIl.LIZLLL;
                    if (interfaceC1010840cIp2 != null) {
                        interfaceC1010840cIp2.dismiss();
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(poiMallCardDislikeDialog);
        }
    }
}
