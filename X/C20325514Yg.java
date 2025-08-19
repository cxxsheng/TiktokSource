package X;

import android.os.Handler;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.common.executor.MainQueue$mainDispatcher$2;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.14Yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20325514Yg {
    public static final /* synthetic */ KProperty[] LJFF;
    public boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MainQueue$mainDispatcher$2) new Function0<Handler>() { // from class: com.bytedance.android.ec.yata.common.executor.MainQueue$mainDispatcher$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MainQueue$mainDispatcher$2_invoke");
            return transmitHandler;
        }
    });
    public final List<AbstractC20326314Yo> LIZJ = new ArrayList();
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final RunnableC20325714Yi LJ = new RunnableC20325714Yi(this);

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C20325514Yg.class), "mainDispatcher", "getMainDispatcher()Landroid/os/Handler;");
        Reflection.property1(propertyReference1Impl);
        LJFF = new KProperty[]{propertyReference1Impl};
    }

    public final void LIZ() {
        Runnable runnable = new Runnable() { // from class: X.14Yh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJ.run();
                synchronized (this.a.LIZJ) {
                    if (((ArrayList) this.a.LIZJ).isEmpty()) {
                        return;
                    }
                    this.a.LIZ();
                }
            }
        };
        if (this.LIZLLL.get()) {
            return;
        }
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkExpressionValueIsNotNull(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "Looper.getMainLooper()");
        if (threadCurrentThread == ThreadMethodProxy.getLooperThread(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper)) {
            runnable.run();
            return;
        }
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LJFF;
        ((Handler) lazy.getValue()).post(runnable);
    }
}
