package X;

import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.log.model.LinkCrossRoomLog;

/* renamed from: X.0rJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588110rJu {
    public static final LinkCrossRoomLog LIZ() {
        InterfaceC1460850o0e revenueLinkDataHolder = ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevenueLinkDataHolder();
        LinkCrossRoomLog linkCrossRoomLog = new LinkCrossRoomLog();
        linkCrossRoomLog.LIZ = revenueLinkDataHolder.getChannelId();
        linkCrossRoomLog.setGuestUserId(revenueLinkDataHolder.LJJJJZ());
        linkCrossRoomLog.LIZJ = (int) revenueLinkDataHolder.getDuration();
        linkCrossRoomLog.LIZLLL = revenueLinkDataHolder.sd();
        linkCrossRoomLog.LJ = revenueLinkDataHolder.LJJJJLL();
        linkCrossRoomLog.LJII = revenueLinkDataHolder.td();
        linkCrossRoomLog.LJIIIIZZ = revenueLinkDataHolder.getRequestId();
        linkCrossRoomLog.LIZ(Boolean.valueOf(revenueLinkDataHolder.qd()));
        linkCrossRoomLog.LJFF = revenueLinkDataHolder.getTheme();
        return linkCrossRoomLog;
    }
}
