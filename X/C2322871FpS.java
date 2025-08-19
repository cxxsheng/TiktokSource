package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.ability.TemplateBundleSourceEnum;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1FpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322871FpS {
    public static final /* synthetic */ int LIZJ = 0;
    public JSONObject LIZ = new JSONObject();
    public HunterContext LIZIZ;

    public final void LIZ() {
        HunterConfig hunterConfig;
        if (this.LIZ.optLong("timestamp_end_load") != 0 && this.LIZ.optLong("timestamp_end_hunter_load") != 0) {
            HunterContext hunterContext = this.LIZIZ;
            if (hunterContext != null && (hunterConfig = hunterContext.LIZLLL) != null && hunterConfig.LJIIJJI) {
                return;
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("douyin_fe_lynx_container_perf_client", this.LIZ, "com.bytedance.ies.hunter.loadHelper.HunterLoadDurationHelper", "com.bytedance.ies.hunter.loadHelper.HunterLoadDurationHelper", "checkAndSendLog", "()V", "0");
        }
    }

    public final void LJFF(Long l) {
        try {
            this.LIZ.putOpt("duration_await_load", l);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.loadHelper.HunterLoadDurationHelper", "seva", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void LIZJ(String durationKey) {
        Intrinsics.checkNotNullParameter(durationKey, "durationKey");
        switch (durationKey.hashCode()) {
            case -1639159748:
                if (durationKey.equals("duration_client_data_processors_data")) {
                    LIZIZ("duration_client_data_processors_data", "timestamp_start_client_data_processors", "timestamp_end_client_data_processors");
                    break;
                }
                break;
            case -1245599221:
                if (durationKey.equals("duration_business")) {
                    LIZIZ("duration_business", "timestamp_start_business", "timestamp_start_bullet");
                    break;
                }
                break;
            case -618852753:
                if (durationKey.equals("duration_server_data_parse")) {
                    LIZIZ("duration_server_data_parse", "timestamp_start_server_data_parse", "timestamp_end_server_data_parse");
                    break;
                }
                break;
            case 140414129:
                if (durationKey.equals("duration_load")) {
                    if (this.LIZ.optLong("timestamp_open_time") > 0) {
                        LIZIZ("duration_load", "timestamp_open_time", "timestamp_end_load");
                        break;
                    } else {
                        LIZIZ("duration_load", "timestamp_start_business", "timestamp_end_load");
                        break;
                    }
                }
                break;
            case 1065167306:
                if (durationKey.equals("router_to_create") && this.LIZ.optLong("timestamp_open_time") > 0 && this.LIZ.optLong("timestamp_create_page") > 0) {
                    LIZIZ("router_to_create", "timestamp_open_time", "timestamp_create_page");
                    break;
                }
                break;
            case 1079755637:
                if (durationKey.equals("duration_schema_processors_data")) {
                    LIZIZ("duration_schema_processors_data", "timestamp_start_scheme_processors", "timestamp_end_scheme_processors");
                    break;
                }
                break;
            case 1158259943:
                if (durationKey.equals("duration_client_data_parse")) {
                    LIZIZ("duration_client_data_parse", "timestamp_start_client_data_parse", "timestamp_end_client_data_parse");
                    break;
                }
                break;
            case 2061291495:
                if (durationKey.equals("create_to_load") && this.LIZ.optLong("timestamp_open_time") > 0 && this.LIZ.optLong("timestamp_create_page") > 0) {
                    LIZIZ("create_to_load", "timestamp_create_page", "timestamp_start_business");
                    break;
                }
                break;
            case 2073664538:
                if (durationKey.equals("duration_hunter_load")) {
                    LIZIZ("duration_hunter_load", "timestamp_start_hunter_load", "timestamp_end_hunter_load");
                    break;
                }
                break;
        }
    }

    public final void LIZLLL(HunterContext hunterContext) throws JSONException {
        Uri uri;
        String string;
        String queryParameter;
        String str;
        TemplateBundleSourceEnum templateBundleSourceEnum;
        this.LIZIZ = hunterContext;
        String value = null;
        if (hunterContext != null) {
            IHunterUri iHunterUri = hunterContext.LJIIL;
            if (iHunterUri == null || (uri = iHunterUri.getUri()) == null) {
                uri = hunterContext.LIZIZ;
            }
        } else {
            uri = null;
        }
        Pair<String, String> pairLIZIZ = HunterUtilsKt.LIZIZ(uri);
        if (pairLIZIZ == null) {
            pairLIZIZ = TuplesKt.to("", "");
        }
        String first = pairLIZIZ.getFirst();
        String second = pairLIZIZ.getSecond();
        JSONObject jSONObject = this.LIZ;
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        jSONObject.putOpt("schema", string);
        this.LIZ.putOpt("channel", first);
        this.LIZ.putOpt("bundle", second);
        JSONObject jSONObject2 = this.LIZ;
        if (uri != null) {
            queryParameter = uri.getQueryParameter("surl");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("url");
            }
        } else {
            queryParameter = null;
        }
        jSONObject2.putOpt("surl", queryParameter);
        JSONObject jSONObject3 = this.LIZ;
        if (hunterContext != null) {
            str = hunterContext.LJIIIIZZ;
        } else {
            str = null;
        }
        jSONObject3.putOpt("bullet_res_from", str);
        JSONObject jSONObject4 = this.LIZ;
        if (hunterContext != null && (templateBundleSourceEnum = hunterContext.LJIIIZ) != null) {
            value = templateBundleSourceEnum.getValue();
        }
        jSONObject4.putOpt("template_bundle_source", value);
        this.LIZ.putOpt("raw_schema", String.valueOf(uri));
    }

    public final void LJ(Long l, String key) {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(key, "key");
        JSONObject jSONObject = this.LIZ;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        jSONObject.putOpt(key, Long.valueOf(jCurrentTimeMillis));
    }

    public final void LJI(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            this.LIZ.putOpt(key, str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.hu.loadHelper.HunterLoadDurationHelper", "seva", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(String key, String startKey, String endKey) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(startKey, "startKey");
        Intrinsics.checkNotNullParameter(endKey, "endKey");
        JSONObject jSONObject = this.LIZ;
        jSONObject.putOpt(key, Long.valueOf(jSONObject.optLong(endKey) - this.LIZ.optLong(startKey)));
    }
}
