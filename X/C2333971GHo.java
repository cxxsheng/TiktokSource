package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GHo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2333971GHo {
    public final Queue<C2333981GHp> LIZ = new LinkedList();
    public final TransmitHandler LIZIZ;
    public final Queue<C2333981GHp> LIZJ;

    public C2333971GHo() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RTSMessageLooper_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new LinkedList();
    }

    public final void LIZIZ() {
        while (!this.LIZJ.isEmpty()) {
            C2333981GHp c2333981GHp = (C2333981GHp) ((LinkedList) this.LIZJ).poll();
            if (c2333981GHp != null) {
                c2333981GHp.LIZ.invoke();
            }
        }
        LinkedList linkedList = new LinkedList(this.LIZ);
        long j = Long.MAX_VALUE;
        while (!linkedList.isEmpty()) {
            C2333981GHp c2333981GHp2 = (C2333981GHp) linkedList.poll();
            if (c2333981GHp2 != null) {
                if (c2333981GHp2.LIZIZ < SystemClock.uptimeMillis()) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    c2333981GHp2.LIZ.invoke();
                    while (!this.LIZJ.isEmpty()) {
                        C2333981GHp c2333981GHp3 = (C2333981GHp) ((LinkedList) this.LIZJ).poll();
                        if (c2333981GHp3 != null) {
                            c2333981GHp3.LIZ.invoke();
                        }
                    }
                    if (c2333981GHp2.LIZLLL && ((LinkedList) this.LIZ).contains(c2333981GHp2)) {
                        long j2 = jUptimeMillis + c2333981GHp2.LIZJ;
                        c2333981GHp2.LIZIZ = j2;
                        if (j > j2) {
                            j = j2;
                        }
                        ((LinkedList) this.LIZ).remove(c2333981GHp2);
                        ((LinkedList) this.LIZ).add(c2333981GHp2);
                    } else {
                        ((LinkedList) this.LIZ).remove(c2333981GHp2);
                    }
                } else {
                    long j3 = c2333981GHp2.LIZIZ;
                    if (j > j3) {
                        j = j3;
                    }
                }
            }
        }
        if (j != Long.MAX_VALUE) {
            this.LIZIZ.postAtTime(new Runnable() { // from class: X.1GHr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ();
                }
            }, j);
        }
    }

    public final C2333981GHp LIZ(long j, boolean z, Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final C2333981GHp c2333981GHp = new C2333981GHp(action, this, j, z);
        ((LinkedList) this.LIZ).add(c2333981GHp);
        this.LIZIZ.postDelayed(new Runnable() { // from class: X.1GHn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c2333981GHp.LJ.LIZIZ();
            }
        }, j);
        return c2333981GHp;
    }
}
