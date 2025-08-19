package X;

import com.bytedance.minigame.merge.appbase.json.JsonFieldConstraint;
import com.bytedance.minigame.merge.appbase.json.JsonFieldUtils;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import org.json.JSONObject;

/* renamed from: X.1CBL, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CBL {
    public final VideoModelWrap LIZ;

    public C1CBL(JSONObject jSONObject) {
        VideoModelWrap videoModelWrap = new VideoModelWrap();
        this.LIZ = videoModelWrap;
        Class cls = Integer.TYPE;
        videoModelWrap.webViewId = ((Integer) JsonFieldUtils.opt(jSONObject, true, "webViewId", cls, Integer.valueOf(videoModelWrap.webViewId), new JsonFieldConstraint[0])).intValue();
        videoModelWrap.filePath = (String) JsonFieldUtils.opt(jSONObject, true, "filePath", String.class, videoModelWrap.filePath, new JsonFieldConstraint[0]);
        Class cls2 = Boolean.TYPE;
        videoModelWrap.hide = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hide", cls2, Boolean.valueOf(videoModelWrap.hide), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.needEvent = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "needEvent", cls2, Boolean.valueOf(videoModelWrap.needEvent), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.autoplay = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "autoplay", cls2, Boolean.valueOf(videoModelWrap.autoplay), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.poster = (String) JsonFieldUtils.opt(jSONObject, true, "poster", String.class, videoModelWrap.poster, new JsonFieldConstraint[0]);
        videoModelWrap.controls = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "controls", cls2, Boolean.valueOf(videoModelWrap.controls), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.live = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "live", cls2, Boolean.valueOf(videoModelWrap.live), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.muted = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "muted", cls2, Boolean.valueOf(videoModelWrap.muted), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.showMuteBtn = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showMuteBtn", cls2, Boolean.valueOf(videoModelWrap.showMuteBtn), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.loop = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "loop", cls2, Boolean.valueOf(videoModelWrap.loop), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.decrypt_token = (String) JsonFieldUtils.opt(jSONObject, true, "decrypt_token", String.class, videoModelWrap.decrypt_token, new JsonFieldConstraint[0]);
        videoModelWrap.video_model = (String) JsonFieldUtils.opt(jSONObject, true, "video_model", String.class, videoModelWrap.video_model, new JsonFieldConstraint[0]);
        videoModelWrap.encrypt_token = (String) JsonFieldUtils.opt(jSONObject, true, "encrypt_token", String.class, videoModelWrap.encrypt_token, new JsonFieldConstraint[0]);
        videoModelWrap.video_id = (String) JsonFieldUtils.opt(jSONObject, true, "video_id", String.class, videoModelWrap.video_id, new JsonFieldConstraint[0]);
        videoModelWrap.fetcher = (String) JsonFieldUtils.opt(jSONObject, true, "fetcher", String.class, videoModelWrap.fetcher, new JsonFieldConstraint[0]);
        videoModelWrap.api_version = ((Integer) JsonFieldUtils.opt(jSONObject, true, "api_version", cls, Integer.valueOf(videoModelWrap.api_version), new JsonFieldConstraint[0])).intValue();
        videoModelWrap.auth_token = (String) JsonFieldUtils.opt(jSONObject, true, "auth_token", String.class, videoModelWrap.auth_token, new JsonFieldConstraint[0]);
        videoModelWrap.resolution = (String) JsonFieldUtils.opt(jSONObject, true, "resolution", String.class, videoModelWrap.resolution, new JsonFieldConstraint[0]);
        videoModelWrap.showFullscreenBtn = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showFullscreenBtn", cls2, Boolean.valueOf(videoModelWrap.showFullscreenBtn), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.showPlayBtn = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showPlayBtn", cls2, Boolean.valueOf(videoModelWrap.showPlayBtn), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.showPlaybackRateBtn = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showPlaybackRateBtn", cls2, Boolean.valueOf(videoModelWrap.showPlaybackRateBtn), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.objectFit = (String) JsonFieldUtils.opt(jSONObject, true, "objectFit", String.class, videoModelWrap.objectFit, new JsonFieldConstraint[0]);
        videoModelWrap.playBtnPosition = (String) JsonFieldUtils.opt(jSONObject, true, "playBtnPosition", String.class, videoModelWrap.playBtnPosition, new JsonFieldConstraint[0]);
        videoModelWrap.vslideGesture = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "vslideGesture", cls2, Boolean.valueOf(videoModelWrap.vslideGesture), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.vslideGestureInFullscreen = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "vslideGestureInFullscreen", cls2, Boolean.valueOf(videoModelWrap.vslideGestureInFullscreen), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.enableProgressGesture = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enableProgressGesture", cls2, Boolean.valueOf(videoModelWrap.enableProgressGesture), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.enablePlayGesture = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enablePlayGesture", cls2, Boolean.valueOf(videoModelWrap.enablePlayGesture), new JsonFieldConstraint[0])).booleanValue();
        videoModelWrap.data = (String) JsonFieldUtils.opt(jSONObject, true, "data", String.class, videoModelWrap.data, new JsonFieldConstraint[0]);
        videoModelWrap.drmType = (String) JsonFieldUtils.opt(jSONObject, true, "drmType", String.class, videoModelWrap.drmType, new JsonFieldConstraint[0]);
        videoModelWrap.drmTokenUrlTemplate = (String) JsonFieldUtils.opt(jSONObject, true, "drmTokenUrlTemplate", String.class, videoModelWrap.drmTokenUrlTemplate, new JsonFieldConstraint[0]);
        videoModelWrap.position = new C1CB0(jSONObject.optJSONObject("position")).LIZ;
        videoModelWrap.preRollAdUnitId = (String) JsonFieldUtils.opt(jSONObject, true, "preRollAdUnitId", String.class, videoModelWrap.preRollAdUnitId, new JsonFieldConstraint[0]);
        videoModelWrap.postRollAdUnitId = (String) JsonFieldUtils.opt(jSONObject, true, "postRollAdUnitId", String.class, videoModelWrap.postRollAdUnitId, new JsonFieldConstraint[0]);
        videoModelWrap.videoPlayerId = ((Integer) JsonFieldUtils.opt(jSONObject, true, "videoPlayerId", cls, Integer.valueOf(videoModelWrap.videoPlayerId), new JsonFieldConstraint[0])).intValue();
        videoModelWrap.direction = ((Integer) JsonFieldUtils.opt(jSONObject, true, "direction", cls, Integer.valueOf(videoModelWrap.direction), new JsonFieldConstraint[0])).intValue();
        videoModelWrap.hasPoster = JsonFieldUtils.has(jSONObject, true, "poster");
        videoModelWrap.hasVslideGesture = JsonFieldUtils.has(jSONObject, true, "vslideGesture");
        videoModelWrap.hasVslideGestureInFullscreen = JsonFieldUtils.has(jSONObject, true, "vslideGestureInFullscreen");
        videoModelWrap.hasEnableProgressGesture = JsonFieldUtils.has(jSONObject, true, "enableProgressGesture");
        videoModelWrap.hasEnablePlayGesture = JsonFieldUtils.has(jSONObject, true, "enablePlayGesture");
        videoModelWrap.hasPosition = JsonFieldUtils.has(jSONObject, true, "position");
    }
}
