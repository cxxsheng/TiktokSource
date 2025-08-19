package X;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0vp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761190vp4 {
    public static volatile InterfaceC1756900vi9 LIZ;
    public static final C1761180vp3 LIZIZ = new AbstractC453580Hjl<HandlerC1756890vi8>() { // from class: X.0vp3
        /* JADX WARN: Type inference failed for: r1v0, types: [X.0vi8, android.os.Handler] */
        @Override // X.AbstractC453580Hjl
        public final HandlerC1756890vi8 LIZIZ() {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("LogTraceThread");
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            ?? r1 = new TransmitHandler(pthreadHandlerThreadV2.getLooper()) { // from class: X.0vi8
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public static void LJI(Message message) {
                    try {
                        InterfaceC1756900vi9 interfaceC1756900vi9 = C1761190vp4.LIZ;
                        switch (message.what) {
                            case 0:
                                if (interfaceC1756900vi9 != null) {
                                    Object[] objArr = (Object[]) message.obj;
                                    ((Boolean) objArr[0]).booleanValue();
                                    interfaceC1756900vi9.LIZJ();
                                    break;
                                }
                                break;
                            case 1:
                                if (interfaceC1756900vi9 != null) {
                                    interfaceC1756900vi9.LIZ(message.arg1);
                                    break;
                                }
                                break;
                            case 2:
                                if (interfaceC1756900vi9 != null) {
                                    Object[] objArr2 = (Object[]) message.obj;
                                    ((Boolean) objArr2[0]).booleanValue();
                                    ((Long) objArr2[1]).longValue();
                                    interfaceC1756900vi9.LJ();
                                    break;
                                }
                                break;
                            case 3:
                                if (interfaceC1756900vi9 != null) {
                                    interfaceC1756900vi9.onEventExpired((List) ((Object[]) message.obj)[0]);
                                    break;
                                }
                                break;
                            case 4:
                                if (interfaceC1756900vi9 != null) {
                                    Iterator it = ((List) ((Object[]) message.obj)[0]).iterator();
                                    while (it.hasNext()) {
                                        interfaceC1756900vi9.LIZLLL((String) it.next());
                                    }
                                    break;
                                }
                                break;
                            case 5:
                                if (interfaceC1756900vi9 != null) {
                                    Object[] objArr3 = (Object[]) message.obj;
                                    interfaceC1756900vi9.LJFF(((Integer) objArr3[3]).intValue(), (String) objArr3[0], (String) objArr3[1], (String) objArr3[2]);
                                    break;
                                }
                                break;
                            case 6:
                                if (interfaceC1756900vi9 != null) {
                                    interfaceC1756900vi9.LIZIZ((String) ((Object[]) message.obj)[0]);
                                    break;
                                }
                                break;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.com.app1.LogTrace$LogTraceHandler", "com_ss_android_common_applog_LogTrace$LogTraceHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            };
            QmiHandler.setName2(r1, "LogTrace$1_initialValue");
            return r1;
        }
    };

    public static void LIZ(int i, int i2, Object[] objArr) {
        HandlerC1756890vi8 handlerC1756890vi8LIZ = LIZIZ.LIZ();
        if (handlerC1756890vi8LIZ != null) {
            Message messageObtainMessage = handlerC1756890vi8LIZ.obtainMessage(i);
            messageObtainMessage.arg1 = i2;
            messageObtainMessage.obj = objArr;
            handlerC1756890vi8LIZ.sendMessage(messageObtainMessage);
        }
    }
}
