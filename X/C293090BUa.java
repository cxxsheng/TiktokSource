package X;

import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BUa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293090BUa {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJII() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            return "";
        }
        return currentUserIdStr;
    }

    public static void LIZJ() {
        HashMap map = new HashMap();
        map.put("user_id", LJII());
        map.put("user_type", LIZ());
        map.put("request_page", "link_panel");
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audiencelink_entrance_click", map, IRoom.class, C274780Aj3.class);
    }

    public static void LIZLLL() {
        HashMap map = new HashMap();
        map.put("user_id", LJII());
        map.put("user_type", LIZ());
        map.put("request_page", "link_panel");
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audiencelink_entrance_show", map, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IUserAttr userAttrExt;
        if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            return "anchor";
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null && (userAttrExt = currentUser.getUserAttrExt()) != null && userAttrExt.isAdmin()) {
            return "admin";
        }
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            return "guest";
        }
        return "audience";
    }

    public static void LJI(boolean z, IGuestLinkChannelInfo channelInfo) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        HashMap map = new HashMap();
        map.put("user_id", LJII());
        LIZIZ(map, z, channelInfo);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audiencelink_linkingpage_show", map, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.HashMap r6, boolean r7, com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo r8) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C293090BUa.LIZIZ(java.util.HashMap, boolean, com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo):void");
    }

    public static void LJ(boolean z, IGuestLinkChannelInfo channelInfo, String endReason, long j) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(endReason, "endReason");
        HashMap map = new HashMap();
        map.put("user_id", LJII());
        map.put("link_realtime", String.valueOf(j));
        map.put("end_reason", endReason);
        map.put("request_page", "audience_linkingpage");
        LIZIZ(map, z, channelInfo);
        map.remove("user_role");
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audiencelink_linkend", map, IRoom.class, C274780Aj3.class);
    }

    public static void LJFF(boolean z, IGuestLinkChannelInfo channelInfo, String actionType, Long l) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        HashMap map = new HashMap();
        map.put("user_id", LJII());
        map.put("action_type", actionType);
        if (l != null) {
            l.longValue();
            map.put("link_realtime", l.toString());
        }
        LIZIZ(map, z, channelInfo);
        MiddlewareLiveLogger.inst().sendLog("livesdk_chatroom_audiencelink_linkingpage_click", map, IRoom.class, C274780Aj3.class);
    }
}
