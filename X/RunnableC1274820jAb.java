package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.stacktrace.JavaStack;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.perfcollector.ScalpelBinderPerfCollector;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jAb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class RunnableC1274820jAb implements Runnable {
    public CallbackRunnable _d_p;
    public volatile boolean a = true;
    public C1274840jAd b;
    public C1274840jAd c;
    public C1274830jAc d;
    public Long e;
    public Long f;
    public volatile boolean g;
    public final /* synthetic */ C1274810jAa h;

    @Override // java.lang.Runnable
    public final void run() {
        C1274840jAd c1274840jAd;
        boolean z;
        try {
            c1274840jAd = null;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.sca8.big3.big4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                this.g = false;
                if (!this.g) {
                    return;
                }
            } finally {
                if (this.g) {
                    C1274810jAa c1274810jAa = this.h;
                    c1274810jAa.LIZ.postDelayed(this, c1274810jAa.LIZIZ);
                }
            }
        }
        try {
            long[] jArrLIZ = JavaStack.LIZ(this.h.LIZJ);
            if (jArrLIZ != null && jArrLIZ.length != 0) {
                if (this.a) {
                    this.a = false;
                    C1274830jAc c1274830jAc = this.d;
                    boolean z2 = true;
                    if (c1274830jAc != null && c1274830jAc.LIZ.size() < this.h.LJ) {
                        this.d.LIZ();
                    } else {
                        if (this.b == null) {
                            C1274840jAd c1274840jAd2 = new C1274840jAd();
                            this.b = c1274840jAd2;
                            c1274840jAd2.LIZ = true;
                        }
                        C1274840jAd c1274840jAd3 = this.b;
                        if (c1274840jAd3.LIZJ == 1) {
                            C1274840jAd c1274840jAd4 = this.c;
                            if (c1274840jAd4 != null && !c1274840jAd4.LIZ) {
                                c1274840jAd = this.c;
                            }
                            this.b = c1274840jAd;
                            this.c = c1274840jAd3;
                            LIZ(c1274840jAd3);
                            if (this.b == null) {
                                this.b = new C1274840jAd();
                            }
                            this.b.LIZ = true;
                        }
                        C1274840jAd c1274840jAd5 = this.b;
                        C1274830jAc[] c1274830jAcArr = c1274840jAd5.LIZIZ;
                        int i = c1274840jAd5.LIZJ;
                        C1274830jAc c1274830jAc2 = c1274830jAcArr[i];
                        c1274840jAd5.LIZJ = i + 1;
                        this.d = c1274830jAc2;
                    }
                    this.d.LJFF = this.f.longValue();
                    this.d.LJII = C1281840jLv.LIZ(this.f.longValue());
                    C1273370j8G.LIZ.getClass();
                    C1273400j8J c1273400j8JLIZ = C1273370j8G.LIZ();
                    C1274830jAc c1274830jAc3 = this.d;
                    C1273380j8H c1273380j8H = C1273370j8G.LJ;
                    if (c1273380j8H == null || c1273380j8H.a != 0) {
                        z2 = false;
                    }
                    c1274830jAc3.LJIIJ = z2;
                    if (c1273400j8JLIZ != null) {
                        c1274830jAc3.LJIIIZ = c1273400j8JLIZ.LIZIZ();
                    }
                }
                if (this.d.LIZ.size() == this.h.LJ - 2) {
                    ScalpelBinderPerfCollector scalpelBinderPerfCollector = ScalpelBinderPerfCollector.LIZIZ;
                    InterfaceC1260660inl interfaceC1260660inl = new InterfaceC1260660inl() { // from class: X.0jAe
                        @Override // X.InterfaceC1260660inl
                        public final void onRefreshEnd() {
                        }
                    };
                    scalpelBinderPerfCollector.getClass();
                    ScalpelBinderPerfCollector.LJII(interfaceC1260660inl);
                }
                this.d.LIZ.add(jArrLIZ);
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1274830jAc c1274830jAc4 = this.d;
                c1274830jAc4.LJIIJJI.add(Long.valueOf(C1281840jLv.LIZ(jCurrentTimeMillis)));
                c1274830jAc4.LJIIL.add(Long.valueOf(jCurrentTimeMillis));
                if (!z) {
                    return;
                }
                return;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.sca8.big3.big4", "gmetsta4tra1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (this.g) {
            C1274810jAa c1274810jAa2 = this.h;
            c1274810jAa2.LIZ.postDelayed(this, c1274810jAa2.LIZIZ);
        }
    }

    public RunnableC1274820jAb(C1274810jAa c1274810jAa) {
        this.h = c1274810jAa;
    }

    public final void LIZ(C1274840jAd c1274840jAd) {
        int length;
        int iIntValue;
        this.h.LJI = SystemClock.uptimeMillis();
        try {
            C024G c024g = new C024G();
            Intrinsics.checkNotNull(c1274840jAd);
            C1274830jAc[] c1274830jAcArr = c1274840jAd.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(c1274830jAcArr, "bigJank!!.bigJankInfos");
            int length2 = c1274830jAcArr.length;
            int i = 0;
            while (i < length2) {
                C1274830jAc c1274830jAc = c1274830jAcArr[i];
                i++;
                Iterator<long[]> it = c1274830jAc.LIZ.iterator();
                while (it.hasNext()) {
                    long[] next = it.next();
                    if (next != null && next.length != 0 && next.length - 1 >= 0) {
                        while (true) {
                            int i2 = length - 1;
                            long j = next[length];
                            Integer num = c024g.LIZ.get(Long.valueOf(j));
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                c024g.LIZ.put(Long.valueOf(j), Integer.valueOf(c024g.LIZIZ));
                                iIntValue = c024g.LIZIZ;
                                c024g.LIZIZ = iIntValue + 1;
                            }
                            next[length] = iIntValue;
                            if (i2 >= 0) {
                                length = i2;
                            }
                        }
                    }
                }
            }
            C1274890jAi.LIZIZ(c1274840jAd, c024g.LIZ(), SAppContext.LIZ.LIZLLL());
            for (C1274830jAc c1274830jAc2 : c1274840jAd.LIZIZ) {
                if (c1274830jAc2 != null) {
                    c1274830jAc2.LIZ();
                }
            }
            c1274840jAd.LIZJ = 0;
            c1274840jAd.LIZ = false;
        } catch (Throwable th) {
            Intrinsics.checkNotNull(c1274840jAd);
            for (C1274830jAc c1274830jAc3 : c1274840jAd.LIZIZ) {
                if (c1274830jAc3 != null) {
                    c1274830jAc3.LIZ();
                }
            }
            c1274840jAd.LIZJ = 0;
            c1274840jAd.LIZ = false;
            throw th;
        }
    }
}
