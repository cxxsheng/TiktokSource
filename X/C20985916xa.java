package X;

import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20985916xa {
    public static C210120174h LIZ(RevLinkDialog view, IBattleMatchInviteBridge bridge) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        C210120174h c210120174h = new C210120174h();
        IBattleMatchInviteMessage iBattleMatchInviteMessage = (IBattleMatchInviteMessage) bridge.castTo(IBattleMatchInviteMessage.class);
        c210120174h.c = view;
        c210120174h.g = iBattleMatchInviteMessage;
        c210120174h.e = new C210126174n(c210120174h);
        return c210120174h;
    }
}
