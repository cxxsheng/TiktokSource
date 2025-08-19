package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aWY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942470aWY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JsMsg msg, JSONObject res, Aweme aweme) throws JSONException {
        String str;
        String nickName;
        String title;
        IRoom iRoom;
        Room room;
        RoomViewStats viewStats;
        IRoom iRoom2;
        IRoom iRoom3;
        IBaseUser owner;
        IRoom iRoom4;
        IBaseUser owner2;
        IImageModel avatarThumb;
        List<String> urls;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(res, "res");
        if (aweme == null) {
            res.put("code", 0);
            return;
        }
        res.put("code", 1);
        RoomFeedCellStruct roomFeedCellStruct = aweme.getRoomFeedCellStruct();
        Long lValueOf = null;
        if (roomFeedCellStruct != null && (iRoom4 = roomFeedCellStruct.rawRoom) != null && (owner2 = iRoom4.getOwner()) != null && (avatarThumb = owner2.getAvatarThumb()) != null && (urls = avatarThumb.getUrls()) != null) {
            str = urls.get(0);
        } else {
            str = null;
        }
        res.put("avatar_url", str);
        RoomFeedCellStruct roomFeedCellStruct2 = aweme.getRoomFeedCellStruct();
        if (roomFeedCellStruct2 != null && (iRoom3 = roomFeedCellStruct2.rawRoom) != null && (owner = iRoom3.getOwner()) != null) {
            nickName = owner.getNickName();
        } else {
            nickName = null;
        }
        res.put("anchor_name", nickName);
        RoomFeedCellStruct roomFeedCellStruct3 = aweme.getRoomFeedCellStruct();
        if (roomFeedCellStruct3 != null && (iRoom2 = roomFeedCellStruct3.rawRoom) != null) {
            title = iRoom2.getTitle();
        } else {
            title = null;
        }
        res.put(MiPushMessage.KEY_TITLE, title);
        RoomFeedCellStruct roomFeedCellStruct4 = aweme.getRoomFeedCellStruct();
        if (roomFeedCellStruct4 != null && (iRoom = roomFeedCellStruct4.rawRoom) != null && (room = AwemeUtilsKt.toRoom(iRoom)) != null && (viewStats = room.getViewStats()) != null) {
            lValueOf = Long.valueOf(viewStats.getDisplayValue());
        }
        res.put("audience_num", lValueOf);
    }
}
