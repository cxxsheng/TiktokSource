package X;

import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.05uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1543405uH extends C06GX<InterfaceC1530705sE> implements OnMessageListener {
    public IMessageManager b;
    public final DataCenter c;

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public C1543405uH(DataCenter dataCenter) {
        this.c = dataCenter;
    }

    @Override // X.C06GX
    public final void attachView(InterfaceC1530705sE interfaceC1530705sE) {
        super.attachView(interfaceC1530705sE);
        IMessageManager iMessageManager = (IMessageManager) this.c.get("data_message_manager");
        this.b = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.USER_STATS.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws Throwable {
        C2466609en c2466609en;
        if (iMessage != null && (c2466609en = (C2466609en) iMessage) != null && UserIdCompat.CC.compareEqual(c2466609en.getUserIdStr(), ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr()) && 1 == c2466609en.LJIILJJIL()) {
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().updateCurrentUser().subscribe(new LiveEmptyObserver());
            this.c.lambda$put$1("cmd_refresh_user_in_room", new Object());
        }
    }
}
