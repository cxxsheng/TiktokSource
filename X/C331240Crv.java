package X;

import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv3.repository.dto.AdditionalInfoStruct;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionReInShopProductStruct;
import com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct;
import com.bytedance.android.shopping.anchorv3.repository.dto.RecommendLogInfo;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Crv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331240Crv extends CommonActionHandler<C319480CXn> {
    public final AnchorV4VM a;

    public C331240Crv(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c5  */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.android.ecom.arch.slice.action.CheckParamResult<X.C319480CXn> checkParam(com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r10, java.util.Map<java.lang.String, ? extends java.lang.Object> r11, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r12) {
        /*
            r9 = this;
            java.lang.String r0 = "action"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.android.ecom.arch.slice.action.CheckParamResult$Companion r7 = com.bytedance.android.ecom.arch.slice.action.CheckParamResult.Companion
            java.lang.String r8 = "params"
            r6 = 0
            if (r11 == 0) goto Lcc
            java.lang.Object r2 = r11.get(r8)
        L10:
            boolean r0 = r2 instanceof java.util.Map
            if (r0 == 0) goto Lc8
            java.util.Map r2 = (java.util.Map) r2
            if (r2 == 0) goto Lc9
            java.lang.String r0 = "is_instant_revision"
            java.lang.Object r1 = r2.get(r0)
        L1e:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto Lc5
            java.lang.String r1 = (java.lang.String) r1
        L24:
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r0 = "index"
            r5 = 0
            if (r1 != 0) goto L7e
            if (r11 == 0) goto L46
            java.lang.Object r0 = r11.get(r0)
            if (r0 == 0) goto L46
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L46
            java.lang.Double r0 = kotlin.text.StringsKt.toDoubleOrNull(r0)
            if (r0 == 0) goto L46
            double r0 = r0.doubleValue()
            int r5 = (int) r0
        L46:
            X.0CXn r3 = new X.0CXn
            X.0D1e r2 = X.C336550D1e.LIZ
            if (r11 == 0) goto L7c
            java.lang.String r0 = "item"
            java.lang.Object r1 = r11.get(r0)
        L52:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L7a
            java.util.Map r1 = (java.util.Map) r1
        L58:
            java.lang.Class<com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct> r0 = com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct.class
            r2.getClass()
            java.lang.Object r2 = X.C336550D1e.LIZ(r0, r1)
            com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct r2 = (com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct) r2
            if (r11 == 0) goto L78
            java.lang.Object r1 = r11.get(r8)
        L69:
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L70
            r6 = r1
            java.util.Map r6 = (java.util.Map) r6
        L70:
            r3.<init>(r2, r5, r6)
            com.bytedance.android.ecom.arch.slice.action.CheckParamResult r0 = r7.normalResult(r3)
            return r0
        L78:
            r1 = r6
            goto L69
        L7a:
            r1 = r6
            goto L58
        L7c:
            r1 = r6
            goto L52
        L7e:
            if (r11 == 0) goto L93
            java.lang.Object r1 = r11.get(r0)
            if (r1 == 0) goto L93
            boolean r0 = r1 instanceof java.lang.Number
            if (r0 == 0) goto L46
            java.lang.Number r1 = (java.lang.Number) r1
            if (r1 == 0) goto L46
            int r5 = r1.intValue()
            goto L46
        L93:
            if (r2 == 0) goto L96
            goto L98
        L96:
            r0 = r6
            goto Laa
        L98:
            java.lang.String r0 = "product_position"
            java.lang.Object r0 = r2.get(r0)     // Catch: java.lang.Throwable -> Lae
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lae
            int r5 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> Lae
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lae
        Laa:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lae
            goto Lc1
        Lae:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.sl.act1.pdp33"
            java.lang.String r0 = "f"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lc1:
            kotlin.Result.m1865boximpl(r0)
            goto L46
        Lc5:
            r1 = r6
            goto L24
        Lc8:
            r2 = r6
        Lc9:
            r1 = r6
            goto L1e
        Lcc:
            r2 = r6
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C331240Crv.checkParam(com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.util.Map, com.bytedance.android.ecom.arch.slice.action.ActionUIContext):com.bytedance.android.ecom.arch.slice.action.CheckParamResult");
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(ActionContext actionContext, SlcCommonAction action, C319480CXn c319480CXn, ActionUIContext actionUIContext) {
        final RecommendInShopProductStruct recommendInShopProductStruct;
        View view;
        Object obj;
        String strRelease;
        C319480CXn c319480CXn2 = c319480CXn;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        if (c319480CXn2 != null && (recommendInShopProductStruct = c319480CXn2.LIZ) != null && actionUIContext != null && (view = actionUIContext.getView()) != null) {
            final AnchorV4VM anchorV4VM = this.a;
            final Map<String, Object> map = c319480CXn2.LIZJ;
            int i = c319480CXn2.LIZIZ;
            String str = null;
            if (map != null) {
                obj = map.get("is_instant_revision");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            }
            if (anchorV4VM != null) {
                final BstItemBuilder bstItemBuilder = new BstItemBuilder(view);
                if (!TextUtils.isEmpty(str)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b8094.c140930.d123011_i");
                    sb.append(i + 1);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("a1.b8094.c14667.d7374_i");
                    sb2.append(i + 1);
                    strRelease = StringBuilderCache.release(sb2);
                }
                bstItemBuilder.setBtm(strRelease);
                bstItemBuilder.setEvent("show_product");
                bstItemBuilder.setUniqueKey(recommendInShopProductStruct);
                bstItemBuilder.setRuleKey("shopping");
                bstItemBuilder.setReporter(new IBstReporter() { // from class: X.0CxJ
                    @Override // com.bytedance.android.bst.api.IBstReporter
                    public final void report(String eventName, Map<Object, ? extends Object> params) {
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                        String sourceMethod;
                        String carrierSource;
                        Integer commodityType;
                        String productId;
                        String productId2;
                        String requestId;
                        RecommendLogInfo recommendLogInfo;
                        RecommendLogInfo recommendLogInfo2;
                        RecommendLogInfo recommendLogInfo3;
                        Object obj2;
                        String str2;
                        JSONObject jSONObjectLJIJI;
                        Intrinsics.checkNotNullParameter(eventName, "eventName");
                        Intrinsics.checkNotNullParameter(params, "params");
                        String recommendInfo = null;
                        if (ECSettingKeys.getPDP_RECOMMEND_GOODS_REMOVE_ENTRANCE_INFO()) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        } else {
                            LinkedTreeMap<String, Object> linkedTreeMapIm1 = anchorV4VM.im1();
                            if (linkedTreeMapIm1 != null) {
                                obj2 = linkedTreeMapIm1.get("entrance_info");
                            } else {
                                obj2 = null;
                            }
                            if ((obj2 instanceof String) && (str2 = (String) obj2) != null && (jSONObjectLJIJI = C337620D5h.LJIJI(str2)) != null) {
                                jSONObjectLJIJI.remove("creative_id");
                                jSONObjectLJIJI.remove("is_other_channel");
                                jSONObjectLJIJI.remove("log_extra");
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIJI);
                            } else {
                                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                            }
                        }
                        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                        AnchorV4VM anchorV4VM2 = anchorV4VM;
                        c326810Ckm.getClass();
                        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM2);
                        if (anchorV4TrackerImplLIZIZ != null) {
                            Pair[] pairArr = new Pair[15];
                            pairArr[0] = TuplesKt.to("ecom_group_type", "product_card");
                            CommonMeta commonMetaBl1 = anchorV4VM.bl1();
                            if (commonMetaBl1 != null) {
                                sourceMethod = commonMetaBl1.getSourceMethod();
                            } else {
                                sourceMethod = null;
                            }
                            pairArr[1] = TuplesKt.to("source_method", sourceMethod);
                            CommonMeta commonMetaBl12 = anchorV4VM.bl1();
                            if (commonMetaBl12 != null) {
                                carrierSource = commonMetaBl12.getCarrierSource();
                            } else {
                                carrierSource = null;
                            }
                            pairArr[2] = TuplesKt.to("carrier_source", carrierSource);
                            pairArr[3] = TuplesKt.to("tab_name", "store_recommend");
                            pairArr[4] = TuplesKt.to("ecom_entrance_form", "store_recommend");
                            pairArr[5] = TuplesKt.to("module_label", "store_recommend");
                            pairArr[6] = TuplesKt.to("source_page", "product_detail");
                            AdditionalInfoStruct additionalInfo = recommendInShopProductStruct.getAdditionalInfo();
                            if (additionalInfo != null && (recommendLogInfo3 = additionalInfo.getRecommendLogInfo()) != null) {
                                commodityType = recommendLogInfo3.getCommodityType();
                            } else {
                                commodityType = null;
                            }
                            pairArr[7] = TuplesKt.to("commodity_type", String.valueOf(commodityType));
                            PromotionReInShopProductStruct baseInfo = recommendInShopProductStruct.getBaseInfo();
                            if (baseInfo != null) {
                                productId = baseInfo.getProductId();
                            } else {
                                productId = null;
                            }
                            pairArr[8] = TuplesKt.to("commodity_id", productId);
                            PromotionReInShopProductStruct baseInfo2 = recommendInShopProductStruct.getBaseInfo();
                            if (baseInfo2 != null) {
                                productId2 = baseInfo2.getProductId();
                            } else {
                                productId2 = null;
                            }
                            pairArr[9] = TuplesKt.to("product_id", productId2);
                            AdditionalInfoStruct additionalInfo2 = recommendInShopProductStruct.getAdditionalInfo();
                            if (additionalInfo2 != null && (recommendLogInfo2 = additionalInfo2.getRecommendLogInfo()) != null) {
                                requestId = recommendLogInfo2.getRequestId();
                            } else {
                                requestId = null;
                            }
                            pairArr[10] = TuplesKt.to("request_id", requestId);
                            AdditionalInfoStruct additionalInfo3 = recommendInShopProductStruct.getAdditionalInfo();
                            if (additionalInfo3 != null && (recommendLogInfo = additionalInfo3.getRecommendLogInfo()) != null) {
                                recommendInfo = recommendLogInfo.getRecommendInfo();
                            }
                            pairArr[11] = TuplesKt.to("recommend_info", recommendInfo);
                            pairArr[12] = TuplesKt.to("entrance_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            pairArr[13] = TuplesKt.to("is_other_channel", "");
                            pairArr[14] = TuplesKt.to("btm", bstItemBuilder.getBtm());
                            Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                            C331240Crv c331240Crv = this;
                            Map<String, Object> map2 = map;
                            c331240Crv.getClass();
                            String bstTag = BstSDK.getBstTag("product_detail");
                            if (bstTag != null) {
                                mapMutableMapOf.put("bst_tag", bstTag);
                            }
                            if (map2 != null) {
                                for (Map.Entry<String, Object> entry : map2.entrySet()) {
                                    mapMutableMapOf.put(entry.getKey(), entry.getValue());
                                }
                            }
                            for (Map.Entry<Object, ? extends Object> entry2 : params.entrySet()) {
                                mapMutableMapOf.put(entry2.getKey().toString(), String.valueOf(entry2.getValue()));
                            }
                            anchorV4TrackerImplLIZIZ.LIZLLL = mapMutableMapOf;
                            AnchorV4TrackerImpl.LJ(anchorV4TrackerImplLIZIZ, "pdp_module_show");
                            anchorV4TrackerImplLIZIZ.LIZ(eventName, true, "", false, null);
                        }
                    }
                });
                BstSDK.INSTANCE.autoShowTrack(bstItemBuilder.build());
            }
        }
    }
}
