package X;

import Y.AActionS572S0100000_6;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BaW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294970BaW extends C1627510sLS implements OnMessageListener {
    public final IMessageManager b;

    public C294970BaW(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.b = messageManager;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        messageManager.addMessageListener(MessageType.LINKER.getKey(), this);
        compositeDisposable.add(Yk1().subscribe(new AActionS572S0100000_6(this, 11)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer num;
        if (iMessage != null && (iMessage instanceof ILinkerMessageBridge) && ((ILinkerMessageBridge) iMessage).getMType() == 22 && (num = (Integer) C0C7H.LJIIJ().LIZIZ) != null && num.intValue() == 1) {
            C0C7H.LJIIJ().LJIILL(0);
        }
    }
}
