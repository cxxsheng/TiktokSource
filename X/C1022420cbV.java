package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.struct.RSState;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022420cbV {
    public static final C1022420cbV LIZ = new C1022420cbV();
    public static final AtomicReference<RSState> LIZIZ = new AtomicReference<>(RSState.IDLE);
    public static final List<C1022440cbX> LIZJ = new ArrayList();
    public static final TransmitHandler LIZLLL;
    public static final RunnableC1022430cbW LJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RSManager_<clinit>_timeoutHandler");
        LIZLLL = transmitHandler;
        LJ = RunnableC1022430cbW.a;
    }

    public final boolean LIZ(RSState state, String str, Map<String, String> extra) {
        String str2 = str;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(extra, "extra");
        synchronized (this) {
            try {
                AtomicReference<RSState> atomicReference = LIZIZ;
                RSState rSState = atomicReference.get();
                RSState rSState2 = RSState.IDLE;
                if (rSState == rSState2 && state.ordinal() - rSState2.ordinal() > 1) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (str2 == null) {
                    str2 = "no_message";
                }
                ((ArrayList) LIZJ).add(new C1022440cbX(state, jCurrentTimeMillis, str2, extra));
                atomicReference.set(state);
                TransmitHandler transmitHandler = LIZLLL;
                RunnableC1022430cbW runnableC1022430cbW = LJ;
                QmiHandler.removeCallbacks2(transmitHandler, runnableC1022430cbW);
                transmitHandler.postDelayed(runnableC1022430cbW, PageSessionHandleDelay.DEFAULT);
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.ha.sub1.ut.RSManager", "rec", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
    }
}
