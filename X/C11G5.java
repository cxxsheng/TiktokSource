package X;

import com.minigame.merge.miniapp.scene.BdpMiniGameSceneService;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppConstantService;
import com.ss.android.ugc.aweme.miniapp_impl.DouyinMiniAppConstantServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11G5, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11G5 implements BdpMiniGameSceneService {
    @Override // com.minigame.merge.miniapp.scene.BdpMiniGameSceneService
    public final boolean isFromUG(String str) {
        return Intrinsics.areEqual("ug", str);
    }

    @Override // com.minigame.merge.miniapp.scene.BdpMiniGameSceneService
    public final String getScene(String str) {
        IMiniAppConstantService iMiniAppConstantServiceLIZ = DouyinMiniAppConstantServiceImpl.LIZ();
        if (iMiniAppConstantServiceLIZ != null) {
            if (str == null) {
                str = "";
            }
            String scene = iMiniAppConstantServiceLIZ.getScene(str);
            if (scene != null) {
                return scene;
            }
        }
        return "";
    }
}
