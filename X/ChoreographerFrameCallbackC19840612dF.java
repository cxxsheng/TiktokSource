package X;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Choreographer;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* renamed from: X.12dF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class ChoreographerFrameCallbackC19840612dF implements Choreographer.FrameCallback, Handler.Callback {
    public static final ChoreographerFrameCallbackC19840612dF k = new ChoreographerFrameCallbackC19840612dF();
    public volatile long a = -9223372036854775807L;
    public volatile long b = -9223372036854775807L;
    public volatile int c;
    public long d;
    public int e;
    public int f;
    public final TransmitHandler g;
    public final Bundle h;
    public Choreographer i;
    public int j;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            return LIZ(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public ChoreographerFrameCallbackC19840612dF() {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Vsync:Handler");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
        QmiHandler.setName2(transmitHandler, "VsyncTimeHelper$UIVSyncSampler_<init>_handler");
        this.g = transmitHandler;
        this.h = new Bundle();
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "VsyncTimeHelper$UIVSyncSampler_<init>_mainHandler");
        transmitHandler2.post(new Runnable() { // from class: X.12dG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.i = Choreographer.getInstance();
                ChoreographerFrameCallbackC19840612dF choreographerFrameCallbackC19840612dF = this.a;
                if (choreographerFrameCallbackC19840612dF.j > 0) {
                    choreographerFrameCallbackC19840612dF.i.postFrameCallback(ChoreographerFrameCallbackC19840612dF.k);
                }
            }
        });
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        Message messageObtainMessage = this.g.obtainMessage(2);
        this.h.putLong("time", j);
        messageObtainMessage.setData(this.h);
        messageObtainMessage.sendToTarget();
        this.i.postFrameCallback(this);
    }

    public final boolean LIZ(Message message) {
        Choreographer choreographer;
        Choreographer choreographer2;
        int i = message.what;
        if (i != 0) {
            int iRound = 0;
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        return false;
                    }
                    this.d = message.getData().getLong("vsync");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refresh rate = ");
                    sb.append(this.d);
                    StringBuilderCache.release(sb);
                    return true;
                }
                long j = message.getData().getLong("time");
                if (this.d != 0) {
                    this.a = j;
                    if (this.b == -9223372036854775807L) {
                        this.b = this.a;
                    } else {
                        long j2 = this.a - this.b;
                        if (j2 <= 0) {
                            this.b = -9223372036854775807L;
                            return true;
                        }
                        long j3 = this.d;
                        long j4 = j2 - j3;
                        if (j4 > 0) {
                            iRound = Math.round(j4 / j3);
                        }
                        this.c += iRound;
                        int iMin = (int) (1000000000 / j2);
                        this.e = iMin;
                        int i2 = this.f;
                        if (i2 != 0) {
                            iMin = Math.min(i2, iMin);
                        }
                        this.f = iMin;
                        this.b = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("vsync diff = ");
                        sb2.append(j2 * 1.0E-6f);
                        sb2.append(", skipped frame = ");
                        sb2.append(iRound);
                        sb2.append(", total = ");
                        sb2.append(this.c);
                        sb2.append(", fps = ");
                        sb2.append(this.e);
                        sb2.append(", lowest fps = ");
                        sb2.append(this.f);
                        StringBuilderCache.release(sb2);
                        return true;
                    }
                }
                return true;
            }
            this.j--;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("remove observer cnt = ");
            sb3.append(this.j);
            StringBuilderCache.release(sb3);
            if (this.j == 0 && (choreographer2 = this.i) != null) {
                choreographer2.removeFrameCallback(this);
                this.a = -9223372036854775807L;
                this.b = -9223372036854775807L;
                this.c = 0;
                this.e = 0;
                this.f = 0;
            }
            return true;
        }
        this.j++;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("add observer cnt = ");
        sb4.append(this.j);
        StringBuilderCache.release(sb4);
        if (this.j == 1 && (choreographer = this.i) != null) {
            choreographer.postFrameCallback(this);
        }
        return true;
    }
}
