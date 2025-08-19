package X;

import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.0ATg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267410ATg extends WidgetPresenter<InterfaceC1589810rMe> implements OnMessageListener {
    public final boolean c;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        this.mMessageManager.removeMessageListener(this);
    }

    public C267410ATg(boolean z) {
        this.c = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJIZ, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1589810rMe interfaceC1589810rMe) {
        super.attachView((C267410ATg) interfaceC1589810rMe);
        if (this.c) {
            this.mMessageManager.addMessageListener("WebcastOChannelAnchorMessage", this);
            this.mMessageManager.addMessageListener("WebcastOChannelModifyMessage", this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (getViewInterface() == 0) {
            return;
        }
        ((InterfaceC1589810rMe) getViewInterface()).Qe1(iMessage);
    }
}
