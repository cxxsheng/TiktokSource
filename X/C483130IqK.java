package X;

import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.container.BdpAppContainer;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameContextCreator;
import com.bytedance.minigame.merge.app.miniapp.core.MiniGameInitMgr;
import com.minigame.merge.miniapp.game.directplay.ExternalAccessService;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.SafeBundle;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.game.IBdpMiniGameViewService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IqK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483130IqK implements IBdpMiniGameViewService {
    public final String a = "BdpGameLynxGameViewService";

    @Override // com.tt.miniapp.game.IBdpMiniGameViewService
    public final void initMiniGameSdk() {
        MiniGameInitMgr.INSTANCE.sdkInitFromOutCallInitMiniGame();
    }

    @Override // com.tt.miniapp.game.IBdpMiniGameViewService
    public final void openMiniGameView(SchemaInfo schemaInfo, SafeBundle extraBundle, BdpStartUpParam startUpParam, BdpAppStatusListener bdpAppStatusListener) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(extraBundle, "extraBundle");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!AppContextManager.checkStartupValid(schemaInfo, extraBundle)) {
            return;
        }
        BdpAppContext bdpAppContextBindAppContext = AppContextManager.bindAppContext(schemaInfo, MiniGameContextCreator.Companion.getInstance(), null);
        if (bdpAppContextBindAppContext == null) {
            BdpLogger.e(this.a, "#openMiniGameView bindAppContext failed");
            if (bdpAppStatusListener != null) {
                String code = ErrorCode.MAIN.BIND_BDPAPPCONTEXT_FAILED.getCode();
                Intrinsics.checkNotNullExpressionValue(code, "BIND_BDPAPPCONTEXT_FAILED.code");
                bdpAppStatusListener.onLaunchFinish(Integer.parseInt(code), "bindAppContext failed", null);
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        LaunchData launchDataCreateLaunchData = LaunchData.Companion.createLaunchData(false, extraBundle);
        BdpAppContextLogger log = bdpAppContextBindAppContext.getLog();
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#openMiniGameView dur=");
        sb.append(jCurrentTimeMillis2);
        sb.append(" routeId=");
        sb.append(launchDataCreateLaunchData.routeId);
        sb.append(" appContext_uniqueId=");
        sb.append(bdpAppContextBindAppContext.getUniqueId());
        sb.append(" appId=");
        sb.append(schemaInfo.getAppId());
        log.i(str, StringBuilderCache.release(sb));
        ((GameTimeline) bdpAppContextBindAppContext.getService(GameTimeline.class)).containerCreateBegin(launchDataCreateLaunchData.routeId);
        MiniGameViewService miniGameViewService = (MiniGameViewService) bdpAppContextBindAppContext.getService(MiniGameViewService.class);
        BdpAppContainer appContainer = startUpParam.getAppContainer();
        if (appContainer == null) {
            if (bdpAppStatusListener != null) {
                String code2 = ErrorCode.MAIN.START_MINI_APP_ERROR.getCode();
                Intrinsics.checkNotNullExpressionValue(code2, "START_MINI_APP_ERROR.code");
                bdpAppStatusListener.onLaunchFinish(Integer.parseInt(code2), "appContainer is null", null);
                return;
            }
            return;
        }
        ((ExternalAccessService) bdpAppContextBindAppContext.getService(ExternalAccessService.class)).start(schemaInfo, startUpParam, bdpAppStatusListener);
        miniGameViewService.addMiniGameViewToContainer(appContainer, new ViewGroup.LayoutParams(-1, -1));
        FragmentActivity activity = appContainer.getActivity();
        if (activity != null) {
            miniGameViewService.bindActivity(activity);
        }
        ((GameTimeline) bdpAppContextBindAppContext.getService(GameTimeline.class)).containerCreateEnd(launchDataCreateLaunchData.routeId);
        miniGameViewService.startLaunch(schemaInfo, launchDataCreateLaunchData, "MiniGameView");
        appContainer.dispatchResume();
    }
}
