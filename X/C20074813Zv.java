package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.simreporter.callback.UpdateCallback;
import com.ss.android.ugc.aweme.simreporterdt.service.ISimConvergeService;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13Zv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20074813Zv {
    public UpdateCallback LIZ;
    public C20075513a2 LIZIZ;

    public final void LIZIZ() throws JSONException {
        JSONObject jSONObjectLIZ;
        IEvent iEventLIZJ;
        C20075513a2 c20075513a2 = this.LIZIZ;
        if (c20075513a2 != null) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (!playerSettingCenter.getEnableEventsConverge()) {
                jSONObjectLIZ = LIZ(c20075513a2);
            } else {
                jSONObjectLIZ = LIZ(c20075513a2);
            }
            if (playerSettingCenter.getAddHasRepeatSessionEventFlag()) {
                ISimConvergeService iSimConvergeServiceLIZ = C20077913aQ.LIZ();
                C20075513a2 c20075513a22 = this.LIZIZ;
                Intrinsics.checkNotNull(c20075513a22);
                if (((C20075313a0) iSimConvergeServiceLIZ).LIZJ(ISimConvergeService.EventName.VIDEO_REQUEST, c20075513a22.LJFF).booleanValue()) {
                    try {
                        jSONObjectLIZ.put("repeat_vpr", 1);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.VideoPlayRequestEvent", "sendVideoPlayRequestInfo", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
            PlayerSettingCenter playerSettingCenter2 = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter2.getEnableEventsConverge() && playerSettingCenter2.getEnableMergeOnePlay() && playerSettingCenter2.getReportRepeatSessionIdEents()) {
                ISimConvergeService iSimConvergeServiceLIZ2 = C20077913aQ.LIZ();
                C20075513a2 c20075513a23 = this.LIZIZ;
                Intrinsics.checkNotNull(c20075513a23);
                if (((C20075313a0) iSimConvergeServiceLIZ2).LIZJ(ISimConvergeService.EventName.VIDEO_REQUEST, c20075513a23.LJFF).booleanValue()) {
                    JSONObject jSONObject = new JSONObject();
                    C20075513a2 c20075513a24 = this.LIZIZ;
                    Intrinsics.checkNotNull(c20075513a24);
                    C20075113Zy.LIZJ(c20075513a24.LJFF, jSONObject);
                    C20075413a1.LIZIZ().getClass();
                    C20075413a1.LJ(jSONObject);
                }
            }
            if (playerSettingCenter2.getEnableEventsConverge()) {
                C20075113Zy.LIZLLL(false);
                ISimConvergeService iSimConvergeServiceLIZ3 = C20077913aQ.LIZ();
                ISimConvergeService.EventName eventName = ISimConvergeService.EventName.VIDEO_REQUEST;
                C20075513a2 c20075513a25 = this.LIZIZ;
                Intrinsics.checkNotNull(c20075513a25);
                ((C20075313a0) iSimConvergeServiceLIZ3).LJI(eventName, c20075513a25.LJFF, jSONObjectLIZ);
                if (playerSettingCenter2.getEnableConvergeExperimentalDebug() && (iEventLIZJ = C20059413Tx.LIZJ()) != null) {
                    iEventLIZJ.onEvent("video_request", jSONObjectLIZ);
                }
            } else {
                IEvent iEventLIZJ2 = C20059413Tx.LIZJ();
                if (iEventLIZJ2 != null) {
                    iEventLIZJ2.onEvent("video_request", jSONObjectLIZ);
                }
            }
            if (this.LIZ != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("video_request", jSONObjectLIZ);
                UpdateCallback updateCallback = this.LIZ;
                Intrinsics.checkNotNull(updateCallback);
                updateCallback.update(4, linkedHashMap);
            }
            C13ZA.LIZ();
        }
    }

    public static JSONObject LIZ(C20075513a2 c20075513a2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        BusinessType businessType = c20075513a2.LJIJJ;
        try {
            jSONObject.put("access", c20075513a2.LJI);
            jSONObject.put("group_id", c20075513a2.LIZIZ);
            jSONObject.put("play_sess", c20075513a2.LJFF);
            jSONObject.put("vduration", c20075513a2.LIZLLL);
            jSONObject.put("video_quality", c20075513a2.LJIILJJIL);
            jSONObject.put("report_tag", 2);
            jSONObject.put("preloader_type", c20075513a2.LJ);
            if (BusinessType.T_LITE_FEED == businessType) {
                jSONObject.put("cache_completed", c20075513a2.LJIIIIZZ);
            }
            if (BusinessType.DEFAULT == businessType || BusinessType.D_FEED == businessType) {
                jSONObject.put("is_hit_cache", c20075513a2.LJII);
                jSONObject.put("pre_cache_size", c20075513a2.LJIIIZ);
            }
            if (PlayerSettingCenter.INSTANCE.getEnableEventsConverge()) {
                jSONObject.put("vps_timestamp", System.currentTimeMillis());
            }
            for (String str : c20075513a2.LJIJI.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                Object obj = c20075513a2.LJIJI.get(str2);
                if (obj != null) {
                    jSONObject.put(str2, obj);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sim3.ev.VideoPlayRequestEvent", "getVideoRequestEventJSON", "org/json/JSONException", ProfileManager.VERSION);
        }
        return jSONObject;
    }
}
