package X;

import android.graphics.Rect;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TqZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763560TqZ {
    public final C769230Tzi LIZ;
    public final HandlerC769240Tzj LIZIZ;
    public final /* synthetic */ ViewTreeObserverOnScrollChangedListenerC763550TqY LIZJ;

    public final void LIZ() {
        if (Intrinsics.areEqual(this.LIZJ.e.getValue(), Boolean.TRUE)) {
            return;
        }
        QmiHandler.removeMessages2(this.LIZIZ, 100);
        sendEmptyMessageDelayed(100, 300L);
    }

    public C763560TqZ(final ViewTreeObserverOnScrollChangedListenerC763550TqY viewTreeObserverOnScrollChangedListenerC763550TqY, C769230Tzi rootContainerProxy) {
        Intrinsics.checkNotNullParameter(rootContainerProxy, "rootContainerProxy");
        this.LIZJ = viewTreeObserverOnScrollChangedListenerC763550TqY;
        this.LIZ = rootContainerProxy;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0Tzj
            @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
            public final void dispatchMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.dispatchMessage(msg);
                if (!Intrinsics.areEqual(viewTreeObserverOnScrollChangedListenerC763550TqY.e.getValue(), Boolean.TRUE) && msg.what == 100) {
                    ViewTreeObserverOnScrollChangedListenerC763550TqY viewTreeObserverOnScrollChangedListenerC763550TqY2 = viewTreeObserverOnScrollChangedListenerC763550TqY;
                    MutableLiveData<Boolean> mutableLiveData = viewTreeObserverOnScrollChangedListenerC763550TqY2.e;
                    C769230Tzi c769230Tzi = this.LIZ;
                    c769230Tzi.getClass();
                    c769230Tzi.LIZ(c769230Tzi.LIZJ, viewTreeObserverOnScrollChangedListenerC763550TqY2);
                    boolean z = false;
                    if (!c769230Tzi.LIZJ.isEmpty()) {
                        c769230Tzi.LIZ(c769230Tzi.LIZIZ, c769230Tzi.LIZ);
                        if (!c769230Tzi.LIZIZ.isEmpty()) {
                            Rect rect = c769230Tzi.LIZIZ;
                            Rect rect2 = c769230Tzi.LIZJ;
                            if (rect.left <= rect2.left && rect.top <= rect2.top && rect.right >= rect2.right && rect.bottom >= rect2.bottom) {
                                z = true;
                            }
                        }
                    }
                    mutableLiveData.setValue(Boolean.valueOf(z));
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SettingActionMonitor$DisplayCalcQueue_<init>_handler");
        this.LIZIZ = (HandlerC769240Tzj) transmitHandler;
    }
}
