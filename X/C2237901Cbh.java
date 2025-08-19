package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cbh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237901Cbh {
    public final C0L19 LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;

    public final void LIZ() {
        C0L19 c0l19;
        TransmitHandler transmitHandler = this.LIZIZ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        if (this.LIZJ && (c0l19 = this.LIZ) != null) {
            c0l19.LIZJ();
        }
        this.LIZJ = false;
    }

    public C2237901Cbh(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StoragePermissionTipPopupWrapper_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZIZ = transmitHandler2;
        if (transmitHandler2 != null) {
            transmitHandler2.postDelayed(new Runnable() { // from class: X.1Cbi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C2237901Cbh c2237901Cbh = this.a;
                    c2237901Cbh.LIZJ = true;
                    C0L19 c0l19 = c2237901Cbh.LIZ;
                    if (c0l19 != null) {
                        c0l19.LJII();
                    }
                }
            }, 300L);
        }
    }
}
