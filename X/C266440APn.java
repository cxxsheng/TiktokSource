package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.follow.ScheduledLiveItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0APn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266440APn {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZJ(FeedItem data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        ScheduledLiveItem scheduledLiveItem = data.scheduledLive;
        if (scheduledLiveItem != null && (str = scheduledLiveItem.secUid) != null) {
            return str;
        }
        return "";
    }

    public static boolean LJ(FeedItem data) {
        Room room;
        Intrinsics.checkNotNullParameter(data, "data");
        if (data.type == 2 && (room = data.getRoom()) != null && Long.valueOf(room.getId()) != null) {
            return true;
        }
        return false;
    }

    public static ImageModel LIZ(FeedItem data) {
        User owner;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJ(data)) {
            Room room = data.getRoom();
            if (room != null && room.getCover() != null) {
                Room room2 = data.getRoom();
                if (room2 == null) {
                    return null;
                }
                return room2.getCover();
            }
            Room room3 = data.getRoom();
            if (room3 == null || (owner = room3.getOwner()) == null) {
                return null;
            }
            return owner.getAvatarMedium();
        }
        ScheduledLiveItem scheduledLiveItem = data.scheduledLive;
        if (scheduledLiveItem == null) {
            return null;
        }
        return scheduledLiveItem.avatar;
    }

    public static String LIZIZ(FeedItem data) {
        String str;
        User owner;
        String nickName;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJ(data)) {
            Room room = data.getRoom();
            if (room != null && (owner = room.getOwner()) != null && (nickName = owner.getNickName()) != null) {
                return nickName;
            }
        } else {
            ScheduledLiveItem scheduledLiveItem = data.scheduledLive;
            if (scheduledLiveItem != null && (str = scheduledLiveItem.nickName) != null) {
                return str;
            }
        }
        return "";
    }

    public static String LIZLLL(FeedItem data) {
        String str;
        String str2;
        String title;
        Intrinsics.checkNotNullParameter(data, "data");
        if (LJ(data)) {
            Room room = data.getRoom();
            if (room != null && (title = room.getTitle()) != null) {
                return title;
            }
        } else {
            ScheduledLiveItem scheduledLiveItem = data.scheduledLive;
            if (scheduledLiveItem != null) {
                str = scheduledLiveItem.nextScheduledTime;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                String str3 = data.scheduledLive.nextScheduledTime;
                Intrinsics.checkNotNull(str3);
                return str3;
            }
            ScheduledLiveItem scheduledLiveItem2 = data.scheduledLive;
            if (scheduledLiveItem2 != null && (str2 = scheduledLiveItem2.lastFinishTime) != null) {
                return str2;
            }
        }
        return "";
    }
}
