package X;

import android.os.Bundle;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import org.json.JSONObject;

/* renamed from: X.0J2D, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J2D implements BdpAppStatusListener {
    public final /* synthetic */ MiniGameActivityProxyHelper LIZ;

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppCreate(IBdpAppInstance iBdpAppInstance) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final boolean onAppFallback(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchFinish(int i, String str, Bundle bundle) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final BdpStartUpParam onPluginInstalled(BdpStartUpParam bdpStartUpParam) {
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onScreenStateChange(int i) {
    }

    public C0J2D(MiniGameActivityProxyHelper miniGameActivityProxyHelper) {
        this.LIZ = miniGameActivityProxyHelper;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchProgress(int i) {
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onLaunchProgress(i);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onMetaReady(JSONObject jSONObject) {
        BdpLogger.i("MiniGameActivityProxyHelper", "ChildProcess onMetaReady");
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onMetaReady(jSONObject);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppConfigDataReady(JSONObject jSONObject) {
        BdpLogger.i("MiniGameActivityProxyHelper", "onAppConfigDataReady");
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppConfigDataReady(jSONObject);
        }
        this.LIZ.getContextContentView().setTitleBarLightBackground(((PkgSources) this.LIZ.getMiniAppContext().getService(PkgSources.class)).getAppConfigCache());
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppExit(final int i) {
        MiniGameActivityProxyHelper miniGameActivityProxyHelper = this.LIZ;
        MiniGameActivityProxyHelper.access$814(miniGameActivityProxyHelper, miniGameActivityProxyHelper.mOnActivityStartTime.getMillisAfterStart());
        AbsUserRecordContextService absUserRecordContextService = (AbsUserRecordContextService) this.LIZ.getAppContext().getService(AbsUserRecordContextService.class);
        MiniGameActivityProxyHelper miniGameActivityProxyHelper2 = this.LIZ;
        absUserRecordContextService.uploadUsingInfo(miniGameActivityProxyHelper2.mLaunchStartTime, miniGameActivityProxyHelper2.mForegroundTime, ((AdContextService) miniGameActivityProxyHelper2.getAppContext().getService(AdContextService.class)).getVideoAdPlayCount());
        MiniGameActivityProxyHelper miniGameActivityProxyHelper3 = this.LIZ;
        if (miniGameActivityProxyHelper3.isShowingLoadingView) {
            miniGameActivityProxyHelper3.mStarkTrace = ThreadMethodProxy.currentThread().getStackTrace().toString();
        }
        BdpPool.postMain(new Runnable() { // from class: X.0J2d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAppFinish exitType: ");
                sb.append(i);
                BdpLogger.i("MiniGameActivityProxyHelper", StringBuilderCache.release(sb));
                this.b.LIZ.tryFinishApp(i);
            }
        });
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public void onCustomEvent(String str, Bundle bundle) {
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onCustomEvent(str, bundle);
        }
        str.getClass();
        if (!str.equals("key_app_on_launch_start")) {
            if (str.equals("key_app_on_fp")) {
                ((AbsUserRecordContextService) this.LIZ.getAppContext().getService(AbsUserRecordContextService.class)).onFp();
                return;
            }
            return;
        }
        ((AbsUserRecordContextService) this.LIZ.getAppContext().getService(AbsUserRecordContextService.class)).onColdLaunchStart();
    }
}
