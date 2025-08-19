package X;

import Y.AFunctionS469S0100000_37;
import android.content.Context;
import android.net.Uri;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.container.impl.DefaultPreloadManagerProvider;
import com.bytedance.locallife.pdp.container.impl.DefaultTrackManagerProvider;
import com.bytedance.locallife.pdp.net.GoodsDetailRequestApi;
import com.bytedance.locallife.pdp.settings.PoiGoodsDetailFallBackToFESetting;
import com.bytedance.locallife.pdp.settings.PoiGoodsDetailUseNativeDetailPayFooterSetting;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16On, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20809816On implements InterfaceC20810416Ot {
    @Override // X.InterfaceC20810416Ot
    public final InterfaceC1916730zrw C2() {
        return new InterfaceC1916730zrw() { // from class: X.0zru
            @Override // X.InterfaceC1916730zrw
            public final Observable<C1916570zrg> LIZ(InterfaceC1916910zsE context, C1908380zeT requestData, Function0<? extends Map<String, String>> defaultParamsBuilder, C1916770zs0 requestInfoFeedback, C1916750zry c1916750zry) {
                Observable<SsResponse<C1903130zW0>> goodsDetailInfo;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(requestData, "requestData");
                Intrinsics.checkNotNullParameter(defaultParamsBuilder, "defaultParamsBuilder");
                Intrinsics.checkNotNullParameter(requestInfoFeedback, "requestInfoFeedback");
                String strQW = context.getInfo().QW();
                if (strQW != null) {
                    Map<String, String> mapInvoke = defaultParamsBuilder.invoke();
                    requestInfoFeedback.LIZ = new C1916700zrt(mapInvoke);
                    HostServiceUtilsKt.LJJIJLIJ().LJII(mapInvoke.get("product_id"));
                    C1908320zeN c1908320zeN = GoodsDetailRequestApi.LIZ;
                    Map<String, String> mapLJIIJJI = HostServiceUtilsKt.LJJIJLIJ().LJIIJJI(context.getInfo().f8025Y);
                    c1908320zeN.getClass();
                    GoodsDetailRequestApi goodsDetailRequestApiLIZIZ = C1908320zeN.LIZIZ(strQW, mapLJIIJJI, false);
                    if (c1916750zry != null) {
                        goodsDetailInfo = goodsDetailRequestApiLIZIZ.getGoodsDetailInfoWhenDowngrade(c1916750zry.LIZ, mapInvoke);
                    } else {
                        goodsDetailInfo = goodsDetailRequestApiLIZIZ.getGoodsDetailInfo(mapInvoke);
                    }
                    Observable map = goodsDetailInfo.map(new AFunctionS469S0100000_37(c1916750zry, 4));
                    Intrinsics.checkNotNullExpressionValue(map, "downgradeInfo: Downgrade…d\n            )\n        }");
                    return map;
                }
                throw new IllegalStateException("noMonitorUUIDInfo");
            }
        };
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC2177708Yi J3() {
        return new InterfaceC2177708Yi() { // from class: X.16Vl
            public C20827916Vm LIZ;

            @Override // X.InterfaceC2177708Yi
            public final String LIZ() {
                String strLIZJ;
                C20827916Vm c20827916Vm = this.LIZ;
                if (c20827916Vm == null || (strLIZJ = c20827916Vm.LIZJ()) == null) {
                    return "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=detail_pay_footer%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fdetail_pay_footer%2Ftemplate.js";
                }
                return strLIZJ;
            }

            @Override // X.InterfaceC2177708Yi
            public final String LIZIZ() {
                String strLIZIZ;
                C20827916Vm c20827916Vm = this.LIZ;
                if (c20827916Vm == null || (strLIZIZ = c20827916Vm.LIZIZ()) == null) {
                    return "aweme://lynxview/?channel=groupon_lynx_confirm_order_page&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_confirm_order_page%2Ftemplate.js&pre_page=detail_page&hide_nav_bar=1&trans_status_bar=1&dynamic=1&use_gecko_first=1&use_bdx_since=16.8.0&bundle=template.js";
                }
                return strLIZIZ;
            }

            @Override // X.InterfaceC2177708Yi
            public final String LIZJ() {
                String strLIZ;
                C20827916Vm c20827916Vm = this.LIZ;
                if (c20827916Vm == null || (strLIZ = c20827916Vm.LIZ()) == null) {
                    return "立即购买";
                }
                return strLIZ;
            }

            @Override // X.InterfaceC2177708Yi
            public final boolean LIZLLL() {
                Boolean boolLIZLLL;
                C20827916Vm c20827916Vm = this.LIZ;
                if (c20827916Vm != null && (boolLIZLLL = c20827916Vm.LIZLLL()) != null) {
                    return boolLIZLLL.booleanValue();
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
            @Override // X.InterfaceC2177708Yi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.InterfaceC20812516Po r14) {
                /*
                    r13 = this;
                    java.lang.String r0 = "provider"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
                    java.lang.String r0 = "biz_code"
                    java.lang.String r9 = r14.LJ(r0)
                    java.lang.String r0 = "industry_biz_type"
                    java.lang.String r10 = r14.LJ(r0)
                    java.lang.String r0 = "product_type"
                    java.lang.String r11 = r14.LJ(r0)
                    kotlin.jvm.internal.ALambdaS22S3100000_42 r7 = new kotlin.jvm.internal.ALambdaS22S3100000_42
                    r12 = 0
                    r8 = r13
                    r7.<init>(r8, r9, r10, r11, r12)
                    kotlin.Lazy r0 = com.bytedance.locallife.pdp.settings.PoiGoodsDetailRecoveryPayFooterSetting.LIZ
                    java.lang.Object r2 = r0.getValue()
                    java.util.Map r2 = (java.util.Map) r2
                    r6 = 0
                    if (r2 == 0) goto Lb2
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    java.lang.Object r0 = r7.invoke(r0, r0, r0)
                    java.lang.Object r1 = r2.get(r0)
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 != 0) goto L63
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    java.lang.Object r0 = r7.invoke(r1, r1, r0)
                    java.lang.Object r1 = r2.get(r0)
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 != 0) goto L63
                    if (r2 == 0) goto Lb2
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    java.lang.Object r0 = r7.invoke(r1, r0, r0)
                    java.lang.Object r1 = r2.get(r0)
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 != 0) goto L63
                    if (r2 == 0) goto Lb2
                    java.lang.String r0 = "default_config"
                    java.lang.Object r1 = r2.get(r0)
                    java.util.Map r1 = (java.util.Map) r1
                L63:
                    X.16Vm r5 = new X.16Vm
                    if (r1 == 0) goto Lb0
                    java.lang.String r0 = "click_url"
                    java.lang.Object r4 = r1.get(r0)
                L6d:
                    boolean r0 = r4 instanceof java.lang.String
                    if (r0 == 0) goto Lae
                    java.lang.String r4 = (java.lang.String) r4
                L73:
                    if (r1 == 0) goto Lac
                    java.lang.String r0 = "button_title"
                    java.lang.Object r3 = r1.get(r0)
                L7b:
                    boolean r0 = r3 instanceof java.lang.String
                    if (r0 == 0) goto Laa
                    java.lang.String r3 = (java.lang.String) r3
                L81:
                    if (r1 == 0) goto La8
                    java.lang.String r0 = "is_show"
                    java.lang.Object r2 = r1.get(r0)
                L89:
                    boolean r0 = r2 instanceof java.lang.Boolean
                    if (r0 == 0) goto La6
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                L8f:
                    if (r1 == 0) goto La4
                    java.lang.String r0 = "template_url"
                    java.lang.Object r1 = r1.get(r0)
                L97:
                    boolean r0 = r1 instanceof java.lang.String
                    if (r0 == 0) goto L9e
                    r6 = r1
                    java.lang.String r6 = (java.lang.String) r6
                L9e:
                    r5.<init>(r4, r3, r2, r6)
                    r8.LIZ = r5
                    return
                La4:
                    r1 = r6
                    goto L97
                La6:
                    r2 = r6
                    goto L8f
                La8:
                    r2 = r6
                    goto L89
                Laa:
                    r3 = r6
                    goto L81
                Lac:
                    r3 = r6
                    goto L7b
                Lae:
                    r4 = r6
                    goto L73
                Lb0:
                    r4 = r6
                    goto L6d
                Lb2:
                    r1 = r6
                    goto L63
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20827816Vl.LJ(X.16Po):void");
            }
        };
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC1916590zri L3() {
        return new InterfaceC1916590zri() { // from class: X.0zt3
            @Override // X.InterfaceC1916590zri
            public final boolean LIZ(Context context, Uri uri) {
                if (Intrinsics.areEqual(PoiGoodsDetailFallBackToFESetting.LIZ.getValue(), "poi_goods_detail_fall_back_to_fe_force_open")) {
                    if (uri != null && context != null) {
                        InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                        String str = (String) HostServiceUtilsKt.LJJJJLI().LIZ(String.class, null, "poi_goods_detail_h5_url");
                        if (str == null) {
                            str = "https://aweme.snssdk.com/falcon/poi_mwa/trade_detail?hide_nav_bar=1&trans_status_bar=1&should_full_screen=1";
                        }
                        interfaceC1507250pDULJJJJI.openSchema(context, C1489640ol5.LIZ(uri, str));
                        return true;
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1916590zri
            public final DitoPage LIZIZ(DitoPage ditoPage, C1916570zrg ditoApiBizResponse) {
                Map<String, DitoNode> nodes;
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
                Intrinsics.checkNotNullParameter(ditoApiBizResponse, "ditoApiBizResponse");
                Map<String, List<String>> layout = ditoPage.getLayout();
                if (layout == null || (nodes = ditoPage.getNodes()) == null || !Intrinsics.areEqual(PoiGoodsDetailUseNativeDetailPayFooterSetting.LIZ.getValue(), "poi_goods_detail_payfooter_to_native_force_open")) {
                    return ditoPage;
                }
                HashMap map = new HashMap(layout);
                List list = (List) map.get("footer");
                if (list != null) {
                    arrayList = new ArrayList(list);
                } else {
                    arrayList = new ArrayList();
                }
                arrayList.add("nativeDetailPayFooter");
                map.put("footer", arrayList);
                HashMap map2 = new HashMap(nodes);
                map2.put("nativeDetailPayFooter", new DitoNode("component", "nativeDetailPayFooter", false, "refresh", false, new C1279420jI1(new JsonObject()), 1, null, null, null, null, false, null, null, null, null, null, null));
                return new DitoPage(ditoPage.getPageInfo(), map, map2);
            }
        };
    }

    @Override // X.InterfaceC20810416Ot
    public C16MP LLLLLLJ() {
        return new C16MP() { // from class: X.16MQ
            @Override // X.C16MP
            public final DitoPage LIZ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                Intrinsics.checkNotNullParameter(params, "params");
                return null;
            }

            @Override // X.C16MP
            public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                return false;
            }

            @Override // X.C16MP
            public final boolean LIZJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C16MP
            public final C16O8 LIZLLL(InterfaceC1916910zsE context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // X.C16MP
            public final void LJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, DitoPage ditoPage, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C16MP
            public final boolean LJFF(InterfaceC1916910zsE context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return false;
            }

            @Override // X.C16MP
            public final void LJI(GoodsDetailBizContainerFragment context, DitoPage ditoPage) {
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
    }

    @Override // X.InterfaceC20810416Ot
    public InterfaceC1918250zuO U() {
        return new C1918240zuN();
    }

    @Override // X.InterfaceC20810416Ot
    public C16PT k3() {
        return new C20810816Ox();
    }

    @Override // X.InterfaceC20810416Ot
    public final C16PC Y() {
        C16OE[] c16oeArrLJJIFFI;
        C16PI c16pi = C16PK.LIZ;
        if (c16pi == null || (c16oeArrLJJIFFI = c16pi.LJJIFFI()) == null) {
            c16oeArrLJJIFFI = new C16OE[0];
        }
        return new C16OG(c16oeArrLJJIFFI);
    }

    @Override // X.InterfaceC20810416Ot
    public InterfaceC20811816Ph E3() {
        String[] strArrLJJIJIIJI;
        List list;
        C16PI c16pi = C16PK.LIZ;
        List listFilterNotNull = null;
        if (c16pi != null && (strArrLJJIJIIJI = c16pi.LJJIJIIJI()) != null && (list = ArraysKt___ArraysKt.toList(strArrLJJIJIIJI)) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        }
        return new DefaultPreloadManagerProvider(new C1916880zsB(C966820b9p.LIZ(), listFilterNotNull, false, false, null, null, 241));
    }

    @Override // X.InterfaceC20810416Ot
    public final InterfaceC20812516Po LLLZZIL() {
        C1918880zvP c1918880zvP = null;
        C1918860zvN c1918860zvN = (C1918860zvN) HostServiceUtilsKt.LJJJJLI().LIZ(C1918860zvN.class, null, "poi_goods_detail_tracker_detection");
        if (c1918860zvN == null) {
            c1918860zvN = new C1918860zvN(Boolean.FALSE, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        if (Intrinsics.areEqual(c1918860zvN.LIZ(), Boolean.TRUE)) {
            c1918880zvP = new C1918880zvP(c1918860zvN.LIZJ(), c1918860zvN.LIZIZ());
        }
        return new DefaultTrackManagerProvider(c1918880zvP);
    }
}
