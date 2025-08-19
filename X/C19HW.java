package X;

import Y.AObjectS127S0000000_35;
import Y.ARunnableS380S0100000_44;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.byted.mgl.merge.service.api.ad.AdTrackUrlsHandler;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcActivity;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.excitingvideo.sdk.ICustomToastListener;
import com.ss.android.ugc.aweme.miniapp.ad.BdpLynxServiceInitUtils;
import com.ss.android.ugc.aweme.miniapp.ad.MiniAppBDASdkRuntimeInitHelper;
import com.ss.android.ugc.aweme.miniapp.live.LivePlayerInitHelper;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame.merge.ad.AdHostIpcProvider;
import com.ss.android.ugc.aweme.minigame.merge.ad.RewardedAdLiveServiceImpl;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdDependParams;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend;
import com.ss.android.ugc.aweme.rewarded_ad.api.IRewardedAdSdkService;
import com.ss.android.ugc.aweme.xbridge.depend.runtime.XBridgeServiceInitializer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.tt.miniapp.util.ProcessUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19HW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19HW extends AbstractC21554919Hc {
    public Bundle c;

    @Override // com.minigame.merge.miniapp.ad.service.BdpAdDependService
    public final List<String> getWebViewRouteHosts() {
        return new ArrayList();
    }

    @Override // com.minigame.merge.miniapp.ad.service.BdpAdDependService
    public final AdTrackUrlsHandler createAdTrackUrlsHandler() {
        return MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getAdDepend().createAdTrackUrlsHandler();
    }

    @Override // com.minigame.merge.miniapp.ad.service.BdpAdDependService
    public final C0J9P getIECLandingPageExecutor() {
        return (C0J9P) AwemePaasTargetUtilsKt.call(new AObjectS127S0000000_35(3));
    }

    @Override // com.minigame.merge.miniapp.ad.service.BdpAdDependService
    public final Bundle getAdConfig() {
        if (this.c == null) {
            Bundle bundle = new Bundle();
            this.c = bundle;
            bundle.putInt("key.game.banner.ad.style", 1);
        }
        return this.c;
    }

    @Override // X.AbstractC21554919Hc, com.minigame.merge.miniapp.ad.service.BdpAdDependService
    public final void initAdDepend() {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        if (!ProcessUtils.isMiniGameProcess()) {
            super.initAdDepend();
            RewardedAdSdkService.LIZ().ensureInitialized(hostApplication);
            return;
        }
        if (LynxEnv.inst().hasInited()) {
            BdpLogger.i("BdpAdDependService", "LynxEnv has inited");
        } else {
            if (BdpManager.getInst().isDebugMode() || "local_test".equals(HostAppInfoUtil.getInstance().getChannel())) {
                LynxEnv.inst().setEnableDevtoolDebug(true);
                LynxEnv.inst().enableLynxDebug(true);
                LynxEnv.inst().enableDevtool(true);
                LynxEnv.inst().setCheckPropsSetter(false);
            }
            LynxEnv.inst().enableRedBox(false);
            LynxEnv.inst().init(hostApplication, null, null, new BehaviorBundle() { // from class: X.0qm4
                @Override // com.lynx.tasm.behavior.BehaviorBundle
                public final List create() {
                    return MiniGameServiceProxy.inst().getService().getLynxBehaviors();
                }
            }, null);
            BdpLogger.i("BdpAdDependService", "LynxEnv init done");
        }
        BdpLynxServiceInitUtils.LIZ.getClass();
        BdpLynxServiceInitUtils.LIZ(hostApplication);
        XBridgeServiceInitializer.initialize();
        MiniAppBDASdkRuntimeInitHelper.INSTANCE.ensureInit();
        super.initAdDepend();
        ExcitingVideoAd.setCustomToastListener(new ICustomToastListener() { // from class: X.0x3v
            @Override // com.ss.android.excitingvideo.sdk.ICustomToastListener
            public final void toast(Context context, String str) {
                if (context instanceof Activity) {
                    MiniGameService.inst().getPopToastDepend().showToast((Activity) context, str);
                }
            }
        });
        IRewardedAdSdkService iRewardedAdSdkServiceLIZ = RewardedAdSdkService.LIZ();
        RewardedAdDependParams.Builder builder = new RewardedAdDependParams.Builder();
        builder.miniAppProcessDepend(new IMiniAppProcessDepend() { // from class: X.192I
            @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend
            public final Object getLiveService() {
                return RewardedAdLiveServiceImpl.LIZ;
            }

            @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend
            public final Object getDownloadListener() {
                return new C21556319Hq();
            }

            @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend
            public final void enableMobClickCombinerIpc(boolean z) {
                MiniGameService.inst().getMobClickCombinerIpcService().enable(z);
            }

            @Override // com.ss.android.ugc.aweme.rewarded_ad.api.IMiniAppProcessDepend
            public final boolean router(Context context, Object obj) {
                if (obj instanceof RouterParams) {
                    RouterParams routerParams = (RouterParams) obj;
                    BaseAd baseAd = routerParams.getBaseAd();
                    routerParams.setBaseAd(null);
                    AdIpcActivity.LIZLLL(context, "flag_custom_router", routerParams.toJson(), null, null, baseAd);
                    return true;
                }
                return false;
            }
        });
        iRewardedAdSdkServiceLIZ.init(hostApplication, builder.build(), true);
        LivePlayerInitHelper livePlayerInitHelper = LivePlayerInitHelper.INSTANCE;
        Objects.requireNonNull(livePlayerInitHelper);
        BdpPool.execute(new ARunnableS380S0100000_44(livePlayerInitHelper, 91));
    }

    @Override // com.minigame.merge.miniapp.ad.service.BdpAdDependService
    public void onAdHostEvent(final String str, final String str2, final long j, final long j2, final JSONObject jSONObject) {
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0wiz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("is_ad_event", 1);
                    jSONObject2.put("log_extra", str2);
                    jSONObject2.put("ad_extra_data", jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.ad.BdpAdDependServiceImpl$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("put ad event params failed，msg=");
                    sb.append(e);
                    BdpLogger.e("BdpAdDependService", StringBuilderCache.release(sb));
                }
                ((AdHostIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(AdHostIpcProvider.class)).onAdEvent("minigame", str, j, j2, jSONObject2, "umeng");
            }
        });
    }
}
