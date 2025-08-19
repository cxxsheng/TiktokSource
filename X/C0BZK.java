package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZK, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BZK implements C0C9I {
    @Override // X.C0C9I
    public final void C5(String str) {
    }

    @Override // X.C0C9I
    public void D7(String str, IBaseUser user, ILinkMultiInviteResponse result) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // X.C0C9I
    public final void G1(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0C9I
    public final void Kb(ILinkMicGuideMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0C9I
    public void LJIILIIL(String str, Throwable th) {
    }

    @Override // X.C0C9F
    public final void LJJJJJ(Throwable th) {
    }

    @Override // X.C0C9F
    public final void LJJJJJL(Throwable th) {
    }

    @Override // X.C0C9F
    public final void LJJJJZ() {
    }

    @Override // X.C0C9F
    public final void LJJLIL(C12M5<IJoinChannelResultBridge> response) {
        Intrinsics.checkNotNullParameter(response, "response");
    }

    @Override // X.C0C9F
    public void LJLJI(Throwable th) {
    }

    @Override // X.C0C9I
    public final void LLJJLIIIJLLLLLLLZ(String str, Throwable th) {
    }

    @Override // X.C0C9I
    public final void LLLLIILL(String str, Throwable th) {
    }

    @Override // X.C0C9F
    public void LLLLLJIL(ILeaveChannelResponse iLeaveChannelResponse) {
    }

    @Override // X.C0C9I
    public final void Nf(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    @Override // X.C0C9I
    public void onPermitSuccess(String str) {
    }

    @Override // X.C0C9I
    public final void s3(ILinkMicMessageBridge message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }
}
