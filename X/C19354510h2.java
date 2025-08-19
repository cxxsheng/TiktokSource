package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10h2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19354510h2 {
    public final Activity LIZ;
    public final C0L19 LIZIZ;
    public final TransmitHandler LIZJ;
    public boolean LIZLLL;

    public C19354510h2(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = ComplianceServiceProvider.businessService().createRequestPermissionPopup(activity);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ContactsPermissionTipPopupWrapper_<init>_handler");
        this.LIZJ = transmitHandler;
    }
}
