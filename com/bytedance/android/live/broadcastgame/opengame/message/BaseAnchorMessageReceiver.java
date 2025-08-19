package com.bytedance.android.live.broadcastgame.opengame.message;

import X.C1466100o97;
import X.C1466110o98;
import X.C785740UlF;
import X.InterfaceC1466170o9E;
import X.InterfaceC1466190o9G;
import com.bytedance.android.live.broadcastgame.channel.receiver.helper.ImAlignHelper;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class BaseAnchorMessageReceiver<T extends C1466100o97> implements InterfaceC1466170o9E<T>, OnMessageListener {
    public final IMessageManager a;
    public InterfaceC1466190o9G b;
    public final Lazy c;

    public abstract int LIZIZ();

    public abstract Long LIZJ(IMessage iMessage);

    public abstract boolean LIZLLL(IMessage iMessage);

    public abstract C1466110o98 LJ(IMessage iMessage);

    @Override // X.InterfaceC1466170o9E
    public final void release() {
        this.a.removeMessageListener(this);
    }

    public BaseAnchorMessageReceiver(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        this.a = messageManager;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((BaseAnchorMessageReceiver) this, 361));
    }

    @Override // X.InterfaceC1466170o9E
    public final void LIZ(InterfaceC1466190o9G queue) {
        Intrinsics.checkNotNullParameter(queue, "queue");
        this.b = queue;
        this.a.addMessageListener(LIZIZ(), this);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage message) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(message, "message");
        ImAlignHelper imAlignHelper = (ImAlignHelper) this.c.getValue();
        boolean zLIZLLL = LIZLLL(message);
        Long lLIZJ = LIZJ(message);
        if (lLIZJ != null) {
            jLongValue = lLIZJ.longValue();
        } else {
            jLongValue = 0;
        }
        imAlignHelper.LIZ(new C785740UlF(zLIZLLL, jLongValue, message));
    }
}
