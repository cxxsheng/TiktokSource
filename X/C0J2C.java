package X;

import Y.ARunnableS36S0101000_11;
import android.os.Bundle;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.titlebar.AbsBdpTitleBar;
import com.minigame.merge.miniapp.ad.context.AdContextService;
import com.minigame.merge.miniapp.experiment.MiniGameUIExperiment;
import com.minigame.merge.miniapp.pkg.PkgSources;
import com.minigame.merge.miniapp.userrecord.AbsUserRecordContextService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Arrays;
import org.json.JSONObject;

/* renamed from: X.0J2C, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0J2C implements BdpAppStatusListener {
    public final /* synthetic */ C0J2B LIZ;

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppCreate(IBdpAppInstance iBdpAppInstance) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final boolean onAppFallback(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final BdpStartUpParam onPluginInstalled(BdpStartUpParam bdpStartUpParam) {
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onScreenStateChange(int i) {
    }

    public C0J2C(C0J2B c0j2b) {
        this.LIZ = c0j2b;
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
        BdpLogger.i("MiniGameActivityProxy", "onMetaReady");
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onMetaReady(jSONObject);
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppConfigDataReady(JSONObject jSONObject) {
        AbsBdpTitleBar absBdpTitleBar;
        BdpAppStatusListener bdpAppStatusListener = this.LIZ.mHostStatusListener;
        if (bdpAppStatusListener != null) {
            bdpAppStatusListener.onAppConfigDataReady(jSONObject);
        }
        AppConfig appConfigCache = ((PkgSources) this.LIZ.getMiniAppContext().getService(PkgSources.class)).getAppConfigCache();
        if (appConfigCache != null) {
            boolean zEquals = "light".equals(appConfigCache.getMenuBarTheme(MiniGameUIExperiment.LIZ().LIZ()));
            C0J2B c0j2b = this.LIZ;
            if (c0j2b.isLightBackgroundPre != zEquals && (absBdpTitleBar = c0j2b.mGameTitleBar) != null) {
                absBdpTitleBar.setLightBackground(zEquals);
                this.LIZ.isLightBackgroundPre = zEquals;
            }
        }
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppExit(int i) {
        C0J2B c0j2b = this.LIZ;
        c0j2b.mForegroundTime += c0j2b.mOnActivityStartTime.getMillisAfterStart();
        AbsUserRecordContextService absUserRecordContextService = (AbsUserRecordContextService) this.LIZ.getAppContext().getService(AbsUserRecordContextService.class);
        C0J2B c0j2b2 = this.LIZ;
        absUserRecordContextService.uploadUsingInfo(c0j2b2.mLaunchStartTime, c0j2b2.mForegroundTime, ((AdContextService) c0j2b2.getAppContext().getService(AdContextService.class)).getVideoAdPlayCount());
        C0J2B c0j2b3 = this.LIZ;
        if (c0j2b3.isShowingLoadingView) {
            c0j2b3.mStarkTrace = Arrays.toString(ThreadMethodProxy.currentThread().getStackTrace());
        }
        BdpPool.postMain(new ARunnableS36S0101000_11(this, i, 1));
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

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchFinish(int i, String str, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLaunchFinish code: ");
        sb.append(i);
        sb.append(" msg: ");
        sb.append(str);
        BdpLogger.i("MiniGameActivityProxy", StringBuilderCache.release(sb));
    }
}
