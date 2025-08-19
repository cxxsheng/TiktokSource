package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "单图的完播埋点耦合过深")
/* renamed from: X.0t7C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657110t7C implements InterfaceC1657270t7S {
    public long LIZ;
    public final Function1<? super Long, Unit> LIZIZ;
    public final Runnable LIZJ;
    public final Handler LIZLLL;
    public boolean LJ;

    public C1657110t7C() {
        throw null;
    }

    public C1657110t7C(Function1 logPhotosPlayFinishEvent, RunnableC1657160t7H reportRunnable) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedPhotosPlayFinishEventContext_<init>");
        Intrinsics.checkNotNullParameter(logPhotosPlayFinishEvent, "logPhotosPlayFinishEvent");
        Intrinsics.checkNotNullParameter(reportRunnable, "reportRunnable");
        this.LIZ = Long.MAX_VALUE;
        this.LIZIZ = logPhotosPlayFinishEvent;
        this.LIZJ = reportRunnable;
        this.LIZLLL = transmitHandler;
        this.LJ = false;
    }
}
