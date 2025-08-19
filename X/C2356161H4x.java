package X;

import X.C1H51;
import X.C1H54;
import X.InterfaceC2356021H4j;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.PrintStream;
import rx.plugins.RxJavaHooks$10;
import rx.plugins.RxJavaHooks$12;
import rx.plugins.RxJavaHooks$16;
import rx.plugins.RxJavaHooks$7;
import rx.plugins.RxJavaHooks$8;
import rx.plugins.RxJavaHooks$9;

/* renamed from: X.1H4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2356161H4x {
    public static volatile C2356151H4w LIZIZ;
    public static volatile C2356041H4l LIZJ;
    public static volatile RxJavaHooks$16 LIZLLL;
    public static volatile RxJavaHooks$12 LJIIL;
    public static volatile C1H4M LIZ = new C1H4M();
    public static volatile C2356171H4y LJ = new C2356171H4y();
    public static volatile C2356181H4z LJIIIIZZ = new C2356181H4z();
    public static volatile C2356031H4k LJFF = new C2356031H4k();
    public static volatile C1H50 LJIIIZ = new C1H50();
    public static volatile C1H52 LJI = new C1H52();
    public static volatile RxJavaHooks$7 LJII = new RxJavaHooks$7();
    public static volatile RxJavaHooks$8 LJIIJ = new RxJavaHooks$8();
    public static volatile RxJavaHooks$9 LJIILIIL = new RxJavaHooks$9();
    public static volatile RxJavaHooks$10 LJIIJJI = new RxJavaHooks$10();

    static {
        new InterfaceC2214731BfQ<InterfaceC2356021H4j, InterfaceC2356021H4j>() { // from class: rx.plugins.RxJavaHooks$11
            @Override // X.InterfaceC2214731BfQ
            public /* bridge */ /* synthetic */ InterfaceC2356021H4j call(InterfaceC2356021H4j interfaceC2356021H4j) {
                InterfaceC2356021H4j interfaceC2356021H4j2 = interfaceC2356021H4j;
                call2(interfaceC2356021H4j2);
                return interfaceC2356021H4j2;
            }

            /* renamed from: call, reason: avoid collision after fix types in other method */
            public InterfaceC2356021H4j call2(InterfaceC2356021H4j interfaceC2356021H4j) {
                C1H51.LJFF.LJFF().getClass();
                return interfaceC2356021H4j;
            }
        };
        LJIIL = new RxJavaHooks$12();
        new InterfaceC2214731BfQ<C1H54, C1H54>() { // from class: rx.plugins.RxJavaHooks$13
            @Override // X.InterfaceC2214731BfQ
            public /* bridge */ /* synthetic */ C1H54 call(C1H54 c1h54) {
                C1H54 c1h542 = c1h54;
                call2(c1h542);
                return c1h542;
            }

            /* renamed from: call, reason: avoid collision after fix types in other method */
            public C1H54 call2(C1H54 c1h54) {
                C1H51.LJFF.LIZ().getClass();
                return c1h54;
            }
        };
        LIZIZ = new C2356151H4w();
        LIZJ = new C2356041H4l();
        LIZLLL = new RxJavaHooks$16();
    }

    public static Throwable LIZIZ(Throwable th) {
        RxJavaHooks$8 rxJavaHooks$8 = LJIIJ;
        if (rxJavaHooks$8 != null) {
            rxJavaHooks$8.call(th);
            return th;
        }
        return th;
    }

    public static C1H48 LIZJ(C1H48 c1h48) {
        RxJavaHooks$7 rxJavaHooks$7 = LJII;
        if (rxJavaHooks$7 != null) {
            rxJavaHooks$7.call(c1h48);
            return c1h48;
        }
        return c1h48;
    }

    public static void LIZ(Throwable th) {
        C1H4M c1h4m = LIZ;
        if (c1h4m != null) {
            try {
                c1h4m.call(th);
                return;
            } catch (Throwable th2) {
                PrintStream printStream = System.err;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The onError handler threw an Exception. It shouldn't. => ");
                sb.append(th2.getMessage());
                printStream.println(StringBuilderCache.release(sb));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
            }
        }
        Thread threadCurrentThread2 = ThreadMethodProxy.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
    }
}
