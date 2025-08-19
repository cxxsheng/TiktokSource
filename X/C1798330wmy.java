package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0wmy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1798330wmy {
    public static final AtomicInteger LIZJ = new AtomicInteger();
    public TransmitHandler LIZ;
    public boolean LIZIZ;

    public C1798330wmy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anti#");
        sb.append(LIZJ.incrementAndGet());
        TransmitHandler transmitHandler = new TransmitHandler(HandlerThreadUtil.getNewHandlerThread(StringBuilderCache.release(sb)).getLooper(), new Handler.Callback() { // from class: X.0wmx
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    Object obj = message.obj;
                    boolean z = false;
                    if (obj instanceof AbstractC1798310wmw) {
                        AbstractC1798310wmw abstractC1798310wmw = (AbstractC1798310wmw) obj;
                        try {
                            this.a.LIZIZ = true;
                            abstractC1798310wmw.LIZ(message.what);
                            this.a.LIZIZ = false;
                            abstractC1798310wmw.LIZIZ();
                            z = true;
                        } catch (Throwable th) {
                            this.a.LIZIZ = false;
                            abstractC1798310wmw.LIZIZ();
                            throw th;
                        }
                    }
                    return z;
                } finally {
                    StackCarrier.restore();
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "AntiPollTaskHelper_<init>_mHandler");
        this.LIZ = transmitHandler;
    }

    public final void LIZ(final AbstractC1798310wmw abstractC1798310wmw, final long j, final int i) {
        final TransmitHandler transmitHandler = this.LIZ;
        if (transmitHandler != null && abstractC1798310wmw != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("submit delay=");
            sb.append(j);
            sb.append(",flag?");
            sb.append(i);
            AppBrandLogger.d("Anti-TaskHelper", StringBuilderCache.release(sb));
            transmitHandler.post(new Runnable() { // from class: X.0wmz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i2 = i;
                    if (2 != i2) {
                        QmiHandler.removeMessages2(transmitHandler, i2);
                    }
                    QmiHandler.removeMessages2(transmitHandler, 2);
                    C1798330wmy c1798330wmy = this.e;
                    AbstractC1798310wmw abstractC1798310wmw2 = abstractC1798310wmw;
                    long j2 = j;
                    int i3 = i;
                    TransmitHandler transmitHandler2 = c1798330wmy.LIZ;
                    boolean z = true;
                    if (transmitHandler2 == null) {
                        AppBrandLogger.e("Anti-TaskHelper", "realSubmit: scheduler destroy");
                        return;
                    }
                    if (2 == i3 && c1798330wmy.LIZIZ) {
                        AppBrandLogger.w("Anti-TaskHelper", "realSubmit: is running");
                        return;
                    }
                    transmitHandler2.sendMessageDelayed(Message.obtain(transmitHandler2, i3, abstractC1798310wmw2), j2);
                    Object[] objArr = new Object[1];
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("realSubmit: delayed ");
                    sb2.append(j2);
                    sb2.append("ms, isLogin?");
                    if (i3 != 1) {
                        z = false;
                    }
                    sb2.append(z);
                    objArr[0] = StringBuilderCache.release(sb2);
                    AppBrandLogger.d("Anti-TaskHelper", objArr);
                }
            });
            return;
        }
        AppBrandLogger.e("Anti-TaskHelper", "submit: scheduler destroy");
    }
}
