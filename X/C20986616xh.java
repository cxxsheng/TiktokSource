package X;

import com.bytedance.android.live.revlink.impl.control.dialog.RevLinkDialog;
import com.bytedance.android.livesdk.link.model.IBattleMatchInviteMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16xh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20986616xh {
    public static C210117174e LIZ(RevLinkDialog view, IBattleMatchInviteBridge bridge) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        C210117174e c210117174e = new C210117174e();
        IBattleMatchInviteMessage iBattleMatchInviteMessage = (IBattleMatchInviteMessage) bridge.castTo(IBattleMatchInviteMessage.class);
        c210117174e.c = view;
        c210117174e.h = iBattleMatchInviteMessage;
        c210117174e.g = iBattleMatchInviteMessage.getBattleExtra();
        c210117174e.e = new C210097173k(c210117174e, iBattleMatchInviteMessage);
        return c210117174e;
    }
}
