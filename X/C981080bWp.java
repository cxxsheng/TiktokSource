package X;

import android.os.Looper;
import android.os.MessageQueue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981080bWp {
    public static final /* synthetic */ int LJFF = 0;
    public final Runnable LIZ;
    public final String LIZIZ;
    public final AtomicBoolean LIZJ;
    public long LIZLLL;
    public final C981100bWr LJ;

    public final void LIZ() {
        this.LIZLLL = System.currentTimeMillis();
        Looper.myQueue().addIdleHandler(this.LJ);
    }

    public final void LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (this.LIZJ.compareAndSet(false, true)) {
            C790970Utg c790970Utg = C790970Utg.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("manualRun run: tag = ");
            sb.append(tag);
            sb.append(", bizId = ");
            sb.append(this.LIZIZ);
            c790970Utg.LIZLLL("DelayedIdleHandler", StringBuilderCache.release(sb));
            this.LIZ.run();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0bWr] */
    public C981080bWp(Runnable runnable, String str) {
        this.LIZ = runnable;
        this.LIZIZ = str;
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "DelayedIdleHandler_<init>_handler");
        this.LIZJ = new AtomicBoolean(false);
        this.LJ = new MessageQueue.IdleHandler() { // from class: X.0bWr
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ.LIZLLL;
                C790970Utg c790970Utg = C790970Utg.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("idleHandler call: bizId = ");
                sb.append(this.LIZ.LIZIZ);
                sb.append(", delayTime = ");
                sb.append(jCurrentTimeMillis);
                c790970Utg.LIZLLL("DelayedIdleHandler", StringBuilderCache.release(sb));
                if (this.LIZ.LIZJ.compareAndSet(false, true)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("idleHandler run: bizId = ");
                    sb2.append(this.LIZ.LIZIZ);
                    c790970Utg.LIZLLL("DelayedIdleHandler", StringBuilderCache.release(sb2));
                    this.LIZ.LIZ.run();
                }
                return false;
            }
        };
        new Runnable() { // from class: X.0bWq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.a.LIZLLL;
                C790970Utg c790970Utg = C790970Utg.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delayedRunnable call: bizId = ");
                sb.append(this.a.LIZIZ);
                sb.append(", delayTime = ");
                sb.append(jCurrentTimeMillis);
                c790970Utg.LIZLLL("DelayedIdleHandler", StringBuilderCache.release(sb));
                if (this.a.LIZJ.compareAndSet(false, true)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delayedRunnable run: bizId = ");
                    sb2.append(this.a.LIZIZ);
                    c790970Utg.LIZLLL("DelayedIdleHandler", StringBuilderCache.release(sb2));
                    this.a.LIZ.run();
                }
            }
        };
    }
}
