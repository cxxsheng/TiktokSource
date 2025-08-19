package X;

import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostAction;

/* renamed from: X.073v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18436073v implements InterfaceC1741506l8, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1741506l8
    public final boolean LIZ(Context context, String str) {
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction == null) {
            return false;
        }
        iHostAction.showStickyToast(context, str, 0);
        return true;
    }

    @Override // X.InterfaceC1741506l8
    public final boolean LIZJ(Context context, String str) {
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp == null) {
            return false;
        }
        iHostApp.systemToast(context, str, 0);
        return true;
    }

    @Override // X.InterfaceC1741506l8
    public final boolean LIZIZ(int i, Context context, String str) {
        IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
        if (iHostApp != null) {
            iHostApp.centerToast(context, str, i);
            return true;
        }
        return false;
    }
}
