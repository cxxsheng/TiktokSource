package X;

import com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource;
import com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.ScGamePkgSourceImpl;
import com.bytedance.minigame.bdp.unitycontainer.game.impl.UnityGameAbilityServiceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.UnityGameLaunchServiceImpl;
import com.bytedance.minigame.bdp.unitycontainer.launch.UnityGameManagerServiceImpl;
import com.bytedance.minigame.mix.UnityMixService;
import com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService;
import com.minigame.merge.miniapp.mix.IUnityMixService;
import com.minigame.merge.miniapphost.game.IUnityGameManagerService;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.game.IUnityGameAbilityService;
import java.util.HashMap;

/* renamed from: X.0IsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484420IsP extends AbsContextServiceFetcher {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final HashMap getContextServiceImplClassMap() {
        HashMap map = new HashMap();
        map.put(AbsSCPkgSource.class, ScGamePkgSourceImpl.class);
        map.put(IUnityGameAbilityService.class, UnityGameAbilityServiceImpl.class);
        map.put(IUnityGameManagerService.class, UnityGameManagerServiceImpl.class);
        map.put(UnityGameLaunchService.class, UnityGameLaunchServiceImpl.class);
        map.put(IUnityMixService.class, UnityMixService.class);
        return map;
    }

    @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
    public final Class getContextServiceImplClass(String str) {
        str.getClass();
        switch (str.hashCode()) {
            case -1794926664:
                if (!str.equals("com.minigame.merge.miniapphost.game.IUnityGameManagerService")) {
                    return null;
                }
                return UnityGameManagerServiceImpl.class;
            case -579276503:
                if (!str.equals("com.minigame.merge.miniapp.mix.IUnityMixService")) {
                    return null;
                }
                return UnityMixService.class;
            case -370040993:
                if (!str.equals("com.bytedance.bdp.app.miniapp.pkg.base.AbsSCPkgSource")) {
                    return null;
                }
                return ScGamePkgSourceImpl.class;
            case 48964077:
                if (!str.equals("com.minigame.merge.miniapp.launchschedule.UnityGameLaunchService")) {
                    return null;
                }
                return UnityGameLaunchServiceImpl.class;
            case 1070633744:
                if (!str.equals("com.minigame.merge.miniapphost.ubasicbase.ucbase.game.IUnityGameAbilityService")) {
                    return null;
                }
                return UnityGameAbilityServiceImpl.class;
            default:
                return null;
        }
    }
}
