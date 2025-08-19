package X;

import com.GlobalProxyLancet;
import java.util.concurrent.Executor;

/* renamed from: X.0Hn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceExecutorC455650Hn6 extends Executor, InterfaceC455030Hm6 {
    public static final C455640Hn5 LJIILJJIL = new InterfaceExecutorC455650Hn6() { // from class: X.0Hn5
        public Executor a;

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            if (this.a == null) {
                synchronized (this) {
                    if (this.a == null) {
                        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
                    }
                }
            }
            this.a.execute(runnable);
        }
    };
}
