package X;

import com.bytedance.android.live.liveinteract.linkpanel.dialog.GuestTalkBeInvitedDialog;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312820C7x {
    @JvmStatic
    public static GuestTalkBeInvitedDialog LIZ(IRoom room, ILinkMicMessageBridge linkMicMessage) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(linkMicMessage, "linkMicMessage");
        GuestTalkBeInvitedDialog guestTalkBeInvitedDialog = new GuestTalkBeInvitedDialog();
        guestTalkBeInvitedDialog.setRoom(room);
        guestTalkBeInvitedDialog.setLinkMicMessage(linkMicMessage);
        return guestTalkBeInvitedDialog;
    }
}
