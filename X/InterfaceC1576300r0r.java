package X;

import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.profit.privilege.model.danmu.PrivilegeBarrageResponse;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.event.SendAudioEvent;
import com.bytedance.android.livesdk.event.SendBarrageEvent;
import com.bytedance.android.livesdk.event.SendSubscribeEmojiEvent;
import com.bytedance.android.livesdk.event.SendTextEvent;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.textmessage.message.AudioChatUpdateMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;

/* renamed from: X.0r0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1576300r0r extends IWidget {
    void Bc1(IAudioChatMessage iAudioChatMessage);

    void EJ(boolean z);

    void Ed0(SendTextEvent sendTextEvent, ICommonChatMessage iCommonChatMessage);

    void Lc();

    void OI(int i, String str);

    void OT0(CommentFlowContext commentFlowContext, Exception exc);

    void Tr0(Exception exc, SendBarrageEvent sendBarrageEvent);

    void Vk0(long j, SendBarrageEvent sendBarrageEvent, C1575700qzt c1575700qzt);

    void Z51(CommentFlowContext commentFlowContext, IMessage iMessage);

    void ad0(SendSubscribeEmojiEvent sendSubscribeEmojiEvent, IEmojiChatMessage iEmojiChatMessage);

    void dC0(Exception exc, AudioChatUpdateMessage audioChatUpdateMessage);

    void e8(Exception exc);

    void gU0(Exception exc);

    void lo0(IEmojiChatMessage iEmojiChatMessage);

    void sa1(SendAudioEvent sendAudioEvent, AudioChatUpdateMessage audioChatUpdateMessage);

    void vZ0(long j, SendBarrageEvent sendBarrageEvent, PrivilegeBarrageResponse privilegeBarrageResponse);
}
