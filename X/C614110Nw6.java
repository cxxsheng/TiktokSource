package X;

import android.net.Uri;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.utils.SchemaUtilsKt;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.tabkit.drainageprefetch.ECMallDrainagePrefetchTiming;
import com.bytedance.android.shopping.store.tabkit.drainageprefetch.ECMallDrainagePreloadHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Nw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614110Nw6 {
    public final String LIZ;
    public final String LIZIZ;
    public final JSONObject LIZJ;
    public final String LIZLLL;
    public final JsonObject LJ;
    public final String LJFF;

    public final int LIZ() {
        Object objCreateFailure;
        int asInt;
        try {
            JsonElement jsonElement = this.LJ.get("trigger_native_prefetch_v2");
            if (jsonElement != null) {
                asInt = jsonElement.getAsInt();
            } else {
                asInt = 0;
            }
            objCreateFailure = Integer.valueOf(asInt);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.drainageprefetch.ECMallDrainageExecutor", "getNativePrefetchV2ByOriginUrl", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public C614110Nw6(String url) {
        Object value;
        Object value2;
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZIZ = string;
        this.LIZJ = new JSONObject();
        String strLIZJ = ECMallDrainagePreloadHelper.LIZJ(url);
        this.LIZLLL = strLIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ec_mall_delivery_prefetch_strategy_");
        sb.append(strLIZJ);
        String strRelease = StringBuilderCache.release(sb);
        Object jsonObject = new JsonObject();
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            jsonObject = OptSettingManager.getHostSettings(strRelease, (iShoppingPerfOptService == null || (value2 = iShoppingPerfOptService.getValue(strRelease, jsonObject, true)) == null) ? jsonObject : value2, jsonObject);
        } else {
            IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
            if (iShoppingPerfOptService2 != null && (value = iShoppingPerfOptService2.getValue(strRelease, jsonObject, true)) != null) {
                jsonObject = value;
            }
        }
        this.LJ = (JsonObject) jsonObject;
        this.LJFF = "ECMallDrainageExecutor";
    }

    public final void LIZIZ(String str) {
        Object obj;
        String str2;
        String queryParameterSafely;
        Uri uriLIZIZ;
        ECLogService.INSTANCE.tag(this.LJFF).i("mobHandleDrainageEvent tags:" + this.LIZLLL + ",settings :" + this.LJ);
        ECEventService eCEventService = ECEventService.INSTANCE;
        Object obj2 = null;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("delivery_prefetch_tag", this.LIZLLL);
            String str3 = "";
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            jSONObject.putOpt("target_url", str2);
            if (str == null || StringsKt__StringsKt.isBlank(str) || (uriLIZIZ = C603600Nf9.LIZIZ(str)) == null || ((queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uriLIZIZ, "url")) == null && (queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uriLIZIZ, "anchor_url")) == null)) {
                queryParameterSafely = "";
            }
            jSONObject.putOpt("tabkit_anchor_url", queryParameterSafely);
            String strLIZIZ = ECMallDrainagePreloadHelper.LIZIZ(str);
            if (strLIZIZ != null) {
                str3 = strLIZIZ;
            }
            jSONObject.putOpt("tabkit_biz_tag", str3);
            Set<Map.Entry<String, JsonElement>> setEntrySet = this.LJ.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                jSONObject.putOpt((String) entry.getKey(), entry.getValue());
            }
            jSONObject.putOpt("perf_timing", this.LIZJ);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.drainageprefetch.ECMallDrainageExecutor", "mobHandleDrainageEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        JSONObject jSONObject2 = (JSONObject) obj2;
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        eCEventService.logV3("ec_mall_delivery_prefetch_event", jSONObject2);
    }

    public final void LIZJ(ECMallDrainagePrefetchTiming eCMallDrainagePrefetchTiming, String str) {
        try {
            JSONObject jSONObject = this.LIZJ;
            String value = eCMallDrainagePrefetchTiming.getValue();
            if (str == null) {
                str = String.valueOf(System.currentTimeMillis());
            }
            Result.m1866constructorimpl(jSONObject.putOpt(value, str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.drainageprefetch.ECMallDrainageExecutor", "rec", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
