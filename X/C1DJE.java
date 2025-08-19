package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;

/* renamed from: X.1DJE, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DJE extends TransmitHandlerThread {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2257881DIx b;

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LIZLLL() {
        super.onLooperPrepared();
        C2257881DIx c2257881DIx = this.b;
        HandlerC1234290i7E handlerC1234290i7E = new HandlerC1234290i7E(getLooper(), this.b);
        QmiHandler.setName2(handlerC1234290i7E, "UplinkClient$start$1_com_ss_ugc_live_sdk_msg_uplink_UplinkClient$start$1_fork_by_async_onLooperPrepared_sendHandler");
        c2257881DIx.c = handlerC1234290i7E;
        C2257881DIx c2257881DIx2 = this.b;
        HandlerC1234290i7E handlerC1234290i7E2 = new HandlerC1234290i7E(getLooper(), this.b);
        QmiHandler.setName2(handlerC1234290i7E2, "UplinkClient$start$1_com_ss_ugc_live_sdk_msg_uplink_UplinkClient$start$1_fork_by_async_onLooperPrepared_receiveHandler");
        c2257881DIx2.d = handlerC1234290i7E2;
        C2257881DIx c2257881DIx3 = this.b;
        HandlerC1234290i7E handlerC1234290i7E3 = new HandlerC1234290i7E(getLooper(), this.b);
        QmiHandler.setName2(handlerC1234290i7E3, "UplinkClient$start$1_com_ss_ugc_live_sdk_msg_uplink_UplinkClient$start$1_fork_by_async_onLooperPrepared_stateHandler");
        c2257881DIx3.e = handlerC1234290i7E3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DJE(C2257881DIx c2257881DIx) {
        super("UplinkClient");
        this.b = c2257881DIx;
    }
}
