package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* renamed from: X.0Wem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C832690Wem {
    public static final C832690Wem LIZ = new C832690Wem();
    public static final TransmitHandler LIZIZ;
    public static final WeakHashMap<Fragment, WeakHashMap<View, Integer>> LIZJ;
    public static WeakReference<Fragment> LIZLLL;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LayoutObserver_<clinit>_mainHandler");
        LIZIZ = transmitHandler;
        LIZJ = new WeakHashMap<>();
    }
}
