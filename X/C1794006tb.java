package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06tb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1794006tb {
    public static final /* synthetic */ int LIZ = 0;

    public static ILiveRecommendToFriendsService LIZIZ() {
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            return iHostBusiness.getLiveRecommendToFiendsService();
        }
        return null;
    }

    public static boolean LIZJ(long j) {
        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = LIZIZ();
        if (iLiveRecommendToFriendsServiceLIZIZ != null) {
            return iLiveRecommendToFriendsServiceLIZIZ.isRoomRecommended(j);
        }
        return false;
    }

    public static void LJFF(long j, ILiveRecommendToFriendsCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = LIZIZ();
        if (iLiveRecommendToFriendsServiceLIZIZ != null) {
            iLiveRecommendToFriendsServiceLIZIZ.recommendRoom(j, false, callback);
        }
    }

    public static Disposable LIZ(long j, ILiveRecommendToFriendsCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = LIZIZ();
        if (iLiveRecommendToFriendsServiceLIZIZ != null) {
            return iLiveRecommendToFriendsServiceLIZIZ.getRoomRecommendStatus(j, callback);
        }
        return null;
    }

    public static void LIZLLL(Room room, String str, String sharePlatform) {
        boolean z;
        String str2;
        User owner;
        Intrinsics.checkNotNullParameter(sharePlatform, "sharePlatform");
        HashMap map = new HashMap();
        if (room != null && (owner = room.getOwner()) != null && owner.isFollowing()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_fans", str2);
        map.put("share_platform", sharePlatform);
        map.put("status", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_follower_share", map, C274780Aj3.class, Room.class);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_live", ProfileManager.VERSION);
        linkedHashMap.put("enter_method", "live_inner_long_press");
        linkedHashMap.put("action_type", "click");
        iLiveLoggerLIZLLL.sendLogNoPrefix("recommend_video_toast", linkedHashMap, new Object[0]);
    }

    public static void LJ(Room room, String str, String sharePlatform) {
        boolean z;
        String str2;
        User owner;
        Intrinsics.checkNotNullParameter(sharePlatform, "sharePlatform");
        HashMap map = new HashMap();
        if (room != null && (owner = room.getOwner()) != null && owner.isFollowing()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_fans", str2);
        map.put("status", str);
        map.put("share_platform", sharePlatform);
        C2359291HGy.LIZLLL().sendLog("livesdk_follower_share_show", map, C274780Aj3.class, Room.class);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_live", ProfileManager.VERSION);
        linkedHashMap.put("enter_method", "live_inner_long_press");
        linkedHashMap.put("action_type", "show");
        iLiveLoggerLIZLLL.sendLogNoPrefix("recommend_video_toast", linkedHashMap, new Object[0]);
    }
}
