package X;

import android.app.Activity;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.projectmode.ILiveSdkProjectModeService;
import com.bytedance.ies.sdk.widgets.Widget;

/* renamed from: X.06Iz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1628206Iz implements InterfaceC1627506Is, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1627506Is
    public final Class<? extends Widget> LIZIZ() {
        Class<? extends LiveRecyclableWidget> debugTestInfoElementClass;
        ILiveSdkProjectModeService iLiveSdkProjectModeService = (ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class);
        if (iLiveSdkProjectModeService == null || (debugTestInfoElementClass = iLiveSdkProjectModeService.getDebugTestInfoElementClass()) == null) {
            return C1141004Rp.class;
        }
        return debugTestInfoElementClass;
    }

    @Override // X.InterfaceC1627506Is
    public final void LIZ(Activity activity) {
        ILiveSdkProjectModeService iLiveSdkProjectModeService = (ILiveSdkProjectModeService) ServiceManager.getService(ILiveSdkProjectModeService.class);
        if (iLiveSdkProjectModeService != null) {
            iLiveSdkProjectModeService.showLiveDebugDialog(activity);
        }
    }
}
