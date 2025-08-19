package com.bytedance.android.live.livelink.multilink.msg;

import X.AbstractC316090CKm;
import X.C0CIP;
import X.C0CLC;
import X.C0CLS;
import X.C0CMB;
import X.C0Q4F;
import X.C309360Bxj;
import X.InterfaceC1702406ep;
import X.InterfaceC316250CLc;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkMsgManager extends AbstractC316090CKm implements InterfaceC316250CLc {
    public IMessageManager LIZIZ;
    public final CopyOnWriteArrayList<C0CMB> LIZJ = new CopyOnWriteArrayList<>();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 143));

    @Override // X.AbstractC316090CKm, X.InterfaceC316480CLz
    public final void LIZIZ() {
        IMessageManager value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        } else {
            value = null;
        }
        this.LIZIZ = value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call attach with messageManager = ");
        sb.append(this.LIZIZ);
        C0Q4F.LJ("LinkMsgManager", StringBuilderCache.release(sb));
        IMessageManager iMessageManager = this.LIZIZ;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getKey(), (OnMessageListener) this.LIZLLL.getValue());
        }
        IMessageManager iMessageManager2 = this.LIZIZ;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINKER.getKey(), (OnMessageListener) this.LIZLLL.getValue());
        }
    }

    @Override // X.InterfaceC316250CLc
    public final void LIZ(C0CLS listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.add(listener);
    }

    @Override // X.InterfaceC316250CLc
    public final void LJJ(C0CMB listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.remove(listener);
    }

    @Override // X.InterfaceC316250CLc
    public final void insertMessage(IMessage iMessage) {
        IMessageManager iMessageManager = this.LIZIZ;
        if (iMessageManager != null) {
            iMessageManager.insertMessage(iMessage, true);
        }
    }

    @Override // X.AbstractC316090CKm, X.InterfaceC316480CLz
    public final void LJ(C0CLC c0clc) {
        super.LJ(c0clc);
        IMessageManager iMessageManager = this.LIZIZ;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener((OnMessageListener) this.LIZLLL.getValue());
        }
        Iterator<C0CMB> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            C0CMB next = it.next();
            Intrinsics.checkNotNull(next);
            LJJ(next);
        }
    }
}
