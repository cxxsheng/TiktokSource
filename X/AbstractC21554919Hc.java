package X;

import Y.ARunnableS10S0210000_39;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.MigrateSifConfig;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.ad.service.BdpAdDependService;
import com.minigame.merge.miniapphost.ad.ipc.AdIpcActivity;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IDownloadListener;
import com.ss.android.excitingvideo.IImageLoadFactory;
import com.ss.android.excitingvideo.IImageLoadListener;
import com.ss.android.excitingvideo.ImageLoadCallback;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.RouterParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.ugc.aweme.miniapp.ad.download.MiniAppTTDownloaderDepend;
import com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback;
import com.ss.android.ugc.aweme.minigame.merge.MiniGameService;
import com.ss.android.ugc.aweme.minigame.merge.ad.RewardedAdLiveServiceImpl;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.rewarded_ad.network.ResourcePreloadListenerImpl;
import com.ss.android.ugc.aweme.rewarded_ad.router.RewardedAdRouterUtils;
import com.ss.android.ugc.aweme.rewarded_ad.utils.RewardedAdUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.19Hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21554919Hc implements BdpAdDependService {
    public boolean a;
    public boolean b;

    @Override // com.minigame.merge.miniapp.ad.service.BdpAdDependService
    public void initAdDepend() {
        if (this.a) {
            return;
        }
        this.a = true;
        C1799010wo4 c1799010wo4 = new C1799010wo4();
        IDownloadListener iDownloadListenerCreateInnerDownloadListenerInBdpProcess = MiniAppTTDownloaderDepend.createInnerDownloadListenerInBdpProcess();
        if (iDownloadListenerCreateInnerDownloadListenerInBdpProcess == null) {
            iDownloadListenerCreateInnerDownloadListenerInBdpProcess = new C21556319Hq();
        }
        C0JH8 c0jh8 = new C0JH8() { // from class: X.18tr
            @Override // com.ss.android.excitingvideo.IOpenWebListener
            public final void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
                boolean z;
                String json;
                MigrateSifConfig migrateSifCong;
                BdpLogger.i("RewardedAdVideoOpenWebImpl", "RewardedAdVideoOpenWebImpl #openWebUrl");
                AdInfo adInfo = RewardedAdUtilsKt.toAdInfo(baseAd);
                if (adInfo == null) {
                    BdpLogger.e("RewardedAdVideoOpenWebImpl", "adInfo=null, return");
                    return;
                }
                BDARSettingsManager bDARSettingsManager = BDARSettingsManager.INSTANCE;
                String json2 = null;
                if (bDARSettingsManager.getSettings() != null && (migrateSifCong = bDARSettingsManager.getSettings().getMigrateSifCong()) != null && migrateSifCong.getEnableSifH5()) {
                    z = true;
                } else {
                    z = false;
                }
                if (context != null && TextUtils.equals(str, "flag_custom_router") && str2 != null && str3 == null && str4 == null && baseAd != null) {
                    BdpLogger.i("RewardedAdVideoOpenWebImpl", "match custom router");
                    RouterParams routerParamsFromJson = RouterParams.fromJson(str2);
                    if (routerParamsFromJson == null) {
                        BdpLogger.e("RewardedAdVideoOpenWebImpl", "router params=null, return");
                        return;
                    }
                    adInfo.setAdRouting(routerParamsFromJson.isAdRouting());
                    adInfo.setOpenUrl(routerParamsFromJson.getOpenUrl());
                    adInfo.setWebUrl(routerParamsFromJson.getWebUrl());
                    adInfo.setWebTitle(routerParamsFromJson.getWebTitle());
                    adInfo.setMpUrl(routerParamsFromJson.getMicroAppUrl());
                    if (routerParamsFromJson.getNativeSiteConfig() != null) {
                        json = routerParamsFromJson.getNativeSiteConfig().toJson();
                    } else {
                        json = null;
                    }
                    adInfo.setNativeSiteConfig(json);
                    adInfo.setNativeSiteAdInfo(routerParamsFromJson.getNativeSiteAdInfo());
                    adInfo.setAppData(routerParamsFromJson.getAppData());
                    adInfo.setSiteId(routerParamsFromJson.getSiteId());
                    adInfo.setTrackParams(routerParamsFromJson.getTrackParams());
                    if (routerParamsFromJson.getWeChatMiniAppInfo() != null) {
                        json2 = routerParamsFromJson.getWeChatMiniAppInfo().toJson();
                    }
                    adInfo.setWeChatMiniAppInfo(json2);
                    Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
                    if (activityByContext != null && RewardedAdRouterUtils.openCommonPage(activityByContext, adInfo)) {
                        return;
                    }
                    if (RewardedAdSdkService.LIZ().openWechatForMiniApp(context, adInfo, new ARunnableS10S0210000_39(context, adInfo, z, 1))) {
                        BdpLogger.i("RewardedAdVideoOpenWebImpl", "open Wechat, return");
                        return;
                    } else {
                        BdpLogger.i("RewardedAdVideoOpenWebImpl", "MiniAppAdOpenUtils #openExcitingUrl");
                        C12XN.LIZJ(context, adInfo, Boolean.valueOf(z));
                        return;
                    }
                }
                adInfo.setOpenUrl(str);
                adInfo.setWebUrl(str2);
                adInfo.setWebTitle(null);
                adInfo.setMpUrl(str3);
                adInfo.setQuickAppUrl(str4);
                C12XN.LIZJ(context, adInfo, Boolean.valueOf(z));
            }
        };
        InterfaceC21555919Hm interfaceC21555919Hm = new InterfaceC21555919Hm() { // from class: X.0x6R
            @Override // com.ss.android.excitingvideo.IAdEventListener
            public final void onAdEventV3(Context context, String str, JSONObject jSONObject) {
                MiniGameService.inst().getMonitorDepend().onEventV3(str, jSONObject);
            }

            @Override // com.ss.android.excitingvideo.IAdEventListener
            public void onAdEvent(Context context, String str, String str2, long j, long j2, String str3, JSONObject jSONObject, int i) {
                MiniGameService.inst().getMonitorDepend().mobClick(context, "umeng", str, str2, j, j2, jSONObject);
            }
        };
        C19HW c19hw = (C19HW) this;
        C0JH4 c0jh4 = new C0JH4() { // from class: X.19E2
            @Override // X.C0JH4
            public final void openVideoDetail(Activity activity, VideoAd videoAd) {
                BdpLogger.e("BdpAdDependService", "openVideoDetail:Unsupported Action");
            }
        };
        InterfaceC21554719Ha interfaceC21554719Ha = new InterfaceC21554719Ha() { // from class: X.19HX
            public final ResourcePreloadListenerImpl LIZ = new ResourcePreloadListenerImpl();

            @Override // com.ss.android.excitingvideo.IResourcePreloadListener
            public final void preload(String str, List<String> list) {
                this.LIZ.preload(str, list);
            }
        };
        new C1CD6(new C1CDR() { // from class: X.19Hh
            @Override // X.InterfaceC2230901CDd
            public final BdpAppContext getAppContext() {
                return null;
            }

            @Override // X.C1CDR
            public final ViewGroup getBannerAdContainer() {
                return null;
            }

            @Override // X.C1CDR
            public final ViewGroup getVideoAdContainer() {
                return null;
            }

            @Override // X.C1CDR
            public final void onCloseVideoAd() {
            }

            @Override // X.C1CDR
            public final void onShowVideoAd() {
            }
        });
        if (ProcessUtil.isMiniGameProcess(HostAppInfoUtil.getHostApplication())) {
            BdpBaseApp.getApplication();
            ExcitingVideoAd.init(c1799010wo4, new IImageLoadFactory() { // from class: X.19Hb
                @Override // com.ss.android.excitingvideo.IImageLoadFactory
                public final IImageLoadListener createImageLoad() {
                    this.LIZ.getClass();
                    return new IImageLoadListener() { // from class: X.0x65
                        public View LIZ;

                        @Override // com.ss.android.excitingvideo.IImageLoadListener
                        public final View createImageView(Context context, float f) {
                            if (this.LIZ == null) {
                                this.LIZ = MiniGameService.inst().getBaseLibDepend().createImageView(context);
                            }
                            MiniGameService.inst().getBaseLibDepend().setRadius(context, this.LIZ, f);
                            return this.LIZ;
                        }

                        @Override // com.ss.android.excitingvideo.IImageLoadListener
                        public final void setRadius(Context context, float f, float f2, float f3, float f4) {
                            MiniGameService.inst().getBaseLibDepend().setRadius(context, this.LIZ, f, f2, f3, f4);
                        }

                        @Override // com.ss.android.excitingvideo.IImageLoadListener
                        public final void setUrl(Context context, String str, int i, int i2, final ImageLoadCallback imageLoadCallback) {
                            if (!TextUtils.isEmpty(str) && context != null && this.LIZ != null) {
                                MiniGameService.inst().getBaseLibDepend().setUrl(context, this.LIZ, str, i, i2, new MpImageLoadCallback() { // from class: X.0x6B
                                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback
                                    public final void onFail() {
                                        imageLoadCallback.onFail();
                                    }

                                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.MpImageLoadCallback
                                    public final void onSuccess() {
                                        imageLoadCallback.onSuccess();
                                    }
                                });
                            }
                        }
                    };
                }
            }, iDownloadListenerCreateInnerDownloadListenerInBdpProcess, new C0JH8() { // from class: X.0JH9
                @Override // com.ss.android.excitingvideo.IOpenWebListener
                public final void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
                    AdIpcActivity.LIZLLL(context, str, str2, str3, str4, baseAd);
                }
            }, new InterfaceC21555919Hm() { // from class: X.19Ho
                public static JSONObject LIZ(JSONObject jSONObject, int i) {
                    if (jSONObject == null) {
                        return null;
                    }
                    try {
                        return new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.mi.me.min1.ad.ip.wr.AdIpcEventListener$1", "concurrentJSONObject", "java/lang/Throwable", ProfileManager.VERSION);
                        if (i <= 0) {
                            return null;
                        }
                        Thread.yield();
                        return LIZ(jSONObject, i - 1);
                    }
                }

                @Override // com.ss.android.excitingvideo.IAdEventListener
                public final void onAdEventV3(Context context, final String str, JSONObject jSONObject) {
                    final JSONObject jSONObjectLIZ = LIZ(jSONObject, 2);
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.19ID
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0JLR.LIZ().logAdEventV3(str, jSONObjectLIZ);
                        }
                    });
                }

                @Override // com.ss.android.excitingvideo.IAdEventListener
                public void onAdEvent(Context context, final String str, final String str2, final long j, final long j2, final String str3, JSONObject jSONObject, final int i) {
                    final JSONObject jSONObjectLIZ = LIZ(jSONObject, 2);
                    BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.19IC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C0JLR.LIZ().logAdEvent(str, str2, j, j2, str3, jSONObjectLIZ, i);
                        }
                    });
                }
            });
            C0JH5.LIZ.LIZ = RewardedAdLiveServiceImpl.LIZ;
            Bundle adConfig = c19hw.getAdConfig();
            if (adConfig != null) {
                if (adConfig.containsKey("key.banner.ad.pool.cache.count")) {
                    adConfig.getInt("key.banner.ad.pool.cache.count");
                }
                if (adConfig.containsKey("key.banner.ad.pool.cache.timeout")) {
                    adConfig.getLong("key.banner.ad.pool.cache.timeout");
                }
            }
            ExcitingVideoAd.setResourcePreloadListener(new InterfaceC21554719Ha() { // from class: X.19Hd
                @Override // com.ss.android.excitingvideo.IResourcePreloadListener
                public final void preload(final String str, final List<String> list) {
                    if (str != null && list != null) {
                        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.19IG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C0JLR.LIZ().preload(str, list);
                            }
                        });
                    }
                }
            });
        } else {
            InterfaceC21555519Hi.LIZ.LIZ = interfaceC21555919Hm;
            InterfaceC21555619Hj.LIZ.LIZ = interfaceC21554719Ha;
            InterfaceC21555719Hk.LIZ.LIZ = null;
            C0JH6.LIZ.LIZ = c0jh8;
            C0JH5.LIZ.LIZ = RewardedAdLiveServiceImpl.LIZ;
            C0JH3.LIZ.LIZ = c0jh4;
            InterfaceC1757440vj1.LIZ.LIZ = c19hw.createAdTrackUrlsHandler();
            C21556219Hp.LIZ = new C21555819Hl(this);
        }
        this.b = true;
    }

    @Override // com.minigame.merge.miniapp.ad.service.BdpAdDependService
    public final C1CDZ createGameAdManager(C1CDR c1cdr) {
        return new C1CD6(c1cdr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014 A[FALL_THROUGH, PHI: r3
      0x0014: PHI (r3v3 boolean) = (r3v0 boolean), (r3v0 boolean), (r3v1 boolean), (r3v0 boolean) binds: [B:3:0x0011, B:21:0x0065, B:28:0x0079, B:25:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014 A[PHI: r3
      0x0014: PHI (r3v3 boolean) = (r3v0 boolean), (r3v0 boolean), (r3v1 boolean), (r3v0 boolean) binds: [B:3:0x0011, B:21:0x0065, B:28:0x0079, B:25:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.minigame.merge.miniapp.ad.service.BdpAdDependService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isSupportAd(com.bytedance.bdp.appbase.context.BdpAppContext r7, com.minigame.merge.miniapp.ad.model.AdType r8) {
        /*
            r6 = this;
            android.app.Application r0 = r7.getApplicationContext()
            com.bytedance.bdp.bdpbase.util.ProcessUtil.isMiniGameProcess(r0)
            int[] r1 = X.C21558219Ij.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            r4 = 1
            r3 = 0
            switch(r0) {
                case 1: goto L63;
                case 2: goto L63;
                case 3: goto L63;
                case 4: goto L63;
                case 5: goto L63;
                case 6: goto L63;
                case 7: goto L51;
                default: goto L14;
            }
        L14:
            com.bytedance.bdp.appbase.core.IAppInfo r5 = r7.getAppInfo()
            int[] r1 = X.C21558119Ii.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L24;
                case 2: goto L4f;
                case 3: goto L4d;
                case 4: goto L4b;
                case 5: goto L49;
                case 6: goto L47;
                case 7: goto L45;
                case 8: goto L42;
                case 9: goto L3f;
                case 10: goto L3c;
                default: goto L23;
            }
        L23:
            r4 = -1
        L24:
            com.bytedance.bdp.appbase.base.entity.SandboxJsonObject r2 = new com.bytedance.bdp.appbase.base.entity.SandboxJsonObject
            r2.<init>()
            java.lang.String r1 = "type"
            java.lang.String r0 = r8.getStrType()
            r2.put(r1, r0)
            org.json.JSONObject r1 = r2.toJson()
            java.lang.String r0 = "mp_unsupported_ad"
            com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor.statusRate(r5, r0, r4, r1)
        L3b:
            return r3
        L3c:
            r4 = 10
            goto L24
        L3f:
            r4 = 9
            goto L24
        L42:
            r4 = 8
            goto L24
        L45:
            r4 = 7
            goto L24
        L47:
            r4 = 6
            goto L24
        L49:
            r4 = 5
            goto L24
        L4b:
            r4 = 4
            goto L24
        L4d:
            r4 = 3
            goto L24
        L4f:
            r4 = 2
            goto L24
        L51:
            Y.AObjectS135S0000000_44 r1 = new Y.AObjectS135S0000000_44
            r0 = 17
            r1.<init>(r0)
            java.lang.Object r0 = com.ss.aweme.paas.AwemePaasTargetUtilsKt.call(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            goto L64
        L63:
            r0 = 1
        L64:
            r2 = 2
            if (r0 == 0) goto L14
            int[] r1 = X.C21558019Ih.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            if (r0 == r4) goto L77
            if (r0 == r2) goto L77
            switch(r0) {
                case 7: goto L77;
                case 8: goto L77;
                case 9: goto L77;
                case 10: goto L77;
                default: goto L76;
            }
        L76:
            goto L14
        L77:
            boolean r3 = r6.b
            if (r3 != 0) goto L3b
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21554919Hc.isSupportAd(com.bytedance.bdp.appbase.context.BdpAppContext, com.minigame.merge.miniapp.ad.model.AdType):boolean");
    }
}
