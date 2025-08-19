package X;

import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0veC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1754450veC implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MessageTask a;
    public final /* synthetic */ Conversation b;
    public final /* synthetic */ List<Message> c;

    public RunnableC1754450veC(MessageTask messageTask, Conversation conversation, List<Message> list) {
        this.a = messageTask;
        this.b = conversation;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1754480veF interfaceC1754480veF = this.a.LJIIJ;
        if (interfaceC1754480veF != null) {
            interfaceC1754480veF.LIZJ(this.b, this.c);
        }
    }
}
