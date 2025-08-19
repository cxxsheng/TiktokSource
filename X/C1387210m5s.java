package X;

import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387210m5s {
    public final LifecycleOwner LIZ;
    public final long LIZIZ;
    public final TransmitHandler LIZJ;
    public final RunnableC1387240m5v LIZLLL;
    public final AtomicBoolean LJ;
    public C0SZ2 LJFF;

    public final void LIZ() {
        this.LJ.set(false);
        QmiHandler.removeCallbacks2(this.LIZJ, this.LIZLLL);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0m5v] */
    public C1387210m5s(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LIZIZ = 16L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CustomTimer_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new Runnable() { // from class: X.0m5v
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1387210m5s c1387210m5s = this.a;
                c1387210m5s.LIZJ.postDelayed(this, c1387210m5s.LIZIZ);
                C0SZ2 c0sz2 = this.a.LJFF;
                if (c0sz2 != null) {
                    c0sz2.LIZ();
                }
            }
        };
        this.LJ = new AtomicBoolean(false);
        C620802Nn.LIZ(new ALambdaS860S0100000_29(this, 256));
    }
}
