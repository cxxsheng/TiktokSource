package com.bytedance.android.ec.common.impl.order;

import X.C280700Asb;
import X.C337230D3u;
import X.C337260D3x;
import X.C337620D5h;
import X.C350400Dhj;
import X.InterfaceC337280D3z;
import android.view.View;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.buynow.OrderSchemaNotSupportException;
import com.bytedance.android.ec.core.hybrid.utils.ECMegaUrlDataUtils;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.entranceinfo.IEntranceInfo;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.order.UltimateBuySingleSkuParams;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.model.sku.SkuSchemaCategory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class OrderSchema implements IOrderSchema {
    public final UrlBuilderV2 a;
    public final EntranceInfoScene b;
    public final String c;
    public UltimateBuySingleSkuParams d;
    public boolean e;
    public final Set<String> f;
    public final Set<String> g;
    public JSONObject h;
    public C337260D3x i;
    public C337260D3x j;
    public JSONObject k;
    public JSONObject l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f5288m;
    public InterfaceC337280D3z n;
    public JSONArray o;

    @Override // X.InterfaceC349760Dgh
    @Deprecated(message = "空实现，新架构使用", replaceWith = @ReplaceWith(expression = "getMegaObjectInStringWithFilter", imports = {}))
    public final Map<String, Object> getMegaObject() {
        return null;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void markInBuyNowSide() {
        this.e = true;
    }

    @Override // X.InterfaceC349760Dgh
    @Deprecated(message = "空实现，新架构使用", replaceWith = @ReplaceWith(expression = "setFixedEntranceInfo()", imports = {}))
    public final void setFixEntranceInfoStr(String entranceInfo) {
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final JSONObject LIZ() {
        return this.k;
    }

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final InterfaceC337280D3z getCacheKey() {
        return this.n;
    }

    @Override // X.C0D14
    public final IEntranceInfo getEntranceInfo() {
        return this.j;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final EntranceInfoScene getEntranceInfoSceneOnly() {
        return this.b;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final UltimateBuySingleSkuParams getUltimateBuySingleSkuParams() {
        return this.d;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final JSONObject LJIIIZ() {
        return LJIILL();
    }

    @Override // X.InterfaceC349760Dgh
    public final String getFixEntranceInfoStr() {
        return String.valueOf(this.k);
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final String getHost() {
        return this.a.getHost();
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final String getOriginSchemaUrl() {
        String str = this.c;
        if (str == null) {
            return "null";
        }
        return str;
    }

    @Override // X.InterfaceC349760Dgh
    @Deprecated(message = "空实现, 新架构使用")
    public final Map<String, String> getSimplifyQueryParams() {
        return new LinkedHashMap();
    }

    @Override // X.InterfaceC349760Dgh
    @Deprecated(message = "空实现，新架构使用", replaceWith = @ReplaceWith(expression = "skuLogDataInMega()", imports = {}))
    public final Map<String, Object> getSkuLogData() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.C0D14
    public final Map<String, Object> recordInfo() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC349760Dgh
    @Deprecated(message = "空实现，新架构使用")
    public final Map<String, Object> skuBuyTimestamp() {
        return new LinkedHashMap();
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final JSONObject adInfoInMega() {
        return (JSONObject) this.f5288m.getValue();
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final String formatToUrl() throws JSONException {
        LJIIJJI();
        return this.a.toString();
    }

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final String getMegaObjectJsonString() throws JSONException {
        LJIIL();
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        if (jSONObjectLJIILIIL != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final boolean hasMegaObject() {
        if (LJIILIIL() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final boolean isNativeBuyNow() {
        return Intrinsics.areEqual(this.a.getHost(), "buy_now");
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final boolean isYataBuyNow() {
        if (!isNativeBuyNow() && !isH5BuyNow()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void LIZLLL() {
        if (this.g.contains("sku_log_data")) {
            this.l = null;
            JSONObject jSONObjectLJIILIIL = LJIILIIL();
            if (jSONObjectLJIILIIL != null) {
                jSONObjectLJIILIIL.remove("sku_log_data");
            }
        }
        JSONObject jSONObjectLJIILIIL2 = LJIILIIL();
        if (jSONObjectLJIILIIL2 != null) {
            jSONObjectLJIILIIL2.remove("sku_log_data");
        }
    }

    public final JSONObject LJIILIIL() {
        if (this.h == null) {
            this.h = StringExtensionsKt.toJSONObjectOrNull(this.a.getQuery("mega_object"));
        }
        return this.h;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final IEntranceInfo entranceInfoInUrl() {
        if (this.i == null) {
            this.i = new C337260D3x(this, C337230D3u.LIZ(this.b, this.a.getQuery("entrance_info")));
        }
        return this.i;
    }

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final Map<String, String> getAllQueryParams() throws JSONException {
        if (!this.e && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            ECExceptionMonitor.ensureNotReachHere(new OrderSchemaNotSupportException("不支序列化"));
        }
        LJIIJJI();
        return this.a.getMMap();
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final boolean LIZIZ() {
        String str = this.a.getMMap().get("ultimate_buy_ab");
        String str2 = "0";
        if (str == null) {
            str = "0";
        }
        int iLJIILJJIL = C337620D5h.LJIILJJIL(str, 0);
        String str3 = this.a.getMMap().get("ultimate_buy_version");
        if (str3 != null) {
            str2 = str3;
        }
        int iLJIILJJIL2 = C337620D5h.LJIILJJIL(str2, 0);
        if (iLJIILJJIL <= 0 || iLJIILJJIL2 <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void LJ() {
        JSONArray jSONArrayLJIILJJIL = LJIILJJIL();
        if (jSONArrayLJIILJJIL != null && jSONArrayLJIILJJIL.length() > 0) {
            UrlBuilderV2 urlBuilderV2 = this.a;
            String value = SkuSchemaCategory.KEY_PASS_THROUGH.getValue();
            String string = jSONArrayLJIILJJIL.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            urlBuilderV2.addOrReplaceParam(value, string);
        }
        this.o = null;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final JSONObject LJIIJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ECMegaUrlDataUtils.INSTANCE.getClass();
        for (String str : ECMegaUrlDataUtils.LIZIZ) {
            String str2 = this.a.getMMap().get(str);
            if (str2 != null) {
                jSONObject.put(str, str2);
            }
            this.a.removeParam(str);
        }
        return jSONObject;
    }

    public final void LJIIL() throws JSONException {
        JSONObject jSONObjectLJIILIIL;
        JSONObject jSONObjectLJIILIIL2;
        C337260D3x c337260D3x = this.j;
        if (c337260D3x != null && (jSONObjectLJIILIIL2 = LJIILIIL()) != null) {
            jSONObjectLJIILIIL2.put("entrance_info", c337260D3x.getEntranceInfoString());
        }
        JSONObject jSONObjectLJIILL = LJIILL();
        if (jSONObjectLJIILL != null && (jSONObjectLJIILIIL = LJIILIIL()) != null) {
            jSONObjectLJIILIIL.put("sku_log_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILL));
        }
    }

    public final JSONArray LJIILJJIL() {
        JSONArray jSONArray;
        if (this.o == null) {
            String query = this.a.getQuery(SkuSchemaCategory.KEY_PASS_THROUGH.getValue());
            if (!(!Intrinsics.areEqual(query, "null")) || query == null || (jSONArray = C337620D5h.LJIILLIIL(query)) == null) {
                jSONArray = new JSONArray();
            }
            this.o = jSONArray;
        }
        return this.o;
    }

    public final JSONObject LJIILL() {
        JSONObject jSONObject;
        String strOptString;
        if (this.l == null) {
            JSONObject jSONObjectLJIILIIL = LJIILIIL();
            if (jSONObjectLJIILIIL == null || (strOptString = jSONObjectLJIILIIL.optString("sku_log_data")) == null || (jSONObject = StringExtensionsKt.toJSONObjectOrNull(strOptString)) == null) {
                jSONObject = new JSONObject();
            }
            this.l = jSONObject;
        }
        return this.l;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final IEntranceInfo entranceInfoInMega() {
        String strOptString;
        if (this.j == null) {
            EntranceInfoScene entranceInfoScene = this.b;
            JSONObject jSONObjectLJIILIIL = LJIILIIL();
            if (jSONObjectLJIILIIL != null) {
                strOptString = jSONObjectLJIILIIL.optString("entrance_info");
            } else {
                strOptString = null;
            }
            this.j = new C337260D3x(this, C337230D3u.LIZ(entranceInfoScene, strOptString));
        }
        return this.j;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final boolean isH5BuyNow() {
        String str = this.a.getMMap().get("url");
        Boolean boolValueOf = null;
        if (str != null) {
            boolValueOf = Boolean.valueOf(StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "ecommerce_buynow_yata/html/index.html", false, 2, (Object) null));
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0055  */
    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJII() {
        /*
            r13 = this;
            java.lang.String r10 = "url.coupon.log_data"
            java.lang.String r9 = "to"
            org.json.JSONArray r8 = r13.LJIILJJIL()
            r12 = 0
            if (r8 == 0) goto L66
            int r7 = r8.length()
            r6 = 0
        L10:
            if (r6 >= r7) goto L66
            org.json.JSONObject r5 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r8, r6)
            java.lang.String r0 = "getJSONObject(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            org.json.JSONArray r11 = r5.optJSONArray(r9)
            if (r11 == 0) goto L55
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> L3b
            r4.<init>()     // Catch: java.lang.Exception -> L3b
            int r3 = r11.length()     // Catch: java.lang.Exception -> L3b
            r2 = 0
        L2b:
            if (r2 >= r3) goto L4b
            java.lang.Object r1 = r11.opt(r2)     // Catch: java.lang.Exception -> L3b
            boolean r0 = r1 instanceof java.lang.String     // Catch: java.lang.Exception -> L3b
            if (r0 == 0) goto L38
            r4.add(r1)     // Catch: java.lang.Exception -> L3b
        L38:
            int r2 = r2 + 1
            goto L2b
        L3b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.com.im.ord.OrderSchema"
            java.lang.String r2 = "getPassThrough"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r4 = r12
        L4b:
            if (r4 == 0) goto L55
            boolean r0 = r4.contains(r10)
            r1 = 1
            if (r0 != r1) goto L55
            goto L56
        L55:
            r1 = 0
        L56:
            if (r1 == 0) goto L63
            java.lang.String r0 = "data"
            java.lang.String r0 = r5.optString(r0)
            java.lang.String r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.takeIfNotEmpty(r0)
            return r0
        L63:
            int r6 = r6 + 1
            goto L10
        L66:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.order.OrderSchema.LJII():java.lang.String");
    }

    public final void LJIIJJI() throws JSONException {
        LJIIL();
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        if (jSONObjectLJIILIIL != null) {
            UrlBuilderV2 urlBuilderV2 = this.a;
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIILIIL);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            urlBuilderV2.addOrReplaceParam("mega_object", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        JSONArray jSONArrayLJIILJJIL = LJIILJJIL();
        if (jSONArrayLJIILJJIL != null && jSONArrayLJIILJJIL.length() > 0) {
            UrlBuilderV2 urlBuilderV22 = this.a;
            String value = SkuSchemaCategory.KEY_PASS_THROUGH.getValue();
            String string = jSONArrayLJIILJJIL.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            urlBuilderV22.addOrReplaceParam(value, string);
        }
        C337260D3x c337260D3x = this.i;
        if (c337260D3x != null) {
            this.a.addOrReplaceParam("entrance_info", c337260D3x.getEntranceInfoString());
        }
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void LIZJ(JSONObject jSONObject) {
        this.k = jSONObject;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void LJIIIIZZ(C350400Dhj cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.n = cacheKey;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void setUltimateBuySingleSkuParams(UltimateBuySingleSkuParams ultimateBuySingleSkuParams) {
        Intrinsics.checkNotNullParameter(ultimateBuySingleSkuParams, "ultimateBuySingleSkuParams");
        this.d = ultimateBuySingleSkuParams;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void updateMegaObject(JSONObject megaObject) {
        Intrinsics.checkNotNullParameter(megaObject, "megaObject");
        this.h = megaObject;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final boolean containsQueryName(String queryName) {
        Intrinsics.checkNotNullParameter(queryName, "queryName");
        return this.a.getMMap().containsKey(queryName);
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void reportEntranceInfoDiff(final Function0<Unit> asyncCallback) {
        Intrinsics.checkNotNullParameter(asyncCallback, "asyncCallback");
        AsyncTaskKt.asyncEventWithoutLibra("entrance_info_diff", new Runnable() { // from class: X.0D3y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                asyncCallback.invoke();
            }
        });
    }

    @Override // com.bytedance.android.ec.model.order.IBuyNowQuery
    public final String getQueryParam(String queryName) {
        Intrinsics.checkNotNullParameter(queryName, "queryName");
        if (this.f.contains(queryName) && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不支持直接获取 ");
            sb.append(queryName);
            ECExceptionMonitor.ensureNotReachHere(new OrderSchemaNotSupportException(StringBuilderCache.release(sb)));
        }
        return this.a.getMMap().get(queryName);
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final Object getValueInMegaObject(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.f.contains(key) && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不支持直接获取 ");
            sb.append(key);
            ECExceptionMonitor.ensureNotReachHere(new OrderSchemaNotSupportException(StringBuilderCache.release(sb)));
        }
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        if (jSONObjectLJIILIIL != null) {
            return jSONObjectLJIILIIL.opt(key);
        }
        return null;
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final String getMegaObjectInStringWithFilter(Set<String> filterKeys) throws JSONException {
        Object objOpt;
        Intrinsics.checkNotNullParameter(filterKeys, "filterKeys");
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        if (jSONObjectLJIILIIL == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        Iterator<String> itKeys = jSONObjectLJIILIIL.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (!filterKeys.contains(next)) {
                JSONObject jSONObjectLJIILIIL2 = LJIILIIL();
                if (jSONObjectLJIILIIL2 != null) {
                    objOpt = jSONObjectLJIILIIL2.opt(next);
                } else {
                    objOpt = null;
                }
                jSONObject.put(next, objOpt);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0029  */
    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void removeParam(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.util.Set<java.lang.String> r0 = r3.f
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto L41
            int r2 = r4.hashCode()
            r0 = -1613114217(0xffffffff9fd9d497, float:-9.2254775E-20)
            r1 = 0
            if (r2 == r0) goto L52
            r0 = 782567340(0x2ea507ac, float:7.504694E-11)
            if (r2 == r0) goto L47
            r0 = 2013228997(0x77ff6fc5, float:1.03617395E34)
            if (r2 != r0) goto L29
            java.lang.String r0 = "log_data"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L41
        L29:
            com.bytedance.android.ec.core.buynow.OrderSchemaNotSupportException r2 = new com.bytedance.android.ec.core.buynow.OrderSchemaNotSupportException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "需要清空缓存 "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r2)
        L41:
            com.bytedance.android.ec.core.utils.UrlBuilderV2 r0 = r3.a
            r0.removeParam(r4)
            return
        L47:
            java.lang.String r0 = "mega_object"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L29
            r3.h = r1
            goto L41
        L52:
            java.lang.String r0 = "entrance_info"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L29
            r3.i = r1
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.order.OrderSchema.removeParam(java.lang.String):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OrderSchema(String originUrl, EntranceInfoScene entranceInfoScene) {
        this(new UrlBuilderV2(originUrl), entranceInfoScene);
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        this.c = originUrl;
    }

    @Override // X.InterfaceC349760Dgh
    public final void putValueInSkuLogData(String str, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        JSONObject jSONObjectLJIILL = LJIILL();
        if (jSONObjectLJIILL != null) {
            KtSafeMethodExtensionKt.safePut(jSONObjectLJIILL, "page_type", value);
        }
    }

    public OrderSchema(UrlBuilderV2 urlBuilder, EntranceInfoScene entranceInfoScene) {
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        this.a = urlBuilder;
        this.b = entranceInfoScene;
        this.f = SetsKt__SetsKt.setOf((Object[]) new String[]{"mega_object", "entrance_info", "log_data", "sku_log_data"});
        this.g = SetsKt__SetsKt.setOf((Object[]) new String[]{"entrance_info", "log_data", "adinfojson", "sku_log_data"});
        this.f5288m = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS838S0100000_7(this, 1));
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void LJI(String data, List to) {
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(data, "data");
        JSONArray jSONArrayLJIILJJIL = LJIILJJIL();
        if (jSONArrayLJIILJJIL != null) {
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "to", C337620D5h.LJIILL(to));
            KtSafeMethodExtensionKt.safePut(jSONObject, "data", data);
            jSONArrayLJIILJJIL.put(jSONObject);
        }
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void putValueInMegaObject(String key, Object obj) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        if (this.g.contains(key) && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不支持直接往 MegaObject 塞 ");
            sb.append(key);
            ECExceptionMonitor.ensureNotReachHere(new OrderSchemaNotSupportException(StringBuilderCache.release(sb)));
        }
        JSONObject jSONObjectLJIILIIL = LJIILIIL();
        if (jSONObjectLJIILIIL != null) {
            jSONObjectLJIILIIL.put(key, obj);
        }
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema, com.bytedance.android.ec.model.order.IBuyNowQuery
    public final void replaceOrAppendParam(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.f.contains(key) && ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("不支持直接更新 ");
            sb.append(key);
            ECExceptionMonitor.ensureNotReachHere(new OrderSchemaNotSupportException(StringBuilderCache.release(sb)));
        }
        this.a.addOrReplaceParam(key, value);
    }

    @Override // X.C0D14
    public final void appendBtmToken(View view, String btmId, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        BcmParams bcmParamsFromMap = BcmParams.Companion.fromMap(map);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(btmSDK.createJumpSourceBtmToken(btmId, pageFinderVia, bcmParamsFromMap));
        if (strTakeIfNotEmpty != null) {
            replaceOrAppendParam("source_btm_token", strTakeIfNotEmpty);
        }
    }

    @Override // com.bytedance.android.ec.model.order.IOrderSchema
    public final void LJFF(int i, String to, String data) {
        JSONArray jSONArrayLJIILJJIL;
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 1 && (jSONArrayLJIILJJIL = LJIILJJIL()) != null) {
            int length = jSONArrayLJIILJJIL.length();
            boolean z = false;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayLJIILJJIL, i2);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("to");
                if (jSONArrayOptJSONArray != null) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        int length2 = jSONArrayOptJSONArray.length();
                        for (int i3 = 0; i3 < length2; i3++) {
                            Object objOpt = jSONArrayOptJSONArray.opt(i3);
                            if (objOpt instanceof String) {
                                arrayList.add(objOpt);
                            }
                        }
                        if (arrayList.contains(to)) {
                            JSONObject jSONObject2 = StringExtensionsKt.toJSONObject(jSONObject.optString("data"));
                            C280700Asb.LIZIZ(jSONObject2, StringExtensionsKt.toJSONObject(data), false);
                            KtSafeMethodExtensionKt.safePut(jSONObject, "data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            z = true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.ord.OrderSchema", "appendPassThrough", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            if (z) {
                return;
            }
        }
        JSONArray jSONArrayLJIILJJIL2 = LJIILJJIL();
        if (jSONArrayLJIILJJIL2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(to);
            KtSafeMethodExtensionKt.safePut(jSONObject3, "to", jSONArray);
            KtSafeMethodExtensionKt.safePut(jSONObject3, "data", data);
            jSONArrayLJIILJJIL2.put(jSONObject3);
        }
    }
}
