package X;

import android.app.Activity;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gRO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169910gRO {
    public static final TransmitHandler LIZ;
    public static final Map<Integer, C1169800gRD> LIZIZ;
    public static final TransmitHandler LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "Tasks_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = new LinkedHashMap();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("TaskEngineOpThread", -2);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler2 = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler2, "Tasks_<clinit>_operationThread");
        LIZJ = transmitHandler2;
    }

    @JvmStatic
    public static final void LIZIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        LIZJ.post(runnable);
    }

    public static void LIZJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Map<Integer, C1169800gRD> map = LIZIZ;
        final C1169800gRD c1169800gRD = (C1169800gRD) ((LinkedHashMap) map).get(Integer.valueOf(activity.hashCode()));
        if (c1169800gRD != null) {
            map.remove(Integer.valueOf(activity.hashCode()));
            LIZ.post(new Runnable() { // from class: X.0gRS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Looper.myQueue().removeIdleHandler(c1169800gRD.LJI);
                }
            });
            final C1169860gRJ c1169860gRJ = c1169800gRD.LIZJ;
            c1169860gRJ.LIZ.post(new Runnable() { // from class: X.0gRN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c1169860gRJ.LIZIZ.LIZ();
                    c1169860gRJ.LIZJ.LIZ();
                    c1169860gRJ.LIZLLL.LIZ();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final C1169800gRD LIZ(final Activity activity) {
        int iHashCode;
        Map<Integer, C1169800gRD> map = LIZIZ;
        int iHashCode2 = 0;
        if (activity != 0) {
            iHashCode = activity.hashCode();
        } else {
            iHashCode = 0;
        }
        Integer numValueOf = Integer.valueOf(iHashCode);
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        C1169800gRD c1169800gRD = (C1169800gRD) linkedHashMap.get(numValueOf);
        if (c1169800gRD == null) {
            if (activity != 0 && (c1169800gRD = (C1169800gRD) linkedHashMap.get(0)) != null) {
                map.remove(0);
                map.put(Integer.valueOf(activity.hashCode()), c1169800gRD);
            } else {
                c1169800gRD = new C1169800gRD(LIZJ);
                if (activity != 0) {
                    iHashCode2 = activity.hashCode();
                }
                map.put(Integer.valueOf(iHashCode2), c1169800gRD);
            }
            c1169800gRD.LJ = activity;
            if (activity instanceof LifecycleOwner) {
                ((LifecycleOwner) activity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0gRP
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        TransmitHandler transmitHandler = C1169910gRO.LIZ;
                        C1169910gRO.LIZJ(activity);
                    }
                });
            }
        }
        return c1169800gRD;
    }
}
