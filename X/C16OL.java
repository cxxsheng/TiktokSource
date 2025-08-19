package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPage;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultDitoApiRequestProvider;
import com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultPreloadManagerProvider;
import com.ss.android.ugc.aweme.trade.goods.container.impl.DefaultTrackManagerProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16OL, reason: invalid class name */
/* loaded from: classes38.dex */
public class C16OL implements C16OO {
    @Override // X.C16OO
    public final InterfaceC1916740zrx C2() {
        return new DefaultDitoApiRequestProvider();
    }

    @Override // X.C16OO
    public final InterfaceC2178208Yn J3() {
        return new InterfaceC2178208Yn() { // from class: X.16Vk
            public C20828016Vn LIZ;

            @Override // X.InterfaceC2178208Yn
            public final String LIZ() {
                String strLIZJ;
                C20828016Vn c20828016Vn = this.LIZ;
                if (c20828016Vn == null || (strLIZJ = c20828016Vn.LIZJ()) == null) {
                    return "aweme://lynxview?channel=groupon_lynx_detail_components&bundle=detail_pay_footer%2Ftemplate.js&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_detail_components%2Fdetail_pay_footer%2Ftemplate.js";
                }
                return strLIZJ;
            }

            @Override // X.InterfaceC2178208Yn
            public final String LIZIZ() {
                String strLIZIZ;
                C20828016Vn c20828016Vn = this.LIZ;
                if (c20828016Vn == null || (strLIZIZ = c20828016Vn.LIZIZ()) == null) {
                    return "aweme://lynxview/?channel=groupon_lynx_confirm_order_page&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Fgroupon_lynx_confirm_order_page%2Ftemplate.js&pre_page=detail_page&hide_nav_bar=1&trans_status_bar=1&dynamic=1&use_gecko_first=1&use_bdx_since=16.8.0&bundle=template.js";
                }
                return strLIZIZ;
            }

            @Override // X.InterfaceC2178208Yn
            public final String LIZJ() {
                String strLIZ;
                C20828016Vn c20828016Vn = this.LIZ;
                if (c20828016Vn == null || (strLIZ = c20828016Vn.LIZ()) == null) {
                    return "立即购买";
                }
                return strLIZ;
            }

            @Override // X.InterfaceC2178208Yn
            public final boolean LIZLLL() {
                Boolean boolLIZLLL;
                C20828016Vn c20828016Vn = this.LIZ;
                if (c20828016Vn != null && (boolLIZLLL = c20828016Vn.LIZLLL()) != null) {
                    return boolLIZLLL.booleanValue();
                }
                return true;
            }

            /* JADX WARN: Removed duplicated region for block: B:43:0x00b8  */
            @Override // X.InterfaceC2178208Yn
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJ(X.InterfaceC20812616Pp r14) {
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
                    r12 = 1
                    r8 = r13
                    r7.<init>(r8, r9, r10, r11, r12)
                    com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                    java.lang.Class<java.util.Map> r1 = java.util.Map.class
                    java.lang.String r0 = "poi_goods_detail_recovery_payfooter_config"
                    r6 = 0
                    java.lang.Object r2 = r2.getValueSafely(r0, r1, r6)
                    java.util.Map r2 = (java.util.Map) r2
                    if (r2 == 0) goto Lb8
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    java.lang.Object r0 = r7.invoke(r0, r0, r0)
                    java.lang.Object r1 = r2.get(r0)
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 != 0) goto L69
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    java.lang.Object r0 = r7.invoke(r1, r1, r0)
                    java.lang.Object r1 = r2.get(r0)
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 != 0) goto L69
                    if (r2 == 0) goto Lb8
                    java.lang.Boolean r1 = java.lang.Boolean.TRUE
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    java.lang.Object r0 = r7.invoke(r1, r0, r0)
                    java.lang.Object r1 = r2.get(r0)
                    java.util.Map r1 = (java.util.Map) r1
                    if (r1 != 0) goto L69
                    if (r2 == 0) goto Lb8
                    java.lang.String r0 = "default_config"
                    java.lang.Object r1 = r2.get(r0)
                    java.util.Map r1 = (java.util.Map) r1
                L69:
                    X.16Vn r5 = new X.16Vn
                    if (r1 == 0) goto Lb6
                    java.lang.String r0 = "click_url"
                    java.lang.Object r4 = r1.get(r0)
                L73:
                    boolean r0 = r4 instanceof java.lang.String
                    if (r0 == 0) goto Lb4
                    java.lang.String r4 = (java.lang.String) r4
                L79:
                    if (r1 == 0) goto Lb2
                    java.lang.String r0 = "button_title"
                    java.lang.Object r3 = r1.get(r0)
                L81:
                    boolean r0 = r3 instanceof java.lang.String
                    if (r0 == 0) goto Lb0
                    java.lang.String r3 = (java.lang.String) r3
                L87:
                    if (r1 == 0) goto Lae
                    java.lang.String r0 = "is_show"
                    java.lang.Object r2 = r1.get(r0)
                L8f:
                    boolean r0 = r2 instanceof java.lang.Boolean
                    if (r0 == 0) goto Lac
                    java.lang.Boolean r2 = (java.lang.Boolean) r2
                L95:
                    if (r1 == 0) goto Laa
                    java.lang.String r0 = "template_url"
                    java.lang.Object r1 = r1.get(r0)
                L9d:
                    boolean r0 = r1 instanceof java.lang.String
                    if (r0 == 0) goto La4
                    r6 = r1
                    java.lang.String r6 = (java.lang.String) r6
                La4:
                    r5.<init>(r4, r3, r2, r6)
                    r8.LIZ = r5
                    return
                Laa:
                    r1 = r6
                    goto L9d
                Lac:
                    r2 = r6
                    goto L95
                Lae:
                    r2 = r6
                    goto L8f
                Lb0:
                    r3 = r6
                    goto L87
                Lb2:
                    r3 = r6
                    goto L81
                Lb4:
                    r4 = r6
                    goto L79
                Lb6:
                    r4 = r6
                    goto L73
                Lb8:
                    r1 = r6
                    goto L69
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20827716Vk.LJ(X.16Pp):void");
            }
        };
    }

    @Override // X.C16OO
    public final InterfaceC1916600zrj L3() {
        return new InterfaceC1916600zrj() { // from class: X.0zt2
            @Override // X.InterfaceC1916600zrj
            public final boolean LIZ(Context context, Uri uri) {
                if (Intrinsics.areEqual(SettingsManager.getInstance().getStringValue("poi_goods_detail_fall_back_to_fe", ""), "poi_goods_detail_fall_back_to_fe_force_open")) {
                    if (uri != null && context != null) {
                        String stringValue = SettingsManager.getInstance().getStringValue("poi_goods_detail_h5_url", "https://aweme.snssdk.com/falcon/poi_mwa/trade_detail?hide_nav_bar=1&trans_status_bar=1&should_full_screen=1");
                        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                        SmartRouter.buildRoute(context, C1489630ol4.LIZ(uri, stringValue)).open();
                        return true;
                    }
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1916600zrj
            public final DitoPage LIZIZ(DitoPage ditoPage, C1916580zrh ditoApiBizResponse) {
                Map<String, DitoNode> nodes;
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(ditoPage, "ditoPage");
                Intrinsics.checkNotNullParameter(ditoApiBizResponse, "ditoApiBizResponse");
                Map<String, List<String>> layout = ditoPage.getLayout();
                if (layout == null || (nodes = ditoPage.getNodes()) == null || !Intrinsics.areEqual(SettingsManager.getInstance().getStringValue("poi_goods_detail_payfooter_to_native", ""), "poi_goods_detail_payfooter_to_native_force_open")) {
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
                map2.put("nativeDetailPayFooter", new DitoNode("component", "nativeDetailPayFooter", false, "refresh", false, new C1279410jI0(new JsonObject()), 1, null, null, null, null, false, null, null, null, null, null, null));
                return new DitoPage(ditoPage.getPageInfo(), map, map2);
            }
        };
    }

    @Override // X.C16OO
    public C16MR LLLLLLJ() {
        return new C16MR() { // from class: X.16MS
            @Override // X.C16MR
            public final DitoPage LIZ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                Intrinsics.checkNotNullParameter(params, "params");
                return null;
            }

            @Override // X.C16MR
            public final boolean LIZIZ(DetailEnterPage detailEnterPage) {
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                return false;
            }

            @Override // X.C16MR
            public final boolean LIZJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params) {
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // X.C16MR
            public final boolean LIZLLL(InterfaceC1918100zu9 context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return false;
            }

            @Override // X.C16MR
            public final void LJ(String activityId, DetailEnterPage detailEnterPage, Map<String, String> params, DitoPage ditoPage) {
                Intrinsics.checkNotNullParameter(activityId, "activityId");
                Intrinsics.checkNotNullParameter(detailEnterPage, "detailEnterPage");
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C16MR
            public final void LJFF(GoodsDetailBizContainerFragment context, DitoPage ditoPage) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.C16MR
            public final C16O9 LJI(InterfaceC1918100zu9 context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }
        };
    }

    @Override // X.C16OO
    public InterfaceC20806616Nh U() {
        return new C20806516Ng();
    }

    @Override // X.C16OO
    public C16PL k3() {
        return new C16O3();
    }

    @Override // X.C16OO
    public final InterfaceC20813116Pu Y() {
        return new C16OF(C16PJ.LJII());
    }

    @Override // X.C16OO
    public InterfaceC20811916Pi E3() {
        String[] strArrLJJIJIIJI;
        List list;
        String[] strArr = C16PJ.LIZ;
        List listFilterNotNull = null;
        C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
        if (c16pi != null && (strArrLJJIJIIJI = c16pi.LJJIJIIJI()) != null && (list = ArraysKt___ArraysKt.toList(strArrLJJIJIIJI)) != null) {
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        }
        return new DefaultPreloadManagerProvider(new C1918070zu6(0, 0, listFilterNotNull, false, false, null, null, 241));
    }

    @Override // X.C16OO
    public final InterfaceC20812616Pp LLLZZIL() {
        new Object() { // from class: X.16ON
        }.getClass();
        C1918890zvQ c1918890zvQ = null;
        C1918870zvO c1918870zvO = (C1918870zvO) SettingsManager.getInstance().getValueSafely("poi_goods_detail_tracker_detection", C1918870zvO.class, null);
        if (c1918870zvO == null) {
            c1918870zvO = new C1918870zvO(Boolean.FALSE, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
        }
        if (Intrinsics.areEqual(c1918870zvO.LIZ(), Boolean.TRUE)) {
            c1918890zvQ = new C1918890zvQ(c1918870zvO.LIZJ(), c1918870zvO.LIZIZ());
        }
        return new DefaultTrackManagerProvider(c1918890zvQ);
    }
}
