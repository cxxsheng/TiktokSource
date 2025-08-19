package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19JT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19JT {
    public final C0L19 LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;

    public C19JT(FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
        this.LIZ = c0l19CreateRequestPermissionPopup;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedPlayablePermissionTipPopupWrapper_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZIZ = transmitHandler2;
        if (c0l19CreateRequestPermissionPopup != null) {
            c0l19CreateRequestPermissionPopup.LIZJ();
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && transmitHandler2 != null) {
                    transmitHandler2.postDelayed(new Runnable() { // from class: X.19JW
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C19JT c19jt = this.a;
                            c19jt.LIZJ = true;
                            C0L19 c0l19 = c19jt.LIZ;
                            if (c0l19 != null) {
                                c0l19.LJII();
                            }
                        }
                    }, 300L);
                    return;
                }
                return;
            }
            if (transmitHandler2 == null) {
                return;
            }
            transmitHandler2.postDelayed(new Runnable() { // from class: X.19JV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19JT c19jt = this.a;
                    c19jt.LIZJ = true;
                    C0L19 c0l19 = c19jt.LIZ;
                    if (c0l19 != null) {
                        c0l19.LJIILLIIL();
                    }
                }
            }, 300L);
            return;
        }
        if (transmitHandler2 == null) {
            return;
        }
        transmitHandler2.postDelayed(new Runnable() { // from class: X.19JU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19JT c19jt = this.a;
                c19jt.LIZJ = true;
                C0L19 c0l19 = c19jt.LIZ;
                if (c0l19 != null) {
                    c0l19.LJIIIIZZ();
                }
            }
        }, 300L);
    }
}
