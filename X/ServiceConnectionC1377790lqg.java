package X;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class ServiceConnectionC1377790lqg<INTERFACE> implements ServiceConnection {
    public AsyncContext _async_context;
    public final MutableLiveData<INTERFACE> a;
    public final InterfaceC1377800lqh<INTERFACE> b;

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.a.setValue(null);
    }

    public ServiceConnectionC1377790lqg(MutableLiveData<INTERFACE> serviceLiveData, InterfaceC1377800lqh<INTERFACE> creator) {
        Intrinsics.checkNotNullParameter(serviceLiveData, "serviceLiveData");
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.a = serviceLiveData;
        this.b = creator;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        if (iBinder != null) {
            try {
                this.a.setValue(this.b.LIZ(iBinder));
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }
    }
}
