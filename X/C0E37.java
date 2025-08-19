package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Comparator;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E37, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E37 implements C0E39 {
    public final PriorityBlockingQueue<InterfaceC362450E2u> LIZ = new PriorityBlockingQueue<>(10, new Comparator<InterfaceC362450E2u>() { // from class: X.0E38
        @Override // java.util.Comparator
        public final int compare(InterfaceC362450E2u o1, InterfaceC362450E2u o2) {
            Intrinsics.checkNotNullParameter(o1, "o1");
            Intrinsics.checkNotNullParameter(o2, "o2");
            return 0;
        }
    });
    public final PriorityBlockingQueue<InterfaceC362450E2u> LIZIZ = new PriorityBlockingQueue<>(11, new Comparator<InterfaceC362450E2u>() { // from class: X.0E38
        @Override // java.util.Comparator
        public final int compare(InterfaceC362450E2u o1, InterfaceC362450E2u o2) {
            Intrinsics.checkNotNullParameter(o1, "o1");
            Intrinsics.checkNotNullParameter(o2, "o2");
            return 0;
        }
    });
    public final TransmitHandler LIZJ;
    public final C0E36 LIZLLL;

    public final InterfaceC362450E2u LIZJ() {
        if (this.LIZ.size() > 0) {
            return (InterfaceC362450E2u) CollectionsKt___CollectionsKt.last(this.LIZ);
        }
        return null;
    }

    public C0E37() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PopupQueue_<init>_mainDispatcher");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new C0E36(this);
    }

    public final void LIZIZ() {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.LIZLLL.run();
        } else {
            QmiHandler.removeCallbacksAndMessages2(this.LIZJ, null);
            this.LIZJ.post(this.LIZLLL);
        }
    }

    @Override // X.C0E39
    public final void LIZ(C362460E2v card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.LIZ.remove(card);
        if (this.LIZ.isEmpty()) {
            LIZIZ();
        }
    }
}
