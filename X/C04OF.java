package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04OF, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04OF implements InterfaceC441650HDk {
    public int LIZ;

    @Override // X.InterfaceC441650HDk
    public final void LIZ() {
        this.LIZ = 0;
    }

    @Override // X.InterfaceC441650HDk
    public final void LIZIZ() {
        this.LIZ = 0;
    }

    @Override // X.InterfaceC441650HDk
    public final boolean LIZJ(long j, String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return false;
    }

    @Override // X.InterfaceC441650HDk
    public final void LIZLLL() {
        this.LIZ = 0;
    }

    @Override // X.InterfaceC441650HDk
    public final boolean onContentChanged() {
        int i = this.LIZ;
        if (i < 2) {
            this.LIZ = i + 1;
            return true;
        }
        if (i > 2) {
            return true;
        }
        this.LIZ = 3;
        return false;
    }

    @Override // X.InterfaceC441650HDk
    public final void onFinally() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NewScreenCaptureObserver$QueryCountFilterStrategy_onFinally");
        transmitHandler.postDelayed(new Runnable() { // from class: X.04OG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ = 0;
            }
        }, 1000L);
    }
}
