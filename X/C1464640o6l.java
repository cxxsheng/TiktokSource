package X;

import android.content.Context;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1464640o6l implements C07VH, InterfaceC1464650o6m {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1464650o6m
    public final boolean openMiniApp(Context context, String location, Map<String, String> liveParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(liveParams, "liveParams");
        liveParams.put(Scene.SCENE_SERVICE, C1464270o6A.LIZ);
        IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.getService(IInteractGameService.class);
        if (iInteractGameService != null) {
            return iInteractGameService.openMiniApp(context, location, liveParams);
        }
        return false;
    }
}
