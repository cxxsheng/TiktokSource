package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053600dPn {
    public final long LIZ;
    public final Function0<Unit> LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final TransmitHandler LJ;
    public final RunnableC1053920dQJ LJFF;
    public int LJI;

    public final void LIZ() {
        if (this.LJI == 1) {
            this.LIZLLL += System.currentTimeMillis() - this.LIZJ;
            TransmitHandler transmitHandler = this.LJ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, this.LJFF);
            }
            this.LJI = 2;
        }
    }

    public final void LIZIZ() {
        int i = this.LJI;
        if (i != 3 && i != 1) {
            this.LIZJ = System.currentTimeMillis();
            TransmitHandler transmitHandler = this.LJ;
            if (transmitHandler != null) {
                transmitHandler.postDelayed(this.LJFF, this.LIZ - this.LIZLLL);
            }
            this.LJI = 1;
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0dQJ] */
    public C1053600dPn(long j, Function0<Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.LIZ = j;
        this.LIZIZ = callBack;
        this.LJFF = new Runnable() { // from class: X.0dQJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.invoke();
                this.a.LJI = 3;
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommentListTimerManager_<init>_handler");
        this.LJ = transmitHandler;
    }
}
