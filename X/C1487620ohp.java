package X;

import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: X.0ohp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487620ohp extends WidgetPresenter<InterfaceC1487650ohs> implements OnMessageListener {
    public Queue<C2572809vv> c;
    public long d;

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        Queue<C2572809vv> queue = this.c;
        if (queue != null) {
            ((ArrayDeque) queue).clear();
        }
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        super.detachView();
    }

    public final void LJJJJLI() {
        C2572809vv c2572809vvPoll;
        if (getViewInterface() == 0 || ((InterfaceC1487650ohs) getViewInterface()).x41() || (c2572809vvPoll = this.c.poll()) == null) {
            return;
        }
        ((InterfaceC1487650ohs) getViewInterface()).ZZ0(c2572809vvPoll);
    }

    @Override // com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter
    /* renamed from: LJJJJL, reason: merged with bridge method [inline-methods] */
    public final void attachView(InterfaceC1487650ohs interfaceC1487650ohs) {
        super.attachView((C1487620ohp) interfaceC1487650ohs);
        this.d = ((Long) this.mDataCenter.get("data_room_id", (String) 0L)).longValue();
        IMessageManager iMessageManager = this.mMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ROOM_PUSH.getIntType(), this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (!(iMessage instanceof C2572809vv)) {
            return;
        }
        AbstractC1602990rhu abstractC1602990rhu = (AbstractC1602990rhu) iMessage;
        if (abstractC1602990rhu.getBaseMessage() != null && abstractC1602990rhu.getBaseMessage().getRoomId() == this.d) {
            if (this.c == null) {
                this.c = new ArrayDeque();
            }
            this.c.offer(abstractC1602990rhu);
            LJJJJLI();
        }
    }
}
