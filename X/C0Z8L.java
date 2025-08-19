package X;

import Y.ACallableS408S0100000_21;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z8L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8L implements C0Z8M {
    public static final C0Z8L a = new C0Z8L();
    public static boolean b;
    public static final TransmitHandler c;
    public static SearchResultShowEvent d;

    @Override // X.C0Z8M
    public final String Wb() {
        return "ALL_SCENE";
    }

    @Override // X.C0Z8M
    public final void uU(C0Z8F record) {
        Intrinsics.checkNotNullParameter(record, "record");
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CardBindEventMonitor_<clinit>_handler");
        c = transmitHandler;
    }

    @Override // X.C0Z8M
    public final void XF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.C0Z8M
    public final void ZQ(C0Z8H data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z8M
    public final void t5(final C0Z8H data) {
        Intrinsics.checkNotNullParameter(data, "data");
        c.post(new Runnable() { // from class: X.0Z8K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Task.callInBackground(new ACallableS408S0100000_21(data, 21));
            }
        });
    }
}
