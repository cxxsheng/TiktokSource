package X;

import android.os.SystemClock;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.toutiao.proxyserver.CancelException;
import com.toutiao.proxyserver.Proxy;
import com.toutiao.proxyserver.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.13lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractRunnableC20146413lT implements Runnable {
    public CallbackRunnable _d_p;
    public volatile AbstractC20141513kg a;
    public final C19842712da b;
    public volatile List<C20146213lR> e;
    public volatile C20146513lU f;
    public volatile String g;
    public volatile String h;
    public volatile Request i;
    public volatile C20145513lK j;
    public final AtomicInteger c = new AtomicInteger();
    public final AtomicLong d = new AtomicLong();
    public final AtomicLong l = new AtomicLong(0);

    /* renamed from: m, reason: collision with root package name */
    public final AtomicLong f4111m = new AtomicLong(0);
    public final AtomicInteger n = new AtomicInteger(0);
    public int o = -1;
    public volatile int k = 0;

    public final void LIZ() {
        if (this.n.get() == 1) {
            throw new CancelException();
        }
    }

    public final int LIZJ() {
        if (this.i != null) {
            return this.i.LIZJ.LIZ;
        }
        return 0;
    }

    public final void LJIIIIZZ() {
        this.l.getAndAdd(SystemClock.elapsedRealtime() - this.f4111m.get());
    }

    public final void LJI(final String str) {
        final InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
        if (interfaceC20059713Ua != null) {
            C20146313lS.LJIIIIZZ(new Runnable(interfaceC20059713Ua, str) { // from class: X.13kp
                public CallbackRunnable _d_p;
                public final /* synthetic */ InterfaceC20059713Ua a;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC20059713Ua interfaceC20059713Ua2 = this.a;
                    this.b.LIZJ();
                    ((C13UT) interfaceC20059713Ua2).LIZIZ(this.b.c.get(), this.b.l.get(), 0L);
                }
            });
        }
    }

    public AbstractRunnableC20146413lT(AbstractC20141513kg abstractC20141513kg, C19842712da c19842712da) {
        this.a = abstractC20141513kg;
        this.b = c19842712da;
    }

    public final void LJ(final int i, final int i2) {
        final InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
        if (interfaceC20059713Ua != null && i > 0 && i2 >= 0) {
            int i3 = Proxy.LJJIFFI;
            final int iLIZJ = LIZJ();
            if (i3 == 1 || (i3 == 2 && iLIZJ == 1)) {
                int i4 = (int) ((i2 / i) * 100.0f);
                if (i4 > 100) {
                    i4 = 100;
                }
                synchronized (this) {
                    int i5 = this.o;
                    int i6 = Proxy.LJIILL + i5;
                    if (((i6 <= 100 && i4 > i6) || i4 == 100) && i5 != 100) {
                        this.o = i4;
                        C20146313lS.LJIIIIZZ(new Runnable(interfaceC20059713Ua, iLIZJ, i, i2) { // from class: X.13kj
                            public CallbackRunnable _d_p;
                            public final /* synthetic */ InterfaceC20059713Ua a;
                            public final /* synthetic */ int b;
                            public final /* synthetic */ int c;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC20059713Ua interfaceC20059713Ua2 = this.a;
                                C13UT c13ut = (C13UT) interfaceC20059713Ua2;
                                c13ut.LIZ(this.b, this.c, this.d.g);
                            }

                            {
                                this.b = i;
                                this.c = i2;
                            }
                        });
                    }
                }
            }
        }
    }

    public static void LJFF(final int i, final String str, final String str2) {
        C20146313lS.LJII(new Runnable() { // from class: X.13VF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C13VI c13vi;
                if (Proxy.LJFF != null) {
                    InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
                    String str3 = str;
                    int i2 = i;
                    String str4 = str2;
                    C13UT c13ut = (C13UT) interfaceC20059713Ua;
                    c13ut.getClass();
                    C20059413Tx.LIZIZ().isDebug();
                    WeakReference<C13VI> weakReference = c13ut.LIZ.LJIIL;
                    if (weakReference != null && (c13vi = weakReference.get()) != null) {
                        c13vi.LIZ(i2, str3, str4);
                    }
                }
            }
        });
    }

    public final void LIZLLL(int i, int i2, Exception exc) {
        C20146513lU c20146513lU;
        if (i == 1 && (c20146513lU = this.f) != null) {
            String strLIZJ = c20146513lU.LIZJ(exc);
            if (Proxy.LJIIIZ != null) {
                Proxy.LJIIIZ.LIZIZ(i2, strLIZJ, exc);
            }
        }
    }

    public final void LJII(int i, String str, Throwable th) {
        C20146513lU c20146513lU = this.f;
        if (c20146513lU != null && !c20146513lU.LJI) {
            c20146513lU.LJI = true;
            try {
                C20146713lW c20146713lW = c20146513lU.LIZLLL;
                if (c20146713lW != null) {
                    if (c20146713lW.d != null && Proxy.LJIIL) {
                        c20146513lU.LIZIZ(i, str, th);
                    }
                    if (c20146513lU.LIZLLL.e != null) {
                        c20146513lU.LIZ(i, th);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:161:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20146713lW LIZIZ(int r22, int r23, java.lang.String r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 1563
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractRunnableC20146413lT.LIZIZ(int, int, java.lang.String, java.lang.String):X.13lW");
    }
}
