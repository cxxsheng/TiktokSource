package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.common.api.opt.ECLiveClearScreen;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ProductPoiInfoHelper;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.ProductPriceInfo;
import com.bytedance.android.ec.model.PromotionDiscountPrice;
import com.bytedance.android.ec.model.event.sku.SkuRestoreStateUpdateEvent;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.sku.common.ability.SkuAbilityType;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.sku.outer.business.buynow.SkuOuterBuyNowOpenHelper;
import com.bytedance.android.shopping.sku.outer.business.cart.core.SkuOuterAddToCartHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.ALambdaS5S2400000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ddk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347930Ddk implements InterfaceC351540DjZ {
    public SkuParams LIZ;
    public final ISkuLiveService LIZIZ;
    public final Function2<SkuParams, Long, Unit> LIZJ;
    public final Function1<String, Unit> LIZLLL;
    public final Function1<SkuShowAndDismissState, Unit> LJ;
    public final Function1<SkuProductDetailInfo, Unit> LJFF;
    public final Function1<SkuCartResult, Unit> LJI;
    public final Function1<SkuCheckResult, Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;

    @Override // X.InterfaceC351540DjZ
    public final SkuParams LIZ() {
        return this.LIZ;
    }

    public final C349920Dgx LJIIJJI() {
        return C349900Dgv.LIZIZ(this.LIZ.getMonitorId());
    }

    @Override // X.InterfaceC351540DjZ
    public final void LJI(SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
    }

    public static void LJIIJ(int i, SkuParams skuParams) {
        ILiveCommerceService iLiveCommerceService;
        if (skuParams.getSceneType() == 201 && Intrinsics.areEqual(skuParams.getMethod(), "live_card_buy") && 1 != 0 && (iLiveCommerceService = (ILiveCommerceService) ECSdk.INSTANCE.getService(ILiveCommerceService.class)) != null) {
            Boolean boolValueOf = Boolean.valueOf(iLiveCommerceService.shouldUseClearScreenAbilityFromCard());
            if (boolValueOf.booleanValue()) {
                boolValueOf.booleanValue();
                ECLiveClearScreen.INSTANCE.clearScreen(i, "clear_screen_upon_card");
            }
        }
    }

    @Override // X.InterfaceC351540DjZ
    public final void LIZJ(Context context, SkuPageState skuPageState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(skuPageState, "skuPageState");
        Function1<SkuShowAndDismissState, Unit> function1 = this.LJ;
        if (function1 != null) {
            function1.invoke(new SkuShowAndDismissState(true, null, skuPageState));
        }
        if (ECSettingKeys.getECOM_SKU_JS_EVENT_OPT()) {
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "stage", "will_show");
            KtSafeMethodExtensionKt.safePut(jSONObject, "sku_session_id", this.LIZ.getSkuSessionId());
            ECLiveHybridUtil.enqueueEvent("ecom.sku.show", jSONObject);
        }
        LJIIJ(1, this.LIZ);
    }

    @Override // X.InterfaceC351540DjZ
    public final void LJFF(Context context, Map<String, ? extends Object> businessParamsMap) throws JSONException {
        long jLongValue;
        Long longOrNull;
        Long lLIZLLL;
        Long lLJI;
        Long lLIZIZ;
        String strLIZJ;
        Object objLIZ;
        C2039007s1 c2039007s1LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(businessParamsMap, "businessParamsMap");
        C0D1H c0d1hLIZ = C0D1O.LIZ(businessParamsMap);
        C339000DAp c339000DApLIZLLL = c0d1hLIZ.LIZLLL();
        Function1<SkuProductDetailInfo, Unit> function1 = this.LJFF;
        String str = "";
        if (function1 != null) {
            String strLIZIZ = c0d1hLIZ.LIZIZ();
            String strJoinToString$default = null;
            if (c339000DApLIZLLL != null) {
                lLIZLLL = c339000DApLIZLLL.LIZLLL();
                lLJI = c339000DApLIZLLL.LJI();
            } else {
                lLIZLLL = null;
                lLJI = null;
            }
            if (c339000DApLIZLLL != null) {
                lLIZIZ = c339000DApLIZLLL.LIZIZ();
            } else {
                lLIZIZ = null;
            }
            if (c339000DApLIZLLL == null || (strLIZJ = c339000DApLIZLLL.LIZJ()) == null) {
                strLIZJ = "";
            }
            String[] strArr = null;
            ProductPriceInfo productPriceInfo = new ProductPriceInfo(lLIZLLL, lLJI, new PromotionDiscountPrice(lLIZIZ, null, strLIZJ, ""), null, null, 24, null);
            if (c339000DApLIZLLL != null && (c2039007s1LIZ = c339000DApLIZLLL.LIZ()) != null) {
                objLIZ = c2039007s1LIZ.LIZ();
            } else {
                objLIZ = null;
            }
            List<C342870DPm> listLJFF = c0d1hLIZ.LJFF();
            if (listLJFF != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                Iterator<T> it = listLJFF.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C342870DPm) it.next()).LIZ());
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, " ", null, null, 0, null, null, 62, null);
            }
            List<String> listLIZJ = c0d1hLIZ.LIZJ();
            if (listLIZJ != null) {
                strArr = (String[]) listLIZJ.toArray(new String[0]);
            }
            function1.invoke(new SkuProductDetailInfo(strLIZIZ, productPriceInfo, objLIZ, strJoinToString$default, false, strArr, false, 64, null));
        }
        JSONArray jSONArray = new JSONArray();
        List<String> listLIZJ2 = c0d1hLIZ.LIZJ();
        if (listLIZJ2 != null) {
            for (Object obj : listLIZJ2) {
                if (obj == null) {
                    obj = "";
                }
                jSONArray.put(obj);
            }
        }
        JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(businessParamsMap);
        String strLJ = c0d1hLIZ.LJ();
        if (strLJ != null) {
            str = strLJ;
        }
        jSONObject.put("sku_session_id", str);
        String strLIZ = c0d1hLIZ.LIZ();
        if (strLIZ != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("combo_num", jLongValue);
        jSONObject.put("select_spec_ids", jSONArray);
        ECLiveHybridUtil.enqueueEvent("ecom.sku.spec.change", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.ArrayList] */
    @Override // X.InterfaceC351540DjZ
    public final void LIZLLL(Context context, PageFinder btmPageFinder, Map<String, ? extends Object> businessParamsMap) {
        String strLJII;
        C339000DAp c339000DApLIZLLL;
        String strLJ;
        String strLIZJ;
        C339000DAp c339000DApLIZLLL2;
        Long lLIZIZ;
        Long longOrNull;
        ?? EmptyList;
        Long lLIZLLL;
        Long longOrNull2;
        String strLJII2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        Intrinsics.checkNotNullParameter(businessParamsMap, "businessParamsMap");
        C347950Ddm c347950Ddm = new C347950Ddm(this.LIZ, businessParamsMap);
        long jLongValue = 0;
        long jLongValue2 = 1;
        String str = "";
        if (c347950Ddm.LIZ.isFromMatchPurchase()) {
            Function1<SkuCheckResult, Unit> function1 = this.LJII;
            if (function1 != null) {
                C339000DAp c339000DApLIZLLL3 = c347950Ddm.LIZJ.LIZLLL();
                if (c339000DApLIZLLL3 != null && (strLJII2 = c339000DApLIZLLL3.LJII()) != null) {
                    str = strLJII2;
                }
                List<C342870DPm> listLJ = c347950Ddm.LIZJ.LJ();
                if (listLJ != null) {
                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJ, 10));
                    Iterator it = listLJ.iterator();
                    while (it.hasNext()) {
                        EmptyList.add(((C342870DPm) it.next()).LIZ());
                    }
                } else {
                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                String strLIZ = c347950Ddm.LIZJ.LIZ();
                if (strLIZ != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ)) != null) {
                    jLongValue2 = longOrNull2.longValue();
                }
                C339000DAp c339000DApLIZLLL4 = c347950Ddm.LIZJ.LIZLLL();
                if (c339000DApLIZLLL4 != null && (lLIZLLL = c339000DApLIZLLL4.LIZLLL()) != null) {
                    jLongValue = lLIZLLL.longValue();
                }
                function1.invoke(new SkuCheckResult(str, EmptyList, jLongValue2, C347140DcT.LJ(jLongValue), c347950Ddm.LIZJ.LJFF()));
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder();
        List<C342870DPm> listLJ2 = c347950Ddm.LIZJ.LJ();
        if (listLJ2 != null) {
            for (C342870DPm c342870DPm : listLJ2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c342870DPm.LIZIZ());
                sb2.append(':');
                sb2.append(c342870DPm.LIZ());
                sb2.append(';');
                sb.append(StringBuilderCache.release(sb2));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String string2 = StringsKt__StringsKt.trim((CharSequence) string).toString();
        Function1<SkuCartResult, Unit> function12 = this.LJI;
        if (function12 != null) {
            C339000DAp c339000DApLIZLLL5 = c347950Ddm.LIZJ.LIZLLL();
            if (c339000DApLIZLLL5 == null || (strLJII = c339000DApLIZLLL5.LJII()) == null) {
                strLJII = "";
            }
            String strLIZ2 = c347950Ddm.LIZJ.LIZ();
            if (strLIZ2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ2)) != null) {
                jLongValue2 = longOrNull.longValue();
            }
            C339000DAp c339000DApLIZLLL6 = c347950Ddm.LIZJ.LIZLLL();
            if (c339000DApLIZLLL6 != null && (lLIZIZ = c339000DApLIZLLL6.LIZIZ()) != null) {
                jLongValue = lLIZIZ.longValue();
            }
            C339000DAp c339000DApLIZLLL7 = c347950Ddm.LIZJ.LIZLLL();
            if (c339000DApLIZLLL7 == null || (strLIZJ = c339000DApLIZLLL7.LIZJ()) == null || StringsKt__StringsKt.isBlank(strLIZJ) ? !((c339000DApLIZLLL = c347950Ddm.LIZJ.LIZLLL()) == null || (strLJ = c339000DApLIZLLL.LJ()) == null) : !((c339000DApLIZLLL2 = c347950Ddm.LIZJ.LIZLLL()) == null || (strLJ = c339000DApLIZLLL2.LIZJ()) == null)) {
                str = strLJ;
            }
            function12.invoke(new SkuCartResult(string2, strLJII, jLongValue2, jLongValue, str, c347950Ddm.LIZJ.LIZIZ(), c347950Ddm.LIZJ.LIZJ(), c347950Ddm.LIZJ.LJFF()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0057  */
    /* JADX WARN: Type inference failed for: r2v11, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.String] */
    @Override // X.InterfaceC351540DjZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(androidx.fragment.app.FragmentActivity r29, com.bytedance.android.btm.api.model.PageFinder r30, java.util.Map r31) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C347930Ddk.LIZIZ(androidx.fragment.app.FragmentActivity, com.bytedance.android.btm.api.model.PageFinder, java.util.Map):void");
    }

    @Override // X.InterfaceC351540DjZ
    public final void LJ(Context context, PageFinder btmPageFinder, Map<String, ? extends Object> businessParamsMap, String str) {
        long jLongValue;
        C339000DAp c339000DApLJIIJ;
        Long lLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        Intrinsics.checkNotNullParameter(businessParamsMap, "businessParamsMap");
        C347790DdW c347790DdW = new C347790DdW(this.LIZ, str, businessParamsMap, false);
        Function2<SkuParams, Long, Unit> function2 = this.LIZJ;
        if (function2 != null) {
            SkuParams skuParams = this.LIZ;
            C347810DdY c347810DdY = c347790DdW.LJ;
            if (c347810DdY != null && (c339000DApLJIIJ = c347810DdY.LJIIJ()) != null && (lLIZLLL = c339000DApLJIIJ.LIZLLL()) != null) {
                jLongValue = lLIZLLL.longValue();
            } else {
                jLongValue = 0;
            }
            function2.invoke(skuParams, Long.valueOf(jLongValue));
        }
        new SkuOuterBuyNowOpenHelper(context, c347790DdW, btmPageFinder, LJIIJJI()).LIZ();
    }

    @Override // X.InterfaceC351540DjZ
    public final void LJIIIIZZ(Context context, Map<String, ? extends Object> businessParamsMap, SkuPageState skuPageState, SkuAbilityType type) throws JSONException {
        String[] selectSkuKeys;
        Long longOrNull;
        String strLJII;
        SkuRestoreState skuState;
        SkuRestoreState skuState2;
        C349920Dgx c349920DgxLJIIJJI;
        C349910Dgw c349910Dgw;
        Integer numValueOf;
        String[] selectSkuKeys2;
        String[] selectSkuKeys3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(businessParamsMap, "businessParamsMap");
        Intrinsics.checkNotNullParameter(skuPageState, "skuPageState");
        Intrinsics.checkNotNullParameter(type, "type");
        C0D1H c0d1hLIZ = C0D1O.LIZ(businessParamsMap);
        List<String> listLIZJ = c0d1hLIZ.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLIZJ.iterator();
        while (true) {
            selectSkuKeys = null;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (str != null && str.length() != 0) {
                arrayList.add(str);
            } else {
                arrayList.add(null);
            }
        }
        String str2 = "";
        if (!arrayList.isEmpty()) {
            SkuRestoreState skuRestoreState = new SkuRestoreState(arrayList.size());
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            String strLIZ = c0d1hLIZ.LIZ();
            if (strLIZ != null) {
                longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strLIZ);
            } else {
                longOrNull = null;
            }
            C339000DAp c339000DApLIZLLL = c0d1hLIZ.LIZLLL();
            if (c339000DApLIZLLL != null) {
                strLJII = c339000DApLIZLLL.LJII();
            } else {
                strLJII = null;
            }
            skuRestoreState.saveSelectedSpec(strArr, longOrNull, strLJII, null, null, null, 1);
            Function1<SkuShowAndDismissState, Unit> function1 = this.LJ;
            if (function1 != null) {
                function1.invoke(new SkuShowAndDismissState(false, skuRestoreState, skuPageState));
            }
            if (!ECSettingKeys.getECOM_SKU_JS_EVENT_OPT() && (this.LJ == null || type == SkuAbilityType.BUYNOW)) {
                JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(businessParamsMap);
                KtSafeMethodExtensionKt.safePut(jSONObject, "sku_session_id", this.LIZ.getSkuSessionId());
                KtSafeMethodExtensionKt.safePut(jSONObject, "stage", "will_dismiss");
                KtSafeMethodExtensionKt.safePut(jSONObject, "close_type", Integer.valueOf(skuPageState.getCloseType()));
                ECLiveHybridUtil.enqueueEvent("ecom.sku.dismiss", jSONObject);
            }
            if (ECSettingKeys.getECOM_SKU_JS_EVENT_OPT()) {
                JSONObject jSONObject2 = ECHybridGsonUtilKt.toJSONObject(businessParamsMap);
                KtSafeMethodExtensionKt.safePut(jSONObject2, "sku_session_id", this.LIZ.getSkuSessionId());
                KtSafeMethodExtensionKt.safePut(jSONObject2, "stage", "will_dismiss");
                KtSafeMethodExtensionKt.safePut(jSONObject2, "close_type", Integer.valueOf(skuPageState.getCloseType()));
                ECLiveHybridUtil.enqueueEvent("ecom.sku.dismiss", jSONObject2);
            }
            String eventSessionId = this.LIZ.getEventSessionId();
            if (eventSessionId == null) {
                eventSessionId = "";
            }
            String skuSessionId = this.LIZ.getSkuSessionId();
            if (skuSessionId != null) {
                str2 = skuSessionId;
            }
            EventBusWrapper.post(new SkuRestoreStateUpdateEvent(eventSessionId, skuRestoreState, str2));
            if (this.LIZ.getSkuState() != null && (skuState = this.LIZ.getSkuState()) != null && skuState.hasSelectedSku() && (((skuState2 = this.LIZ.getSkuState()) == null || (selectSkuKeys3 = skuState2.getSelectSkuKeys()) == null || arrayList.size() != selectSkuKeys3.length) && (c349920DgxLJIIJJI = LJIIJJI()) != null && (c349910Dgw = c349920DgxLJIIJJI.LIZLLL) != null)) {
                SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.MINOR_BUSINESS_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("OPT2:内外skuState的数组数量不一致  外:");
                SkuRestoreState skuState3 = this.LIZ.getSkuState();
                if (skuState3 != null && (selectSkuKeys2 = skuState3.getSelectSkuKeys()) != null) {
                    numValueOf = Integer.valueOf(selectSkuKeys2.length);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("  内:");
                sb.append(arrayList.size());
                String strRelease = StringBuilderCache.release(sb);
                JSONObject jSONObject3 = new JSONObject();
                SkuRestoreState skuState4 = this.LIZ.getSkuState();
                if (skuState4 != null) {
                    selectSkuKeys = skuState4.getSelectSkuKeys();
                }
                jSONObject3.put("error_msg", ECHybridGsonUtilKt.toJSONString(selectSkuKeys));
                c349910Dgw.LIZ(skuErrorMonitorType, strRelease, jSONObject3);
            }
        } else {
            Function1<SkuShowAndDismissState, Unit> function12 = this.LJ;
            if (function12 != null) {
                function12.invoke(new SkuShowAndDismissState(false, null, skuPageState));
            }
            if (this.LJ == null) {
                String eventSessionId2 = this.LIZ.getEventSessionId();
                if (eventSessionId2 == null) {
                    eventSessionId2 = "";
                }
                String skuSessionId2 = this.LIZ.getSkuSessionId();
                if (skuSessionId2 != null) {
                    str2 = skuSessionId2;
                }
                EventBusWrapper.post(new SkuRestoreStateUpdateEvent(eventSessionId2, null, str2));
            }
        }
        LJIIJ(4, this.LIZ);
        if (!this.LIZ.isFromAnchorV3()) {
            ProductPoiInfoHelper.INSTANCE.clearSelectedData();
        }
    }

    @Override // X.InterfaceC351540DjZ
    public final void LJII(FragmentActivity context, PageFinder btmPageFinder, String baseSchema, String str, Map logData) {
        C349920Dgx c349920DgxLJIIJJI;
        C349910Dgw c349910Dgw;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        Intrinsics.checkNotNullParameter(baseSchema, "baseSchema");
        Intrinsics.checkNotNullParameter(logData, "logData");
        if ((str == null || StringsKt__StringsKt.isBlank(str)) && (c349920DgxLJIIJJI = LJIIJJI()) != null && (c349910Dgw = c349920DgxLJIIJJI.LIZLLL) != null) {
            c349910Dgw.LIZ(SkuErrorMonitorType.SERVER_BUSINESS_ERROR, "券面板缺少btm参数", null);
        }
        C348050Ddw.LIZ(new ALambdaS5S2400000_7(this, (C347930Ddk) logData, (Map<String, ? extends Object>) baseSchema, str, (String) btmPageFinder, (PageFinder) context, (Context) 2), baseSchema, new ALambdaS183S1100000_7(this, baseSchema, 36));
    }

    @Override // X.InterfaceC351540DjZ
    public final void LJIIIZ(Context context, View view, PageFinder btmPageFinder, SkuYataFragment disposableScope, Map businessParamsMap, C351310DjC skuAddCartListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(btmPageFinder, "btmPageFinder");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(businessParamsMap, "businessParamsMap");
        Intrinsics.checkNotNullParameter(skuAddCartListener, "skuAddCartListener");
        new SkuOuterAddToCartHelper(LJIIJJI(), disposableScope, new C349780Dgj(this.LIZ, btmPageFinder, businessParamsMap), view, this.LJI, skuAddCartListener, this.LJIIIIZZ).LIZLLL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C347930Ddk(SkuParams skuParams, ISkuLiveService iSkuLiveService, Function2<? super SkuParams, ? super Long, Unit> function2, Function1<? super String, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12, Function1<? super SkuProductDetailInfo, Unit> function13, Function1<? super SkuCartResult, Unit> function14, Function1<? super SkuCheckResult, Unit> function15, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
        this.LIZIZ = iSkuLiveService;
        this.LIZJ = function2;
        this.LIZLLL = function1;
        this.LJ = function12;
        this.LJFF = function13;
        this.LJI = function14;
        this.LJII = function15;
        this.LJIIIIZZ = function0;
    }
}
