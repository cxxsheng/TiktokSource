package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;
import com.bytedance.android.livesdk.config.LIVE_BYTE_CAST_XSG_DANMAKU;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06sL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1786206sL {
    public static LiveCastDanmakuSetting LIZJ(DataCenter dataCenter) {
        RoomAuthStatus roomAuthStatus;
        Room room;
        BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
        Intrinsics.checkNotNullExpressionValue(barrageSettingLIZ, "getValue(...)");
        LiveCastDanmakuSetting liveCastDanmakuSettingLIZ = C1602280rgl.LIZ(barrageSettingLIZ);
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            roomAuthStatus = room.getRoomAuthStatus();
        } else {
            roomAuthStatus = null;
        }
        boolean z = false;
        if (roomAuthStatus != null && roomAuthStatus.projectScreenBarrage == 1) {
            z = true;
        }
        LIZLLL(liveCastDanmakuSettingLIZ, Boolean.valueOf(z), Boolean.valueOf(LIZIZ(dataCenter, null)));
        return liveCastDanmakuSettingLIZ;
    }

    public static boolean LIZIZ(DataCenter dataCenter, Boolean bool) {
        if (dataCenter == null) {
            return false;
        }
        return LIZ((IRoom) dataCenter.get("data_room", (String) null), bool);
    }

    public static boolean LIZ(IRoom iRoom, Boolean bool) {
        Integer numValueOf;
        if (iRoom == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("experimentEnabled=");
        LIVE_BYTE_CAST_XSG_DANMAKU live_byte_cast_xsg_danmaku = LIVE_BYTE_CAST_XSG_DANMAKU.INSTANCE;
        sb.append(live_byte_cast_xsg_danmaku.getValue());
        sb.append(", \nisMediaRoom=");
        sb.append(iRoom.isMediaRoom());
        sb.append(", \nenableChat=");
        sb.append(iRoom.getRoomAuthStatus().isEnableChat());
        sb.append(", \nisEnableLandscapeChat=");
        sb.append(iRoom.getRoomAuthStatus().isEnableLandscapeChat());
        sb.append(", \nroomAuthInvention=");
        sb.append(bool);
        sb.append(", \nprojectionBtn=");
        IRoomAuthStatus roomAuthStatus = iRoom.getRoomAuthStatus();
        if (roomAuthStatus != null) {
            numValueOf = Integer.valueOf(roomAuthStatus.getProjectionBtn());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        Logger.d("LiveByteCastDanmakuHelper", StringBuilderCache.release(sb));
        if (!live_byte_cast_xsg_danmaku.getValue().booleanValue() || iRoom.isMediaRoom() || !iRoom.getRoomAuthStatus().isEnableChat() || !iRoom.getRoomAuthStatus().isEnableLandscapeChat()) {
            return false;
        }
        if (bool != null) {
            if (!bool.booleanValue()) {
                return false;
            }
        } else {
            IRoomAuthStatus roomAuthStatus2 = iRoom.getRoomAuthStatus();
            if (roomAuthStatus2 == null || roomAuthStatus2.getProjectionBtn() != 1) {
                return false;
            }
        }
        return true;
    }

    public static void LIZLLL(LiveCastDanmakuSetting liveCastDanmakuSetting, Boolean bool, Boolean bool2) {
        if (bool != null) {
            liveCastDanmakuSetting.getExtras().put("enable_danmaku_btn", Boolean.valueOf(bool.booleanValue()));
        }
        if (bool2 != null) {
            liveCastDanmakuSetting.getExtras().put("show_danmaku_btn", Boolean.valueOf(bool2.booleanValue()));
        }
    }
}
