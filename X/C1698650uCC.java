package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ToolsExtKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.playlet.schedule.PlayletScheduleTimeOutExp;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uCC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1698650uCC {
    public final Activity LIZ;
    public final CopyOnWriteArrayList<AbstractC1698700uCH> LIZIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<AbstractC1698700uCH> LIZJ = new CopyOnWriteArrayList<>();
    public final TransmitHandler LIZLLL;
    public final long LJ;
    public boolean LJFF;
    public final RunnableC1698660uCD LJI;

    public final void LIZJ() {
        this.LIZIZ.clear();
        this.LIZJ.clear();
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LJI);
        this.LJFF = false;
    }

    public final void LIZIZ() {
        if (this.LJFF) {
            return;
        }
        this.LJFF = true;
        Activity activity = this.LIZ;
        if (activity != null && !activity.isFinishing()) {
            ToolsExtKt.runInUIThread(new ALambdaS864S0100000_33(this, 972));
            QExecutor.INSTANCE.LIZIZ().post(new RunnableC1698670uCE(this));
        }
        QmiHandler.removeCallbacks2(this.LIZLLL, this.LJI);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0uCD] */
    public C1698650uCC(FragmentActivity fragmentActivity) {
        this.LIZ = fragmentActivity;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PlayletPageSchedule_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = ((Number) PlayletScheduleTimeOutExp.LIZ.getValue()).intValue() * 1000;
        this.LJI = new Runnable() { // from class: X.0uCD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1698650uCC c1698650uCC = this.a;
                c1698650uCC.LJFF = true;
                ToolsExtKt.runInUIThread(new ALambdaS864S0100000_33(c1698650uCC, 972));
                QExecutor.INSTANCE.LIZIZ().post(new RunnableC1698670uCE(c1698650uCC));
            }
        };
    }

    public final void LIZ(final Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        AbstractC1698690uCG abstractC1698690uCG = new AbstractC1698690uCG() { // from class: X.0uCF
            @Override // X.AbstractC1698700uCH
            public final void LIZ() {
                runnable.run();
            }
        };
        if (this.LJFF) {
            if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                abstractC1698690uCG.LIZ();
                return;
            } else {
                ToolsExtKt.runInUIThread(new ALambdaS864S0100000_33(abstractC1698690uCG, 971));
                return;
            }
        }
        this.LIZIZ.add(abstractC1698690uCG);
    }
}
