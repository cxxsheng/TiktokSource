package X;

import android.util.LruCache;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastInnerService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastInnerEnableExperiment;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CastInnerDataHelper;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ddv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264761Ddv {
    public static int LIZ = -1;

    public static void LIZLLL(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_get_play_info_failed", params);
    }

    public static void LJI(String closeReason) throws JSONException {
        Intrinsics.checkNotNullParameter(closeReason, "closeReason");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scene_id", CastInnerDataHelper.LJIIIIZZ);
        jSONObject.put("enter_from", CastInnerDataHelper.LJII);
        jSONObject.put("cast_count", CastInnerDataHelper.LJ);
        jSONObject.put("cast_close_reason", closeReason);
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_screen_cast_closed", jSONObject);
    }

    public static void LIZIZ(JSONObject params, C2264901De9 castParams) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        params.put("position_name", "immersive_more");
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        params.put("is_cast_allowed", CastSettingHelper.LIZLLL(castParams.LIZ) ? 1 : 0);
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_screen_feed_cast_click", params);
    }

    public static void LIZJ(JSONObject params, C2264901De9 castParams) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        params.put("position_name", "immersive_more");
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        params.put("is_cast_allowed", CastSettingHelper.LIZLLL(castParams.LIZ) ? 1 : 0);
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_screen_feed_cast_show", params);
    }

    public static void LIZ(JSONObject params, C2264901De9 castParams) throws JSONException {
        String requestId;
        Aweme aweme;
        Object value;
        Object objValueOf;
        int i;
        Object uid;
        Object objValueOf2;
        Integer numValueOf;
        Video video;
        Video video2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(castParams, "castParams");
        Aweme aweme2 = castParams.LIZ;
        Integer numValueOf2 = null;
        if (aweme2 != null) {
            requestId = aweme2.getRequestId();
        } else {
            requestId = null;
        }
        params.put("impr_id", requestId);
        params.put("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
        if (ICastInnerService.LIZ.getInstance().LIZ()) {
            params.put("enter_from", CastInnerDataHelper.LJII);
            params.put("scene_id", CastInnerDataHelper.LJIIIIZZ);
        } else {
            params.put("enter_from", castParams.LJ);
            params.put("scene_id", castParams.LJI);
        }
        params.put("aweme_enter_from", castParams.LJ);
        params.put("album_id", castParams.LJII);
        params.put("episode_id", castParams.LJIIIIZZ);
        params.put("previous_page", castParams.LJFF);
        params.put("is_screen_cast", CastSourceUIManager.INSTANCE.isCasting() ? 1 : 0);
        params.put("to_screen_bottom", LIZ);
        Boolean value2 = C2264801Ddz.LIZIZ.getValue();
        Boolean bool = Boolean.TRUE;
        params.put("is_inner_feed", Intrinsics.areEqual(value2, bool) ? 1 : 0);
        List<Aweme> list = CastInnerDataHelper.LIZJ;
        params.put("cast_item_count", ((ArrayList) list).size());
        C2264901De9 value3 = C2264801Ddz.LIZLLL.getValue();
        if (value3 != null) {
            aweme = value3.LIZ;
        } else {
            aweme = null;
        }
        params.put("current_cast_index", CollectionsKt___CollectionsKt.indexOf((List<? extends Aweme>) list, aweme));
        if (CastInnerEnableExperiment.LIZ()) {
            value = Integer.valueOf(Intrinsics.areEqual(C2264801Ddz.LJIIIZ.getValue(), bool) ? 1 : 0);
        } else {
            value = C2264881De7.LJIL.getValue();
        }
        params.put("long_video_focus_mode", value);
        params.put("cast_count", CastInnerDataHelper.LJ);
        Aweme aweme3 = castParams.LIZ;
        if (aweme3 != null) {
            objValueOf = Integer.valueOf(aweme3.getAwemeType());
        } else {
            objValueOf = null;
        }
        params.put("aweme_type", objValueOf);
        Aweme aweme4 = castParams.LIZ;
        if (aweme4 != null && aweme4.isCopyRightLongVideo()) {
            i = 1;
        } else {
            i = 0;
        }
        params.put("is_long_video", i);
        Aweme aweme5 = castParams.LIZ;
        if (aweme5 == null) {
            return;
        }
        params.put("impr_type", C16EO.LJIIJ(aweme5));
        Object aid = aweme5.getAid();
        Object obj = "";
        if (aid == null) {
            aid = "";
        }
        params.put("group_id", aid);
        User author = aweme5.getAuthor();
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        params.put("author_id", uid);
        Object fromUserId = aweme5.getFromUserId();
        if (fromUserId != null) {
            obj = fromUserId;
        }
        params.put("cast_user_id", obj);
        Video video3 = aweme5.getVideo();
        if (video3 != null) {
            objValueOf2 = Integer.valueOf(video3.getDuration());
        } else {
            objValueOf2 = null;
        }
        params.put("content_duration", objValueOf2);
        Aweme aweme6 = castParams.LIZ;
        if (aweme6 != null && (video2 = aweme6.getVideo()) != null) {
            numValueOf = Integer.valueOf(video2.getHeight());
        } else {
            numValueOf = null;
        }
        Aweme aweme7 = castParams.LIZ;
        if (aweme7 != null && (video = aweme7.getVideo()) != null) {
            numValueOf2 = Integer.valueOf(video.getWidth());
        }
        if (numValueOf != null && numValueOf2 != null && numValueOf2.intValue() > 0) {
            if (numValueOf.intValue() / numValueOf2.intValue() >= 1) {
                params.put("group_type", "no_landspace");
            } else {
                params.put("group_type", "landspace");
            }
        }
    }

    public static void LJ(Integer num, String str, String str2, String str3, Long l) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
        jSONObject.put("state", str2);
        jSONObject.put("duration", l);
        jSONObject.put("error_code", num);
        jSONObject.put("error_msg", str3);
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_inner_feed_content_request", jSONObject);
    }
}
