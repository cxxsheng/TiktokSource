package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iNG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244230iNG {
    public static final Set<InterfaceC1244280iNL> LIZ = new LinkedHashSet();
    public static final HandlerThreadC1244210iNE LIZIZ;
    public static Handler LIZJ;
    public static final ConcurrentLinkedQueue<C1244290iNM> LIZLLL;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0iNE, java.lang.Thread] */
    static {
        ?? r1 = new TransmitHandlerThread() { // from class: X.0iNE
            public CallbackRunnable _d_p;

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
                Set<InterfaceC1244280iNL> set = C1244230iNG.LIZ;
                TransmitHandler transmitHandler = new TransmitHandler(C1244230iNG.LIZIZ.getLooper(), new Handler.Callback() { // from class: X.0iND
                    @Override // android.os.Handler.Callback
                    public final boolean handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LIZ(message);
                            StackCarrier.restore();
                            return true;
                        } catch (Throwable th) {
                            StackCarrier.restore();
                            throw th;
                        }
                    }

                    public static void LIZ(Message message) {
                        Object objCreateFailure;
                        try {
                            if (message.what == 1) {
                                Object obj = message.obj;
                                if (obj instanceof C1244290iNM) {
                                    if (obj != null) {
                                        C1244290iNM c1244290iNM = (C1244290iNM) obj;
                                        C1244290iNM c1244290iNMLIZ = c1244290iNM.LIZ();
                                        c1244290iNM.LIZIZ();
                                        Iterator<InterfaceC1244280iNL> it = C1244230iNG.LIZ.iterator();
                                        while (it.hasNext()) {
                                            try {
                                                it.next().onEvent(c1244290iNMLIZ);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.b.api8.ev.ApiControlEventCenter$EventHandlerThread$onLooperPrepared$1", "com_bytedance_api_control_event_ApiControlEventCenter$EventHandlerThread$onLooperPrepared$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                            }
                                        }
                                    } else {
                                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.bpea.core.event.Event");
                                    }
                                }
                            }
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.api8.ev.ApiControlEventCenter$EventHandlerThread$onLooperPrepared$1", "com_bytedance_api_control_event_ApiControlEventCenter$EventHandlerThread$onLooperPrepared$1_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
                        }
                    }
                });
                QmiHandler.setName2(transmitHandler, "ApiControlEventCenter$EventHandlerThread_com_bytedance_api_control_event_ApiControlEventCenter$EventHandlerThread_fork_by_async_onLooperPrepared");
                C1244230iNG.LIZJ = transmitHandler;
                try {
                    Iterator<C1244290iNM> it = C1244230iNG.LIZLLL.iterator();
                    while (it.hasNext()) {
                        C1244290iNM event = it.next();
                        Set<InterfaceC1244280iNL> set2 = C1244230iNG.LIZ;
                        Intrinsics.checkExpressionValueIsNotNull(event, "event");
                        C1244230iNG.LIZ(event);
                    }
                    C1244230iNG.LIZLLL.clear();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.api8.ev.ApiControlEventCenter", "sendCacheEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        };
        LIZIZ = r1;
        LIZLLL = new ConcurrentLinkedQueue<>();
        ThreadMethodProxy.start(r1);
    }

    public static void LIZ(C1244290iNM c1244290iNM) {
        if (LIZ.isEmpty()) {
            return;
        }
        Handler handler = LIZJ;
        if (handler == null) {
            ConcurrentLinkedQueue<C1244290iNM> concurrentLinkedQueue = LIZLLL;
            if (concurrentLinkedQueue.size() >= 1024) {
                return;
            }
            concurrentLinkedQueue.add(c1244290iNM);
            return;
        }
        handler.sendMessage(handler.obtainMessage(1, c1244290iNM));
    }
}
