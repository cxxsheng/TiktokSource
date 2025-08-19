package X;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Aoz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278460Aoz {
    public static Bundle LIZ(Bundle bundle) {
        if (bundle == null) {
            return new Bundle();
        }
        Bundle bundle2 = bundle.getBundle("log_extra");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        Logger.debug();
        bundle2.putInt("orientation", bundle.getInt("orientation", 0));
        bundle2.putBoolean("live.intent.extra.IS_MULTI", bundle.getBoolean("live.intent.extra.IS_MULTI", false));
        bundle2.putInt("live.intent.extra.POSITION", bundle.getInt("live.intent.extra.POSITION", 0));
        bundle2.putInt("live.intent.extra.EXTRA_VS_CAMERA_STYLE", bundle.getInt("live.intent.extra.EXTRA_VS_CAMERA_STYLE", -1));
        if (bundle.containsKey("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE") && !TextUtils.isEmpty(bundle.getString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE"))) {
            bundle2.putString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", bundle.getString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", null));
        }
        if (bundle.containsKey("live.intent.extra.PRE_ROOM_ID") && bundle.getLong("live.intent.extra.PRE_ROOM_ID") > 0) {
            bundle2.putLong("live.intent.extra.PRE_ROOM_ID", bundle.getLong("live.intent.extra.PRE_ROOM_ID", 0L));
        }
        if (bundle.getBoolean("from_mic_room", false)) {
            bundle2.putBoolean("from_mic_room", true);
        }
        bundle2.putBoolean("live.intent.extra.EXTRA_FLAG_FROM_NEW_AB_OF_BACK_PRE_ROOM", true);
        bundle2.putString("anchor_id", UserIdCompat.CC.readUidStrFromBundle(bundle, "anchor_id"));
        return bundle2;
    }

    public static void LIZIZ(Activity activity, DataCenter dataCenter, Bundle bundle) {
        Room room;
        Bundle bundleLIZJ;
        int iHashCode;
        String string;
        boolean z = LiveFlavorUtils.isDouyin;
        if (!z) {
            int i = bundle.getInt("back_source", 0);
            if ((i == 1 || i == 3 || i == 5 || i == 6 || i == 7 || i == 8) && dataCenter != null && (room = (Room) dataCenter.get("data_room")) != null) {
                Bundle bundle2 = (Bundle) dataCenter.get("data_room_back_extra");
                if (Logger.debug()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("next:");
                    if (bundle2 != null) {
                        string = bundle2.toString();
                    } else {
                        string = "null";
                    }
                    sb.append(string);
                    Logger.d("BackToRoomDataUtils", StringBuilderCache.release(sb));
                }
                IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
                if (iMiddlewareMicRoomService != null && iMiddlewareMicRoomService.isMicRoom(room)) {
                    bundleLIZJ = ArgumentsBuilder.LIZJ(room);
                    OfficialChannelInfo officialChannelInfo = room.officialChannelInfo;
                    if (officialChannelInfo == null) {
                        bundleLIZJ = null;
                    } else {
                        User user = officialChannelInfo.channelUser;
                        if (user != null) {
                            bundleLIZJ.putString("anchor_id", user.getIdStr());
                            bundleLIZJ.putParcelable("pre_room_user_avatar", user.getAvatarThumb());
                        }
                        bundleLIZJ.putBoolean("from_mic_room", true);
                        bundleLIZJ.putBoolean("can_go_back", true);
                        bundleLIZJ.putLong("show_time", (room.officialChannelInfo.endTimeStamp - (LiveNtpUtil.currentTimeMillis() / 1000)) - 60);
                    }
                } else {
                    bundleLIZJ = ArgumentsBuilder.LIZJ(room);
                    User owner = room.getOwner();
                    if (owner != null) {
                        bundleLIZJ.putString("anchor_id", owner.getIdStr());
                        bundleLIZJ.putParcelable("pre_room_user_avatar", owner.getAvatarThumb());
                    }
                    bundleLIZJ.putBoolean("can_go_back", true);
                }
                int orientation = room.getOrientation();
                if (bundleLIZJ != null) {
                    bundleLIZJ.putInt("orientation", orientation);
                    if (bundle2 != null) {
                        bundleLIZJ.putBundle("log_extra", bundle2);
                    }
                    if (!z) {
                        bundleLIZJ.putBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA", (Bundle) dataCenter.get("data_room_back"));
                    }
                    if (bundle.containsKey("enter_from_merge") && bundle.containsKey("challenge_page")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(bundle.getString("enter_from_merge", ""));
                        sb2.append("_");
                        sb2.append(bundle.getString("challenge_page"));
                        bundleLIZJ.putString("live.intent.extra.CREATE_PRE_ROOM_BUNDLE_SCENE", StringBuilderCache.release(sb2));
                        bundleLIZJ.putLong("live.intent.extra.PRE_ROOM_ID", ((Long) dataCenter.get("data_room_id", (String) 0L)).longValue());
                    }
                    bundle.putBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA", bundleLIZJ);
                    if (z) {
                        C278020AoH c278020AoHLJIILL = C278020AoH.LJIILL();
                        long j = bundleLIZJ.getLong("live.intent.extra.ROOM_ID");
                        if (activity != null) {
                            iHashCode = activity.hashCode();
                        } else {
                            iHashCode = -1;
                        }
                        c278020AoHLJIILL.LJFF(iHashCode, j);
                    }
                }
            }
        }
    }
}
