package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZA1, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZA1 {
    public final String LIZ;
    public C0ZEA LIZIZ;
    public final TransmitHandler LIZJ;

    public C0ZA1(String tabLabelName) {
        Intrinsics.checkNotNullParameter(tabLabelName, "tabLabelName");
        this.LIZ = tabLabelName;
        this.LIZIZ = C0Z7O.LIZ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LoadMoreMonitor_<init>_mainHandler");
        this.LIZJ = transmitHandler;
    }
}
