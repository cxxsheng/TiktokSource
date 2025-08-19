package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouterTimeoutSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564600qhz {
    public final Runnable LIZ;
    public final long LIZIZ;
    public final Handler LIZJ;
    public int LIZLLL;
    public final Function0<Unit> LJ;

    public C1564600qhz(RunnableC1564990qic onTimeout) {
        long jIntValue = ((Number) AdRouterTimeoutSettings.LIZ.getValue()).intValue();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdRouterParams$Watchdog_<init>");
        Intrinsics.checkNotNullParameter(onTimeout, "onTimeout");
        this.LIZ = onTimeout;
        this.LIZIZ = jIntValue;
        this.LIZJ = transmitHandler;
        this.LJ = new ALambdaS862S0100000_31(this, 344);
    }
}
