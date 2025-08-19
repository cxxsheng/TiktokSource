package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.193H, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C193H extends AbstractC1569050qpA {
    public final String LIZIZ = "getFeedRoomInfo";

    @Override // X.InterfaceC1519340pWz
    public final String getName() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1519340pWz
    public final void LIZIZ(InterfaceC21510018zv component, JSONObject params, InterfaceC1565110qio iReturn) throws JSONException {
        Object objCreateFailure;
        Object obj;
        Object nickName;
        Object title;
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
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        JSONObject jSONObject = new JSONObject();
        Aweme awemeLIZJ = LIZJ();
        if (awemeLIZJ != null) {
            RoomFeedCellStruct roomFeedCellStruct = awemeLIZJ.getRoomFeedCellStruct();
            Object objValueOf = null;
            if (roomFeedCellStruct != null && (iRoom4 = roomFeedCellStruct.rawRoom) != null && (owner2 = iRoom4.getOwner()) != null && (avatarThumb = owner2.getAvatarThumb()) != null && (urls = avatarThumb.getUrls()) != null) {
                obj = urls.get(0);
            } else {
                obj = null;
            }
            jSONObject.put("avatar_url", obj);
            RoomFeedCellStruct roomFeedCellStruct2 = awemeLIZJ.getRoomFeedCellStruct();
            if (roomFeedCellStruct2 != null && (iRoom3 = roomFeedCellStruct2.rawRoom) != null && (owner = iRoom3.getOwner()) != null) {
                nickName = owner.getNickName();
            } else {
                nickName = null;
            }
            jSONObject.put("anchor_name", nickName);
            RoomFeedCellStruct roomFeedCellStruct3 = awemeLIZJ.getRoomFeedCellStruct();
            if (roomFeedCellStruct3 != null && (iRoom2 = roomFeedCellStruct3.rawRoom) != null) {
                title = iRoom2.getTitle();
            } else {
                title = null;
            }
            jSONObject.put(MiPushMessage.KEY_TITLE, title);
            RoomFeedCellStruct roomFeedCellStruct4 = awemeLIZJ.getRoomFeedCellStruct();
            if (roomFeedCellStruct4 != null && (iRoom = roomFeedCellStruct4.rawRoom) != null && (room = AwemeUtilsKt.toRoom(iRoom)) != null && (viewStats = room.getViewStats()) != null) {
                objValueOf = Long.valueOf(viewStats.getDisplayValue());
            }
            jSONObject.put("audience_num", objValueOf);
            jSONObject.put("code", 1);
            iReturn.onRawSuccess(jSONObject);
            return;
        }
        try {
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.f.lok.bri.l.lok7", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1865boximpl(objCreateFailure);
        iReturn.onFailed(0, "cannot find raw_ad_data in host", jSONObject);
    }
}
