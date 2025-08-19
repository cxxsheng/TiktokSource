package X;

import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0JMM, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JMM implements C0JMG {
    public final /* synthetic */ AtomicInteger LIZ;
    public final /* synthetic */ C0JML LIZIZ;

    public final void LIZ() {
        this.LIZ.decrementAndGet();
        if (this.LIZ.get() == 0) {
            C0JMK c0jmk = this.LIZIZ.LIZIZ;
            C0JMJ c0jmj = c0jmk.f;
            Runnable runnable = c0jmk.e;
            c0jmj.getClass();
            BdpThreadUtil.runOnUIThread(new C0JMP(c0jmj, runnable), 0L);
        }
    }

    public final void LIZIZ() {
        this.LIZ.decrementAndGet();
        if (this.LIZ.get() == 0) {
            C0JMK c0jmk = this.LIZIZ.LIZIZ;
            C0JMJ c0jmj = c0jmk.f;
            Runnable runnable = c0jmk.e;
            c0jmj.getClass();
            BdpThreadUtil.runOnUIThread(new C0JMP(c0jmj, runnable), 0L);
        }
    }

    public C0JMM(C0JML c0jml, AtomicInteger atomicInteger) {
        this.LIZIZ = c0jml;
        this.LIZ = atomicInteger;
    }
}
