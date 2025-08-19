package X;

import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423140n1p implements InterfaceC1423150n1q, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1423150n1q
    public final void centerToast(Context context, String message, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null) {
            iHostApp.centerToast(context, message, i);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, message, i));
        }
    }
}
