package X;

import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CN3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CN3 {
    public final Room LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public final C316650CMq LJI;

    public static LiveTracingMonitor.EventModule LIZIZ() {
        LiveTracingMonitor.EventModule eventModule = LiveTracingMonitor.EventModule.MULTI_LINKER;
        Intrinsics.checkNotNullExpressionValue(eventModule, "getEventModuleByScene(...)");
        return eventModule;
    }

    public final HashMap<String, Object> LIZ() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("interact_first_video_time_interval", Long.valueOf(this.LJ));
        map.put("interact_first_frame_render_interval", Long.valueOf(this.LJFF));
        map.put("interact_start_join_channel_time_interval", Long.valueOf(this.LIZLLL));
        map.put("interact_join_channel_success_time_interval", Long.valueOf(this.LIZJ));
        map.put(Scene.SCENE_SERVICE, 0);
        StreamUrlExtra streamUrlExtraSafely = this.LIZ.getStreamUrlExtraSafely();
        if (streamUrlExtraSafely != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(streamUrlExtraSafely.getWidth());
            sb.append('-');
            sb.append(streamUrlExtraSafely.getHeight());
            map.put("push_stream_info", StringBuilderCache.release(sb));
        }
        return map;
    }

    public C0CN3(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.LIZ = room;
        this.LIZIZ = "ttlive_anchor_link_rtc";
        this.LJI = new C316650CMq(room);
    }

    public final void LIZLLL(String reqSrc) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("req_src", reqSrc);
        this.LJI.LJIJ(LIZIZ(), "trace_null_client", linkedHashMap, false);
    }

    public static void LIZJ(C0CN3 c0cn3, String str, String str2, int i, int i2) {
        String str3;
        int iOptInt;
        float f;
        if (i2 != 0 && i != 0 && !TextUtils.isEmpty(str)) {
            HashMap<String, Object> mapLIZ = c0cn3.LIZ();
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            mapLIZ.put("rtc_params", str3);
            if (str2 == null) {
                str2 = "";
            }
            mapLIZ.put("update_src", str2);
            mapLIZ.put("self_layer_width", Integer.valueOf(i));
            mapLIZ.put("self_layer_height", Integer.valueOf(i2));
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("live_rtc_video_param");
                String strOptString = jSONObject.optString("rtc_business_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                if (jSONObjectOptJSONObject != null) {
                    int iOptInt2 = jSONObjectOptJSONObject.optInt("rtc_video_param_mode");
                    int iOptInt3 = -1;
                    if (iOptInt2 != 1) {
                        if (iOptInt2 != 3) {
                            iOptInt = 0;
                        } else {
                            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("rtc_video_param_1v1_client");
                            if (jSONObjectOptJSONObject2 != null) {
                                iOptInt = jSONObjectOptJSONObject2.optInt("width");
                                iOptInt3 = jSONObjectOptJSONObject2.optInt("height");
                            } else {
                                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("rtc_video_param_1v1_server");
                                if (jSONObjectOptJSONObject3 != null) {
                                    iOptInt = jSONObjectOptJSONObject3.optInt("width");
                                    iOptInt3 = jSONObjectOptJSONObject3.optInt("height");
                                } else {
                                    iOptInt = 0;
                                }
                            }
                        }
                    } else {
                        JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("rtc_video_param_server_define");
                        if (jSONObjectOptJSONObject4 != null) {
                            iOptInt = jSONObjectOptJSONObject4.optInt("width");
                            iOptInt3 = jSONObjectOptJSONObject4.optInt("height");
                        } else {
                            iOptInt = 0;
                        }
                    }
                    mapLIZ.put("update_rtc_width", Integer.valueOf(iOptInt));
                    mapLIZ.put("update_rtc_height", Integer.valueOf(iOptInt3));
                    mapLIZ.put("rtc_user_size", 1);
                    mapLIZ.put("ext_rtc_business_id", strOptString);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iOptInt);
                    sb.append('*');
                    sb.append(iOptInt3);
                    mapLIZ.put("ext_rtc_resolution", StringBuilderCache.release(sb));
                    if (iOptInt != 0) {
                        f = ((iOptInt3 * 1.0f) / iOptInt) - ((i2 * 1.0f) / i);
                    } else {
                        f = 0.0f;
                    }
                    if (f > new SSettingKey<Float>() { // from class: X.0CNm
                        {
                            Float.valueOf(0.1f);
                        }
                    }.getValue().floatValue()) {
                        c0cn3.LJI.LJIJ(LIZIZ(), "pushstream_resolution_redundancy", mapLIZ, false);
                    }
                    c0cn3.LJI.LJIJ(LIZIZ(), "switch_rtc_and_livecore_ext_info", mapLIZ, true);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.anc117.rt.anc118", "mopusres10", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("e = ");
                sb2.append(e);
                ALogger.e("monitorPushResolution", StringBuilderCache.release(sb2));
            }
        }
    }
}
