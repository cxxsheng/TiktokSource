package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bn4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C302750Bn4 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final IRoom LIZ;

    public C302750Bn4(IRoom iRoom) {
        IRoom value;
        this.LIZ = iRoom;
        if (iRoom == null) {
            InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
            if (room != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            this.LIZ = value;
        }
    }

    public final void LIZJ(String matchType) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        HashMap map = new HashMap();
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            if (iRoom.isLiveTypeAudio()) {
                str2 = "voice_live";
            } else {
                str2 = "video_live";
            }
            map.put("live_type", str2);
        }
        String requestId = null;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        TalkRoomLogUtils.LJLZ(map);
        map.put("request_page", ChatMatchWidget.q);
        map.put("match_type", matchType);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        IRoom iRoom2 = this.LIZ;
        if (iRoom2 != null) {
            requestId = iRoom2.getRequestId();
        }
        TalkRoomLogUtils.LL(requestId, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_match_icon_show", map, this.LIZ, C274780Aj3.class);
    }

    public final void LIZ(String matchType, String cancelType) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        HashMap map = new HashMap();
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            if (iRoom.isLiveTypeAudio()) {
                str2 = "voice_live";
            } else {
                str2 = "video_live";
            }
            map.put("live_type", str2);
        }
        String requestId = null;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        TalkRoomLogUtils.LJLZ(map);
        map.put("request_page", ChatMatchWidget.q);
        map.put("match_type", matchType);
        map.put("cancel_type", cancelType);
        map.put("match_enter_from", C302890BnI.LIZ());
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        IRoom iRoom2 = this.LIZ;
        if (iRoom2 != null) {
            requestId = iRoom2.getRequestId();
        }
        TalkRoomLogUtils.LL(requestId, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_match_cancel", map, this.LIZ, C274780Aj3.class);
    }

    public final void LIZIZ(String matchType, String failReason) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(matchType, "matchType");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        HashMap map = new HashMap();
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            if (iRoom.isLiveTypeAudio()) {
                str2 = "voice_live";
            } else {
                str2 = "video_live";
            }
            map.put("live_type", str2);
        }
        String requestId = null;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        TalkRoomLogUtils.LJLZ(map);
        map.put("fail_reason", failReason);
        map.put("request_page", ChatMatchWidget.q);
        map.put("match_type", matchType);
        map.put("match_enter_from", C302890BnI.LIZ());
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        IRoom iRoom2 = this.LIZ;
        if (iRoom2 != null) {
            requestId = iRoom2.getRequestId();
        }
        TalkRoomLogUtils.LL(requestId, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_match_fail", map, this.LIZ, C274780Aj3.class);
    }

    public final void LIZLLL(int i, boolean z) {
        String value;
        String str;
        String str2;
        HashMap map = new HashMap();
        IRoom iRoom = this.LIZ;
        if (iRoom != null) {
            if (iRoom.isLiveTypeAudio()) {
                str2 = "voice_live";
            } else {
                str2 = "video_live";
            }
            map.put("live_type", str2);
        }
        String requestId = null;
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), null, map);
        map.put("request_page", ChatMatchWidget.q);
        if (z) {
            value = LinkMatchType.TRY_AGAIN.getValue();
        } else if (i == 9) {
            value = LinkMatchType.SING_MATCH.getValue();
        } else {
            value = LinkMatchType.MATCH.getValue();
        }
        map.put("match_type", value);
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        IRoom iRoom2 = this.LIZ;
        if (iRoom2 != null) {
            requestId = iRoom2.getRequestId();
        }
        TalkRoomLogUtils.LL(requestId, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_connection_match_icon_click", map, this.LIZ, C274780Aj3.class);
    }
}
