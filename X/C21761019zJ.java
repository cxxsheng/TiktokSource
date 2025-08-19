package X;

import Y.ARunnableS176S0200000_45;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.BDLocation;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.thread.AppExecutors;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.19zJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21761019zJ {
    public final AppExecutors LIZ;
    public final List<InterfaceC21761119zK> LIZIZ = new CopyOnWriteArrayList();

    public C21761019zJ(AppExecutors appExecutors) {
        this.LIZ = appExecutors;
    }

    public final void LIZ(BDLocation bDLocation) {
        Logger.i("ByteLocationListenerWrapper: handleLocationChanged() is executed.");
        Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC21761119zK) it.next()).onLocationChanged(bDLocation);
        }
    }

    public final void LIZIZ(BDLocationException bDLocationException) {
        Logger.i("ByteLocationListenerWrapper: handleLocationFailed()!");
        Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC21761119zK) it.next()).onError(bDLocationException);
        }
    }

    public final void LIZJ(BDLocation bDLocation) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZ(bDLocation);
        } else {
            this.LIZ.mainThread().execute(new ARunnableS176S0200000_45(this, bDLocation, 0));
        }
    }

    public final void LIZLLL(BDLocationException bDLocationException) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ(bDLocationException);
        } else {
            this.LIZ.mainThread().execute(new ARunnableS176S0200000_45(this, bDLocationException, 1));
        }
    }
}
