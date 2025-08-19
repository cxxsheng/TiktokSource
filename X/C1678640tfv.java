package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.AdDataBaseUtilsImpl;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678640tfv {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Aweme aweme, String schema) throws JSONException {
        Object obj;
        String schema2;
        Long adId;
        Intrinsics.checkNotNullParameter(schema, "schema");
        SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("is_daily", aweme.isStory() ? 1 : 0);
        jSONObject.put("event_extra", jSONObject2);
        if (TextUtils.equals("microgame", Uri.parse(schema).getHost())) {
            jSONObject2.put("if_dou", AdDataBaseUtilsImpl.LIZ().LIZJ(aweme) ? 1 : 0);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null && (adId = awemeRawAdLIZIZ.getAdId()) != null) {
                jSONObject2.put("ad_id", adId.longValue());
            }
        }
        if (aweme.isStory()) {
            obj = "daily_anchor";
        } else {
            obj = "normal_anchor";
        }
        jSONObject.put("extra_game_launch_from", obj);
        builder.customField(MiPushMessage.KEY_EXTRA, jSONObject);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null && (schema2 = schemaInfoBuild.toSchema()) != null) {
            return schema2;
        }
        return schema;
    }

    public static void LIZ(EventMapBuilder builder, Aweme aweme) {
        String logExtra;
        AnchorInfo anchorInfo;
        String logExtra2;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        try {
            HashMap map = new HashMap();
            String str = "";
            if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (logExtra = awemeRawAdLIZIZ.getLogExtra()) == null) {
                logExtra = "";
            }
            HashMap map2 = (HashMap) GsonUtil.fromJson(logExtra, (Class) new HashMap().getClass());
            if (map2 != null) {
                map.putAll(map2);
            }
            if (aweme != null && (anchorInfo = aweme.getAnchorInfo()) != null && (logExtra2 = anchorInfo.getLogExtra()) != null) {
                str = logExtra2;
            }
            HashMap map3 = (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
            if (map3 != null) {
                map.putAll(map3);
            }
            if (!map.isEmpty()) {
                builder.appendParam("log_extra", GsonUtil.toJson(map));
                try {
                    for (Map.Entry entry : map.entrySet()) {
                        builder.appendParam((String) entry.getKey(), (String) entry.getValue());
                    }
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.ut.anc16", "apanclex", "java/lang/ClassCastException", ProfileManager.VERSION);
                    BdpLogger.e("AnchorMob", e);
                }
            }
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.ut.anc16", "apanclex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            BdpLogger.e("AnchorMob", e2);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.ut.anc16", "apanclex", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AnchorMob", e3);
        }
    }
}
