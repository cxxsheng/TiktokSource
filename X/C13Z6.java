package X;

import android.app.ActivityManager;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimConvergeService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IMonitor;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Z6, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13Z6 {
    public static boolean LIZLLL = true;
    public VideoInfo LIZ;
    public UpdateCallback LIZIZ;
    public C13Z5 LIZJ;

    public final void LIZIZ() throws JSONException {
        JSONObject jSONObjectLIZ;
        IMonitor iMonitorLJII;
        IEvent iEventLIZJ;
        C13Z5 c13z5 = this.LIZJ;
        if (c13z5 != null) {
            VideoInfo videoInfo = this.LIZ;
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (!playerSettingCenter.getEnableEventsConverge()) {
                jSONObjectLIZ = LIZ(videoInfo, c13z5);
            } else {
                jSONObjectLIZ = LIZ(videoInfo, c13z5);
                ISmartServiceProvider iSmartServiceProvider = C13N2.LIZ;
                if (iSmartServiceProvider != null) {
                    iSmartServiceProvider.notifyEventData("video_play_quality", jSONObjectLIZ);
                }
            }
            if (playerSettingCenter.getAddHasRepeatSessionEventFlag()) {
                ISimConvergeService iSimConvergeServiceLIZ = C20077913aQ.LIZ();
                C13Z5 c13z52 = this.LIZJ;
                Intrinsics.checkNotNull(c13z52);
                if (((C20075313a0) iSimConvergeServiceLIZ).LIZJ(ISimConvergeService.EventName.VIDEO_PLAY_QUALITY, c13z52.LJJIJL).booleanValue()) {
                    try {
                        jSONObjectLIZ.put("repeat_vpq", 1);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.VideoPlayFirstFrameEvent", "sendVideoPlayFirstFrameInfo", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
            PlayerSettingCenter playerSettingCenter2 = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter2.getEnableEventsConverge() && playerSettingCenter2.getEnableMergeOnePlay() && playerSettingCenter2.getReportRepeatSessionIdEents()) {
                ISimConvergeService iSimConvergeServiceLIZ2 = C20077913aQ.LIZ();
                C13Z5 c13z53 = this.LIZJ;
                Intrinsics.checkNotNull(c13z53);
                if (((C20075313a0) iSimConvergeServiceLIZ2).LIZJ(ISimConvergeService.EventName.VIDEO_PLAY_QUALITY, c13z53.LJJIJL).booleanValue()) {
                    JSONObject jSONObject = new JSONObject();
                    C13Z5 c13z54 = this.LIZJ;
                    Intrinsics.checkNotNull(c13z54);
                    C20075113Zy.LIZJ(c13z54.LJJIJL, jSONObject);
                    C20075413a1.LIZIZ().getClass();
                    C20075413a1.LJ(jSONObject);
                }
            }
            if (playerSettingCenter2.getEnableEventsConverge()) {
                if (playerSettingCenter2.getEnableFirstQualityEventNormal() && LIZLLL) {
                    LIZLLL = false;
                    IEvent iEventLIZJ2 = C20059413Tx.LIZJ();
                    if (iEventLIZJ2 != null) {
                        iEventLIZJ2.onEvent("video_play_quality", jSONObjectLIZ);
                    }
                } else {
                    ISimConvergeService iSimConvergeServiceLIZ3 = C20077913aQ.LIZ();
                    ISimConvergeService.EventName eventName = ISimConvergeService.EventName.VIDEO_PLAY_QUALITY;
                    C13Z5 c13z55 = this.LIZJ;
                    Intrinsics.checkNotNull(c13z55);
                    ((C20075313a0) iSimConvergeServiceLIZ3).LJI(eventName, c13z55.LJJIJL, jSONObjectLIZ);
                }
                C20075113Zy.LIZLLL(false);
                if (playerSettingCenter2.getEnableConvergeExperimentalDebug() && (iEventLIZJ = C20059413Tx.LIZJ()) != null) {
                    iEventLIZJ.onEvent("video_play_quality", jSONObjectLIZ);
                }
            } else {
                IEvent iEventLIZJ3 = C20059413Tx.LIZJ();
                if (iEventLIZJ3 != null) {
                    iEventLIZJ3.onEvent("video_play_quality", jSONObjectLIZ);
                }
            }
            if (this.LIZIZ != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C13Z5 c13z56 = this.LIZJ;
                JSONObject jSONObject2 = new JSONObject();
                if (c13z56 != null) {
                    try {
                        jSONObject2.put("group_id", c13z56.LIZ);
                        jSONObject2.put("bitrate_set", c13z56.LJIILIIL);
                        jSONObject2.put("calc_bitrate", c13z56.LJIJJLI);
                        jSONObject2.put("play_bitrate", c13z56.LJIJ);
                        jSONObject2.put("video_bitrate", c13z56.LJFF);
                        jSONObject2.put("audio_bitrate", c13z56.LJI);
                        jSONObject2.put("is_surfaceview", c13z56.LJIJI);
                        if (!PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                            jSONObject2.put("internet_speed", c13z56.LJIIIZ);
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sim3.ev.VideoPlayFirstFrameEvent", "getJSON4ExternalLog", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                linkedHashMap.put("external_log", jSONObject2);
                linkedHashMap.put("video_play_quality", jSONObjectLIZ);
                UpdateCallback updateCallback = this.LIZIZ;
                Intrinsics.checkNotNull(updateCallback);
                updateCallback.update(1, linkedHashMap);
            }
            C13Z5 c13z57 = this.LIZJ;
            Intrinsics.checkNotNull(c13z57);
            C13M4.LIZJ(c13z57.LIZ);
            if (!PlayerSettingCenter.getDisableRedundantMonitor() && (iMonitorLJII = C20059413Tx.LJII()) != null) {
                iMonitorLJII.monitorCommonLog("aweme_video_bitrate_first_frame_log", jSONObjectLIZ);
            }
            C13ZA.LIZ();
        }
    }

    public static JSONObject LIZ(VideoInfo videoInfo, final C13Z5 c13z5) throws JSONException {
        int i;
        int i2;
        Integer numValueOf;
        float f;
        BusinessType businessType = c13z5.LJJJJLL;
        final JSONObject jSONObject = new JSONObject();
        try {
            Runnable runnable = new Runnable() { // from class: X.13Z8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    jSONObject.put("is_super_resolution", c13z5.LJJIJLIJ);
                }
            };
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (!playerSettingCenter.getEnableEventsConverge()) {
                runnable.run();
            }
            jSONObject.put("mvmaf_sr_v1080", c13z5.LJJJJZ);
            jSONObject.put("mvmaf_sr_v960", c13z5.LJJJJZI);
            jSONObject.put("mvmaf_sr_v864", c13z5.LJJJLIIL);
            jSONObject.put("mvmaf_sr_v720", c13z5.LJJJLL);
            jSONObject.put("mvmaf_ori_v1080", c13z5.LJJJLZIJ);
            jSONObject.put("mvmaf_ori_v960", c13z5.LJJJZ);
            jSONObject.put("mvmaf_ori_v864", c13z5.LJJL);
            jSONObject.put("mvmaf_ori_v720", c13z5.LJJLI);
            jSONObject.put("view_height", c13z5.LJJLIIIIJ);
            jSONObject.put("view_width", c13z5.LJJLIIIJ);
            jSONObject.put("vqs_origin", c13z5.LJJLIIIJILLIZJL);
            jSONObject.put("qprf", c13z5.LIZLLL);
            jSONObject.put("access", c13z5.LJJIIJ);
            jSONObject.put("group_id", c13z5.LIZ);
            jSONObject.put("play_sess", c13z5.LJJIJL);
            jSONObject.put("duration", c13z5.LJ);
            jSONObject.put("vduration", Float.valueOf(c13z5.LJIIZILJ));
            jSONObject.put("video_quality", c13z5.LJIIJ);
            jSONObject.put("selected_video_quality", c13z5.LJIIL);
            jSONObject.put("pre_cache_size", c13z5.LJJIIJZLJL);
            jSONObject.put("video_size", c13z5.LIZJ);
            jSONObject.put("preload_speed", c13z5.LJII);
            if (!playerSettingCenter.getEnableEventsConverge() && !PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                jSONObject.put("internet_speed", c13z5.LJIIIZ);
            }
            jSONObject.put("video_fps", c13z5.LJJII);
            jSONObject.put("is_bytevc1", c13z5.LJJIJIL);
            jSONObject.put("pt_predictL", c13z5.LJJIJ);
            int totalPss = 0;
            if (c13z5.LJJLIIIJJIZ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_midroll_ad", i);
            jSONObject.put("format", c13z5.LJJJ);
            jSONObject.put("codec_id", c13z5.LJJIJIIJI);
            jSONObject.put("codec_name", c13z5.LJJI);
            jSONObject.put("hw_failed_reason", c13z5.LJJJJ);
            jSONObject.put("bitrate_set", c13z5.LJIILIIL);
            jSONObject.put("client_bitrate_set", c13z5.LJIILJJIL);
            jSONObject.put("calc_bitrate", c13z5.LJIJJLI);
            jSONObject.put("sdk_select_time", c13z5.LJIL);
            jSONObject.put("sdk_select_diff_str", c13z5.LJJ);
            jSONObject.put("play_bitrate", c13z5.LJIJ);
            jSONObject.put("video_bitrate", c13z5.LJFF);
            jSONObject.put("audio_bitrate", c13z5.LJI);
            jSONObject.put("audio_quality", c13z5.LJIIJJI);
            jSONObject.put("bitrate_values", c13z5.LJIILL);
            jSONObject.put("client_bitrate_values", c13z5.LJIILLIIL);
            jSONObject.put("report_tag", 2);
            if (c13z5.LJJJJIZL) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("is_async", i2);
            jSONObject.put("session_cnt", c13z5.LJJJJLI);
            String string = null;
            if (videoInfo != null) {
                numValueOf = Integer.valueOf(videoInfo.getEnableHdr());
            } else {
                numValueOf = null;
            }
            jSONObject.put("enable_hdr", numValueOf);
            if (PlayerSettingCenter.getRemoveRedundantParameters()) {
                f = -1.0f;
            } else {
                try {
                    totalPss = ((ActivityManager) C20059413Tx.LIZ.getApplicationContext().getSystemService("activity")).getProcessMemoryInfo(new int[]{Process.myPid()})[0].getTotalPss();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.simreporter.ut.DeviceInfo", "getTotalMemoryUsage", "java/lang/Throwable", ProfileManager.VERSION);
                }
                f = totalPss / 1000.0f;
            }
            if (f >= 0.0f) {
                jSONObject.put("mem_usage", Float.valueOf(f));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is_surfaceview=");
            sb.append(c13z5.LJIJI);
            sb.append("&preloader_type=");
            sb.append(c13z5.LJIJJ);
            sb.append("&inner_type=");
            sb.append(c13z5.LJJIIZI);
            String strRelease = StringBuilderCache.release(sb);
            jSONObject.put("cpu_rate", c13z5.LJJIII);
            jSONObject.put("inner_type", strRelease);
            jSONObject.put("had_prepare", c13z5.LJJJI);
            jSONObject.put("engine_state", c13z5.LJJJIL);
            jSONObject.put("dimension_bitrate_curve", c13z5.LJJJJJL);
            JSONArray jSONArray = c13z5.LJJJJL;
            if (jSONArray != null) {
                string = jSONArray.toString();
            }
            jSONObject.put("dimension_bitrate_filter", string);
            jSONObject.put("is_audio_bitrate_same", c13z5.LJJLIIIJJI);
            if (BusinessType.DEFAULT == businessType || BusinessType.D_FEED == businessType) {
                jSONObject.put("action_type", c13z5.LIZIZ);
                if (!PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                    jSONObject.put("hw_codec_name", c13z5.LJJIFFI);
                }
                jSONObject.put("is_same_bitrate", c13z5.LJIIIIZZ);
                jSONObject.put("preload_bitrate", c13z5.LJII);
            }
            if (PlayerSettingCenter.INSTANCE.getEnableEventsConverge()) {
                jSONObject.put("vpq_internet_speed", c13z5.LJIIIZ);
                jSONObject.put("vpq_timestamp", System.currentTimeMillis());
            }
            for (String str : c13z5.LJJJJJ.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                Object obj = c13z5.LJJJJJ.get(str2);
                if (obj != null) {
                    jSONObject.put(str2, obj);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.VideoPlayFirstFrameEvent", "getVideoPlayQualityJSON", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }
}
