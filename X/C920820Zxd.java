package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920820Zxd implements InterfaceC2359281HGx {
    public static final C920820Zxd a = new C920820Zxd();

    @Override // X.InterfaceC2359281HGx
    public final void A1() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void LJJJLIIL() {
    }

    @Override // X.InterfaceC2359281HGx
    public final void f9(String eventName, Map<String, String> params) {
        C274770Aj2 c274770Aj2;
        String strLIZJ;
        InterfaceC1162204Zt<Room> room;
        Room value;
        IRoomOthersData roomOthers;
        C2584109xk anchorTogetherLive;
        List<IBaseUser> list;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        IRoomOthersData roomOthers2;
        C2584109xk anchorTogetherLive2;
        List<IBaseUser> list2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        int iHashCode = eventName.hashCode();
        String str = ProfileManager.VERSION;
        switch (iHashCode) {
            case -1837102167:
                if (!eventName.equals("livesdk_fans_club_join_success")) {
                    return;
                }
                break;
            case -1122536402:
                if (!eventName.equals("livesdk_share")) {
                    return;
                }
                break;
            case -1115849514:
                if (!eventName.equals("livesdk_live_duration")) {
                    return;
                }
                break;
            case -1103263308:
                if (!eventName.equals("livesdk_dislike")) {
                    return;
                }
                break;
            case -804282046:
                if (!eventName.equals("livesdk_follow")) {
                    return;
                }
                break;
            case -597919004:
                if (!eventName.equals("livesdk_live_click_user")) {
                    return;
                }
                break;
            case -505186085:
                if (!eventName.equals("livesdk_unfollow")) {
                    return;
                }
                break;
            case 21313630:
                if (!eventName.equals("livesdk_audience_live_message")) {
                    return;
                }
                break;
            case 123315088:
                if (!eventName.equals("livesdk_gift_show_send_show")) {
                    return;
                }
                break;
            case 479193863:
                if (!eventName.equals("livesdk_rec_live_play")) {
                    return;
                }
                break;
            case 516631638:
                if (!eventName.equals("livesdk_send_gift")) {
                    return;
                }
                break;
            case 1059589542:
                if (!eventName.equals("livesdk_live_user_report")) {
                    return;
                }
                break;
            case 1060883835:
                if (!eventName.equals("livesdk_gift_show")) {
                    return;
                }
                break;
            case 1230001277:
                if (!eventName.equals("livesdk_gift_show_change_click")) {
                    return;
                }
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (roomOthers = value.getRoomOthers()) == null || (anchorTogetherLive = roomOthers.getAnchorTogetherLive()) == null || anchorTogetherLive.b != 1 || (list = anchorTogetherLive.g) == null || list.size() <= 0) {
                    str = "0";
                }
                params.put("is_group_co_rec", str);
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (!(filter instanceof C274770Aj2) || (c274770Aj2 = (C274770Aj2) filter) == null || (strLIZJ = c274770Aj2.LIZJ()) == null || strLIZJ.length() <= 0) {
                    return;
                }
                params.put("group_member_id", strLIZJ);
                return;
            case 1763681274:
                if (!eventName.equals("livesdk_live_window_duration_v2")) {
                    return;
                }
                break;
            case 1866074004:
                if (!eventName.equals("livesdk_group_live_member_list_entrance")) {
                    return;
                }
                break;
            case 2022034541:
                if (!eventName.equals("livesdk_watch_onemin")) {
                    return;
                }
                break;
            case 2041791848:
                if (!eventName.equals("livesdk_like")) {
                    return;
                }
                break;
            default:
                return;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL2 == null || (room2 = roomContextLIZLLL2.getRoom()) == null || (value2 = room2.getValue()) == null || (roomOthers2 = value2.getRoomOthers()) == null || (anchorTogetherLive2 = roomOthers2.getAnchorTogetherLive()) == null || anchorTogetherLive2.b != 1 || (list2 = anchorTogetherLive2.g) == null || list2.size() <= 0) {
            str = "0";
        }
        params.put("is_group_co_rec", str);
    }
}
