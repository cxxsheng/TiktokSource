package X;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0Pyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666860Pyz extends C0Q89 implements OnMessageListener {
    @Override // X.C0Q8Q
    public final void LIZIZ() {
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            messageHub.addMessageListener(MessageType.LINK_MIC.getIntType(), this);
        }
    }

    @Override // X.C0Q8Q
    public final void detach() {
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            messageHub.removeMessageListener(MessageType.LINK_MIC.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if ((iMessage instanceof ILinkMicMessageBridge) && ((int) ((C0C9G) iMessage).getType()) == 17) {
            boolean zHaveDynamicLayoutPlayMode = LinkMicPlayMode.haveDynamicLayoutPlayMode(((ILinkMicMessageBridge) iMessage).getPlayModes());
            C666110Pxm roomState = LJ().getRoomState();
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) roomState.LIZJ);
            if (zHaveDynamicLayoutPlayMode) {
                if (!mutableList.contains(4)) {
                    mutableList.add(4);
                }
            } else if (mutableList.contains(4)) {
                mutableList.remove((Object) 4);
            }
            LJ().LJL(C666110Pxm.LIZ(roomState, 0, 0, mutableList, 3));
        }
    }
}
