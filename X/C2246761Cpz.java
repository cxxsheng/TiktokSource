package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamCutPosition;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cpz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246761Cpz {
    public static final /* synthetic */ int LIZ = 0;

    public static LivePushExtraMessage LIZ(InnerPushContent innerPushContent) {
        String extraStr;
        try {
            Gson gson = GsonHelper.get();
            if (innerPushContent != null) {
                extraStr = innerPushContent.getExtraStr();
            } else {
                extraStr = null;
            }
            return (LivePushExtraMessage) gson.fromJson(extraStr, LivePushExtraMessage.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.liv329", "extexme", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                return null;
            }
            C559630LqQ.LJFF(message, false, false, false, 14);
            return null;
        }
    }

    public static Room LIZIZ(LivePushExtraMessage livePushExtraMessage) {
        String roomData;
        if (livePushExtraMessage == null || (roomData = livePushExtraMessage.getRoomData()) == null || roomData.length() == 0) {
            return null;
        }
        try {
            return (Room) GsonHelper.get().fromJson(roomData, Room.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.liv329", "extlivd", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }

    public static boolean LIZJ(Room room, LivePushExtraMessage livePushExtraMessage) {
        StreamCutPosition cutPosition;
        String compoundStreamData = null;
        if (room != null) {
            RoomFeedData roomFeedData = room.roomFeedData;
            if (roomFeedData != null) {
                cutPosition = roomFeedData.getCutPosition();
            } else {
                cutPosition = null;
                if (room != null) {
                }
                if (cutPosition == null && compoundStreamData != null && livePushExtraMessage != null) {
                    if (Intrinsics.areEqual(livePushExtraMessage.getAvatarStyle(), LivePushExtraMessage.AVATAR_STYLE.PREVIEW_WITHOUT_LABEL.getVALUE()) || Intrinsics.areEqual(livePushExtraMessage.getAvatarStyle(), LivePushExtraMessage.AVATAR_STYLE.PREVIEW_WITH_LABEL.getVALUE())) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            compoundStreamData = room.getCompoundStreamData();
            return cutPosition == null ? false : false;
        }
        return false;
    }
}
