package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13ZZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZZ {
    public VideoInfo LIZ;
    public C20074413Zr LIZIZ;

    public final void LIZIZ() throws JSONException {
        VideoInfo videoInfo;
        JSONObject jSONObjectLIZ;
        C20074413Zr c20074413Zr = this.LIZIZ;
        if (c20074413Zr != null && (videoInfo = this.LIZ) != null) {
            if (!PlayerSettingCenter.INSTANCE.getEnableEventsConverge()) {
                jSONObjectLIZ = LIZ(c20074413Zr, videoInfo);
            } else {
                jSONObjectLIZ = LIZ(c20074413Zr, videoInfo);
            }
            IEvent iEventLIZJ = C20059413Tx.LIZJ();
            if (iEventLIZJ != null) {
                iEventLIZJ.onEvent("video_play_failed", jSONObjectLIZ);
            }
            C13ZA.LIZ();
        }
    }

    public static JSONObject LIZ(C20074413Zr c20074413Zr, VideoInfo videoInfo) throws JSONException {
        boolean z;
        Map<String, ? extends Object> map;
        Set<String> setKeySet;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("access", videoInfo.getAccess2());
            jSONObject.put("is_dash", c20074413Zr.LJII);
            jSONObject.put("group_id", c20074413Zr.LJ);
            if (!PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                jSONObject.put("video_id", c20074413Zr.LJFF);
            }
            jSONObject.put("play_sess", c20074413Zr.LJIILL);
            jSONObject.put("video_size", c20074413Zr.LJIIJJI);
            jSONObject.put("vduration", c20074413Zr.LJIIL);
            jSONObject.put("format", videoInfo.getFormat());
            jSONObject.put("video_bitrate", videoInfo.getVideoBitrate());
            jSONObject.put("audio_bitrate", videoInfo.getAudioBitrate());
            jSONObject.put("video_quality", videoInfo.getVideoQuality());
            jSONObject.put("audio_quality", videoInfo.getAudioQuality());
            jSONObject.put("play_url", c20074413Zr.LJIILIIL);
            jSONObject.put("is_bytevc1", c20074413Zr.LJI);
            jSONObject.put("player_type", c20074413Zr.LJIILJJIL);
            jSONObject.put("cache_size", c20074413Zr.LJIIJ);
            jSONObject.put("pre_cache_size", videoInfo.getPreCacheSize());
            jSONObject.put("internet_speed", c20074413Zr.LJIIIIZZ);
            jSONObject.put("error_code", c20074413Zr.LIZ);
            jSONObject.put("error_info", c20074413Zr.LIZJ);
            jSONObject.put("error_internal_code", c20074413Zr.LIZIZ);
            jSONObject.put("session_cnt", c20074413Zr.LJIIZILJ);
            jSONObject.put("enable_hdr", videoInfo.getEnableHdr());
            jSONObject.put("had_302", c20074413Zr.LJIIIZ);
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
            jSONObject.put("mdl_err_code", "0");
            Map<String, ? extends Object> map2 = c20074413Zr.LIZLLL;
            if (map2 != null && !map2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z && (map = c20074413Zr.LIZLLL) != null && (setKeySet = map.keySet()) != null && (r6 = setKeySet.iterator()) != null) {
                for (String str : setKeySet) {
                    try {
                        Map<String, ? extends Object> map3 = c20074413Zr.LIZLLL;
                        Intrinsics.checkNotNull(map3);
                        Object obj = map3.get(str);
                        if (obj != null) {
                            jSONObject.put(str, obj.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.VideoPlayFailedEvent", "getVideoPlayFailedJSON", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
            for (String str2 : c20074413Zr.LJIILLIIL.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str2, "next(...)");
                String str3 = str2;
                Object obj2 = c20074413Zr.LJIILLIIL.get(str3);
                if (obj2 != null) {
                    jSONObject.put(str3, obj2);
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sim3.ev.VideoPlayFailedEvent", "getVideoPlayFailedJSON", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }
}
