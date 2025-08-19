package X;

import com.bytedance.bdp.app.miniapp.business.security.FrodoRulesManager;
import com.bytedance.bdp.app.miniapp.business.security.SecuritySensitiveWordCheck;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.StrategyManager;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0Icr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474780Icr implements TaskResultCallback {
    public final /* synthetic */ SecuritySensitiveWordCheck LIZ;
    public final /* synthetic */ MiniAppContext LIZIZ;
    public final /* synthetic */ JSONObject LIZJ;
    public final /* synthetic */ JSONObject LIZLLL;
    public final /* synthetic */ Ref.ObjectRef<EcoCoreEvent.Builder> LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ JSONObject LJI;
    public final /* synthetic */ String LJII;
    public final /* synthetic */ long LJIIIIZZ;

    @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
    public final void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String str;
        JSONArray jSONArrayOptJSONArray;
        SchemaInfo schemeInfo;
        MetaInfo metaInfo;
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("端策略 success: ");
        sb.append(z);
        sb.append(", error: ");
        sb.append(strategyError);
        sb.append(", output: ");
        sb.append(jSONObject);
        BdpLogger.i("SecuritySensitiveWordCheck", StringBuilderCache.release(sb));
        if (jSONObject != null) {
            FrodoRulesManager frodoRulesManager = FrodoRulesManager.INSTANCE;
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
            frodoRulesManager.getClass();
            FrodoRulesManager.LIZIZ().edit().putString(MiPushMessage.KEY_EXTRA, String.valueOf(jSONObjectOptJSONObject2)).apply();
        }
        Boolean boolValueOf = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("hit_tables_filter");
        } else {
            jSONObjectOptJSONObject = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("敏感词筛选的结果: ");
        sb2.append(jSONObjectOptJSONObject);
        BdpLogger.i("SecuritySensitiveWordCheck", StringBuilderCache.release(sb2));
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = this.LJI;
        SecuritySensitiveWordCheck securitySensitiveWordCheck = this.LIZ;
        String str2 = this.LJII;
        long j = this.LJIIIIZZ;
        if (jSONObject4 != null) {
            strOptString = jSONObject4.optString(MiPushMessage.KEY_EXTRA);
        } else {
            strOptString = null;
        }
        jSONObject3.put(MiPushMessage.KEY_EXTRA, strOptString);
        jSONObject3.put("device_info", securitySensitiveWordCheck.LIZLLL.getValue());
        jSONObject3.put("local_time_ms", jCurrentTimeMillis);
        jSONObject3.put("page_url", str2);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObject3.put("success", str);
        jSONObject3.put("duration", jCurrentTimeMillis - j);
        if (strategyError != null) {
            jSONObject3.put("error_domain", strategyError.getDomain());
            jSONObject3.put("error_code", strategyError.getCode());
            jSONObject3.put("error_msg", strategyError.getSummary());
        }
        SecuritySensitiveWordCheck securitySensitiveWordCheck2 = this.LIZ;
        AppInfo appInfo = this.LIZIZ.getAppInfo();
        JSONObject clientFeature = this.LIZJ;
        Intrinsics.checkNotNullExpressionValue(clientFeature, "clientFeature");
        if (jSONObject != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("result");
        } else {
            jSONArrayOptJSONArray = null;
        }
        JSONObject sceneParams = this.LIZLLL;
        securitySensitiveWordCheck2.getClass();
        Intrinsics.checkNotNullParameter(sceneParams, "sceneParams");
        if (appInfo != null) {
            schemeInfo = appInfo.getSchemeInfo();
            metaInfo = appInfo.getMetaInfo();
        } else {
            schemeInfo = null;
            metaInfo = null;
        }
        BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_strategy_inference_result", schemeInfo, metaInfo);
        builder.kv("input", clientFeature);
        StrategyManager.Strategy strategy = (StrategyManager.Strategy) securitySensitiveWordCheck2.LIZ.getValue();
        if (strategy != null) {
            name = strategy.getName();
        } else {
            name = null;
        }
        builder.kv("strategy", name);
        StrategyManager.Strategy strategy2 = (StrategyManager.Strategy) securitySensitiveWordCheck2.LIZ.getValue();
        if (strategy2 != null) {
            boolValueOf = Boolean.valueOf(strategy2.getEnable());
        }
        builder.kv("strategy_enable", boolValueOf);
        builder.kv("business_scene", "premium_detect");
        builder.kv("result", String.valueOf(jSONArrayOptJSONArray));
        builder.addKVJsonObject(sceneParams);
        builder.addKVJsonObject(jSONObject3);
        builder.addKVJsonObject(jSONObject2);
        builder.build().flush();
        EcoCoreEvent.Builder builder2 = this.LJ.element;
        if (builder2 != null) {
            builder2.kv("word_filter", jSONObjectOptJSONObject);
            builder2.kv("workflow_id", this.LJFF);
            builder2.flush();
        }
    }

    public C474780Icr(SecuritySensitiveWordCheck securitySensitiveWordCheck, MiniAppContext miniAppContext, JSONObject jSONObject, JSONObject jSONObject2, Ref.ObjectRef<EcoCoreEvent.Builder> objectRef, String str, JSONObject jSONObject3, String str2, long j) {
        this.LIZ = securitySensitiveWordCheck;
        this.LIZIZ = miniAppContext;
        this.LIZJ = jSONObject;
        this.LIZLLL = jSONObject2;
        this.LJ = objectRef;
        this.LJFF = str;
        this.LJI = jSONObject3;
        this.LJII = str2;
        this.LJIIIIZZ = j;
    }
}
