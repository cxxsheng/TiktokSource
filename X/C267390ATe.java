package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdk.message.model.BannerUpdateMessage;
import com.bytedance.android.livesdk.message.model.IProjectDModifyH5Message;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.0ATe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267390ATe extends WidgetPresenter<InterfaceC267400ATf> implements OnMessageListener {
    public final boolean c;
    public final IRoom d;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC267400ATf interfaceC267400ATf) {
        super.attachView((C267390ATe) interfaceC267400ATf);
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.IN_ROOM_BANNER_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.D_H5_MESSAGE.getWsMethod(), this);
            this.mMessageManager.addMessageListener(MessageType.BANNER_UPDATE.getWsMethod(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (getViewInterface() == 0) {
            return;
        }
        if (iMessage instanceof IInRoomBannerMessage) {
            IInRoomBannerMessage iInRoomBannerMessage = (IInRoomBannerMessage) iMessage;
            if (iInRoomBannerMessage.getPosition() == 1) {
                ((InterfaceC267400ATf) getViewInterface()).ve(iInRoomBannerMessage);
                return;
            }
        }
        if (iMessage instanceof IProjectDModifyH5Message) {
            IProjectDModifyH5Message iProjectDModifyH5Message = (IProjectDModifyH5Message) iMessage;
            if (TextUtils.isEmpty(iProjectDModifyH5Message.getMBottomRightUrl())) {
                return;
            }
            ((InterfaceC267400ATf) getViewInterface()).V60(iProjectDModifyH5Message);
            return;
        }
        if (!(iMessage instanceof BannerUpdateMessage)) {
            return;
        }
        BannerUpdateMessage bannerUpdateMessage = (BannerUpdateMessage) iMessage;
        if (bannerUpdateMessage.b == null) {
            return;
        }
        ((InterfaceC267400ATf) getViewInterface()).E81(bannerUpdateMessage.b);
    }

    public C267390ATe(IRoom iRoom, boolean z) {
        this.d = iRoom;
        this.c = z;
    }
}
