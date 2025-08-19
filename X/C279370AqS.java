package X;

import com.bytedance.android.live.core.monitor.BaseFeedMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279370AqS extends BaseFeedMonitor {
    public final BaseFeedMonitor.Scene LIZJ;

    public C279370AqS(BaseFeedMonitor.Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = scene;
    }

    public final void LJIJJLI(BaseFeedMonitor.RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        LJIJI(requestType.getType(), this.LIZJ, BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE);
    }

    public final void LJIJJ(Throwable th, BaseFeedMonitor.RequestType requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        LJIJ(th, requestType.getType(), this.LIZJ, BaseFeedMonitor.SubScene.SERVICE_SUB_SCENE_NONE);
    }
}
