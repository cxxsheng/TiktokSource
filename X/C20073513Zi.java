package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Zi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20073513Zi {
    public String LIZIZ;
    public UpdateCallback LIZLLL;
    public VideoInfo LJ;
    public C20074313Zq LJFF;
    public long LIZ = -1;
    public boolean LIZJ = true;

    public final void LIZ() throws JSONException {
        VideoInfo videoInfo;
        IMonitor iMonitorLJII;
        String str;
        Object obj;
        String str2;
        C20074313Zq c20074313Zq = this.LJFF;
        if (c20074313Zq != null && (videoInfo = this.LJ) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("group_id", videoInfo.getAid());
                jSONObject.put("end_type", this.LIZIZ);
                jSONObject.put("duration", this.LIZ);
                jSONObject.put("vduration", Float.valueOf(videoInfo.getDuration()));
                jSONObject.put("position", c20074313Zq.LIZJ);
                jSONObject.put("is_cache", c20074313Zq.LIZ);
                jSONObject.put("is_bytevc1", videoInfo.isBytevc1());
                jSONObject.put("video_size", videoInfo.getVideoSize());
                jSONObject.put("play_sess", c20074313Zq.LJIIIIZZ);
                jSONObject.put("block_type", c20074313Zq.LIZLLL);
                jSONObject.put("format", videoInfo.getFormat());
                jSONObject.put("bitrate_set", videoInfo.getBitRateSet());
                jSONObject.put("video_bitrate", videoInfo.getVideoBitrate());
                jSONObject.put("video_quality", videoInfo.getVideoQuality());
                jSONObject.put("audio_bitrate", videoInfo.getAudioBitrate());
                jSONObject.put("audio_quality", videoInfo.getAudioQuality());
                jSONObject.put("cache_size", videoInfo.getPreCacheSize());
                jSONObject.put("player_type", c20074313Zq.LJIIIZ);
                jSONObject.put("pre_cache_size", videoInfo.getPreCacheSize());
                jSONObject.put("enable_hdr", videoInfo.getEnableHdr());
                jSONObject.put("internet_speed", c20074313Zq.LJ);
                jSONObject.put("mvmaf_sr_v1080", videoInfo.getMvmafSrV1080());
                jSONObject.put("mvmaf_sr_v960", videoInfo.getMvmafSrV960());
                jSONObject.put("mvmaf_sr_v864", videoInfo.getMvmafSrV864());
                jSONObject.put("mvmaf_sr_v720", videoInfo.getMvmafSrV720());
                jSONObject.put("mvmaf_ori_v1080", videoInfo.getMvmafOriV1080());
                jSONObject.put("mvmaf_ori_v960", videoInfo.getMvmafOriV960());
                jSONObject.put("mvmaf_ori_v864", videoInfo.getMvmafOriV864());
                jSONObject.put("mvmaf_ori_v720", videoInfo.getMvmafOriV720());
                jSONObject.put("view_height", videoInfo.getViewHeight());
                jSONObject.put("view_width", videoInfo.getViewWidth());
                jSONObject.put("vqs_origin", videoInfo.getVqsOrigin());
                jSONObject.put("report_tag", 2);
                jSONObject.put("is_start", -1);
                if (!this.LIZJ) {
                    jSONObject.put("drop_cnt", -1);
                } else {
                    jSONObject.put("request_info", (Object) null);
                }
                for (String str3 : c20074313Zq.LJIILJJIL.keySet()) {
                    jSONObject.put(str3, c20074313Zq.LJIILJJIL.get(str3));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.VideoBlockEvent", "getVideoBlockJSON", "org/json/JSONException", ProfileManager.VERSION);
            }
            IEvent iEventLIZJ = C20059413Tx.LIZJ();
            String str4 = "video_block";
            if (iEventLIZJ != null) {
                if (this.LIZJ) {
                    str2 = "video_block";
                } else {
                    str2 = "video_decoder_block";
                }
                iEventLIZJ.onEvent(str2, jSONObject);
            }
            if (this.LIZLLL != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (this.LIZJ) {
                    obj = "video_block";
                } else {
                    obj = "video_decoder_block";
                }
                linkedHashMap.put("video_block_key", obj);
                if (!this.LIZJ) {
                    str4 = "video_decoder_block";
                }
                linkedHashMap.put(str4, jSONObject);
                UpdateCallback updateCallback = this.LIZLLL;
                Intrinsics.checkNotNull(updateCallback);
                updateCallback.update(3, linkedHashMap);
            }
            if (!PlayerSettingCenter.getDisableRedundantMonitor() && (iMonitorLJII = C20059413Tx.LJII()) != null) {
                if (this.LIZJ) {
                    str = "aweme_block_bitrate_netspeed_log";
                } else {
                    str = "aweme_block_decoder_log";
                }
                iMonitorLJII.monitorCommonLog(str, jSONObject);
            }
            C13ZA.LIZ();
        }
    }
}
