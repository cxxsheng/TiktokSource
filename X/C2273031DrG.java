package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IAcceleratedService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DrG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273031DrG implements C04MQ {
    public final int LIZ;
    public boolean LIZIZ;

    @Override // X.C04MQ
    public final boolean LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C04MQ
    public final void onEnter() {
        this.LIZIZ = true;
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IAcceleratedService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IAcceleratedService iAcceleratedService = (IAcceleratedService) iServiceLJIIJ;
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                iAcceleratedService.onEnter(this);
                return;
            } else {
                iAcceleratedService.onLaunch(this);
                return;
            }
        }
        iAcceleratedService.onPreload(this);
    }

    @Override // X.C04MQ
    public final void onExit() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IAcceleratedService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        IAcceleratedService iAcceleratedService = (IAcceleratedService) iServiceLJIIJ;
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                iAcceleratedService.onExit(this);
                return;
            } else {
                iAcceleratedService.onShutdown(this);
                return;
            }
        }
        iAcceleratedService.onInLive(this);
    }

    public C2273031DrG(int i) {
        this.LIZ = i;
    }
}
