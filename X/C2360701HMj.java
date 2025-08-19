package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2360701HMj implements C07VH, InterfaceC1418610muW {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public static IHostApp LIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostApp.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IHostApp) iServiceLJIIJ;
    }

    @Override // X.InterfaceC1418610muW
    public final long getAppStorageByMB() {
        return LIZ().getAppStorageByMB();
    }

    @Override // X.InterfaceC1418610muW
    public final String getSessionId() {
        return LIZ().getSessionId();
    }

    @Override // X.InterfaceC1418610muW
    public final long getTotalStorageByMB() {
        return LIZ().getTotalStorageByMB();
    }

    @Override // X.InterfaceC1418610muW
    public final void dR0(Activity activity) {
        LIZ().startBindMobileFullFragment(activity, "", "", new InterfaceC1034210cuW() { // from class: X.1HMk
            @Override // X.InterfaceC1034210cuW
            public final void LIZ(boolean z) {
            }
        });
    }

    @Override // X.InterfaceC1418610muW
    public final void Rx(Activity activity, Bundle bundle) {
        LIZ().startBindSafeMobileFullFragment(activity, "", "", bundle, new InterfaceC1034210cuW() { // from class: X.1HMl
            @Override // X.InterfaceC1034210cuW
            public final void LIZ(boolean z) {
            }
        });
    }
}
