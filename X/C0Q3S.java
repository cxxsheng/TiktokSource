package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.message.model.RadioGiftCommentMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q3S, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3S extends C0Q89 implements OnMessageListener {
    public final IRoom b;

    @Override // X.C0Q8Q
    public final void detach() {
        MessageHub messageHub = LJ().getMessageHub();
        if (messageHub != null) {
            messageHub.removeMessageListener(MessageType.GIFT_COMMENT_MESSAGE.getIntType(), this);
        }
    }

    @Override // X.C0Q8Q
    public final void LIZIZ() {
        IWRDSMessageManager iWRDSMessageManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkFeedViewRadioGiftMessageHandler atatch:");
        sb.append(LJ().LJJLIIIJLJLI());
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        if (C666900Pz3.LIZ(LJ().LJJLIIIJLJLI())) {
            MessageHub messageHub = LJ().getMessageHub();
            if ((messageHub instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) messageHub) != null) {
                iWRDSMessageManager.addWRDSMessageListener(MessageType.GIFT_COMMENT_MESSAGE.getIntType(), this, "MetaSubSyncKey");
            }
        }
    }

    public C0Q3S(IRoom iRoom) {
        this.b = iRoom;
    }

    @Override // X.C0Q89
    public final void LJFF(InterfaceC666300Py5 proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        this.a = proxy;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkFeedViewRadioGiftMessageHandler onMessage:");
        sb.append(iMessage);
        ALogger.i("RadioStageContainerWidget", StringBuilderCache.release(sb));
        if (iMessage instanceof RadioGiftCommentMessage) {
            LJ().LJLJI((RadioGiftCommentMessage) iMessage);
        }
    }
}
