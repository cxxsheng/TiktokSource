package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.023N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C023N {
    public static final List<C023O> LIZ = new ArrayList();

    public static C023O LIZ(long j, Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DelayHandler_runHandler_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        transmitHandler2.postDelayed(runnable, j);
        C023O c023o = new C023O(transmitHandler2, runnable);
        ((ArrayList) LIZ).add(c023o);
        return c023o;
    }
}
