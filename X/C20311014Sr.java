package X;

import Y.ARunnableS164S0000000_41;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.14Sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20311014Sr implements GenericLifecycleObserver {
    public static boolean a;
    public static final C20311014Sr b = new C20311014Sr();
    public static final TransmitHandler c;
    public static final List<InterfaceC20311114Ss> d;

    public static synchronized void register() {
        if (a) {
            return;
        }
        c.post(new ARunnableS164S0000000_41(6));
        a = true;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MapLifecycleObserver_<clinit>_sMainHandler");
        c = transmitHandler;
        d = new ArrayList();
    }

    public static synchronized void LIZ(boolean z) {
        List<InterfaceC20311114Ss> list = d;
        if (list != null && ((ArrayList) list).size() > 0) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC20311114Ss) it.next()).onAppBackgroundNotify(z);
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            LIZ(false);
        } else {
            if (event != Lifecycle.Event.ON_STOP) {
                return;
            }
            LIZ(true);
        }
    }
}
