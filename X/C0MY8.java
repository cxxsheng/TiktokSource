package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.gifcollect.GifCollectServiceLogic;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0MY8, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MY8 implements InterfaceC1714660uc1 {
    public final /* synthetic */ GifCollectServiceLogic a;

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoadOlderMessage(List list) {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onLoading() {
    }

    @Override // X.InterfaceC1714660uc1
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
    }

    public C0MY8(GifCollectServiceLogic gifCollectServiceLogic) {
        this.a = gifCollectServiceLogic;
    }

    @Override // X.InterfaceC1714660uc1
    public final void onDelMessage(Message message) {
        if (message == null || message.getMsgType() != 5) {
            return;
        }
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        gifCollectServiceLogic.LJIJ(CollectionsKt___CollectionsKt.toMutableList((Collection) gifCollectServiceLogic.LJIIZILJ().getMessageList()));
    }

    @Override // X.InterfaceC1714660uc1
    public final void onRecallMessage(Message message) {
        if (message == null || message.getMsgType() != 5) {
            return;
        }
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        gifCollectServiceLogic.LJIJ(CollectionsKt___CollectionsKt.toMutableList((Collection) gifCollectServiceLogic.LJIIZILJ().getMessageList()));
    }

    @Override // X.InterfaceC1714660uc1
    public final void onSendMessage(Message message) {
        if (message == null) {
            return;
        }
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        gifCollectServiceLogic.LJIJ(CollectionsKt___CollectionsKt.toMutableList((Collection) gifCollectServiceLogic.LJIIZILJ().getMessageList()));
    }

    @Override // X.InterfaceC1714660uc1
    public final void onUpdateMessage(List<Message> list) {
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        gifCollectServiceLogic.LJIJ(CollectionsKt___CollectionsKt.toMutableList((Collection) gifCollectServiceLogic.LJIIZILJ().getMessageList()));
    }

    @Override // X.InterfaceC1714660uc1
    public final void newMessageArrive(List<Message> list, int i) {
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        gifCollectServiceLogic.LJIJ(CollectionsKt___CollectionsKt.toMutableList((Collection) gifCollectServiceLogic.LJIIZILJ().getMessageList()));
    }

    @Override // X.InterfaceC1714660uc1
    public final void queryMessage(List<Message> list, String str) {
        GifCollectServiceLogic gifCollectServiceLogic = this.a;
        gifCollectServiceLogic.LJIJ(CollectionsKt___CollectionsKt.toMutableList((Collection) gifCollectServiceLogic.LJIIZILJ().getMessageList()));
    }
}
