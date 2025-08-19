package X;

import android.net.Uri;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.sku.SkuOrderParamsKt;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0D0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336370D0m {
    public final Uri LIZ;
    public final Map<String, Object> LIZIZ;
    public final ArrayList<Map<String, Object>> LIZJ;
    public final String LIZLLL;

    public final String LIZIZ() {
        String str;
        Map map;
        Object obj = this.LIZIZ.get("biz_context");
        Object obj2 = null;
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            obj2 = map.get("scene_type");
        }
        if (!(obj2 instanceof String) || (str = (String) obj2) == null) {
            return "";
        }
        return str;
    }

    public final Uri LIZ() {
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), this.LIZJ);
        if (json != null) {
            this.LIZIZ.put(this.LIZLLL, json);
        }
        ECUrlUtil eCUrlUtil = ECUrlUtil.INSTANCE;
        Uri uri = this.LIZ;
        Map<String, Object> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() instanceof Map) {
                String json2 = GsonProtectorUtils.toJson(GsonHelper.get(), entry.getValue());
                String key = entry.getKey();
                String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(json2);
                if (strTakeIfNotEmpty == null) {
                    strTakeIfNotEmpty = entry.getValue().toString();
                }
                linkedHashMap.put(key, strTakeIfNotEmpty);
            } else {
                linkedHashMap.put(entry.getKey(), entry.getValue().toString());
            }
        }
        return eCUrlUtil.replaceOrAppendParameters(uri, linkedHashMap);
    }

    public static Map LIZJ(Object obj) {
        Map mutableMap;
        Map map;
        if (TypeIntrinsics.isMutableMap(obj)) {
            if (!TypeIntrinsics.isMutableMap(obj) || (map = (Map) obj) == null) {
                return new LinkedHashMap();
            }
            return map;
        }
        if (obj instanceof String) {
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) obj);
            if (jSONObjectOrNull != null && (mutableMap = MapsKt__MapsKt.toMutableMap(StringExtensionsKt.LJFF(jSONObjectOrNull))) != null) {
                return mutableMap;
            }
            return new LinkedHashMap();
        }
        return new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C336370D0m(android.net.Uri r9) {
        /*
            r8 = this;
            java.lang.String r4 = "c.b.a.sh.sl.act1.pdp4"
            java.lang.String r3 = "1"
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r8.<init>()
            r8.LIZ = r9
            java.lang.String r0 = "pass_through"
            r8.LIZLLL = r0
            r5 = 0
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L4d
            r1.<init>()     // Catch: java.lang.Throwable -> L4d
            java.util.Set r2 = r9.getQueryParameterNames()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "getQueryParameterNames(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Throwable -> L4d
            java.util.Iterator r7 = r2.iterator()     // Catch: java.lang.Throwable -> L4d
        L25:
            boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L49
            java.lang.Object r6 = r7.next()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L4d
            if (r6 == 0) goto L25
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Throwable -> L4d
            if (r0 != 0) goto L25
            java.lang.String r2 = r9.getQueryParameter(r6)     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L25
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)     // Catch: java.lang.Throwable -> L4d
            if (r0 != 0) goto L25
            r1.put(r6, r2)     // Catch: java.lang.Throwable -> L4d
            goto L25
        L49:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L4d
            goto L5c
        L4d:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "quigqma"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r2)
            kotlin.Result.m1866constructorimpl(r1)
        L5c:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L63
            r1 = r5
        L63:
            java.util.HashMap r1 = (java.util.HashMap) r1
            if (r1 != 0) goto L6c
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
        L6c:
            r8.LIZIZ = r1
            java.lang.String r0 = r8.LIZLLL
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto Lb1
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto Lb1
            java.lang.String r0 = r8.LIZLLL
            java.lang.Object r0 = r1.get(r0)
            if (r0 == 0) goto L88
            java.lang.String r5 = r0.toString()
        L88:
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != 0) goto Lb1
            com.google.gson.Gson r2 = com.bytedance.android.ec.core.utils.GsonHelper.get()     // Catch: java.lang.Exception -> Lb7
            java.lang.String r0 = r8.LIZLLL     // Catch: java.lang.Exception -> Lb7
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Exception -> Lb7
            java.lang.String r1 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> Lb7
            X.01Rf r0 = new X.01Rf     // Catch: java.lang.Exception -> Lb7
            r0.<init>()     // Catch: java.lang.Exception -> Lb7
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> Lb7
            java.lang.Object r1 = r2.fromJson(r1, r0)     // Catch: java.lang.Exception -> Lb7
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Exception -> Lb7
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Exception -> Lb7
            goto Lc6
        Lb1:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lcb
        Lb7:
            r2 = move-exception
            java.lang.String r1 = "<i"
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r1, r0, r3)
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r2)
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        Lc6:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>(r1)
        Lcb:
            r8.LIZJ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C336370D0m.<init>(android.net.Uri):void");
    }

    public final void LJ(List<? extends Map<String, Object>> list) {
        List list2;
        ArrayList arrayList;
        if (list == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map<String, Object> map : list) {
            Iterator<Map<String, Object>> it = this.LIZJ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            boolean z = false;
            while (it.hasNext()) {
                Map<String, Object> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Map<String, Object> map2 = next;
                Object obj = map.get("to");
                if ((obj instanceof List) && (list2 = (List) obj) != null) {
                    for (Object obj2 : list2) {
                        Object obj3 = map2.get("to");
                        if ((obj3 instanceof ArrayList) && (arrayList = (ArrayList) obj3) != null && CollectionsKt___CollectionsKt.contains(arrayList, obj2)) {
                            JSONObject jSONObject = StringExtensionsKt.toJSONObject(ExtensionsKt.getString(map2, "data", null));
                            SkuOrderParamsKt.mergeJSONObject(jSONObject, StringExtensionsKt.toJSONObject(ExtensionsKt.getString(map, "data", null)));
                            String json = GsonProtectorUtils.toJson(GsonHelper.get(), jSONObject);
                            if (json != null) {
                                map2.put("data", json);
                            }
                            z = true;
                        }
                    }
                }
            }
            if (!z) {
                arrayList2.add(map);
            }
        }
        if (!arrayList2.isEmpty()) {
            this.LIZJ.addAll(arrayList2);
        }
    }

    public final void LJFF(Map<String, ? extends Object> map) {
        Map linkedHashMap;
        if (map == null) {
            return;
        }
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Map mapAsMutableMap = this.LIZIZ;
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) key, new String[]{"."}, false, 0, 6, (Object) null);
            Object objLast = CollectionsKt___CollectionsKt.last((List<? extends Object>) listSplit$default);
            for (Object obj : CollectionsKt___CollectionsKt.dropLast(listSplit$default, 1)) {
                Object obj2 = mapAsMutableMap.get(obj);
                if (TypeIntrinsics.isMutableMap(obj2)) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                    mapAsMutableMap = TypeIntrinsics.asMutableMap(obj2);
                } else {
                    if (obj2 instanceof String) {
                        JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull((String) obj2);
                        if (jSONObjectOrNull == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(StringExtensionsKt.LJFF(jSONObjectOrNull))) == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        mapAsMutableMap.put(obj, linkedHashMap);
                    } else {
                        linkedHashMap = new LinkedHashMap();
                        mapAsMutableMap.put(obj, linkedHashMap);
                    }
                    mapAsMutableMap = linkedHashMap;
                }
            }
            if (value instanceof Number) {
                Number number = (Number) value;
                if (number.intValue() == number.doubleValue()) {
                    mapAsMutableMap.put(objLast, Integer.valueOf(number.intValue()));
                }
            }
            mapAsMutableMap.put(objLast, value);
        }
    }

    public final void LIZLLL(AnchorV4VM anchorV4VM) {
        float f;
        boolean z;
        String[] selectSkuKeys;
        SkuRestoreState skuRestoreState;
        String selectedSkuId;
        ArrayList arrayList;
        String str;
        SkuRestoreState skuRestoreState2;
        SkuRestoreState skuRestoreState3;
        AnchorV4Param anchorV4Param;
        V4NativeParams nativeParams;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Map mapLIZJ = LIZJ(this.LIZIZ.get("client_params"));
        if (C335980CzZ.LIZIZ(anchorV4VM)) {
            mapLIZJ.put("height_percent", Integer.valueOf(anchorV4VM.rl1()));
        }
        if (anchorV4VM.pl1().LJFF || ((anchorV4Param = anchorV4VM.e) != null && (nativeParams = anchorV4Param.getNativeParams()) != null && nativeParams.getFullMode())) {
            f = 0.5f;
        } else {
            f = 0.0f;
        }
        mapLIZJ.put("mask_alpha", Float.valueOf(f));
        if (anchorV4VM.k != null) {
            z = true;
        } else {
            z = false;
        }
        mapLIZJ.put("disable_server_specs_default_select", Boolean.valueOf(z));
        if (!Intrinsics.areEqual(LIZIZ(), "105") || ((skuRestoreState3 = anchorV4VM.k) != null && skuRestoreState3.allSelected())) {
            SkuRestoreState skuRestoreState4 = anchorV4VM.k;
            if (skuRestoreState4 != null && (selectSkuKeys = skuRestoreState4.getSelectSkuKeys()) != null && selectSkuKeys.length != 0) {
                mapLIZJ.put("default_spec_id", selectSkuKeys);
            }
            SkuRestoreState skuRestoreState5 = anchorV4VM.k;
            if (skuRestoreState5 != null) {
                mapLIZJ.put("default_count", Long.valueOf(skuRestoreState5.getProductCount()));
            }
        }
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), mapLIZJ);
        if (json != null) {
            this.LIZIZ.put("client_params", json);
        }
        Map mapLIZJ2 = LIZJ(this.LIZIZ.get("biz_context"));
        if ((!Intrinsics.areEqual(LIZIZ(), "105") || ((skuRestoreState2 = anchorV4VM.k) != null && skuRestoreState2.allSelected())) && (skuRestoreState = anchorV4VM.k) != null && (selectedSkuId = skuRestoreState.getSelectedSkuId()) != null && selectedSkuId.length() != 0) {
            mapLIZJ2.put("sku_id", selectedSkuId);
        }
        String json2 = GsonProtectorUtils.toJson(GsonHelper.get(), mapLIZJ2);
        if (json2 != null) {
            this.LIZIZ.put("biz_context", json2);
        }
        Iterator<Map<String, Object>> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Map<String, Object> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map<String, Object> map = next;
            Object obj = map.get("to");
            if ((obj instanceof ArrayList) && (arrayList = (ArrayList) obj) != null && CollectionsKt___CollectionsKt.contains(arrayList, "track.client")) {
                JSONObject jSONObject = StringExtensionsKt.toJSONObject(ExtensionsKt.getString(map, "data", null));
                if (anchorV4VM.pl1().LJFF) {
                    str = "full_screen";
                } else {
                    str = "half_screen";
                }
                KtSafeMethodExtensionKt.safePut(jSONObject, "page_type", str);
                String json3 = GsonProtectorUtils.toJson(GsonHelper.get(), jSONObject);
                if (json3 != null) {
                    map.put("data", json3);
                    return;
                }
                return;
            }
        }
    }
}
