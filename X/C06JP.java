package X;

import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06JP, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06JP {
    public static boolean LIZ(DataCenter dataCenter) {
        C07JV c07jvLJIJI;
        IRoom iRoomRoom;
        IRoomAuthStatus roomAuthStatus;
        if (!PadConfigUtils.LIZJ() && (c07jvLJIJI = AnonymousClass0701.LJIJI(dataCenter, null)) != null && (iRoomRoom = c07jvLJIJI.room()) != null && iRoomRoom.isVsLive() && (roomAuthStatus = iRoomRoom.getRoomAuthStatus()) != null && roomAuthStatus.getVideoAmplificationType() == 1 && !C079C.LIZJ(dataCenter, true) && dataCenter != null && DataCenterExtensionsKt.LIZJ(dataCenter)) {
            return true;
        }
        return false;
    }
}
