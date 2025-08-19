package X;

import com.bytedance.android.live.liveinteract.videotalk.dialog.CPositionBeInvitedDialog;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313850CBw {
    public static CPositionBeInvitedDialog LIZ(CPositionBeInvitedDialog.ShowType showType, long j, CPositionBeInvitedDialog.RoomType roomType, boolean z, String replyToUid, ILinkerMessageBridge msg) {
        Intrinsics.checkNotNullParameter(showType, "showType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        Intrinsics.checkNotNullParameter(replyToUid, "replyToUid");
        Intrinsics.checkNotNullParameter(msg, "msg");
        CPositionBeInvitedDialog cPositionBeInvitedDialog = new CPositionBeInvitedDialog();
        cPositionBeInvitedDialog.showType = showType;
        cPositionBeInvitedDialog.roomId = j;
        cPositionBeInvitedDialog.mRoomType = roomType;
        cPositionBeInvitedDialog.isAnchor = z;
        cPositionBeInvitedDialog.replyToUserId = replyToUid;
        cPositionBeInvitedDialog.linkerMsg = msg;
        return cPositionBeInvitedDialog;
    }
}
