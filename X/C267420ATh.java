package X;

import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.0ATh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267420ATh extends WidgetPresenter<InterfaceC267430ATi> implements OnMessageListener {
    public final IRoom c;

    public C267420ATh(IRoom iRoom) {
        this.c = iRoom;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC267430ATi interfaceC267430ATi) {
        super.attachView((C267420ATh) interfaceC267430ATi);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.IN_ROOM_BANNER_MESSAGE.getWsMethod(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (getViewInterface() != 0 && (iMessage instanceof IInRoomBannerMessage)) {
            IInRoomBannerMessage iInRoomBannerMessage = (IInRoomBannerMessage) iMessage;
            if (iInRoomBannerMessage.getPosition() == 5) {
                ((InterfaceC267430ATi) getViewInterface()).ve(iInRoomBannerMessage);
            }
        }
    }
}
