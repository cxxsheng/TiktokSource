package X;

import com.bytedance.crash.resource.NativeResourceMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* renamed from: X.0iwe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266170iwe extends AbstractC1266050iwS {
    public static C1266170iwe LJIIL;
    public int LJII;
    public boolean LJIIIIZZ;
    public final boolean LJIIIZ = true;
    public boolean LJIIJ;
    public C1266120iwZ LJIIJJI;

    @Override // X.AbstractC1266050iwS
    public final boolean LIZIZ() {
        this.LJII = 0;
        this.LJIIJ = false;
        return true;
    }

    public final void LJFF() {
        boolean z = this.LJIIIZ;
        int iLJ = NativeResourceMonitor.LJ(1);
        if (iLJ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trackNative ret=");
            sb.append(iLJ);
            StringBuilderCache.release(sb);
            this.LJIIJ = true;
        }
    }

    public final String LJ() {
        int i = this.LJII;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                return "[STATEE_UNKNOWN]";
                            }
                            return "[STATE_EXIT]";
                        }
                        return "[STATE_WAIT]";
                    }
                    return "[STATE_TRACK]";
                }
                return "[STATE_OBSERV]";
            }
            return "[STATE_PREPARE]";
        }
        return "[STATE_INIT]";
    }

    @Override // X.AbstractC1266050iwS
    public final void LIZ() {
        if (this.LJIIIIZZ) {
            return;
        }
        if (this.LJII != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("execute() Invalide state ");
            sb.append(LJ());
            StringBuilderCache.release(sb);
            return;
        }
        this.LJIIIIZZ = true;
        boolean z = this.LJIIIZ;
        int iLJ = NativeResourceMonitor.LJ(0);
        if (iLJ != 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initNative failed ret:");
            sb2.append(iLJ);
            StringBuilderCache.release(sb2);
            return;
        }
        this.LJII = 1;
        ThreadMethodProxy.start(new TransmitThread() { // from class: X.0iwd
            public CallbackRunnable _d_p;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:66:0x00f5 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0000 A[SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZLLL() {
                /*
                    Method dump skipped, instructions count: 346
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1266160iwd.LIZLLL():void");
            }

            {
                super("NativeHeapTracker");
            }
        });
    }
}
