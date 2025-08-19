package X;

import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;

/* renamed from: X.11g4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19603311g4 {
    public static String LIZ() {
        String eventLiveType = HostProxy.getHostService().getLiveService().getEventLiveType();
        if (eventLiveType.length() == 0) {
            return HostProxy.getHostService().getLiveService().getPreviewEventLiveType();
        }
        return eventLiveType;
    }

    public static String LIZIZ() {
        String string;
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ == null || (string = Long.valueOf(roomLIZJ.getId()).toString()) == null) {
            return "";
        }
        return string;
    }

    public static String LIZJ() {
        String currentUserId;
        InterfaceC19642211mL interfaceC19642211mLUser;
        IHostUserService userService = HostProxy.getHostService().getUserService();
        if (userService != null && (interfaceC19642211mLUser = userService.user()) != null) {
            currentUserId = interfaceC19642211mLUser.getCurrentUserId();
        } else {
            currentUserId = null;
        }
        return String.valueOf(currentUserId);
    }

    public static boolean LIZLLL() {
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ != null && roomLIZJ.getIdStr() != null && !HostProxy.getHostService().getLiveService().isAnchor()) {
            return false;
        }
        return true;
    }
}
