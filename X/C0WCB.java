package X;

import android.os.Looper;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0WCB, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WCB {
    public PthreadHandlerThreadV2 LIZ;
    public HandlerC826170WMi LIZIZ;

    public final void LIZJ() {
        if (this.LIZ == null) {
            synchronized (C0WCB.class) {
                if (this.LIZ == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TuringVerifyThread");
                    this.LIZ = pthreadHandlerThreadV2;
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    final Looper looper = this.LIZ.getLooper();
                    TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0WMi
                        @Override // android.os.Handler
                        public final void handleMessage(Message message) {
                            try {
                                StackCarrier.replay(message);
                                LJI(message);
                            } finally {
                                StackCarrier.restore();
                            }
                        }

                        public final void LJI(Message message) {
                            ReentrantLock reentrantLock;
                            ReentrantLock reentrantLock2;
                            int i = message.what;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i == 3) {
                                        try {
                                            reentrantLock2 = C826180WMj.LIZ;
                                            reentrantLock2.lockInterruptibly();
                                            ((LinkedList) C826180WMj.LIZIZ).clear();
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.bdt.UserMotionManager", "clearMotionList", "java/lang/Exception", ProfileManager.VERSION);
                                            reentrantLock2 = C826180WMj.LIZ;
                                        } catch (Throwable th) {
                                            C826180WMj.LIZ.unlock();
                                            throw th;
                                        }
                                        reentrantLock2.unlock();
                                        return;
                                    }
                                    return;
                                }
                                C0WC0 c0wc0 = (C0WC0) message.obj;
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("os_name", "android");
                                    reentrantLock = C826180WMj.LIZ;
                                    reentrantLock.lockInterruptibly();
                                    List<JSONObject> list = C826180WMj.LIZIZ;
                                    jSONObject.put("touch", new JSONArray((Collection) list));
                                    ((LinkedList) list).size();
                                    ((LinkedList) list).clear();
                                    ((LinkedList) list).size();
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.bdt.UserMotionManager", "responseGetTouchToJs", "java/lang/Exception", ProfileManager.VERSION);
                                    reentrantLock = C826180WMj.LIZ;
                                } catch (Throwable th2) {
                                    C826180WMj.LIZ.unlock();
                                    throw th2;
                                }
                                reentrantLock.unlock();
                                try {
                                    c0wc0.LIZLLL(1, jSONObject);
                                    return;
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.b.bdt.UserMotionManager", "responseGetTouchToJs", "java/lang/Exception", ProfileManager.VERSION);
                                    return;
                                }
                            }
                            this.r.getClass();
                            Object obj = message.obj;
                            if (obj != null) {
                                ((InterfaceC825430WJm) obj).clearResource();
                            }
                        }
                    };
                    QmiHandler.setName2(transmitHandler, "VerifyTaskHandler_startHandleMessage_mHandler");
                    this.LIZIZ = (HandlerC826170WMi) transmitHandler;
                }
            }
        }
    }

    public final boolean LIZ(long j, Runnable runnable) {
        HandlerC826170WMi handlerC826170WMi = this.LIZIZ;
        if (handlerC826170WMi != null && runnable != null) {
            return handlerC826170WMi.postDelayed(runnable, j);
        }
        return false;
    }

    public final void LIZIZ(int i, Object obj) {
        HandlerC826170WMi handlerC826170WMi = this.LIZIZ;
        if (handlerC826170WMi != null) {
            sendMessage(handlerC826170WMi.obtainMessage(i, obj));
        }
    }
}
