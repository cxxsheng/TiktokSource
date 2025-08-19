package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedList;

/* renamed from: X.086h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21048086h {
    public static final TransmitHandler LIZ;
    public static final LinkedList<Runnable> LIZIZ;
    public static boolean LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ECSearchVHPreloadTaskManager_<clinit>_mainHandler");
        LIZ = transmitHandler;
        LIZIZ = new LinkedList<>();
    }
}
