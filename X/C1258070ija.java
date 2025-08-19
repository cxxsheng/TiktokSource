package X;

import Y.ARunnableS0S1020000_27;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0ija, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258070ija implements InterfaceC1258290ijw {
    public final AtomicBoolean LIZ = new AtomicBoolean();

    public final void LIZ(String str, boolean z, boolean z2) {
        if (this.LIZ.compareAndSet(false, true)) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AwemeApplicationImpl$4_onReport");
            AsyncStackHandler.postAtFrontOfQueue(transmitHandler, new ARunnableS0S1020000_27(str, z, z2, 0));
        }
    }
}
