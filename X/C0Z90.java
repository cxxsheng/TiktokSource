package X;

import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Z90, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z90 extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public final long a = C01AE.LIZ;
    public boolean b = true;
    public final TransmitHandler c;

    public final void Yk1() {
        this.b = true;
        QmiHandler.removeCallbacksAndMessages2(this.c, null);
    }

    public C0Z90() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchButtonViewModel_<init>_handler");
        this.c = transmitHandler;
    }
}
