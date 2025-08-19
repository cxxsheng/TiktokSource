package X;

import android.os.HandlerThread;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0qqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570160qqx {
    public HandlerThread LIZ;
    public TransmitHandler LIZIZ;

    public C1570160qqx() {
        if (this.LIZ == null) {
            synchronized (C1570160qqx.class) {
                if (this.LIZ == null) {
                    HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("sec_link_setting_thread", 1);
                    this.LIZ = handlerThreadObtainReuseHandlerThreadForASM;
                    ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
                    TransmitHandler transmitHandler = new TransmitHandler(this.LIZ.getLooper());
                    QmiHandler.setName2(transmitHandler, "SettingUpdateHandler_init_mHandler");
                    this.LIZIZ = transmitHandler;
                }
            }
        }
    }
}
