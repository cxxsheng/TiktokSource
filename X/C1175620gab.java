package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1175620gab {
    public static final /* synthetic */ int LIZLLL = 0;
    public final C0L19 LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;

    public C1175620gab(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C0L19 c0l19CreateRequestPermissionPopup = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
        this.LIZ = c0l19CreateRequestPermissionPopup;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VoiceSearchPermissionTipPopup_<init>_handler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.LIZIZ = transmitHandler2;
        c0l19CreateRequestPermissionPopup.LIZJ();
        transmitHandler2.postDelayed(new Runnable() { // from class: X.0gad
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1175620gab c1175620gab = this.a;
                c1175620gab.LIZJ = true;
                c1175620gab.LIZ.LJIIIIZZ();
            }
        }, 300L);
    }
}
