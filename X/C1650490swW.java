package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostWallet;

/* renamed from: X.0swW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650490swW implements InterfaceC21191817ph, C07VH {
    public final IHostWallet a = (IHostWallet) ServiceManager.getService(IHostWallet.class);

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21191817ph
    public final boolean isFinancialVisible() {
        IHostWallet iHostWallet = this.a;
        if (iHostWallet != null) {
            return iHostWallet.isFinancialVisible();
        }
        return false;
    }
}
