package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210128174p {
    public static ViewOnClickListenerC210129174q LIZ(InterfaceC210136174x view, IRoom room, InterfaceC210132174t inviteCallback, ILinkerMessage iLinkerMessage) {
        IRoom inviteRoom;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(inviteCallback, "inviteCallback");
        ViewOnClickListenerC210129174q viewOnClickListenerC210129174q = new ViewOnClickListenerC210129174q();
        viewOnClickListenerC210129174q.h = room;
        viewOnClickListenerC210129174q.c = view;
        viewOnClickListenerC210129174q.l = inviteCallback;
        viewOnClickListenerC210129174q.k = iLinkerMessage;
        if (iLinkerMessage != null && C20887516hi.LIZ(iLinkerMessage) != null) {
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(iLinkerMessage);
            viewOnClickListenerC210129174q.f4360m = iBattleLinkerInviteMessageExtraLIZ;
            IBaseUser owner = null;
            if (iBattleLinkerInviteMessageExtraLIZ != null && iBattleLinkerInviteMessageExtraLIZ.getInviteRoom() != null) {
                IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtra = viewOnClickListenerC210129174q.f4360m;
                if (iBattleLinkerInviteMessageExtra != null && (inviteRoom = iBattleLinkerInviteMessageExtra.getInviteRoom()) != null) {
                    owner = inviteRoom.getOwner();
                }
                viewOnClickListenerC210129174q.g = owner;
            }
        }
        return viewOnClickListenerC210129174q;
    }
}
