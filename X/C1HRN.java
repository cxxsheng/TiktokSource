package X;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.Handler;
import android.util.SparseIntArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.sensor.SensorEntry;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HRN, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HRN implements C0RO5, ByteXGenericLifecycleObserver {
    public final Context a;
    public final Handler b;
    public boolean c;
    public final SensorManager d;
    public final SparseIntArray e;
    public final List<C1HRC> f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            unRegister();
        }
    }

    @Override // X.C0RO5
    public void register() {
        this.c = true;
    }

    @Override // X.C0RO5
    public final boolean CT() {
        return this.c;
    }

    @Override // X.C0RO5
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void unRegister() {
        this.c = false;
        Iterator it = ((CopyOnWriteArrayList) this.f).iterator();
        while (it.hasNext()) {
            C1HRC c1hrc = (C1HRC) it.next();
            SensorEntry.Companion companion = SensorEntry.Companion;
            SensorManager sensorManager = this.d;
            C696210RCm c696210RCm = C696210RCm.LIZ;
            companion.unregisterListener(sensorManager, c1hrc, (Cert) null);
        }
    }

    public final void LIZ(C1HRC baseSenorListener) {
        Intrinsics.checkNotNullParameter(baseSenorListener, "baseSenorListener");
        ((CopyOnWriteArrayList) this.f).add(baseSenorListener);
    }

    @Override // X.C0RO5
    public final void ZL(boolean z) {
        Iterator it = ((CopyOnWriteArrayList) this.f).iterator();
        while (it.hasNext()) {
            ((C1HRC) it.next()).a = z;
        }
    }

    public C1HRN(Context context, final LifecycleOwner lifecycleOwner, Handler handler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = context;
        this.b = handler;
        Object systemService = context.getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.d = (SensorManager) systemService;
        this.e = new SparseIntArray();
        this.f = new CopyOnWriteArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseSenorPresenter_<init>_uiHandler");
        transmitHandler.post(new Runnable() { // from class: X.0jlA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                lifecycleOwner.getLifecycle().addObserver(this);
            }
        });
    }
}
