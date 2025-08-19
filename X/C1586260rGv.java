package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.ICleanScreenManager;

/* renamed from: X.0rGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586260rGv implements InterfaceC1647820ssD, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1647820ssD
    public final void enterCleanScreen(int i) {
        ICleanScreenManager iCleanScreenManager = (ICleanScreenManager) ServiceManager.getService(ICleanScreenManager.class);
        if (iCleanScreenManager != null) {
            iCleanScreenManager.enterCleanScreen(6);
        }
    }

    @Override // X.InterfaceC1647820ssD
    public final void exitCleanScreen(int i) {
        ICleanScreenManager iCleanScreenManager = (ICleanScreenManager) ServiceManager.getService(ICleanScreenManager.class);
        if (iCleanScreenManager != null) {
            iCleanScreenManager.exitCleanScreen(6);
        }
    }
}
