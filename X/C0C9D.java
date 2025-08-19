package X;

import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;

/* renamed from: X.0C9D, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0C9D extends C0C9F {
    void B0(IApplyResult iApplyResult, int i, int i2);

    void B7(ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge);

    void C(ILinkerMessageBridge iLinkerMessageBridge);

    void LJLIIIL(ILinkerMessageBridge iLinkerMessageBridge);

    void LJLIIL(String str, Throwable th);

    void LJLIL(Throwable th);

    void LLIIJLIL(ILinkerMessageBridge iLinkerMessageBridge);

    void LLJJJ(ILinkMicMessageBridge iLinkMicMessageBridge);

    void LLJJJJLIIL(ILinkSettingNotifyMessage iLinkSettingNotifyMessage);

    void LLJL(Throwable th);

    void LLLIIIIL(String str, boolean z);

    void U6(ILinkerMessageBridge iLinkerMessageBridge);

    void e(IAudienceLinkReplyResult iAudienceLinkReplyResult, int i);

    void q2(ILinkMicMessageBridge iLinkMicMessageBridge);

    void q3(ILinkMicMessageBridge iLinkMicMessageBridge);

    void x9(ILinkerMessageBridge iLinkerMessageBridge);

    void xf(long j, String str, int i, int i2, int i3);
}
