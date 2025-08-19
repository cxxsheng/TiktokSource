package com.bytedance.android.livesdk.feed.context;

import X.AbstractC212611182c;
import X.C033I;
import X.C2284831EOo;
import X.C288240BBj;
import X.C624702Pa;
import X.C624802Pb;
import X.InterfaceC1486030ofG;
import X.InterfaceC1486080ofL;
import Y.AConsumerS196S0000000_49;
import Y.ARunnableS170S0000000_49;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.service.ILiveDrawerFeed;
import com.bytedance.android.live.core.IInnerSDKCore;
import com.bytedance.android.live.core.InnerSDKCore;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.initialize.LiveWTO;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.impl.NetWorkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.IBaseHostServiceForSaas$CC;
import com.bytedance.android.livehostapi.LiveSdkInitHelper;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livehostapi.business.IHostMiniAppCard;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livehostapi.platform.IHostPerformanceHelper;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.tab.monitor.FeedTabMonitor;
import com.bytedance.android.livesdk.feed.tab.repository.newtab.NewTabRepository;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.model.TabRequestOptHelper;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import com.bytedance.android.livesdkapi.init.LiveInitializeSettingConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes46.dex */
public class LiveFeedContext {
    public static volatile Context appContext;
    public static boolean hasInjected;
    public static volatile InterfaceC1486080ofL hostService;
    public static volatile boolean inited;
    public static C033I<Locale> localeProxy;
    public static volatile LiveFeedContext instance = new LiveFeedContext();
    public static final Object lock = new Object();

    public static void setLocaleObjectProxy(C033I<Locale> c033i) {
    }

    public static InterfaceC1486080ofL hostService() {
        return hostService;
    }

    public static LiveFeedContext inst() {
        return instance;
    }

    public static InterfaceC1486030ofG getService() {
        return new InterfaceC1486030ofG() { // from class: X.1EOw
        };
    }

    public static Context appContext() {
        if (appContext == null) {
            Context context = hostService().appContext().context();
            appContext = context;
            return context;
        }
        return appContext;
    }

    public static Locale currentLocale() {
        if (hostService() != null) {
            return hostService().appContext().currentLocale();
        }
        return Locale.getDefault();
    }

    public static void feedProtoInit() {
        synchronized (lock) {
            if (hasInjected) {
                return;
            }
            hasInjected = true;
            LiveTraceLogger.inst().getClass();
            AbstractC212611182c.LJIIJ("ttlive_init", "feedProtoInit: run");
        }
    }

    public static void delayInit() {
        LiveWTO.INSTANCE.ensureTaskReady(29);
        if (TabRequestOptHelper.canRequestTabForDelayInit()) {
            C2284831EOo.LJFF().LIZIZ(FeedTabMonitor.Action.TRIGGER_ACTION_BOOST_LATE).subscribe(new AConsumerS196S0000000_49(6), new AConsumerS196S0000000_49(7));
        }
        if (LiveSdkInitHelper.isEnableFeedOpt()) {
            feedProtoInit();
        }
    }

    public static void setAppContext(Context context) {
        appContext = context;
    }

