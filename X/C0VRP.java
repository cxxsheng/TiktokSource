package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.network.dispatcher.IRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0VRP, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VRP implements IRequest, Runnable, Comparable<IRequest>, WeakHandler.IHandler {
    public static C813620Vp7 g = C813620Vp7.LIZ();
    public CallbackRunnable _d_p;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final WeakHandler c;
    public int d;
    public final String e;
    public final IRequest.Priority f;

    public void run() {
    }

    @Override // com.bytedance.sdk.account.network.dispatcher.IRequest
    public final IRequest.Priority getPriority() {
        return this.f;
    }

    @Override // com.bytedance.sdk.account.network.dispatcher.IRequest
    public final int getSequence() {
        return this.d;
    }

    public C0VRP(IRequest.Priority priority) {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "ApiThread_<init>_mHandler");
        this.c = weakHandler;
        this.f = priority;
        this.e = StringUtils.isEmpty(null) ? getClass().getSimpleName() : null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(IRequest iRequest) {
        IRequest iRequest2 = iRequest;
        IRequest.Priority priority = this.f;
        IRequest.Priority priority2 = iRequest2.getPriority();
        if (priority == null) {
            priority = IRequest.Priority.NORMAL;
        }
        if (priority2 == null) {
            priority2 = IRequest.Priority.NORMAL;
        }
        if (priority == priority2) {
            return this.d - iRequest2.getSequence();
        }
        return priority2.ordinal() - priority.ordinal();
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message == null) {
            return;
        }
        try {
            int i = message.what;
            if (i != 0) {
                if (i == 1) {
                    g.LIZIZ();
                    return;
                }
                return;
            }
            g.LIZJ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.n.dis7.ApiThread", "hms", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
