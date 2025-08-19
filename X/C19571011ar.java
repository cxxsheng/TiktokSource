package X;

import com.byted.mgl.merge.service.api.platform.IPreloadGameService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;

/* renamed from: X.11ar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19571011ar implements IPreloadGameService {
    @Override // com.byted.mgl.merge.service.api.platform.IPreloadGameService
    public final void preloadGameEnv() {
        MiniAppServiceProxy.inst().getService().preloadAppProcess(2, "game");
    }
}
