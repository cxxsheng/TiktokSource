package X;

import Y.ARunnableS168S0200000_37;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.security.NoSuchAlgorithmException;

/* renamed from: X.0zQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899930zQq extends LifecycleRegistry {
    public final TransmitHandler a;

    @Override // androidx.lifecycle.LifecycleRegistry, androidx.lifecycle.Lifecycle
    public final Lifecycle.State getCurrentState() {
        return super.getCurrentState();
    }

    public C1899930zQq(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MainLifecycleRegistryWrapper_<init>_main");
        this.a = transmitHandler;
    }

    @Override // androidx.lifecycle.LifecycleRegistry, androidx.lifecycle.Lifecycle
    public final void addObserver(LifecycleObserver lifecycleObserver) throws NoSuchAlgorithmException {
        ARunnableS168S0200000_37 aRunnableS168S0200000_37 = new ARunnableS168S0200000_37(this, lifecycleObserver, 10);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            aRunnableS168S0200000_37.run();
        } else {
            this.a.post(aRunnableS168S0200000_37);
        }
    }

    @Override // androidx.lifecycle.LifecycleRegistry, androidx.lifecycle.Lifecycle
    public final void removeObserver(LifecycleObserver lifecycleObserver) throws NoSuchAlgorithmException {
        ARunnableS168S0200000_37 aRunnableS168S0200000_37 = new ARunnableS168S0200000_37(this, lifecycleObserver, 9);
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            aRunnableS168S0200000_37.run();
        } else {
            this.a.post(aRunnableS168S0200000_37);
        }
    }
}
