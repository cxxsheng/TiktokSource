package X;

import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.shopping.api.host.IECPlayerHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612100Nsr {
    public Boolean LIZ;
    public final IECPlayerHostService LIZIZ = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostPlayerService();

    public final void LIZ(boolean z) {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (z) {
                IECPlayerHostService iECPlayerHostService = this.LIZIZ;
                if (iECPlayerHostService != null) {
                    iECPlayerHostService.pauseVideoPlaying();
                    return;
                }
                return;
            }
            IECPlayerHostService iECPlayerHostService2 = this.LIZIZ;
            if (iECPlayerHostService2 != null) {
                iECPlayerHostService2.recoverVideo();
            }
            IECPlayerHostService iECPlayerHostService3 = this.LIZIZ;
            if (iECPlayerHostService3 == null) {
                return;
            }
            iECPlayerHostService3.recoverAudio();
            return;
        }
        IECPlayerHostService iECPlayerHostService4 = this.LIZIZ;
        if (iECPlayerHostService4 == null) {
            return;
        }
        iECPlayerHostService4.pauseVideoPlaying();
    }
}
