package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;

/* renamed from: X.0C9I, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C9I extends C0C9F {
    void C5(String str);

    void D7(String str, IBaseUser iBaseUser, ILinkMultiInviteResponse iLinkMultiInviteResponse);

    void G1(ILinkMicMessageBridge iLinkMicMessageBridge);

    void Kb(ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge);

    void LJIILIIL(String str, Throwable th);

    void LLJJLIIIJLLLLLLLZ(String str, Throwable th);

    void LLLLIILL(String str, Throwable th);

    void Nf(ILinkMicMessageBridge iLinkMicMessageBridge);

    void onPermitSuccess(String str);

    void s3(ILinkMicMessageBridge iLinkMicMessageBridge);
}
