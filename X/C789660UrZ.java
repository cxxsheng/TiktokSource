package X;

import android.os.Build;
import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789660UrZ {
    public static final C789650UrY LJI = new C789650UrY();
    public static volatile C789660UrZ LJII;
    public final String LIZ = "AnnieX-AI";
    public HandlerC789670Ura LIZIZ;
    public boolean LIZJ;
    public InterfaceC789680Urb LIZLLL;
    public InterfaceC789700Urd LJ;
    public InterfaceC789690Urc LJFF;

    public final void LIZ() {
        if (this.LIZJ && Build.VERSION.SDK_INT < 26) {
            return;
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(this.LIZ, 0);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0Ura
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                switch (msg.what) {
                    case 1:
                        InterfaceC789680Urb interfaceC789680Urb = this.r.LIZLLL;
                        if (interfaceC789680Urb != null) {
                            interfaceC789680Urb.onViewAttachEvent(msg);
                            break;
                        }
                        break;
                    case 2:
                        InterfaceC789680Urb interfaceC789680Urb2 = this.r.LIZLLL;
                        if (interfaceC789680Urb2 != null) {
                            interfaceC789680Urb2.onPageAttachEvent(msg);
                            break;
                        }
                        break;
                    case 3:
                        InterfaceC789680Urb interfaceC789680Urb3 = this.r.LIZLLL;
                        if (interfaceC789680Urb3 != null) {
                            interfaceC789680Urb3.LIZ(msg);
                            break;
                        }
                        break;
                    case 4:
                        InterfaceC789700Urd interfaceC789700Urd = this.r.LJ;
                        if (interfaceC789700Urd != null) {
                            interfaceC789700Urd.LIZIZ(msg);
                            break;
                        }
                        break;
                    case 5:
                        InterfaceC789700Urd interfaceC789700Urd2 = this.r.LJ;
                        if (interfaceC789700Urd2 != null) {
                            interfaceC789700Urd2.LIZ(msg);
                            break;
                        }
                        break;
                    case 7:
                        InterfaceC789690Urc interfaceC789690Urc = this.r.LJFF;
                        if (interfaceC789690Urc != null) {
                            interfaceC789690Urc.LIZIZ(msg);
                            break;
                        }
                        break;
                    case 8:
                        InterfaceC789690Urc interfaceC789690Urc2 = this.r.LJFF;
                        if (interfaceC789690Urc2 != null) {
                            interfaceC789690Urc2.LIZ(msg);
                            break;
                        }
                        break;
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CoreHandlerThread_start");
        this.LIZIZ = (HandlerC789670Ura) transmitHandler;
        this.LIZJ = true;
    }
}
