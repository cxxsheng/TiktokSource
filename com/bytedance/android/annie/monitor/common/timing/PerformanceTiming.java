package com.bytedance.android.annie.monitor.common.timing;

import X.C1482480oZX;
import X.C1547100qFl;
import X.C1547110qFm;
import X.C1547180qFt;
import X.C1564490qho;
import X.InterfaceC1486210ofY;
import X.InterfaceC1547170qFs;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PerformanceTiming extends HashMap<String, Long> {
    public Long activityOnCreateTs;
    public Long containerInitStartTs;
    public Integer errorCode;
    public String errorMsg;
    public String errorReason;
    public Bundle initBundle;
    public String isContainerPreload;
    public String isPrerender;
    public Long openTs;
    public String pageUrl;
    public Long realOpenTimeTs;
    public Long resolveShortLinkEnd;
    public Long resolveShortLinkStart;
    public C1547110qFm ttWebViewLoadInfo;
    public WeakReference<View> viewRef;
    public static final C1547180qFt Companion = new Object() { // from class: X.0qFt
    };
    public static boolean isFirstOpen = true;
    public static boolean isWebFirstOpen = true;
    public static boolean isLynxFirstOpen = true;
    public String engineType = "unknown";
    public String templateResType = "unknown";
    public String pageType = "unknown";
    public String enterFrom = "unknown";

    public final String getEngineType() {
        return this.engineType;
    }

    public final Integer getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getErrorReason() {
        return this.errorReason;
    }

    public final Bundle getInitBundle() {
        return this.initBundle;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public final Long getRealOpenTimeTs() {
        return this.realOpenTimeTs;
    }

    public final Long getResolveShortLinkEnd() {
        return this.resolveShortLinkEnd;
    }

    public final Long getResolveShortLinkStart() {
        return this.resolveShortLinkStart;
    }

    public final String getTemplateResType() {
        return this.templateResType;
    }

    public final WeakReference<View> getViewRef() {
        return this.viewRef;
    }

    public final String isContainerPreload() {
        return this.isContainerPreload;
    }

    public final String isPrerender() {
        return this.isPrerender;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<Map.Entry<String, Long>> entrySet() {
        return getEntries();
    }

    public /* bridge */ Set<Map.Entry<String, Long>> getEntries() {
        return super.entrySet();
    }

    public /* bridge */ Set<String> getKeys() {
        return super.keySet();
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ Collection<Long> getValues() {
        return super.values();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Collection<Long> values() {
        return getValues();
    }

    public final void preParseData() {
        Unit unit;
        String string;
        LIZJ();
        try {
            Bundle bundle = this.initBundle;
            if (bundle != null && (string = bundle.getString("url")) != null) {
                this.pageUrl = string;
                String queryParameter = Uri.parse(string).getQueryParameter("enter_from");
                if (queryParameter == null) {
                    queryParameter = "unknown";
                }
                this.enterFrom = queryParameter;
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.tim1.per13", "pre1pad", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZJ() {
        if (this.openTs == null) {
            this.openTs = LIZIZ("open_time");
        }
        if (this.activityOnCreateTs == null) {
            this.activityOnCreateTs = LIZIZ("container_activity_on_create");
        }
        if (this.containerInitStartTs == null) {
            this.containerInitStartTs = LIZIZ("container_init_start_time");
        }
        this.realOpenTimeTs = LIZIZ("real_open_time");
        if (this.resolveShortLinkStart == null) {
            this.resolveShortLinkStart = LIZIZ("resolve_short_link_start");
        }
        if (this.resolveShortLinkEnd == null) {
            this.resolveShortLinkEnd = LIZIZ("resolve_short_link_end");
        }
    }

    public final Map<String, Long> getPerfTimingMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this);
        LIZJ();
        Object obj = this.openTs;
        if (obj == null) {
            obj = get("open_time");
        }
        Object obj2 = this.containerInitStartTs;
        if (obj2 == null) {
            obj2 = get("container_init_start");
        }
        if (obj != null) {
            linkedHashMap.put("open_time", obj);
        }
        if (obj2 != null) {
            linkedHashMap.put("container_init_start", obj2);
        }
        Long l = this.activityOnCreateTs;
        if (l != null) {
            linkedHashMap.put("container_activity_on_create", Long.valueOf(l.longValue()));
        }
        Long l2 = this.realOpenTimeTs;
        if (l2 != null) {
            linkedHashMap.put("real_open_time", Long.valueOf(l2.longValue()));
        }
        Long l3 = this.resolveShortLinkStart;
        if (l3 != null) {
            linkedHashMap.put("resolve_short_link_start", Long.valueOf(l3.longValue()));
        }
        Long l4 = this.resolveShortLinkEnd;
        if (l4 != null) {
            linkedHashMap.put("resolve_short_link_end", Long.valueOf(l4.longValue()));
        }
        return linkedHashMap;
    }

    public final Map<String, Object> getPerfInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Bundle bundle = this.initBundle;
        if (bundle != null) {
            this.isPrerender = bundle.getString("is_prerender");
            this.isContainerPreload = bundle.getString("is_container_preload");
        }
        Bundle bundle2 = this.initBundle;
        boolean z = false;
        if (bundle2 != null) {
            z = bundle2.getBoolean("container_has_recreated", false);
        }
        linkedHashMap.put("has_activity_recreated", Boolean.valueOf(z));
        linkedHashMap.put("main_res_type", this.templateResType);
        linkedHashMap.put("first_open", Boolean.valueOf(isFirstOpen));
        if (Intrinsics.areEqual(this.engineType, IHybridComponent.HybridType.LYNX.getHybridName())) {
            linkedHashMap.put("first_open_lynx", Boolean.valueOf(isLynxFirstOpen));
        } else if (Intrinsics.areEqual(this.engineType, IHybridComponent.HybridType.H5.getHybridName())) {
            linkedHashMap.put("first_open_web", Boolean.valueOf(isWebFirstOpen));
            linkedHashMap.put("is_ttwebview", Boolean.valueOf(((InterfaceC1486210ofY) Annie.LJIIIZ(InterfaceC1486210ofY.class, "host")).isTTWebView()));
        }
        String str = this.isContainerPreload;
        if (str != null) {
            linkedHashMap.put("is_container_preload", str);
        }
        String str2 = this.isPrerender;
        if (str2 != null) {
            linkedHashMap.put("is_prerender", str2);
        }
        return linkedHashMap;
    }

    public final JSONObject wrapCategory() throws JSONException {
        Object value;
        boolean z;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", this.enterFrom);
        jSONObject.put("engine_type", this.engineType);
        jSONObject.put("template_res_type", this.templateResType);
        jSONObject.put("container_type", this.pageType);
        jSONObject.put("first_open", String.valueOf(isFirstOpen));
        jSONObject.put("lynx_first_open", String.valueOf(isLynxFirstOpen));
        jSONObject.put("web_first_open", String.valueOf(isWebFirstOpen));
        Map<String, Object> perfInfo = getPerfInfo();
        if (perfInfo != null) {
            value = MapsKt__MapsKt.getValue(perfInfo, "has_activity_recreated");
        } else {
            value = null;
        }
        jSONObject.put("has_activity_recreated", String.valueOf(value));
        boolean z2 = true;
        if (this.openTs != null) {
            z = true;
        } else {
            z = false;
        }
        jSONObject.put("open_ts_valid", String.valueOf(z));
        if (this.containerInitStartTs == null) {
            z2 = false;
        }
        jSONObject.put("container_init_ts_valid", String.valueOf(z2));
        String str = this.errorMsg;
        if (str != null) {
            jSONObject.put("error_msg", str);
        }
        Integer num = this.errorCode;
        if (num != null) {
            jSONObject.put("error_code", String.valueOf(num.intValue()));
        }
        String str2 = this.errorReason;
        if (str2 != null) {
            jSONObject.put("error_reason", str2);
        }
        List<String> listLIZ = AnnieConfigSettingKeys.TIMING_AB_LIST.LIZ();
        if (listLIZ != null) {
            for (String abKey : listLIZ) {
                try {
                    Intrinsics.checkNotNullExpressionValue(abKey, "abKey");
                    String strLIZ = LIZ(abKey);
                    if (strLIZ != null) {
                        jSONObject.put(abKey, strLIZ);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.tim1.per13", "wracat", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        isFirstOpen = false;
        if (Intrinsics.areEqual(this.engineType, IHybridComponent.HybridType.LYNX.getHybridName())) {
            isLynxFirstOpen = false;
        }
        if (Intrinsics.areEqual(this.engineType, IHybridComponent.HybridType.H5.getHybridName())) {
            isWebFirstOpen = false;
        }
        return jSONObject;
    }

    public final JSONObject wrapMetrics() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Long l = this.openTs;
        if (l == null) {
            l = (Long) get("open_time");
        }
        Long l2 = this.containerInitStartTs;
        if (l2 == null) {
            l2 = (Long) get("container_init_start");
        }
        LJFF(jSONObject, "timing_open_cost", l, l2);
        Long l3 = (Long) get("prepare_init_data_start");
        LJFF(jSONObject, "timing_activity_init_cost", l2, l3);
        Long l4 = this.activityOnCreateTs;
        if (l4 != null) {
            long jLongValue = l4.longValue();
            LJFF(jSONObject, "timing_activity_start_cost", l2, Long.valueOf(jLongValue));
            LJFF(jSONObject, "timing_activity_on_create_cost", Long.valueOf(jLongValue), l3);
        }
        Long l5 = (Long) get("container_init_end");
        LJFF(jSONObject, "timing_fragment_init_cost", l3, (Long) get("prepare_init_data_end"));
        LJFF(jSONObject, "timing_container_init_cost", l2, l5);
        LJFF(jSONObject, "timing_lynx_env_init_cost", (Long) get("prepare_component_lynx_env_start"), (Long) get("prepare_component_lynx_env_end"));
        Long l6 = (Long) get("prepare_component_jsb_start");
        Long l7 = (Long) get("prepare_component_jsb_end");
        LJFF(jSONObject, "timing_jsb_init_cost", l6, l7);
        Long l8 = (Long) get("prepare_component_start");
        Long l9 = (Long) get("prepare_component_end");
        LJFF(jSONObject, "timing_component_init_cost", l8, l9);
        LJFF(jSONObject, "timing_component_before_jsb_cost", l8, l6);
        LJFF(jSONObject, "timing_component_after_jsb_cost", l7, l9);
        LJFF(jSONObject, "timing_template_load_cost", (Long) get("prepare_template_start"), (Long) get("prepare_template_end"));
        LJFF(jSONObject, "timing_global_props_cost", (Long) get("prepare_component_global_props_start"), (Long) get("prepare_component_global_props_end"));
        LJFF(jSONObject, "timing_init_props_cost", (Long) get("prepare_component_initial_props_start"), (Long) get("prepare_component_initial_props_end"));
        LJFF(jSONObject, "timing_render_data_cost", (Long) get("prepare_render_data_start"), (Long) get("prepare_render_data_end"));
        Long l10 = (Long) get("prepare_engine_load_end");
        LJFF(jSONObject, "timing_engine_load_cost", (Long) get("prepare_engine_load_start"), l10);
        LJFF(jSONObject, "timing_engine_js_load_cost", l10, (Long) get("prepare_engine_js_load_end"));
        Long l11 = (Long) get("prepare_card_load_start");
        LJFF(jSONObject, "timing_card_create_cost", l5, l11);
        LJFF(jSONObject, "timing_card_load_cost", l11, l10);
        LJFF(jSONObject, "timing_container_route_cost", l, l5);
        LJFF(jSONObject, "timing_container_card_cost", l5, l10);
        LJFF(jSONObject, "timing_container_total_cost", l, l10);
        return jSONObject;
    }

    public final void setContainerPreload(String str) {
        this.isContainerPreload = str;
    }

    public final void setErrorCode(Integer num) {
        this.errorCode = num;
    }

    public final void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public final void setErrorReason(String str) {
        this.errorReason = str;
    }

    public final void setInitBundle(Bundle bundle) {
        this.initBundle = bundle;
    }

    public final void setPageUrl(String str) {
        this.pageUrl = str;
    }

    public final void setPrerender(String str) {
        this.isPrerender = str;
    }

    public final void setRealOpenTimeTs(Long l) {
        this.realOpenTimeTs = l;
    }

    public final void setResolveShortLinkEnd(Long l) {
        this.resolveShortLinkEnd = l;
    }

    public final void setResolveShortLinkStart(Long l) {
        this.resolveShortLinkStart = l;
    }

    public final void setViewRef(WeakReference<View> weakReference) {
        this.viewRef = weakReference;
    }

    public /* bridge */ boolean containsKey(String str) {
        return super.containsKey((Object) str);
    }

    public /* bridge */ boolean containsValue(Long l) {
        return super.containsValue((Object) l);
    }

    public /* bridge */ Long get(String str) {
        return (Long) super.get((Object) str);
    }

    public final void setEngineType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.engineType = str;
    }

    public final void setPageType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageType = str;
    }

    public final void setTemplateResType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.templateResType = str;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return containsKey((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof Long)) {
            return false;
        }
        return containsValue((Long) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Long get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Long remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public final Long LIZIZ(String str) {
        Long lValueOf;
        Bundle bundle = this.initBundle;
        if (bundle == null || (lValueOf = Long.valueOf(bundle.getLong(str))) == null || lValueOf.longValue() <= 0) {
            return null;
        }
        return lValueOf;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return get((String) obj);
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return remove((String) obj);
    }

    public final C1547110qFm getTTWebViewLoadInfo(WebView webView) {
        Unit unit;
        Intrinsics.checkNotNullParameter(webView, "webView");
        try {
            JSONObject jSONObjectLJLJJLL = ((InterfaceC1486210ofY) Annie.LJIIIZ(InterfaceC1486210ofY.class, "host")).LJLJJLL(webView);
            if (jSONObjectLJLJJLL != null) {
                List<String> list = C1547110qFm.LIZLLL;
                this.ttWebViewLoadInfo = C1547100qFl.LIZ(jSONObjectLJLJJLL, this.ttWebViewLoadInfo);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.tim1.per13", "gttwevloi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return this.ttWebViewLoadInfo;
    }

    public static String LIZ(String str) {
        boolean zHas;
        Object objLIZJ;
        Map<String, JSONObject> map = C1564490qho.LIZ;
        if (!(Annie.LJIIIIZZ(InterfaceC1547170qFs.class) instanceof C1482480oZX)) {
            zHas = ((InterfaceC1547170qFs) Annie.LJIIIIZZ(InterfaceC1547170qFs.class)).LJJJJL(str);
        } else {
            C1564490qho.LIZIZ();
            try {
                JSONObject jSONObject = (JSONObject) ((ConcurrentHashMap) C1564490qho.LIZ).get("annie_setting_from_server_key");
                Objects.requireNonNull(jSONObject);
                zHas = jSONObject.has(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.se.set.ann2", "hava", "java/lang/Exception", ProfileManager.VERSION);
                zHas = false;
            }
        }
        if (!zHas || (objLIZJ = C1564490qho.LIZJ(Boolean.class, Boolean.FALSE, str)) == null) {
            return null;
        }
        return String.valueOf(objLIZJ);
    }

    public /* bridge */ Long remove(String str) {
        return (Long) super.remove((Object) str);
    }

    public /* bridge */ Long getOrDefault(String str, Long l) {
        return (Long) super.getOrDefault((Object) str, (String) l);
    }

    public /* bridge */ boolean remove(String str, Long l) {
        return super.remove((Object) str, (Object) l);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof String)) {
            return obj2;
        }
        return getOrDefault((String) obj, (Long) obj2);
    }

    public final /* bridge */ Long getOrDefault(Object obj, Long l) {
        if (!(obj instanceof String)) {
            return l;
        }
        return getOrDefault((String) obj, l);
    }

    @Override // java.util.HashMap, java.util.Map
    public final /* bridge */ boolean remove(Object obj, Object obj2) {
        if (!(obj instanceof String) || !(obj2 instanceof Long)) {
            return false;
        }
        return remove((String) obj, (Long) obj2);
    }

    public static void LJFF(JSONObject jSONObject, String str, Long l, Long l2) throws JSONException {
        long jLongValue;
        if (l != null && l2 != null) {
            if (l2.longValue() - l.longValue() < 0) {
                jLongValue = -2;
            } else {
                jLongValue = l2.longValue() - l.longValue();
            }
        } else {
            jLongValue = -1;
        }
        jSONObject.put(str, jLongValue);
    }
}
