package X;

import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2340471Gck {
    public static final String LIZIZ(int i) {
        String string = LiveLifeSaaSUtil.LIZ().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "LiveLifeSaaSUtil.applicationContext.getString(id)");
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
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(uniqueKey);
        Room roomLIZJ = C2340481Gcl.LIZJ(uniqueKey);
        if (roomLIZJ != null && (owner = roomLIZJ.getOwner()) != null && (followInfo = owner.getFollowInfo()) != null) {
            zIsFollowing = followInfo.isFollowing();
        } else {
            zIsFollowing = false;
        }
        Pair[] pairArr = new Pair[27];
        pairArr[0] = TuplesKt.to("room_unique_key", liveLocalLifeRoomInfoLIZLLL.getUniqueKey());
        pairArr[1] = TuplesKt.to("room_id", liveLocalLifeRoomInfoLIZLLL.getRoomId());
        pairArr[2] = TuplesKt.to("anchor_id", liveLocalLifeRoomInfoLIZLLL.getAnchorId());
        pairArr[3] = TuplesKt.to("log_extra", liveLocalLifeRoomInfoLIZLLL.getLogExtra());
        pairArr[4] = TuplesKt.to("is_other_channel", liveLocalLifeRoomInfoLIZLLL.isOtherChannel());
        pairArr[5] = TuplesKt.to("video_id", liveLocalLifeRoomInfoLIZLLL.getVideoId());
        pairArr[6] = TuplesKt.to("request_id", liveLocalLifeRoomInfoLIZLLL.getRequestId());
        pairArr[7] = TuplesKt.to("is_ad_live_event", liveLocalLifeRoomInfoLIZLLL.isOtherChannel());
        pairArr[8] = TuplesKt.to("creative_id", liveLocalLifeRoomInfoLIZLLL.getCid());
        pairArr[9] = TuplesKt.to("enter_from_merge", liveLocalLifeRoomInfoLIZLLL.getEnterFromMerge());
        pairArr[10] = TuplesKt.to("enter_method", liveLocalLifeRoomInfoLIZLLL.getEnterMethod());
        pairArr[11] = TuplesKt.to("action_type", liveLocalLifeRoomInfoLIZLLL.getActionType());
        pairArr[12] = TuplesKt.to("search_params", liveLocalLifeRoomInfoLIZLLL.getSearchParams());
        pairArr[13] = TuplesKt.to("search_id", liveLocalLifeRoomInfoLIZLLL.getSearchId());
        pairArr[14] = TuplesKt.to("search_result_id", liveLocalLifeRoomInfoLIZLLL.getSearchResultId());
        pairArr[15] = TuplesKt.to("im_tracker_extra", liveLocalLifeRoomInfoLIZLLL.getImTrackerExtra());
        pairArr[16] = TuplesKt.to("life_initial_info", liveLocalLifeRoomInfoLIZLLL.getLifeInitialInfo());
        if (zIsFollowing) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        pairArr[17] = TuplesKt.to("is_following", str);
        pairArr[18] = TuplesKt.to("extra_params", liveLocalLifeRoomInfoLIZLLL.getExtraParams());
        pairArr[19] = TuplesKt.to("local_life_log_info", liveLocalLifeRoomInfoLIZLLL.getLogInfoV2());
        pairArr[20] = TuplesKt.to("delivery_status_start", liveLocalLifeRoomInfoLIZLLL.getDeliveryStatusStart());
        pairArr[21] = TuplesKt.to("locallife_live_params", liveLocalLifeRoomInfoLIZLLL.getEnterLocalLifeLiveParams());
        pairArr[22] = TuplesKt.to("log_pb", liveLocalLifeRoomInfoLIZLLL.getLogPb());
        pairArr[23] = TuplesKt.to("is_life", liveLocalLifeRoomInfoLIZLLL.isLife());
        pairArr[24] = TuplesKt.to("life_reflux_info", liveLocalLifeRoomInfoLIZLLL.getLifeRefluxInfo());
        String liveLifeEnterParamsString = liveLocalLifeRoomInfoLIZLLL.getLiveLifeEnterParamsString();
        if (liveLifeEnterParamsString == null) {
            liveLifeEnterParamsString = "";
        }
        pairArr[25] = TuplesKt.to("live_life_enter_params", liveLifeEnterParamsString);
        pairArr[26] = TuplesKt.to("live_recommend_info", liveLocalLifeRoomInfoLIZLLL.getLiveRecommendInfoMap());
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(liveLocalLifeRoomInfoLIZLLL.getClickMethod())) {
            mapMutableMapOf.put("click_method", liveLocalLifeRoomInfoLIZLLL.getClickMethod());
        }
        return mapMutableMapOf;
    }
}
