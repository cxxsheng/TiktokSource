package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.utils.LogUtil;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* renamed from: X.0P00, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P00 {
    public final C643340P5d LIZ;
    public final ScheduledExecutorService LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public VideoEncoderConfig LJ;
    public VideoEncoderConfig LJFF;
    public VideoEncoderConfig LJI;
    public VideoEncoderConfig LJII;
    public int LJIIIIZZ;
    public final C641780Ozd LJIIIZ;

    public static VideoEncoderConfig LIZIZ(JSONObject jSONObject) {
        return new VideoEncoderConfig(jSONObject.optInt("width"), jSONObject.optInt("height"), jSONObject.optInt("fps"), jSONObject.optInt("bitrate_kbps"), 0);
    }

    public final void LIZ(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (jSONObject != null) {
            int iOptInt = jSONObject.optInt("rtc_video_param_mode");
            this.LIZLLL = iOptInt;
            if (iOptInt != 0) {
                if (iOptInt != 1) {
                    if (iOptInt != 3) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sLiveVideoMode type error, sLiveVideoMode:");
                        sb.append(this.LIZLLL);
                        LogUtil.e("LiveRtcEngine", StringBuilderCache.release(sb));
                        C643340P5d c643340P5d = this.LIZ;
                        if (c643340P5d != null) {
                            c643340P5d.LJIILL();
                        }
                        this.LJ = C641720OzX.LIZ;
                    } else {
                        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("rtc_video_param_1v1_client");
                        if (jSONObjectOptJSONObject3 != null) {
                            this.LJFF = LIZIZ(jSONObjectOptJSONObject3);
                        }
                        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("rtc_video_param_1v1_server");
                        if (jSONObjectOptJSONObject4 != null) {
                            this.LJI = LIZIZ(jSONObjectOptJSONObject4);
                        }
                        if (this.LJIIIIZZ == 1) {
                            this.LJ = this.LJFF;
                        } else {
                            this.LJ = this.LJI;
                        }
                    }
                } else {
                    JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("rtc_video_param_server_define");
                    if (jSONObjectOptJSONObject5 != null) {
                        this.LJ = LIZIZ(jSONObjectOptJSONObject5);
                    }
                }
            } else {
                this.LJ = C641720OzX.LIZ;
            }
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("rtc_mix_param");
            if (jSONObjectOptJSONObject6 != null) {
                this.LJIIIZ.LJII = jSONObjectOptJSONObject6.optInt("video_bitrate_kbps");
                this.LJIIIZ.LJIIJ = jSONObjectOptJSONObject6.optString("task_id");
                if (jSONObjectOptJSONObject6.has("mix_video_param_server") && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject6.optJSONObject("mix_video_param_server")) != null) {
                    this.LJII = LIZIZ(jSONObjectOptJSONObject2);
                }
            }
            JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("rtc_performance_profiles");
            if (jSONObjectOptJSONObject7 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject7.optJSONObject("rtc_performance_low")) != null) {
                LIZIZ(jSONObjectOptJSONObject);
            }
        }
    }

    public C0P00(C643340P5d c643340P5d, ScheduledExecutorService scheduledExecutorService) {
        VideoEncoderConfig videoEncoderConfig = C641720OzX.LIZ;
        this.LJ = videoEncoderConfig;
        this.LJFF = videoEncoderConfig;
        this.LJI = videoEncoderConfig;
        this.LJII = videoEncoderConfig;
        this.LJIIIZ = new C641780Ozd();
        this.LIZ = c643340P5d;
        this.LIZIZ = scheduledExecutorService;
    }
}
