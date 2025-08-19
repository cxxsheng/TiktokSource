package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.performance.gc.opt.blocker.GcBlockScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18CO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18CO implements C18CP {
    public final /* synthetic */ C18CP LIZ;

    @Override // X.C18CP
    public final void LIZ(GcBlockScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LIZ(scene);
    }

    @Override // X.C18CP
    public final void LIZIZ(GcBlockScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ.LIZIZ(scene);
    }

    @Override // X.C18CP
    public final void requestBlockGc(int i) {
        this.LIZ.requestBlockGc(i);
    }

    public C18CO() {
        C18CP c18cp;
        if (C18CW.LIZ.getValue().LIZLLL() == 1) {
            c18cp = new C18CP() { // from class: X.0anG
                @Override // X.C18CP
                public final void requestBlockGc(int i) {
                    IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
                    if (iMiddlewareHostAction != null) {
                        iMiddlewareHostAction.requestBlockGc(i);
                    }
                }

                @Override // X.C18CP
                public final void LIZ(GcBlockScene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
                    if (iMiddlewareHostAction != null) {
                        iMiddlewareHostAction.startBlockGc(scene.getSceneName());
                    }
                }

                @Override // X.C18CP
                public final void LIZIZ(GcBlockScene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
                    if (iMiddlewareHostAction != null) {
                        iMiddlewareHostAction.stopBlockGc(scene.getSceneName());
                    }
                }
            };
        } else {
            c18cp = new C18CP() { // from class: X.0anW
                @Override // X.C18CP
                public final void LIZ(GcBlockScene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                }

                @Override // X.C18CP
                public final void LIZIZ(GcBlockScene scene) {
                    Intrinsics.checkNotNullParameter(scene, "scene");
                }

                @Override // X.C18CP
                public final void requestBlockGc(int i) {
                }
            };
        }
        this.LIZ = c18cp;
    }
}
