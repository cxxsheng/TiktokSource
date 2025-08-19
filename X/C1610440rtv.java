package X;

import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rtv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610440rtv extends AbstractC1620380s9x<Integer> {
    public final DataCenter b;
    public int c;
    public final CompositeDisposable d;

    @Override // X.AbstractC1620380s9x
    public final String LIZIZ() {
        return "live_interactive_comp_delay_degrade";
    }

    @Override // X.AbstractC1620380s9x
    public final void LJ() {
        this.d.clear();
    }

    @Override // X.AbstractC1620380s9x
    public final void LIZLLL() {
        Disposable disposableRegisterExpBizListener;
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpMiddlewareService.class);
        if (iLiveExpMiddlewareService != null && (disposableRegisterExpBizListener = iLiveExpMiddlewareService.registerExpBizListener(C1610460rtx.LJ, new C06H6() { // from class: X.0rtw
            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZ() {
                C1610440rtv c1610440rtv = this.LIZ;
                if (c1610440rtv.c == 1) {
                    c1610440rtv.c = 0;
                    c1610440rtv.LJFF(0);
                }
                return super.LIZ();
            }

            @Override // X.C06H6, X.InterfaceC1620800sAd
            public final boolean LIZJ() {
                C1610440rtv c1610440rtv = this.LIZ;
                if (c1610440rtv.c == 0) {
                    c1610440rtv.c = 1;
                    c1610440rtv.LJFF(1);
                }
                return super.LIZJ();
            }
        })) != null) {
            RxUtilKt.LIZIZ(disposableRegisterExpBizListener, this.d);
        }
    }

    @Override // X.AbstractC1620380s9x
    public final Integer LIZ() {
        InterfaceC1620900sAn sceneState;
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpMiddlewareService.class);
        if (iLiveExpMiddlewareService != null && (sceneState = iLiveExpMiddlewareService.getSceneState(this.b, C1610460rtx.LJ)) != null) {
            this.c = sceneState.LIZ() ? 1 : 0;
        }
        return Integer.valueOf(this.c);
    }

    public C1610440rtv(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = dataCenter;
        this.c = 1;
        this.d = new CompositeDisposable();
    }
}
