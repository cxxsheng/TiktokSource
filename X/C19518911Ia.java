package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;

/* renamed from: X.11Ia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19518911Ia implements BdpMiniGameDependService {
    @Override // com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService
    public final boolean getAlwaysShowGameCenterGuideTip() {
        ILocalTestDepend localTestDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getLocalTestDepend();
        if (localTestDepend == null) {
            return false;
        }
        return localTestDepend.getAlwaysShowGameCenterGuideTip();
    }

    @Override // com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService
    public final boolean getForceAddShortcut() {
        ILocalTestDepend localTestDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getLocalTestDepend();
        if (localTestDepend == null) {
            return false;
        }
        return localTestDepend.getForceMiniGameAddShortcut();
    }

    @Override // com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService
    public final boolean getSkipRealNameAuth() {
        ILocalTestDepend localTestDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getLocalTestDepend();
        if (localTestDepend != null) {
            return localTestDepend.getSkipMiniGameRealNameAuth();
        }
        return true;
    }

    @Override // com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService
    public final boolean enableHostStackHotLaunch() {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "mini_game_host_stack_hot_launch", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ab value: ");
        sb.append(booleanValue);
        sb.append(' ');
        BdpLogger.i("BdpMiniGameHostStackHotLaunchAB", StringBuilderCache.release(sb));
        return booleanValue;
    }

    @Override // com.minigame.merge.miniapp.game.depend.BdpMiniGameDependService
    public final boolean useIntegrateActivityProxy() {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "mini_game_activity_proxy_integrate", 31744, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ab value: ");
        sb.append(booleanValue);
        sb.append(' ');
        BdpLogger.i("BdpMiniGameActivityProxyIntegrateAB", StringBuilderCache.release(sb));
        return booleanValue;
    }
}
