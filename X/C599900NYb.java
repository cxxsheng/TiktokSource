package X;

import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C599900NYb implements InterfaceC290750BLa {
    public boolean LIZ = true;
    public final HandlerC599910NYc LIZIZ;
    public final /* synthetic */ C0NYC LIZJ;

    public C599900NYb(final C0NYC c0nyc) {
        this.LIZJ = c0nyc;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0NYc
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 0) {
                        C599900NYb c599900NYb = this.r;
                        if (!c599900NYb.LIZ) {
                            c599900NYb.LIZ = true;
                            C2330211G3c.LIZLLL(c0nyc.zV(), new C599890NYa(true));
                        }
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ECStoreTabKitFragment$setAnimationController$1_<init>_handler");
        this.LIZIZ = (HandlerC599910NYc) transmitHandler;
    }

    @Override // X.InterfaceC290750BLa
    public final void onDispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() != 1 && event.getAction() != 3) {
            if (event.getAction() == 0) {
                QmiHandler.removeMessages2(this.LIZIZ, 0);
                if (this.LIZ) {
                    this.LIZ = false;
                    C2330211G3c.LIZLLL(this.LIZJ.zV(), new C599890NYa(false));
                    return;
                }
                return;
            }
            return;
        }
        sendEmptyMessageDelayed(0, 2000L);
    }
}
