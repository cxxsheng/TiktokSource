package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Asn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280820Asn {
    public final long LIZ;
    public final Function0<Unit> LIZIZ;
    public final TransmitHandler LIZJ;
    public final RunnableC280830Aso LIZLLL;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Aso] */
    public C280820Asn(Function0 onTick) {
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        this.LIZ = 1000L;
        this.LIZIZ = onTick;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveLiteTicker_<init>_handler");
        this.LIZJ = transmitHandler;
        this.LIZLLL = new Runnable() { // from class: X.0Aso
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZIZ.invoke();
                C280820Asn c280820Asn = this.a;
                c280820Asn.LIZJ.postDelayed(this, c280820Asn.LIZ);
            }
        };
    }
}
