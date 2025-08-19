package com.bytedance.android.ec.sdk.plugin;

import X.C0CRS;
import X.C0O7O;
import X.C1561330qci;
import X.C1H0X;
import X.C350780DiL;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.abtest.ECSettingsConfig;
import com.bytedance.android.ec.core.abtest.NetworkABTest;
import com.bytedance.android.ec.core.address.AddressService;
import com.bytedance.android.ec.core.buynow.BuyNowBizCode;
import com.bytedance.android.ec.core.buynow.BuyNowPerformanceOpt;
import com.bytedance.android.ec.core.cps.CyberProtectionConfig;
import com.bytedance.android.ec.core.cps.CyberProtectionInjector;
import com.bytedance.android.ec.core.event.eventdumper.ECEventDumper;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import com.bytedance.android.ec.core.utils.ECScreenCaptureHelper;
import com.bytedance.android.ec.core.utils.EComFoldDeviceInfoInjector;
import com.bytedance.android.ec.core.utils.OnECScreenCaptureListener;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.core.utils.font.ECFontHelper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.local.api.IECCoreDebugService;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.initalizer.ECBizInitializer;
import com.bytedance.android.ec.sdk.initalizer.ECBizInitializer$Companion$toInitRunnable$1;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.plugin.initializer.LocalConstConfigInitializer;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.address.IAddressService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.commentv3.utils.CommentPreloadHelper;
import com.bytedance.android.shopping.data.api.IECYataService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.ugc.aweme.experiment.ShoppingMallOptExperiment;
import com.ss.android.ugc.aweme.experiment.ShoppingPreloadOptAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class MainInitializer {
    public static final MainInitializer INSTANCE = new MainInitializer();
    public static final AtomicInteger initNum = new AtomicInteger(0);
    public static final Lazy hostAppInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(171));

    @JvmStatic
    public static final void preloadServiceMap() {
        Map<Class, Object> map = C0O7O.LIZ;
    }

    private final IECHostAppInfo getHostAppInfo() {
        return (IECHostAppInfo) hostAppInfo$delegate.getValue();
    }

    private final void initService() {
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        Map<Class, Object> map = C0O7O.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "map");
        eCServiceManager.registerServices(map);
    }

    private final void registerEvent() {
        ECLiveHybridUtil.registerJsEventSubscriber("registerScreenShot", new IECJsEventSubscriber() { // from class: X.0DiN
            public final C350810DiO LIZ = new OnECScreenCaptureListener() { // from class: X.0DiO
                @Override // com.bytedance.android.ec.core.utils.OnECScreenCaptureListener
                public final void onChange(String filePath) {
                    Intrinsics.checkNotNullParameter(filePath, "filePath");
                    if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "RegisterScreenShotSubscribe$screenShotListener$1_onChange_mainHandler");
                        transmitHandler.post(new Runnable() { // from class: X.0DiP
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ECLiveHybridUtil.enqueueEvent("ecUserDidTakeScreenshot", new JSONObject());
                            }
                        });
                        return;
                    }
                    ECLiveHybridUtil.enqueueEvent("ecUserDidTakeScreenshot", new JSONObject());
                }
            };

            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ECScreenCaptureHelper eCScreenCaptureHelper = ECScreenCaptureHelper.INSTANCE;
                WeakHashMap<Context, OnECScreenCaptureListener> weakHashMap = ECScreenCaptureHelper.observers;
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                weakHashMap.put(eCAppInfoService.getApplicationContext(), this.LIZ);
                eCScreenCaptureHelper.registerScreenCaptureObserver(eCAppInfoService.getApplicationContext());
            }
        });
        ECLiveHybridUtil.registerJsEventSubscriber("unRegisterScreenShot", new IECJsEventSubscriber() { // from class: X.0DiM
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                Intrinsics.checkNotNullParameter(params, "params");
                ECScreenCaptureHelper eCScreenCaptureHelper = ECScreenCaptureHelper.INSTANCE;
                WeakHashMap<Context, OnECScreenCaptureListener> weakHashMap = ECScreenCaptureHelper.observers;
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                weakHashMap.put(eCAppInfoService.getApplicationContext(), null);
                eCScreenCaptureHelper.unRegisterScreenCaptureObserver(eCAppInfoService.getApplicationContext());
            }
        });
    }

    @JvmStatic
    public static final void init() {
        MainInitializer mainInitializer = INSTANCE;
        if (mainInitializer.getHostAppInfo().isLocalTest() || mainInitializer.getHostAppInfo().isDebug()) {
            ((IECHostService) ECServiceManager.INSTANCE.getService(IECHostService.class)).enableBoe();
        }
        mainInitializer.initService();
        mainInitializer.initBusiness();
    }

    private final void initBusiness() {
        if (initNum.incrementAndGet() <= 1 && getHostAppInfo().isLocalTest()) {
            Map<Class<IECCoreDebugService>, Object> mapInjectECCore = IECLocalService.Companion.injectECCore();
            if (mapInjectECCore != null) {
                ECServiceManager.INSTANCE.registerServices(mapInjectECCore);
            }
            Context applicationContext = getHostAppInfo().getApplicationContext();
            if (applicationContext != null) {
                ECEventDumper.Companion.init(applicationContext);
            }
        }
        ECLiveHybridUtil.INSTANCE.injectECLiveBridges();
        registerEvent();
        C0CRS.LIZ.getClass();
        Single.create(C1561330qci.LIZ).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe();
        EComFoldDeviceInfoInjector injection = EComFoldDeviceInfoInjector.LIZ;
        Intrinsics.checkNotNullParameter(injection, "injection");
        C350780DiL.LIZ.add(injection);
        ECServiceManager eCServiceManager = ECServiceManager.INSTANCE;
        ((C1H0X) eCServiceManager.getService(C1H0X.class)).init();
        eCServiceManager.registerService(IAddressService.class, new AddressService());
        ECBizInitializer$Companion$toInitRunnable$1 eCBizInitializer$Companion$toInitRunnable$1 = new ECBizInitializer$Companion$toInitRunnable$1(null, new ECBizInitializer[]{new ECBizInitializer() { // from class: X.0D3n
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                return Boxing.boxBoolean(true);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                C337150D3m c337150D3m = C337140D3l.LIZ;
                if ((c337150D3m.LJI() > 0 || c337150D3m.LJIIIIZZ() || c337150D3m.LJIIIZ()) && (ShoppingMallOptExperiment.LIZ() || !((Boolean) ShoppingPreloadOptAB.LIZ.getValue()).booleanValue())) {
                    Runnable runnable = new Runnable() { // from class: com.bytedance.android.ec.core.anchorv3.PdpPerfOpt$onECSdkInit$action$1
                        public CallbackRunnable _d_p;
                        public boolean a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!this.a) {
                                this.a = true;
                                ThreadUtilKt.LIZIZ(new ALambdaS838S0100000_7(this, 33));
                            }
                        }
                    };
                    if (c337150D3m.LIZIZ() > 0) {
                        Lazy lazy = UIUtils.LIZ;
                        UIUtils.LIZIZ().postDelayed(runnable, c337150D3m.LIZIZ());
                    }
                    IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                    if (iEShoppingHostService != null) {
                        iEShoppingHostService.scheduleOnBootFinish(runnable);
                    }
                }
                return Unit.INSTANCE;
            }
        }, new ECBizInitializer() { // from class: X.0DiH
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                return Boxing.boxBoolean(true);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                Boolean bool = BuyNowPerformanceOpt.LIZ;
                RunnableC350730DiG runnableC350730DiG = new Runnable() { // from class: X.0DiG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        Object objCreateFailure;
                        if (BuyNowPerformanceOpt.LIZ == null) {
                            BuyNowPerformanceOpt.LIZ = Boolean.TRUE;
                        }
                        if (BuyNowPerformanceOpt.LJIIIZ()) {
                            BuyNowPerformanceOpt.LJIIJ(BuyNowBizCode.BUY);
                            BuyNowPerformanceOpt.LJIIJ(BuyNowBizCode.YATA_SKUBUY);
                        }
                        if (BuyNowPerformanceOpt.LJIIIZ()) {
                            TTCJPayUtils.Companion.getInstance().preLoadFinanceRisk();
                        }
                        Map mapLJFF = BuyNowPerformanceOpt.LJFF();
                        if (mapLJFF != null && Intrinsics.areEqual(mapLJFF.get("buy_now_preconnect_url"), (Object) 1)) {
                            if (BuyNowPerformanceOpt.LJI()) {
                                str = "https://ec5-core.ecombdapi.com/";
                            } else {
                                str = "https://ec.ecombdapi.com/";
                            }
                            try {
                                TTNetInit.preconnectUrl(str);
                                objCreateFailure = Unit.INSTANCE;
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.e.co.buy.BuyNowPerformanceOpt$onECSdkInit$action$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                            if (thM1869exceptionOrNullimpl != null) {
                                ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
                            }
                        }
                    }
                };
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                if (iEShoppingHostService != null) {
                    iEShoppingHostService.scheduleOnBootFinish(runnableC350730DiG);
                }
                return Unit.INSTANCE;
            }
        }, new ECBizInitializer() { // from class: X.0D3k
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                return Boxing.boxBoolean(true);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                Lazy lazy = SkuPerformanceOpt.LIZ;
                RunnableC337120D3j runnableC337120D3j = new Runnable() { // from class: X.0D3j
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean zAreEqual;
                        Map mapLIZIZ = SkuPerformanceOpt.LIZIZ();
                        if (mapLIZIZ != null) {
                            zAreEqual = Intrinsics.areEqual(mapLIZIZ.get("ec_sku_load_on_boot_finish"), (Object) 1);
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            Context applicationContext2 = ECAppInfoService.INSTANCE.getApplicationContext();
                            if (applicationContext2 != null) {
                                SlcGeckoTemplateMgr.initBiz$default(SlcGeckoTemplateMgr.INSTANCE, "yata_sku", "ecom_sku_pannel_template", C599240NVn.LIZIZ(applicationContext2), AFLambdaS303S0000000_7.get$arr$(156), null, 16, null);
                            }
                            ECLogService.INSTANCE.tag("SkuPerformanceOpt").i("preloadTemplate on bootFinish");
                            return;
                        }
                        ECLogService.INSTANCE.tag("SkuPerformanceOpt").i("not preloadTemplate on bootFinish");
                    }
                };
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                if (iEShoppingHostService != null) {
                    iEShoppingHostService.scheduleOnBootFinish(runnableC337120D3j);
                }
                return Unit.INSTANCE;
            }
        }, new ECBizInitializer() { // from class: X.0Czi
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                return Boxing.boxBoolean(true);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                C336040Czf.LIZ = true;
                ECSettingsConfig eCSettingsConfigLIZJ = C336040Czf.LIZJ();
                if (eCSettingsConfigLIZJ != null && eCSettingsConfigLIZJ.getPreloadEnable()) {
                    final RunnableC336050Czg runnableC336050Czg = new RunnableC336050Czg(System.currentTimeMillis());
                    ECSettingsConfig eCSettingsConfigLIZJ2 = C336040Czf.LIZJ();
                    if (eCSettingsConfigLIZJ2 != null) {
                        long delayInitDuration = eCSettingsConfigLIZJ2.getDelayInitDuration();
                        if (delayInitDuration > 0) {
                            Lazy lazy = UIUtils.LIZ;
                            UIUtils.LIZIZ().postDelayed(new Runnable() { // from class: X.0Czh
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    RunnableC336050Czg runnableC336050Czg2 = runnableC336050Czg;
                                    if (!runnableC336050Czg2.a) {
                                        runnableC336050Czg2.a = true;
                                        ThreadUtilKt.LIZIZ(AFLambdaS303S0000000_7.get$arr$(136));
                                    }
                                }
                            }, delayInitDuration);
                        }
                    }
                    IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                    if (iEShoppingHostService != null) {
                        iEShoppingHostService.scheduleOnBootFinish(runnableC336050Czg);
                    }
                }
                return Unit.INSTANCE;
            }
        }, new ECBizInitializer() { // from class: X.0D31
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                return Boxing.boxBoolean(true);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                ECFontHelper eCFontHelper = ECFontHelper.LIZ;
                IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService != null && iShoppingPerfOptService.isECFontPreloadDelay()) {
                    Object value = ECFontHelper.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((Executor) value).execute(new Runnable() { // from class: X.0D32
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                            if (iEShoppingHostService != null) {
                                iEShoppingHostService.scheduleOnBootFinish(new Runnable() { // from class: X.0D33
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ECFontHelper.LIZ.LIZLLL(false);
                                    }
                                });
                            }
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }, new ECBizInitializer() { // from class: X.0DiQ
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                return Boxing.boxBoolean(C359080Dvj.LIZIZ());
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                if (C359080Dvj.LIZIZ()) {
                    CommentPreloadHelper.LIZIZ(null);
                    com.bytedance.android.shopping.anchorv3.commentv2.CommentPreloadHelper.LIZLLL(null);
                }
                return Unit.INSTANCE;
            }
        }, new ECBizInitializer() { // from class: X.0DiI
            {
                CyberProtectionInjector injection2 = CyberProtectionInjector.LIZ;
                Intrinsics.checkNotNullParameter(injection2, "injection");
                C350780DiL.LIZ.add(injection2);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                CyberProtectionInjector.LIZ.getClass();
                CyberProtectionConfig.LIZ.getClass();
                boolean z = true;
                if (((Number) CyberProtectionConfig.LIZJ.getValue()).intValue() != 1) {
                    z = false;
                }
                return Boxing.boxBoolean(z);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                CyberProtectionInjector.LIZ.getClass();
                CyberProtectionInjector.LIZJ();
                return Unit.INSTANCE;
            }
        }, new ECBizInitializer() { // from class: X.0D6d
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                boolean zBooleanValue;
                Boolean bool;
                Object obj = ECSettingKeys.getEC_YATA_SWITCH_CONFIG().get("enable_yata_initializer");
                if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = true;
                }
                return Boxing.boxBoolean(zBooleanValue);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                if (iEShoppingHostService != null) {
                    iEShoppingHostService.scheduleOnBootFinish(new Runnable() { // from class: X.0D6e
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IECYataService yataService;
                            IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                            if (iEShoppingService != null && (yataService = iEShoppingService.getYataService()) != null) {
                                yataService.initYata();
                            }
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }, new ECBizInitializer() { // from class: X.0DiJ
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                return Boxing.boxBoolean(true);
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                boolean z = C350770DiK.LIZ;
                if (C350770DiK.LIZ) {
                    Runnable runnable = new Runnable() { // from class: com.bytedance.android.ec.core.cart.CartPerformanceOpt$cartCachePrefetch$action$1
                        public CallbackRunnable _d_p;
                        public boolean a;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (!this.a) {
                                this.a = true;
                                ThreadUtilKt.LIZIZ(new ALambdaS838S0100000_7(this, 42));
                            }
                        }
                    };
                    IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
                    if (iEShoppingHostService != null) {
                        iEShoppingHostService.scheduleOnBootFinish(runnable);
                    }
                }
                return Unit.INSTANCE;
            }
        }, new LocalConstConfigInitializer(), new ECBizInitializer() { // from class: X.091i
            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZ() {
                return Boxing.boxBoolean(((Boolean) NetworkABTest.LIZLLL.getValue()).booleanValue());
            }

            @Override // com.bytedance.android.ec.sdk.initalizer.ECBizInitializer
            public final Object LIZIZ(Continuation<? super Unit> continuation) {
                Object objLIZJ = NetworkABTest.LIZJ(continuation);
                if (objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZJ;
                }
                return Unit.INSTANCE;
            }
        }});
        if (eCServiceManager.hasService(IEShoppingHostService.class) && ((IEShoppingHostService) eCServiceManager.getService(IEShoppingHostService.class)).needBootFinish()) {
            ((IEShoppingHostService) eCServiceManager.getService(IEShoppingHostService.class)).scheduleOnBootFinish(eCBizInitializer$Companion$toInitRunnable$1);
        } else {
            eCBizInitializer$Companion$toInitRunnable$1.run();
        }
    }
}
