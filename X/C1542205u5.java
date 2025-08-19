package X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.GestureDetector;
import android.view.ViewConfiguration;
import com.bytedance.android.livesdk.config.LiveGestureConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05u5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1542205u5 {
    public boolean LIZ;
    public final LiveGestureConfig LIZIZ;
    public final int LIZJ;
    public final HandlerC1545805uf LIZLLL;
    public final RunnableC1525405rN LJ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.05rN] */
    public C1542205u5(GestureDetector detector) {
        final Handler handler;
        Intrinsics.checkNotNullParameter(detector, "detector");
        LiveGestureConfig value = C1542305u6.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZIZ = value;
        this.LIZJ = ViewConfiguration.getLongPressTimeout();
        try {
            Reflect reflectOn = Reflect.on(detector);
            if (reflectOn != null && (handler = (Handler) reflectOn.get("mHandler", new Class[0])) != null) {
                final Looper looper = handler.getLooper();
                TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.05uf
                    @Override // android.os.Handler
                    public final void handleMessage(Message msg) {
                        try {
                            StackCarrier.replay(msg);
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            handler.handleMessage(msg);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    @Override // com.ss.android.ugc.bytex.async.stack.TransmitHandler, com.bytedance.qmi.handler.base.QmiHandler, android.os.Handler
                    public final boolean sendMessageAtTime(Message msg, long j) {
                        int iLIZ;
                        int i;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        if (this.LIZIZ.LIZIZ() && this.LIZ && !Intrinsics.areEqual(msg.getCallback(), this.LJ) && msg.what == 2 && j - SystemClock.uptimeMillis() > 100 && (iLIZ = this.LIZIZ.LIZ()) > (i = this.LIZJ)) {
                            j += iLIZ - i;
                        }
                        return super.sendMessageAtTime(msg, j);
                    }
                };
                QmiHandler.setName2(transmitHandler, "LiveCustomGestureHooker_<init>");
                HandlerC1545805uf handlerC1545805uf = (HandlerC1545805uf) transmitHandler;
                this.LIZLLL = handlerC1545805uf;
                if (reflectOn != null) {
                    reflectOn.set("mHandler", handlerC1545805uf);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.lan47.ges.LiveCustomGestureHooker", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LJ = new Runnable() { // from class: X.05rN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ = false;
            }
        };
    }
}
