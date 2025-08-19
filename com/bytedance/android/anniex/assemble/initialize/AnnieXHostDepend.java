package com.bytedance.android.anniex.assemble.initialize;

import X.C1521720pap;
import X.C1534730pvo;
import X.C1534750pvq;
import X.C2292511Eha;
import X.InterfaceC1529160pmp;
import X.InterfaceC1534770pvs;
import X.InterfaceC949960aid;
import android.app.Application;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.business.lite.AnnieXLiveLitePageDelegateProvider;
import com.bytedance.android.annie.business.lynx.AnnieXLivePropsProvider;
import com.bytedance.android.anniex.ability.service.AnnieXPitayaProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider;
import com.bytedance.android.anniex.assemble.initialize.impl.DefaultAnnieXHostActivityService;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.depend.ApplicationDepend;
import com.bytedance.android.anniex.base.depend.DeviceDepend;
import com.bytedance.android.anniex.base.service.AnnieXServiceProvider;
import com.bytedance.android.anniex.base.service.AnnieXSettingsService;
import com.bytedance.android.anniex.lite.AnnieXLynxProcess;
import com.bytedance.android.anniex.lite.LitePageService;
import com.bytedance.android.anniex.lite.base.IAnnieXHostActivityService;
import com.bytedance.android.anniex.lite.base.IAnnieXLitePageDelegateProvider;
import com.bytedance.android.anniex.lite.base.IAnnieXLynxProcess;
import com.bytedance.android.anniex.lite.base.ILitePageService;
import com.bytedance.android.anniex.lite.flow.AnnieXDefaultPreloadStrategyProvider;
import com.bytedance.android.anniex.lite.flow.base.dispatch.IAnnieXPreloadStrategyProvider;
import com.bytedance.android.anniex.lite.utils.AnnieXLuckyPropsProvider;
import com.bytedance.android.anniex.utils.IAnnieXLatchService;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.ability.latch.AnnieXLatchServiceImpl;
import com.bytedance.android.livesdk.livehybrid.middleware.lite.impl.infrastructure.LiveSaaSServiceProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.lynx.resource.forest.ForestLynxRequestProvider;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxEnv;
import com.relax.RelaxView;
import com.relax.embedding.LLog;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.uirender.UIRenderRegistry;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXContextProvider;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXPitayaProvider;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXPropsProvider;
import com.ss.android.ugc.aweme.bullet.initialize.DefaultAnnieXSettingsService;
import com.ss.android.ugc.aweme.bullet.lite.AnnieXBulletLitePageDelegateProvider;
import com.ss.android.ugc.aweme.bullet.lite.LuckyAnnieXContextProvider;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.openplatform_ofg_api.h5.IOpenForGoodH5Service;
import com.ss.android.ugc.aweme.openplatform_ofg_impl.h5.OpenForGoodH5Service;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXHostDepend implements InterfaceC1529160pmp {
    public void ensureRuntimeReady() {
    }

    @Override // X.InterfaceC1529160pmp
    public ApplicationDepend createApplicationDepend() {
        return new ApplicationDepend() { // from class: X.0WA8
            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final void LJII() {
            }

            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final Context LIZ() {
                return AppContextManager.INSTANCE.getApplicationContext();
            }

            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final String LJFF() {
                return C1534780pvt.LIZ();
            }

            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final boolean LJIIIIZZ() {
                return AppContextManager.INSTANCE.isPreinstall();
            }

            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final boolean LJIIIZ() {
                return !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
            }

            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final int LIZLLL() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.TextPrimary);
            }

            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final int LJ() {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.BGPrimary);
            }

            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final boolean LJI() {
                try {
                    return ComplianceServiceProvider.businessService().isGuestMode();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann1.ass18.ini1.AnnieXHostDepend$createApplicationDepend$1", "isbasmod1", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // com.bytedance.android.anniex.base.depend.ApplicationDepend
            public final int LIZJ(String url) {
                IOpenForGoodH5Service iOpenForGoodH5ServiceLJFF;
                Intrinsics.checkNotNullParameter(url, "url");
                Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOpenForGoodH5Service.class, false);
                if (serviceFromMap != null) {
                    iOpenForGoodH5ServiceLJFF = (IOpenForGoodH5Service) serviceFromMap;
                } else {
                    iOpenForGoodH5ServiceLJFF = OpenForGoodH5Service.LJFF();
                }
                return iOpenForGoodH5ServiceLJFF.LIZIZ(url);
            }
        };
    }

    @Override // X.InterfaceC1529160pmp
    public DeviceDepend createDeviceDepend() {
        return new DeviceDepend() { // from class: X.10MN
            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final String LIZIZ() {
                return "aweBreakPoint";
            }

            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final boolean LJ() {
                return IFoldCommonServiceDelegate.INSTANCE.isFoldDevice();
            }

            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final boolean LJFF() {
                return IPadCommonServiceDelegate.INSTANCE.isPad();
            }

            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final String LIZJ() {
                int foldStatus = IFoldCommonServiceDelegate.INSTANCE.getFoldStatus();
                if (foldStatus != 1) {
                    if (foldStatus != 2) {
                        if (foldStatus != 3) {
                            return "";
                        }
                        return "flat";
                    }
                    return "half";
                }
                return "folded";
            }

            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final String LIZLLL() {
                int foldType = IFoldCommonServiceDelegate.INSTANCE.getFoldType();
                if (foldType != 1) {
                    if (foldType != 2) {
                        return "";
                    }
                    return "vertical";
                }
                return "horizontal";
            }

            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final Map<String, Integer> LIZ(int i, int i2) {
                BreakPointClass breakPointClassPrevious;
                Integer numValueOf;
                BreakPointClass breakPointClassPrevious2;
                Integer numValueOf2;
                List<BreakPointClass> list = BreakPointConfig.LIZLLL;
                ListIterator<BreakPointClass> listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        breakPointClassPrevious = listIterator.previous();
                        if (i >= breakPointClassPrevious.LIZ) {
                            break;
                        }
                    } else {
                        breakPointClassPrevious = null;
                        break;
                    }
                }
                BreakPointClass breakPointClass = breakPointClassPrevious;
                if (breakPointClass != null) {
                    numValueOf = Integer.valueOf(breakPointClass.LIZ);
                } else {
                    numValueOf = null;
                }
                List<BreakPointClass> list2 = BreakPointConfig.LIZLLL;
                ListIterator<BreakPointClass> listIterator2 = list2.listIterator(list2.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        breakPointClassPrevious2 = listIterator2.previous();
                        if (i2 >= breakPointClassPrevious2.LIZ) {
                            break;
                        }
                    } else {
                        breakPointClassPrevious2 = null;
                        break;
                    }
                }
                BreakPointClass breakPointClass2 = breakPointClassPrevious2;
                if (breakPointClass2 != null) {
                    numValueOf2 = Integer.valueOf(breakPointClass2.LIZ);
                } else {
                    numValueOf2 = null;
                }
                if (numValueOf == null || numValueOf2 == null) {
                    return null;
                }
                return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("horizontal", numValueOf), TuplesKt.to("vertical", numValueOf2));
            }

            @Override // com.bytedance.android.anniex.base.depend.DeviceDepend
            public final void LJI(IContainer iContainer, IBulletContainer iBulletContainer, final Map<String, Object> map) {
                if (map != null) {
                    IEvent iEvent = new IEvent(map) { // from class: X.0pAS
                        public final Object LIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return "breakPointChange";
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZ;
                        }

                        {
                            this.LIZ = new JSONObject(map);
                        }
                    };
                    if (iContainer != null) {
                        iContainer.sendEvent(iEvent);
                    }
                    if (iBulletContainer != null) {
                        iBulletContainer.onEvent(iEvent);
                    }
                }
            }
        };
    }

    @Override // X.InterfaceC1529160pmp
    public AnnieXServiceProvider createServiceProvider(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
        if (Intrinsics.areEqual(bid, "default_bid")) {
            return new AnnieXServiceProvider() { // from class: X.0psL
                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final AnnieXPitayaProvider createAnnieXPitayaProvider() {
                    return new DefaultAnnieXPitayaProvider();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final AnnieXSettingsService createAnnieXSettingsService() {
                    return new DefaultAnnieXSettingsService();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXContextProvider createIAnnieXContextProvider() {
                    return new DefaultAnnieXContextProvider();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXHostActivityService createIAnnieXHostActivityService() {
                    return new DefaultAnnieXHostActivityService();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXLitePageDelegateProvider createIAnnieXLitePageDelegateProvider() {
                    return new AnnieXBulletLitePageDelegateProvider();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXLynxProcess createIAnnieXLynxProcess() {
                    return new AnnieXLynxProcess();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXPreloadStrategyProvider createIAnnieXPreloadStrategyProvider() {
                    return new AnnieXDefaultPreloadStrategyProvider();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXPropsProvider createIAnnieXPropsProvider() {
                    return new DefaultAnnieXPropsProvider();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final ILitePageService createILitePageService() {
                    return new LitePageService();
                }
            };
        }
        if (Intrinsics.areEqual(bid, "webcast")) {
            return new AnnieXServiceProvider() { // from class: X.0pvn
                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXBizPropsProvider createIAnnieXBizPropsProvider() {
                    return new AnnieXLivePropsProvider();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXLatchService createIAnnieXLatchService() {
                    return new AnnieXLatchServiceImpl(0);
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXLitePageDelegateProvider createIAnnieXLitePageDelegateProvider() {
                    return new AnnieXLiveLitePageDelegateProvider();
                }
            };
        }
        if (Intrinsics.areEqual(bid, "liveSaaS")) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            return new LiveSaaSServiceProvider((Application) applicationContext);
        }
        if (Intrinsics.areEqual(bid, "BDUG_BID")) {
            return new AnnieXServiceProvider() { // from class: X.0pcM
                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXBizPropsProvider createIAnnieXBizPropsProvider() {
                    return new AnnieXLuckyPropsProvider();
                }

                @Override // com.bytedance.android.anniex.base.service.AnnieXServiceProvider
                public final IAnnieXContextProvider createIAnnieXContextProvider() {
                    return new LuckyAnnieXContextProvider();
                }
            };
        }
        if (Intrinsics.areEqual(bid, iPoiServiceLLJJJJLIIL.LJJLIIIJILLIZJL())) {
            return iPoiServiceLLJJJJLIIL.LJLLJ();
        }
        return null;
    }

    @Override // X.InterfaceC1529160pmp
    public void initRelax(Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ForestLynxRequestProvider forestLynxRequestProvider = new ForestLynxRequestProvider(new C1521720pap(new BaseServiceContext(context, false), "default_bid"));
        RelaxView.initGlobal(context);
        InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
        synchronized (LynxEnv.inst()) {
            if (!C2292511Eha.LIZIZ) {
                if (LynxEnv.inst().getResProvider() == null) {
                    LynxEnv.inst().setResProvider(forestLynxRequestProvider);
                }
                if (!LynxEnv.inst().isNativeLibraryLoaded()) {
                    LLog.w("relaxui lynx so not loaded, try init it");
                    LynxEnv.inst().initNativeLibraries(new C1534730pvo());
                }
                C1534750pvq.LIZ().LIZIZ();
                C2292511Eha.LIZIZ = true;
            }
        }
        UIRenderRegistry.LIZ.put(UIRenderRegistry.RenderType.LYNX_UI, new InterfaceC1534770pvs() { // from class: X.0pvr
            @Override // X.InterfaceC1534770pvs
            public final C2292511Eha LIZ(Context context2, Object customParams) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(customParams, "customParams");
                return new C2292511Eha();
            }
        });
    }
}
