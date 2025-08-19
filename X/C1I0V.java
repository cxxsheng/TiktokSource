package X;

import O.O;
import android.os.Looper;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I0V, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I0V implements InterfaceC788800UqB {
    public final InterfaceC20110413ff a;
    public final long b;
    public final Function0<Unit> c;
    public boolean d;
    public boolean e;
    public long f;
    public final TransmitHandler g;
    public final TransmitHandler h;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockTest#");
        sb.append(this.a.getName());
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        if (this.d) {
            this.h.post(new C1I0U(this));
            return;
        }
        if (this.f == -1) {
            this.f = SystemClock.elapsedRealtime();
            this.g.post(new Runnable() { // from class: X.1I0a
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.f = -1L;
                }
            });
        } else if (SystemClock.elapsedRealtime() - this.f > this.b) {
            this.d = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Thread(");
            sb.append(this.a.getName());
            sb.append("#{");
            sb.append(this.a.getThreadId());
            sb.append("}) is Blocking.");
            SimRadar.keyScan(this, StringBuilderCache.release(sb), new Object[0]);
        }
        if (this.d) {
            this.h.post(new C1I0U(this));
            this.g.postDelayed(new Runnable() { // from class: X.1I0W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1I0V c1i0v = this.a;
                    try {
                        SimRadar.keyScan(c1i0v, O.C("Thread(", c1i0v.a.getName(), "#{", Integer.valueOf(c1i0v.a.getThreadId()), "}) is exit."), new Object[0]);
                        c1i0v.a.exit();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.v3.BlockTest$test$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
            this.c.invoke();
            return;
        }
        this.h.postDelayed(new Runnable() { // from class: X.1I0Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        }, this.b + 1000);
    }

    public C1I0V(InterfaceC20110413ff thread, Looper looper, long j, Function0<Unit> onBlock) {
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(looper, "looper");
        Intrinsics.checkNotNullParameter(onBlock, "onBlock");
        this.a = thread;
        this.b = j;
        this.c = onBlock;
        this.f = -1L;
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "BlockTest_<init>_handler");
        this.g = transmitHandler;
        TransmitHandler transmitHandlerLIZ = ThreadUtil.LIZ();
        this.h = transmitHandlerLIZ;
        transmitHandlerLIZ.post(new C1I0X(this));
    }
}
