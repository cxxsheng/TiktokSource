package X;

import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0veK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1754530veK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MessageTask a;
    public final /* synthetic */ Conversation b;
    public final /* synthetic */ Message c;

    public RunnableC1754530veK(MessageTask messageTask, Conversation conversation, Message message) {
        this.a = messageTask;
        this.b = conversation;
        this.c = message;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1754480veF interfaceC1754480veF = this.a.LJIIJ;
        if (interfaceC1754480veF != null) {
            interfaceC1754480veF.LIZLLL(this.b, this.c);
        }
    }
}
