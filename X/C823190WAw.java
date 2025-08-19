package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0WAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823190WAw implements C0WCE {
    public final TransmitHandler LIZ;

    @Override // X.C0WCE
    public final void destroy() {
    }

    @Override // X.C0WCE
    public final void prepare() {
    }

    public C823190WAw() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BridgeScheduleStrategy$UIThreadStrategy_<init>_handler");
        this.LIZ = transmitHandler;
    }

    @Override // X.C0WCE
    public final void LIZ(final String str, final Function0<Unit> function0) {
        this.LIZ.post(new Runnable() { // from class: X.0WAh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" run on ui thread");
                C1160410gC4.LIZJ("BridgeThreadStrategy", StringBuilderCache.release(sb));
            }
        });
    }
}