    public static void init(final InterfaceC1486080ofL interfaceC1486080ofL) {
        if (interfaceC1486080ofL == null) {
            ALogger.e("LiveFeedContext_", "feedHostService init err feedHostService = null");
        }
        if (!inited) {
            synchronized (LiveFeedContext.class) {
                if (!inited) {
                    inited = true;
                    hostService = new InterfaceC1486080ofL(interfaceC1486080ofL) { // from class: X.0ofM
                        public final InterfaceC1486080ofL LIZ;

                        @Override // X.InterfaceC1486110ofO
                        public final /* synthetic */ void LJIILL() {
                            IBaseHostServiceForSaas$CC.$default$videoContext(this);
                        }

                        @Override // X.InterfaceC1486080ofL, X.InterfaceC1486140ofR
                        public final IHostPerformanceHelper LIZ() {
                            return this.LIZ.LIZ();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LIZLLL */
                        public final IHostPerformanceMonitor LIZJ() {
                            return this.LIZ.LIZJ();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJFF */
                        public final InterfaceC1604770rkm LJJII() {
                            return this.LIZ.LJJII();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJI */
                        public final IHostLog log() {
                            return this.LIZ.log();
                        }

                        @Override // X.InterfaceC1486140ofR
                        public final IHostMiniAppCard LJII() {
                            return this.LIZ.LJII();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJIIIZ */
                        public final InterfaceC940870aTy config() {
                            return this.LIZ.config();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJIIJ */
                        public final InterfaceC936960aNf monitor() {
                            return this.LIZ.monitor();
                        }

                        @Override // X.InterfaceC1486140ofR
                        public final IHostCheckLive LJIIJJI() {
                            return this.LIZ.LJIIJJI();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJIILJJIL */
                        public final IHostContext appContext() {
                            return this.LIZ.appContext();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJIIZILJ */
                        public final IHostShare share() {
                            return this.LIZ.share();
                        }

                        @Override // X.InterfaceC1486140ofR
                        public final IHostFeed LJIJ() {
                            return this.LIZ.LJIJ();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJIJI */
                        public final IHostBusiness LJIIL() {
                            return this.LIZ.LJIIL();
                        }

                        @Override // X.InterfaceC1486140ofR
                        public final IHostLiveOpenPlatform LJIJJ() {
                            return this.LIZ.LJIJJ();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJIJJLI */
                        public final InterfaceC1429040nBL LJIILLIIL() {
                            return this.LIZ.LJIILLIIL();
                        }

                        @Override // com.bytedance.android.livehostapi.IMiddleHostService
                        /* renamed from: LJIL */
                        public final IHostUser user() {
                            return this.LIZ.user();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJJ */
                        public final IHostLiveAd LJIILIIL() {
                            return this.LIZ.LJIILIIL();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJJI */
                        public final IHostVerify LJIIIIZZ() {
                            return this.LIZ.LJIIIIZZ();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJJIFFI */
                        public final IHostAction action() {
                            return this.LIZ.action();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJJIII */
                        public final IHostNetwork network() {
                            return this.LIZ.network();
                        }

                        @Override // X.InterfaceC1486140ofR
                        /* renamed from: LJJIIJ */
                        public final IHostApp LJ() {
                            return this.LIZ.LJ();
                        }

                        @Override // X.InterfaceC1486140ofR
                        public final C1EP5 LIZIZ() {
                            return this.LIZ.LIZIZ();
                        }

                        {
                            this.LIZ = interfaceC1486080ofL;
                        }
                    };
                    appContext = interfaceC1486080ofL.appContext().context();
                    initInternal(interfaceC1486080ofL);
                }
            }
        }
    }

    public static void initInternal(InterfaceC1486080ofL interfaceC1486080ofL) {
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJIIJ("ttlive_init", "LiveFeedContext initInternal");
        LiveInitializeSettingConfig liveInitializeSettingConfigOptimizeConfig = LiveInitAssistant.INSTANCE.optimizeConfig();
        try {
            new ILiveDrawerFeed() { // from class: X.1EMz
                {
                    if (LiveInitAssistant.INSTANCE.optimizeConfig().LIZ()) {
                        try {
                            ConcurrentHashMap<Class<? extends IService>, Object> concurrentHashMap = ServiceManager.LIZ;
                            if (!concurrentHashMap.containsKey(ILiveDrawerFeed.class)) {
                                concurrentHashMap.put(ILiveDrawerFeed.class, this);
                                return;
                            }
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    }
                    if (ServiceManager.getService(ILiveDrawerFeed.class) == null) {
                        ServiceManager.registerService(ILiveDrawerFeed.class, this);
                    }
                }

                @Override // com.bytedance.android.live.base.service.ILiveDrawerFeed
                public final void clearDrawerData(FragmentActivity fragmentActivity) {
                    if (fragmentActivity != null) {
                        try {
                            ((C2284011ELk) ViewModelProviders.of(fragmentActivity).get(C2284011ELk.class)).a.clear();
                            C2284241EMh c2284241EMh = (C2284241EMh) ViewModelProviders.of(fragmentActivity).get(C2284241EMh.class);
                            c2284241EMh.L = false;
                            c2284241EMh.R = 0;
                            c2284241EMh.Q = 0;
                            c2284241EMh.nJ();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.f.api.liv610", "cledra5d", "java/lang/Exception", ProfileManager.VERSION);
                            ALogger.e("LiveDrawerFeedService.clearDrawerData", e);
                        }
                    }
                }
            };
            if (LiveInitAssistant.LJII.LIZIZ) {
                if (!ServiceManager.LJFF(INetworkService.class)) {
                    new NetWorkService(interfaceC1486080ofL.network());
                }
            } else if (liveInitializeSettingConfigOptimizeConfig.LIZ()) {
                new NetWorkService(interfaceC1486080ofL.network());
            } else {
                try {
                    C624702Pa.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.network.impl.NetWorkService"), new C624802Pb(IHostNetwork.class, interfaceC1486080ofL.network()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv4.uti.jav1", "neins1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } catch (ClassNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.f.con5.liv692", "inint1", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            C288240BBj.LJIIZILJ().getClass();
            AbstractC212611182c.LIZLLL("ttlive_feed", "NetWorkService init fail");
            C288240BBj c288240BBjLJIIZILJ = C288240BBj.LJIIZILJ();
            StackTraceElement[] stackTrace = e2.getStackTrace();
            c288240BBjLJIIZILJ.getClass();
            AbstractC212611182c.LJIILJJIL(stackTrace, 6);
        }
        LiveInitAssistant.INSTANCE.getClass();
        if (!LiveInitAssistant.LJFF.LIZ() && !LiveSdkInitHelper.isEnableFeedOpt()) {
            feedProtoInit();
        } else {
            ((INetworkService) ServiceManager.getService(INetworkService.class)).ensureFeedProtoInjected(new ARunnableS170S0000000_49(2));
        }
        if (TabRequestOptHelper.canRequestTabForInit()) {
            NewTabRepository.LIZLLL.getValue().LIZIZ(FeedTabMonitor.Action.TRIGGER_ACTION_BOOST).subscribe(new AConsumerS196S0000000_49(8), new AConsumerS196S0000000_49(9));
        }
        InnerSDKCore.setLiveSDKCore(new IInnerSDKCore() { // from class: X.1EOv
            @Override // com.bytedance.android.live.core.IInnerSDKCore
            public final String getChannel() {
                return LiveFeedContext.hostService().appContext().getChannel();
            }

            @Override // com.bytedance.android.live.core.IInnerSDKCore
            public final Context getContext() {
                return LiveFeedContext.hostService().appContext().context();
            }
        });
    }
}
