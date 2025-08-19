package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147M, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147M implements AnonymousClass1475 {
    public final C148T a;
    public PthreadHandlerThreadV2 b;
    public C147Y c;
    public final Map<Integer, Runnable> d = new LinkedHashMap();
    public final Map<Integer, Long> e = new LinkedHashMap();

    public final void LIZ() {
        final Looper looper;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.b;
        if (pthreadHandlerThreadV2 == null || !ThreadMethodProxy.isAlive(pthreadHandlerThreadV2)) {
            this.c = null;
            PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.b;
            if (pthreadHandlerThreadV22 != null) {
                pthreadHandlerThreadV22.quit();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("feed_share_plus_");
            sb.append(SystemClock.elapsedRealtime());
            PthreadHandlerThreadV2 pthreadHandlerThreadV23 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
            this.b = pthreadHandlerThreadV23;
            ThreadMethodProxy.start(pthreadHandlerThreadV23);
            PthreadHandlerThreadV2 pthreadHandlerThreadV24 = this.b;
            if (pthreadHandlerThreadV24 != null && (looper = pthreadHandlerThreadV24.getLooper()) != null) {
                TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.147Y
                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            LJI(message);
                        } finally {
                            StackCarrier.restore();
                        }
                    }

                    public final void LJI(Message msg) {
                        C147Y c147y;
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        int i = msg.what;
                        Runnable runnable = (Runnable) ((LinkedHashMap) this.d).get(Integer.valueOf(i));
                        if (runnable != null) {
                            runnable.run();
                        }
                        Long l = (Long) ((LinkedHashMap) this.e).get(Integer.valueOf(i));
                        if (l != null && l.longValue() > 0 && (c147y = this.c) != null) {
                            Intrinsics.checkNotNull(l);
                            c147y.sendEmptyMessageDelayed(i, l.longValue());
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "MsgExecutor_prepare");
                this.c = (C147Y) transmitHandler;
            }
            C147P.LIZ("MsgExecutor", "prepare");
        }
    }

    public C147M(C202551147e c202551147e) {
        this.a = c202551147e;
    }
}
