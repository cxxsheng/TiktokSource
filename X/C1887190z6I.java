package X;

import com.bytedance.ttnet.http.HttpRequestInfo;
import com.optimize.statistics.ImageTraceListener;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0z6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1887190z6I implements ImageTraceListener {
    public static final C1887190z6I LIZ = new C1887190z6I();
    public static volatile boolean LIZIZ;

    @Override // com.optimize.statistics.ImageTraceListener
    public final void imageNetCallBack(long j, long j2, String str, HttpRequestInfo httpRequestInfo, Throwable th, JSONObject jSONObject) {
    }

    @Override // com.optimize.statistics.ImageTraceListener
    public final void onImageLoaded(boolean z, String str, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.optString("biz_tag").equals("dsp_player_cover")) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("biz_tag", jSONObject.optString("biz_tag"));
            eventMapBuilder.appendParam("fail_phase", jSONObject.optString("fail_phase"));
            eventMapBuilder.appendParam("load_status", jSONObject.optString("load_status"));
            eventMapBuilder.appendParam("err_code", jSONObject.optString("err_code"));
            eventMapBuilder.appendParam("err_desc", jSONObject.optString("err_desc"));
            eventMapBuilder.appendParam("duration", jSONObject.optString("duration"));
            eventMapBuilder.appendParam("hit_cdn_cache", jSONObject.optString("hit_cdn_cache"));
            eventMapBuilder.appendParam("http_status", jSONObject.optString("http_status"));
            eventMapBuilder.appendParam("network_quality", jSONObject.optString("network_quality"));
            eventMapBuilder.appendParam("download_duration", jSONObject.optString("download_duration"));
            Map<String, String> mapBuilder = eventMapBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_image_monitor", mapBuilder, "com.ss.android.ugc.aweme.dsp.monitor.DspImageMonitor", "com.ss.android.ugc.aweme.dsp.monitor.DspImageMonitor", "onImageLoaded", "(ZLjava/lang/String;Lorg/json/JSONObject;)V", "0");
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String string = mapBuilder.toString();
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("xcq-test", string);
        }
    }
}
