package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.DecorationUpdateMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.0oWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1480490oWK extends AbstractC1480480oWJ implements OnMessageListener {
    @Override // X.AbstractC1480480oWJ
    /* renamed from: LJJJJLL */
    public final InterfaceC1480510oWM getViewInterface() {
        return super.getViewInterface();
    }

    @Override // X.AbstractC1480480oWJ, X.C06GX
    public final InterfaceC1530705sE getViewInterface() {
        return super.getViewInterface();
    }

    @Override // X.AbstractC1480480oWJ, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    public final /* bridge */ /* synthetic */ void attachView(IWidget iWidget) {
        attachView((InterfaceC1480510oWM) iWidget);
    }

    @Override // X.AbstractC1480480oWJ, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final /* bridge */ /* synthetic */ void attachView(InterfaceC1530705sE interfaceC1530705sE) {
        attachView((InterfaceC1480510oWM) interfaceC1530705sE);
    }

    @Override // X.AbstractC1480480oWJ
    /* renamed from: LJJJJL */
    public final void attachView(InterfaceC1480510oWM interfaceC1480510oWM) {
        super.attachView(interfaceC1480510oWM);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.MODIFY_DECORATION.getIntType(), this);
            this.mMessageManager.addMessageListener(MessageType.MODIFY_DECORATION_V2.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (((BaseLiveMessage) iMessage).getMessageType() != MessageType.MODIFY_DECORATION_V2 || super.getViewInterface() == null) {
            return;
        }
        ((InterfaceC1480520oWN) super.getViewInterface()).T61(((DecorationUpdateMessage) iMessage).b);
    }
}
