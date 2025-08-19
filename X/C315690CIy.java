package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import com.bytedance.android.livesdk.chatroom.bl.IMessageConstructHelper;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315690CIy extends C0CHR implements OnMessageListener {
    @Override // X.C0CHV
    public final void LIZIZ() {
    }

    @Override // X.C0CHV
    public final void detach() {
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof ILinkMicDynamicEmojiMessage) {
            DynamicEmojiCoreInfo dynamicEmojiCoreMsg = IMessageConstructHelper.getDynamicEmojiCoreMsg((ILinkMicDynamicEmojiMessage) iMessage);
            Intrinsics.checkNotNullExpressionValue(dynamicEmojiCoreMsg, "getDynamicEmojiCoreMsg(...)");
            LIZ().LJIIJJI(C0CJ2.LIZ(dynamicEmojiCoreMsg));
        }
    }
}
