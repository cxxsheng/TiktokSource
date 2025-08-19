package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1224420hrJ {
    public final C0L19 LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;

    public C1224420hrJ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
        this.LIZ = c0l19CreateRequestPermissionPopup;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "QRScanPermissionTipPopupWrapper_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZIZ = transmitHandler2;
        if (c0l19CreateRequestPermissionPopup != null) {
            c0l19CreateRequestPermissionPopup.LIZJ();
        }
        if (transmitHandler2 != null) {
            transmitHandler2.postDelayed(new Runnable() { // from class: X.0hrK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1224420hrJ c1224420hrJ = this.a;
                    c1224420hrJ.LIZJ = true;
                    C0L19 c0l19 = c1224420hrJ.LIZ;
                    if (c0l19 != null) {
                        c0l19.LJIILLIIL();
                    }
                }
            }, 300L);
        }
    }
}
