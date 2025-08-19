package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* renamed from: X.083X, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083X {
    public static final TransmitHandler LIZIZ;
    public static ExecutorService LIZJ;
    public static final C083X LIZLLL = new C083X();
    public static final ArrayList<String> LIZ = new ArrayList<>();

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ALogUploader_<clinit>_handler");
        LIZIZ = transmitHandler;
    }
}
