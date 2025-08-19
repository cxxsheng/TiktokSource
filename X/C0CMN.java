package X;

import com.bytedance.android.livesdk.chatroom.model.ApplyResult;
import com.bytedance.android.livesdk.chatroom.model.JoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.LeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.AudienceLinkReplyResult;
import com.bytedance.android.livesdk.message.model.LinkMicMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.message.Text;

/* renamed from: X.0CMN, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CMN {
    void Ec(ApplyResult applyResult, int i, int i2);

    void I3(LinkMicMessage linkMicMessage);

    void Ie(LinkerMessage linkerMessage);

    void Kf(AudienceLinkReplyResult audienceLinkReplyResult, int i);

    void LJJJJJL(Throwable th);

    void LJJLIL(C12M5<JoinChannelResult> c12m5);

    void LJLIIL(String str, Throwable th);

    void LJLIL(Throwable th);

    void LJLJI(Throwable th);

    void LLJL(Throwable th);

    void P7(LeaveChannelResponse leaveChannelResponse);

    void b6(LinkMicMessage linkMicMessage);

    void ga(String str);

    void tf(Text text);

    void u9(LinkerMessage linkerMessage);

    void v3(LinkerMessage linkerMessage);

    void w6(LinkMicMessage linkMicMessage);

    void zb(Throwable th);
}
