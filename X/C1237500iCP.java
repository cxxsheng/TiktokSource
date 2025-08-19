package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0iCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237500iCP implements InterfaceC1248040iTP {
    public static InterfaceC1237510iCQ LIZJ;
    public static final C1237500iCP LIZLLL = new C1237500iCP();
    public static final ConcurrentLinkedQueue<C1234580i7h> LIZ = new ConcurrentLinkedQueue<>();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static boolean LIZIZ() {
        InterfaceC1237510iCQ interfaceC1237510iCQ = LIZJ;
        if (interfaceC1237510iCQ != null && interfaceC1237510iCQ.LIZIZ()) {
            return true;
        }
        return false;
    }

    public static void LIZJ(C1237500iCP c1237500iCP) {
        c1237500iCP.getClass();
        if ((!LIZ.isEmpty()) && !LIZIZ.getAndSet(true)) {
            HandlerThreadC435700Gw1.LJ().post(new Runnable() { // from class: X.0iCO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    while (true) {
                        ConcurrentLinkedQueue<C1234580i7h> concurrentLinkedQueue = C1237500iCP.LIZ;
                        if (!concurrentLinkedQueue.isEmpty()) {
                            C1234580i7h c1234580i7hPoll = concurrentLinkedQueue.poll();
                            if (c1234580i7hPoll != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append('(');
                                sb.append(C284850AzI.LIZ(c1234580i7hPoll.LJ));
                                sb.append(") ");
                                String strRelease = StringBuilderCache.release(sb);
                                if (!StringsKt__StringsJVMKt.startsWith$default(c1234580i7hPoll.LIZIZ, strRelease, false, 2, null)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(strRelease);
                                    sb2.append(c1234580i7hPoll.LIZIZ);
                                    c1234580i7hPoll.LIZIZ = StringBuilderCache.release(sb2);
                                }
                                int i = c1234580i7hPoll.LIZJ;
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            if (i != 4) {
                                                InterfaceC1237510iCQ interfaceC1237510iCQ = C1237500iCP.LIZJ;
                                                if (interfaceC1237510iCQ != null) {
                                                    interfaceC1237510iCQ.v(c1234580i7hPoll.LIZ, c1234580i7hPoll.LIZIZ, c1234580i7hPoll.LIZLLL);
                                                }
                                            } else {
                                                InterfaceC1237510iCQ interfaceC1237510iCQ2 = C1237500iCP.LIZJ;
                                                if (interfaceC1237510iCQ2 != null) {
                                                    interfaceC1237510iCQ2.e(c1234580i7hPoll.LIZ, c1234580i7hPoll.LIZIZ, c1234580i7hPoll.LIZLLL);
                                                }
                                            }
                                        } else {
                                            InterfaceC1237510iCQ interfaceC1237510iCQ3 = C1237500iCP.LIZJ;
                                            if (interfaceC1237510iCQ3 != null) {
                                                interfaceC1237510iCQ3.w(c1234580i7hPoll.LIZ, c1234580i7hPoll.LIZIZ, c1234580i7hPoll.LIZLLL);
                                            }
                                        }
                                    } else {
                                        InterfaceC1237510iCQ interfaceC1237510iCQ4 = C1237500iCP.LIZJ;
                                        if (interfaceC1237510iCQ4 != null) {
                                            interfaceC1237510iCQ4.i(c1234580i7hPoll.LIZ, c1234580i7hPoll.LIZIZ, c1234580i7hPoll.LIZLLL);
                                        }
                                    }
                                } else {
                                    InterfaceC1237510iCQ interfaceC1237510iCQ5 = C1237500iCP.LIZJ;
                                    if (interfaceC1237510iCQ5 != null) {
                                        interfaceC1237510iCQ5.d(c1234580i7hPoll.LIZ, c1234580i7hPoll.LIZIZ, c1234580i7hPoll.LIZLLL);
                                    }
                                }
                            }
                        } else {
                            return;
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC1248040iTP
    public final void d(String str, String str2, Throwable th) {
        if (!LIZIZ()) {
            LIZ(1, str, str2, th);
            return;
        }
        LIZJ(this);
        InterfaceC1237510iCQ interfaceC1237510iCQ = LIZJ;
        if (interfaceC1237510iCQ == null) {
            return;
        }
        interfaceC1237510iCQ.d(str, str2, th);
    }

    @Override // X.InterfaceC1248040iTP
    public final void e(String str, String str2, Throwable th) {
        if (!LIZIZ()) {
            LIZ(4, str, str2, th);
            return;
        }
        LIZJ(this);
        InterfaceC1237510iCQ interfaceC1237510iCQ = LIZJ;
        if (interfaceC1237510iCQ == null) {
            return;
        }
        interfaceC1237510iCQ.e(str, str2, th);
    }

    @Override // X.InterfaceC1248040iTP
    public final void i(String str, String str2, Throwable th) {
        if (!LIZIZ()) {
            LIZ(2, str, str2, th);
            return;
        }
        LIZJ(this);
        InterfaceC1237510iCQ interfaceC1237510iCQ = LIZJ;
        if (interfaceC1237510iCQ == null) {
            return;
        }
        interfaceC1237510iCQ.i(str, str2, th);
    }

    @Override // X.InterfaceC1248040iTP
    public final void w(String str, String str2, Throwable th) {
        if (!LIZIZ()) {
            LIZ(3, str, str2, th);
            return;
        }
        LIZJ(this);
        InterfaceC1237510iCQ interfaceC1237510iCQ = LIZJ;
        if (interfaceC1237510iCQ == null) {
            return;
        }
        interfaceC1237510iCQ.w(str, str2, th);
    }

    public static void LIZ(int i, String str, String str2, Throwable th) {
        C1234580i7h c1234580i7h = new C1234580i7h(str, str2, i, th);
        ConcurrentLinkedQueue<C1234580i7h> concurrentLinkedQueue = LIZ;
        if (concurrentLinkedQueue.size() > 1000) {
            concurrentLinkedQueue.poll();
        }
        concurrentLinkedQueue.offer(c1234580i7h);
    }
}
