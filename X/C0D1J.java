package X;

import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.UrlBuilderV2;
import com.bytedance.android.shopping.model.sku.SkuSchemaCategory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0D1J, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1J implements C0D19 {
    public final UrlBuilderV2 LIZ;
    public final Map<String, Map<String, Object>> LIZIZ;
    public JSONArray LIZJ;

    public final String LJFF() {
        LJIIJ();
        return this.LIZ.build();
    }

    public final Map<String, String> LJI() {
        LJIIJ();
        return this.LIZ.queryMap();
    }

    public final JSONArray LJIIIIZZ() {
        JSONArray jSONArray;
        if (this.LIZJ == null) {
            String query = this.LIZ.getQuery(SkuSchemaCategory.KEY_PASS_THROUGH.getValue());
            if (query == null || !(!Intrinsics.areEqual(query, "null")) || (jSONArray = C337620D5h.LJIILLIIL(query)) == null) {
                jSONArray = new JSONArray();
            }
            this.LIZJ = jSONArray;
        }
        return this.LIZJ;
    }

    public final void LJIIJ() {
        String string;
        for (Map.Entry entry : ((LinkedHashMap) this.LIZIZ).entrySet()) {
            String strLJIJJ = C337620D5h.LJIJJ(entry.getValue());
            if (strLJIJJ != null) {
                this.LIZ.addOrReplaceParam((String) entry.getKey(), strLJIJJ);
            }
        }
        JSONArray jSONArrayLJIIIIZZ = LJIIIIZZ();
        if (jSONArrayLJIIIIZZ != null && (string = jSONArrayLJIIIIZZ.toString()) != null) {
            this.LIZ.addOrReplaceParam(SkuSchemaCategory.KEY_PASS_THROUGH.getValue(), string);
        }
    }

    public final void LIZ(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ.addOrReplaceParam("source_btm_token", token);
    }

    public C0D1J(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = new UrlBuilderV2(url);
        this.LIZIZ = new LinkedHashMap();
    }

    public final Map<String, Object> LJII(String str) {
        Map<String, Object> map = (Map) ((LinkedHashMap) this.LIZIZ).get(str);
        if (map != null) {
            return map;
        }
        Map<String, Object> mapLJIL = C337620D5h.LJIL(this.LIZ.getQuery(str));
        if (mapLJIL == null) {
            mapLJIL = new LinkedHashMap<>();
        }
        this.LIZIZ.put(str, mapLJIL);
        return mapLJIL;
    }

    public final Object LJIIIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.isEmpty()) {
            return null;
        }
        if (listSplit$default.size() == 1) {
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
            if (str == null) {
                return null;
            }
            return this.LIZ.getQuery(str);
        }
        String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        Object obj = "";
        if (str2 == null) {
            str2 = "";
        }
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (orNull != null) {
            obj = orNull;
        }
        return LJII(str2).get(obj);
    }

    public final void LIZLLL(String data, List to) {
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(data, "data");
        JSONArray jSONArrayLJIIIIZZ = LJIIIIZZ();
        if (jSONArrayLJIIIIZZ != null) {
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "to", C337620D5h.LJIILL(to));
            KtSafeMethodExtensionKt.safePut(jSONObject, "data", data);
            jSONArrayLJIIIIZZ.put(jSONObject);
        }
    }

    public final void LIZIZ(Object obj, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            return;
        }
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 0);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
        if (str3 != null) {
            str2 = str3;
        }
        SkuSchemaCategory.Companion.getClass();
        if (SkuSchemaCategory.keysSet.contains(str) && str.length() != 0 && str2.length() != 0) {
            LJII(str).put(str2, obj);
        }
    }

    public final void LJ(int i, JSONObject data) {
        JSONArray jSONArrayLJIIIIZZ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 1 && (jSONArrayLJIIIIZZ = LJIIIIZZ()) != null) {
            int length = jSONArrayLJIIIIZZ.length();
            boolean z = false;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayLJIIIIZZ, i2);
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
                        if (arrayList.contains("track.client")) {
                            JSONObject jSONObject2 = StringExtensionsKt.toJSONObject(jSONObject.optString("data"));
                            C280700Asb.LIZIZ(jSONObject2, data, false);
                            KtSafeMethodExtensionKt.safePut(jSONObject, "data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            z = true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.sc.SkuSchemaBuilder", "appendPassThroughJSON", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            if (z) {
                return;
            }
        }
        JSONArray jSONArrayLJIIIIZZ2 = LJIIIIZZ();
        if (jSONArrayLJIIIIZZ2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put("track.client");
            KtSafeMethodExtensionKt.safePut(jSONObject3, "to", jSONArray);
            KtSafeMethodExtensionKt.safePut(jSONObject3, "data", data);
            jSONArrayLJIIIIZZ2.put(jSONObject3);
        }
    }

    public final void LIZJ(int i, String to, String data) {
        JSONArray jSONArrayLJIIIIZZ;
        Intrinsics.checkNotNullParameter(to, "to");
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 1 && (jSONArrayLJIIIIZZ = LJIIIIZZ()) != null) {
            int length = jSONArrayLJIIIIZZ.length();
            boolean z = false;
            for (int i2 = 0; i2 < length; i2++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayLJIIIIZZ, i2);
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.sc.SkuSchemaBuilder", "appendPassThrough", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            if (z) {
                return;
            }
        }
        JSONArray jSONArrayLJIIIIZZ2 = LJIIIIZZ();
        if (jSONArrayLJIIIIZZ2 != null) {
            JSONObject jSONObject3 = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(to);
            KtSafeMethodExtensionKt.safePut(jSONObject3, "to", jSONArray);
            KtSafeMethodExtensionKt.safePut(jSONObject3, "data", data);
            jSONArrayLJIIIIZZ2.put(jSONObject3);
        }
    }
}
