package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ikd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258720ikd {
    public static final RunnableC1258730ike LIZ = RunnableC1258730ike.a;
    public static final PthreadHandlerThreadV2 LIZIZ;
    public static TransmitHandler LIZJ;

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("anr-uploader");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        LIZIZ = pthreadHandlerThreadV2;
    }

    public static Handler LIZ() {
        if (LIZJ == null) {
            TransmitHandler transmitHandler = new TransmitHandler(LIZIZ.getLooper());
            QmiHandler.setName2(transmitHandler, "ANRTraceReport_getHandler_handler");
            LIZJ = transmitHandler;
        }
        TransmitHandler transmitHandler2 = LIZJ;
        Intrinsics.checkNotNull(transmitHandler2);
        return transmitHandler2;
    }

    public static void LIZIZ(long j, long j2, long j3) {
        QmiHandler.removeCallbacks2(LIZ(), LIZ);
        try {
            String strLIZ = C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
            Keva repo = Keva.getRepo("jarvis.anr");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(strLIZ);
            repo.storeString("jarvis.anr.crash.build", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.ja.anr3", "sabutiwhcra", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        C1258740ikf c1258740ikf = C1258740ikf.j;
        c1258740ikf.g = j;
        c1258740ikf.h = j2;
        c1258740ikf.i = j3;
        c1258740ikf.LIZ();
    }
}
