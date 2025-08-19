package X;

import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gcj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340461Gcj {
    public static final String LIZIZ(int i) {
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public static final boolean LIZJ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final Map<String, Object> LIZ(String uniqueKey) {
        boolean zIsFollowing;
        String str;
        User owner;
        FollowInfo followInfo;
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(uniqueKey);
        Room roomLIZLLL = LiveLocalLifeUtil.LIZLLL(uniqueKey);
        if (roomLIZLLL != null && (owner = roomLIZLLL.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            zIsFollowing = followInfo.isFollowing();
        } else {
            zIsFollowing = false;
        }
        Pair[] pairArr = new Pair[27];
        pairArr[0] = TuplesKt.to("room_unique_key", liveLocalLifeRoomInfoLJFF.getUniqueKey());
        pairArr[1] = TuplesKt.to("room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
        pairArr[2] = TuplesKt.to("anchor_id", liveLocalLifeRoomInfoLJFF.getAnchorId());
        pairArr[3] = TuplesKt.to("log_extra", liveLocalLifeRoomInfoLJFF.getLogExtra());
        pairArr[4] = TuplesKt.to("is_other_channel", liveLocalLifeRoomInfoLJFF.isOtherChannel());
        pairArr[5] = TuplesKt.to("video_id", liveLocalLifeRoomInfoLJFF.getVideoId());
        pairArr[6] = TuplesKt.to("request_id", liveLocalLifeRoomInfoLJFF.getRequestId());
        pairArr[7] = TuplesKt.to("is_ad_live_event", liveLocalLifeRoomInfoLJFF.isOtherChannel());
        pairArr[8] = TuplesKt.to("creative_id", liveLocalLifeRoomInfoLJFF.getCid());
        pairArr[9] = TuplesKt.to("enter_from_merge", liveLocalLifeRoomInfoLJFF.getEnterFromMerge());
        pairArr[10] = TuplesKt.to("enter_method", liveLocalLifeRoomInfoLJFF.getEnterMethod());
        pairArr[11] = TuplesKt.to("action_type", liveLocalLifeRoomInfoLJFF.getActionType());
        pairArr[12] = TuplesKt.to("search_params", liveLocalLifeRoomInfoLJFF.getSearchParams());
        pairArr[13] = TuplesKt.to("search_id", liveLocalLifeRoomInfoLJFF.getSearchId());
        pairArr[14] = TuplesKt.to("search_result_id", liveLocalLifeRoomInfoLJFF.getSearchResultId());
        pairArr[15] = TuplesKt.to("im_tracker_extra", liveLocalLifeRoomInfoLJFF.getImTrackerExtra());
        pairArr[16] = TuplesKt.to("life_initial_info", liveLocalLifeRoomInfoLJFF.getLifeInitialInfo());
        if (zIsFollowing) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[17] = TuplesKt.to("is_following", str);
        pairArr[18] = TuplesKt.to("extra_params", liveLocalLifeRoomInfoLJFF.getExtraParams());
        pairArr[19] = TuplesKt.to("local_life_log_info", liveLocalLifeRoomInfoLJFF.getLogInfoV2());
        pairArr[20] = TuplesKt.to("delivery_status_start", liveLocalLifeRoomInfoLJFF.getDeliveryStatusStart());
        pairArr[21] = TuplesKt.to("locallife_live_params", liveLocalLifeRoomInfoLJFF.getEnterLocalLifeLiveParams());
        pairArr[22] = TuplesKt.to("log_pb", liveLocalLifeRoomInfoLJFF.getLogPb());
        pairArr[23] = TuplesKt.to("is_life", liveLocalLifeRoomInfoLJFF.isLife());
        pairArr[24] = TuplesKt.to("life_reflux_info", liveLocalLifeRoomInfoLJFF.getLifeRefluxInfo());
        String liveLifeEnterParamsString = liveLocalLifeRoomInfoLJFF.getLiveLifeEnterParamsString();
        if (liveLifeEnterParamsString == null) {
            liveLifeEnterParamsString = "";
        }
        pairArr[25] = TuplesKt.to("live_life_enter_params", liveLifeEnterParamsString);
        pairArr[26] = TuplesKt.to("live_recommend_info", liveLocalLifeRoomInfoLJFF.getLiveRecommendInfoMap());
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(liveLocalLifeRoomInfoLJFF.getClickMethod())) {
            mapMutableMapOf.put("click_method", liveLocalLifeRoomInfoLJFF.getClickMethod());
        }
        return mapMutableMapOf;
    }
}
