package X;

import com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService;
import com.bytedance.android.live.room.api.experience.service.ILiveExpOptService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.revenue.experience.RevExpBizScene;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rv0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611110rv0 implements C07VH, InterfaceC1638000scN {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public static C1611030rus LIZ(RevExpBizScene revExpBizScene) {
        int i = C1611280rvH.LIZ[revExpBizScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return new C1611030rus() { // from class: X.0ruo
                    };
                }
                return new C1611030rus() { // from class: X.0ruz
                };
            }
            return new C1611030rus() { // from class: X.0rux
            };
        }
        return C1611040rut.LIZ(C1611090ruy.LJ);
    }

    @Override // X.InterfaceC1638000scN
    public final C1611220rvB Nm0(RevExpBizScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        C1611030rus c1611030rusLIZ = LIZ(scene);
        InterfaceC1620900sAn sceneState = null;
        if (c1611030rusLIZ != null && iLiveExpMiddlewareService != null) {
            sceneState = iLiveExpMiddlewareService.getSceneState(null, c1611030rusLIZ);
        }
        C1611220rvB c1611220rvB = new C1611220rvB();
        if (sceneState != null) {
            c1611220rvB.LIZ = sceneState.LIZ();
        }
        return c1611220rvB;
    }

    @Override // X.InterfaceC1638000scN
    public final Disposable G31(RevExpBizScene scene, final C1616880s4J listener) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ILiveExpMiddlewareService iLiveExpMiddlewareService = (ILiveExpMiddlewareService) ServiceManager.getService(ILiveExpOptService.class);
        C1611030rus c1611030rusLIZ = LIZ(scene);
        if (c1611030rusLIZ != null && iLiveExpMiddlewareService != null) {
            return iLiveExpMiddlewareService.registerExpBizListener(c1611030rusLIZ, new InterfaceC1620800sAd() { // from class: X.0rvF
                @Override // X.InterfaceC1620800sAd
                public final boolean LIZ() {
                    return listener.LIZ();
                }

                @Override // X.InterfaceC1620800sAd
                public final boolean LIZIZ() {
                    return listener.LIZIZ();
                }

                @Override // X.InterfaceC1620800sAd
                public final boolean LIZJ() {
                    return listener.LIZJ();
                }
            });
        }
        return null;
    }
}
