package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492110JBm {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final long LJ;
    public final String LJFF;
    public final String LJI;

    public C492110JBm() {
        this("", "", "", "", 0L, "", "");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [T, com.bytedance.bdp.bdpbase.schema.SchemaInfo$Builder] */
    public final String LIZ(BdpAppContext context, String location, int i, String query, String str) throws JSONException {
        JSONObject jSONObject;
        String schema;
        String style = str;
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(context, "context");
        ?? builder = new SchemaInfo.Builder(this.LIZLLL);
        if (!TextUtils.isEmpty(query)) {
            try {
                jSONObject = new JSONObject(Uri.decode(query));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.rou.rec48", "gjusc", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.e("RecommendGameInfo", e);
            }
        } else {
            jSONObject = null;
        }
        builder.bdpLogLocation(location);
        builder.bdpLogLaunchFrom("in_mp");
        builder.bdpLogEntranceForm("in_mp");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            builder.scene("021009");
            callResult.value = builder;
        }
        callScope.getCallResult();
        try {
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            String appId = context.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            jSONObject3.put("source_mp_id", appId);
            jSONObject3.put("source_mp_gid", context.getAppInfo().getTtId());
            jSONObject3.put("source_mp_name", context.getAppInfo().getAppName());
            jSONObject3.put("source_mp_version", context.getAppInfo().getVersion());
            jSONObject3.put("order", i + 1);
            int iHashCode = style.hashCode();
            if (iHashCode != -1111106431) {
                if (iHashCode != 249219765) {
                    if (iHashCode == 1959577025 && style.equals("four_style_type")) {
                        style = "4";
                    }
                } else if (style.equals("nine_style_type")) {
                    style = GeckoXAdapter.DEFAULT_BUCKET_ID;
                }
            } else if (style.equals("one_style_type")) {
                style = ProfileManager.VERSION;
            }
            jSONObject3.put("style", style);
            jSONObject2.put("event_extra", jSONObject3);
            builder.customField(MiPushMessage.KEY_EXTRA, jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.rou.rec48", "gjusc", "org/json/JSONException", ProfileManager.VERSION);
            BdpLogger.e("RecommendGameInfo", e2);
        }
        if (jSONObject != null) {
            builder.query(jSONObject);
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild == null || (schema = schemaInfoBuild.toSchema()) == null) {
            return "";
        }
        return schema;
    }

    public C492110JBm(String appId, String appName, String appIcon, String schema, long j, String ttid, String source) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appIcon, "appIcon");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(ttid, "ttid");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = appId;
        this.LIZIZ = appName;
        this.LIZJ = appIcon;
        this.LIZLLL = schema;
        this.LJ = j;
        this.LJFF = ttid;
        this.LJI = source;
    }
}
