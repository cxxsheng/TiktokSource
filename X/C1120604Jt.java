package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IAcceleratedService;

/* renamed from: X.04Jt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1120604Jt implements C04MQ {
    public boolean LIZ;

    @Override // X.C04MQ
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // X.C04MQ
    public final void onExit() {
        IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
        if (iAcceleratedService != null) {
            iAcceleratedService.onExit(this);
        }
    }

    @Override // X.C04MQ
    public final void onEnter() {
        this.LIZ = true;
        IAcceleratedService iAcceleratedService = (IAcceleratedService) ServiceManager.getService(IAcceleratedService.class);
        if (iAcceleratedService != null) {
            iAcceleratedService.onEnter(this);
        }
    }
}
