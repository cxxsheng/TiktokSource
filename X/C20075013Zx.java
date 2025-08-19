package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimConvergeService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Zx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20075013Zx {
    public int LIZ = -1;
    public UpdateCallback LIZIZ;
    public VideoInfo LIZJ;
    public C20099813dx LIZLLL;

    public final void LIZIZ() throws JSONException {
        C20099813dx c20099813dx;
        JSONObject jSONObjectLIZ;
        VideoInfo videoInfo = this.LIZJ;
        if (videoInfo != null && (c20099813dx = this.LIZLLL) != null) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (!playerSettingCenter.getEnableEventsConverge()) {
                jSONObjectLIZ = LIZ(videoInfo, c20099813dx);
            } else {
                jSONObjectLIZ = LIZ(videoInfo, c20099813dx);
            }
            if (playerSettingCenter.getAddHasRepeatSessionEventFlag()) {
                ISimConvergeService iSimConvergeServiceLIZ = C20077913aQ.LIZ();
                C20099813dx c20099813dx2 = this.LIZLLL;
                Intrinsics.checkNotNull(c20099813dx2);
                if (((C20075313a0) iSimConvergeServiceLIZ).LIZJ(ISimConvergeService.EventName.VIDEO_REQUEST_RESPONSE, c20099813dx2.LIZJ).booleanValue()) {
                    try {
                        jSONObjectLIZ.put("repeat_vrsp", 1);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.VideoResponseEvent", "sendVideoResponseInfo", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
            PlayerSettingCenter playerSettingCenter2 = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter2.getEnableEventsConverge() && playerSettingCenter2.getEnableMergeOnePlay() && playerSettingCenter2.getReportRepeatSessionIdEents()) {
                ISimConvergeService iSimConvergeServiceLIZ2 = C20077913aQ.LIZ();
                C20099813dx c20099813dx3 = this.LIZLLL;
                Intrinsics.checkNotNull(c20099813dx3);
                if (((C20075313a0) iSimConvergeServiceLIZ2).LIZJ(ISimConvergeService.EventName.VIDEO_REQUEST_RESPONSE, c20099813dx3.LIZJ).booleanValue()) {
                    JSONObject jSONObject = new JSONObject();
                    C20099813dx c20099813dx4 = this.LIZLLL;
                    Intrinsics.checkNotNull(c20099813dx4);
                    C20075113Zy.LIZJ(c20099813dx4.LIZJ, jSONObject);
                    C20075413a1.LIZIZ().getClass();
                    C20075413a1.LJ(jSONObject);
                }
            }
            if (playerSettingCenter2.getEnableEventsConverge()) {
                ISimConvergeService iSimConvergeServiceLIZ3 = C20077913aQ.LIZ();
                ISimConvergeService.EventName eventName = ISimConvergeService.EventName.VIDEO_REQUEST_RESPONSE;
                C20099813dx c20099813dx5 = this.LIZLLL;
                Intrinsics.checkNotNull(c20099813dx5);
                ((C20075313a0) iSimConvergeServiceLIZ3).LJI(eventName, c20099813dx5.LIZJ, jSONObjectLIZ);
                C20075113Zy.LIZLLL(false);
                if (playerSettingCenter2.getEnableConvergeExperimentalDebug()) {
                    C20059413Tx.LIZJ().onEvent("video_request_response", jSONObjectLIZ);
                }
            } else {
                C20059413Tx.LIZJ().onEvent("video_request_response", jSONObjectLIZ);
            }
            if (this.LIZIZ != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("video_request_response", jSONObjectLIZ);
                UpdateCallback updateCallback = this.LIZIZ;
                Intrinsics.checkNotNull(updateCallback);
                updateCallback.update(2, linkedHashMap);
            }
            C13ZA.LIZ();
        }
    }

    public final JSONObject LIZ(VideoInfo videoInfo, C20099813dx c20099813dx) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("group_id", videoInfo.getAid());
            jSONObject.put("duration", this.LIZ);
            if (!PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                jSONObject.put("is_cache", videoInfo.isHitCache());
            }
            jSONObject.put("play_sess", c20099813dx.LIZJ);
            jSONObject.put("report_tag", 2);
            jSONObject.put("is_success", c20099813dx.LIZIZ);
            jSONObject.put("video_quality", videoInfo.getVideoQuality());
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (!playerSettingCenter.getEnableEventsConverge() && !PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                jSONObject.put("internet_speed", videoInfo.getInternetSpeed());
            }
            if (playerSettingCenter.getEnableEventsConverge()) {
                jSONObject.put("vrr_internet_speed", videoInfo.getInternetSpeed());
                jSONObject.put("vrr_timestamp", System.currentTimeMillis());
            }
            for (String str : c20099813dx.LIZLLL.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                Object obj = c20099813dx.LIZLLL.get(str2);
                if (obj != null) {
                    jSONObject.put(str2, obj);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.VideoResponseEvent", "getVideoRequestResponseJSON", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }
}
