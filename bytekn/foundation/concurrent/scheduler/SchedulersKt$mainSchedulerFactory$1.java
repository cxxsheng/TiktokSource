package bytekn.foundation.concurrent.scheduler;

import X.C14QR;
import X.InterfaceC20349414d7;
import Y.ARunnableS377S0100000_41;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public /* synthetic */ class SchedulersKt$mainSchedulerFactory$1 extends FunctionReferenceImpl implements Function0<InterfaceC20349414d7> {
    public static final SchedulersKt$mainSchedulerFactory$1 INSTANCE = new SchedulersKt$mainSchedulerFactory$1();

    public SchedulersKt$mainSchedulerFactory$1() {
        super(0, SchedulersKt.class, "createMainScheduler", "createMainScheduler()Lbytekn/foundation/concurrent/scheduler/Scheduler;", 1);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final InterfaceC20349414d7 invoke() {
        C14QR<Lazy<InterfaceC20349414d7>> c14qr = SchedulersKt.LIZ;
        return new InterfaceC20349414d7() { // from class: X.14d5
            @Override // X.InterfaceC20349414d7
            public final InterfaceC20349314d6 LIZ() {
                return new InterfaceC20349314d6() { // from class: X.14d4
                    public volatile TransmitHandler LIZ;
                    public final Object LIZIZ;

                    {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "MainScheduler$ExecutorImpl_<init>_handler");
                        this.LIZ = transmitHandler;
                        this.LIZIZ = new Object();
                    }

                    @Override // X.InterfaceC20349314d6
                    public final void LIZ(long j, Function0<Unit> task) {
                        Intrinsics.checkNotNullParameter(task, "task");
                        if (this.LIZ != null) {
                            synchronized (this.LIZIZ) {
                                TransmitHandler transmitHandler = this.LIZ;
                                if (transmitHandler != null) {
                                    transmitHandler.postDelayed(new ARunnableS377S0100000_41(task, 12), j);
                                }
                            }
                        }
                    }
                };
            }
        };
    }
}
