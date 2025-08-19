package X;

import android.os.Looper;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2MsgHandleOptExperiment;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2MsgOptExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h8i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196770h8i<T> {
    public static final TransmitHandler LJFF;
    public static final HandlerC1196810h8m LJI;
    public volatile boolean LIZJ;
    public T LJ;
    public final CopyOnWriteArrayList<Observer<T>> LIZ = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<Runnable> LIZIZ = new CopyOnWriteArrayList<>();
    public final String LIZLLL = "ModuleLiveData";

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ModuleLiveData_<clinit>_mainHandler");
        LJFF = transmitHandler;
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
        HandlerC1196810h8m handlerC1196810h8m = new HandlerC1196810h8m(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
        QmiHandler.setName2(handlerC1196810h8m, "ModuleLiveData_<clinit>_priorityHandler");
        LJI = handlerC1196810h8m;
    }

    public final void LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postLeftValue, isEnable: ");
        sb.append(Chunk2MsgHandleOptExperiment.LIZ());
        sb.append(", isPosting: ");
        sb.append(this.LIZJ);
        Log.d("yh_test", StringBuilderCache.release(sb));
        if (!Chunk2MsgHandleOptExperiment.LIZ()) {
            Log.d("yh_test", "postLeftValue, return");
        } else {
            LJFF();
        }
    }

    public final synchronized void LJFF() {
        if (this.LIZJ) {
            Log.d("yh_test", "isPosting, return");
            return;
        }
        Log.d("yh_test", "postValueCycle");
        this.LIZJ = true;
        while (!this.LIZIZ.isEmpty()) {
            Runnable runnableRemove = this.LIZIZ.remove(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("post runnable, ");
            sb.append(runnableRemove);
            Log.d("yh_test", StringBuilderCache.release(sb));
            LJFF.post(runnableRemove);
        }
        this.LIZJ = false;
    }

    public final void LJIIIIZZ(T t2) {
        this.LJ = t2;
        Iterator<Observer<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().onChanged(t2);
        }
    }

    public static void LJ(C1196770h8i c1196770h8i, Object obj) {
        AFLambdaS324S0000000_26 callback = AFLambdaS324S0000000_26.get$arr$(237);
        c1196770h8i.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJFF.post(new RunnableC1196790h8k(c1196770h8i, obj, callback));
    }

    public final void LIZ(LifecycleOwner lifecycleOwner, Observer<T> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.add(new C884620YgL(lifecycleOwner, observer, this));
        T t2 = this.LJ;
        if (t2 != null) {
            Intrinsics.checkNotNull(t2);
            observer.onChanged(t2);
        }
    }

    public final void LJII(LifecycleOwner lifecycleOwner, InterfaceC1196780h8j observer) {
        InterfaceC1196780h8j interfaceC1196780h8j;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator<Observer<T>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            Observer<T> next = it.next();
            Observer<T> observerQP0 = null;
            if ((next instanceof InterfaceC1196780h8j) && (interfaceC1196780h8j = (InterfaceC1196780h8j) next) != null) {
                observerQP0 = interfaceC1196780h8j.QP0();
            }
            if (Intrinsics.areEqual(observerQP0, observer)) {
                lifecycleOwner.getLifecycle().removeObserver((LifecycleObserver) next);
                this.LIZ.remove(next);
                return;
            }
        }
    }

    public final void LIZJ(final Object obj, final Function0 callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!Chunk2MsgHandleOptExperiment.LIZ()) {
            LJFF.post(new RunnableC1196790h8k(this, obj, callback));
            return;
        }
        Runnable runnable = new Runnable(this) { // from class: X.0h0G
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1196770h8i<Object> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ(obj);
                callback.invoke();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("execute new runnable, ");
                sb.append(obj);
                Log.d("yh_test", StringBuilderCache.release(sb));
            }
        };
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postNow: ");
        sb.append(z);
        sb.append(", isPosting: ");
        sb.append(this.LIZJ);
        sb.append(", runnable: ");
        sb.append(runnable);
        Log.d("yh_test", StringBuilderCache.release(sb));
        if (Chunk2MsgHandleOptExperiment.LIZ()) {
            synchronized (this) {
                this.LIZIZ.add(runnable);
            }
        } else {
            this.LIZIZ.add(runnable);
        }
        if (z) {
            LJFF();
        }
    }

    public static void LJI(final C1196770h8i c1196770h8i, final Object obj, final Function0 callback, int i) {
        boolean zBooleanValue;
        if ((i & 2) != 0) {
            zBooleanValue = ((Boolean) Chunk2MsgOptExperiment.LIZ.getValue()).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if ((i & 4) != 0) {
            callback = AFLambdaS324S0000000_26.get$arr$(239);
        }
        c1196770h8i.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!zBooleanValue) {
            Log.d(c1196770h8i.LIZLLL, "postValue");
            LJFF.post(new RunnableC1196790h8k(c1196770h8i, obj, callback));
            return;
        }
        Log.d(c1196770h8i.LIZLLL, "postValueWithPriority");
        HandlerC1196810h8m handlerC1196810h8m = LJI;
        Runnable runnable = new Runnable(c1196770h8i) { // from class: X.0h0O
            public CallbackRunnable _d_p;
            public final /* synthetic */ C1196770h8i<Object> a;

            {
                this.a = c1196770h8i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIIZZ(obj);
                callback.invoke();
                Log.d("yh_test", "callback invoke");
            }
        };
        handlerC1196810h8m.getClass();
        synchronized (handlerC1196810h8m) {
            if (handlerC1196810h8m.r) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isFirstRun, post ");
                sb.append(System.identityHashCode(runnable));
                CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb));
                handlerC1196810h8m.r = false;
                ((ArrayList) handlerC1196810h8m.s).add(runnable);
                handlerC1196810h8m.post(runnable);
            } else if (((ArrayList) handlerC1196810h8m.s).isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("pendingTaskList is empty, postAtFrontOfQueue ");
                sb2.append(System.identityHashCode(runnable));
                CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb2));
                ((ArrayList) handlerC1196810h8m.s).add(runnable);
                QmiHandler.postAtFrontOfQueue2(handlerC1196810h8m, runnable);
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("pendingTaskList is not empty, enqueue task ");
                sb3.append(System.identityHashCode(runnable));
                CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb3));
                ((ArrayList) handlerC1196810h8m.s).add(runnable);
            }
        }
    }
}
