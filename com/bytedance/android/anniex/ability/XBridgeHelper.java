package com.bytedance.android.anniex.ability;

import X.C1154630g2k;
import X.C1520830pZO;
import X.C354101Iy;
import X.InterfaceC522390KTy;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXCustomActivityService;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.service.IAnnieXService;
import com.bytedance.android.anniex.lite.utils.AnnieXSettings;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.utils.WebcastContainerInitializerInAnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.kit.service.BaseBridgeService;
import com.bytedance.ies.bullet.core.kit.service.IBridgeService;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBridgeContext;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.base.TraceEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XBridgeHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String bid, LynxBDXBridge lynxBDXBridge) {
        LynxBridgeContext lynxBridgeContextLIZJ;
        ContextProviderFactory contextProviderFactory;
        IAnnieXContextProvider iAnnieXContextProvider;
        Intrinsics.checkNotNullParameter(bid, "bid");
        if (lynxBDXBridge != null && (lynxBridgeContextLIZJ = lynxBDXBridge.LIZJ()) != null && (contextProviderFactory = (ContextProviderFactory) lynxBridgeContextLIZJ.getService(ContextProviderFactory.class)) != null) {
            AnnieX.INSTANCE.getClass();
            IAnnieXContextProvider iAnnieXContextProvider2 = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, bid);
            if (iAnnieXContextProvider2 != null) {
                iAnnieXContextProvider2.LJIIIIZZ(contextProviderFactory, bid);
            }
            if (!AnnieXSettings.LIZIZ() && (iAnnieXContextProvider = (IAnnieXContextProvider) ServiceCenter.Companion.instance().get(bid, IAnnieXContextProvider.class)) != null) {
                iAnnieXContextProvider.LJIIIIZZ(contextProviderFactory, bid);
            }
            contextProviderFactory.removeAll();
        }
    }

    public static LynxBDXBridge LIZ(Context context, AnnieXLynxModel lynxModel, LynxViewBuilder lynxViewBuilder) {
        boolean z;
        LynxBDXBridge lynxBDXBridge;
        AnnieXLynxModel.CompactConfig compactConfig;
        String str = "webcast";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        Intrinsics.checkNotNullParameter(lynxViewBuilder, "lynxViewBuilder");
        TraceEvent.beginSection("XBridgeHelper:getLynxBridge");
        try {
            if (!Intrinsics.areEqual(lynxModel.LIZJ, "webcast")) {
                str = "";
            }
            if (!lynxModel.LJIIJ && ((compactConfig = lynxModel.LJIILJJIL) == null || !compactConfig.LIZ)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                new C354101Iy(false);
                String containerID = lynxModel.getSessionId();
                Intrinsics.checkNotNullParameter(containerID, "containerID");
                lynxBDXBridge = new LynxBDXBridge(context, containerID);
                lynxBDXBridge.LJI(lynxViewBuilder);
                lynxBDXBridge.LJIIL = str;
            } else {
                lynxBDXBridge = new LynxBDXBridge(context, lynxModel.getSessionId());
                lynxBDXBridge.LJI(lynxViewBuilder);
                lynxBDXBridge.LJIIL = str;
            }
            return lynxBDXBridge;
        } finally {
            TraceEvent.endSection("XBridgeHelper:getLynxBridge");
        }
    }

    public static void LIZIZ(LynxBDXBridge lynxBdxBridge, AnnieXLynxView view, AnnieXLynxModel lynxModel) {
        Intrinsics.checkNotNullParameter(lynxBdxBridge, "lynxBdxBridge");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        if (!Intrinsics.areEqual(lynxModel.LIZJ, "Loki")) {
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = lynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJIIJJI(sessionId);
        }
        lynxBdxBridge.LIZLLL(view);
        AnnieXLynxModel.CompactConfig compactConfig = lynxModel.LJIILJJIL;
        if (compactConfig != null && compactConfig.LJ) {
            ALambdaS305S0300000_31 aLambdaS305S0300000_31 = new ALambdaS305S0300000_31(lynxBdxBridge, view, lynxModel, 0);
            if (lynxBdxBridge.LJIJI == null) {
                lynxBdxBridge.LJIJI = new ArrayList();
            }
            List<Function0<Unit>> list = lynxBdxBridge.LJIJI;
            if (list != null) {
                ((ArrayList) list).add(aLambdaS305S0300000_31);
            }
        } else {
            LIZJ(lynxBdxBridge, view, lynxModel);
        }
        if (!Intrinsics.areEqual(lynxModel.LIZJ, "Loki")) {
            MonitorManager monitorManager2 = MonitorManager.LIZ;
            String sessionId2 = lynxModel.getSessionId();
            monitorManager2.getClass();
            MonitorManager.LJIIL(sessionId2);
        }
    }

    public static void LIZJ(final LynxBDXBridge lynxBDXBridge, final AnnieXLynxView annieXLynxView, final AnnieXLynxModel annieXLynxModel) {
        BulletSettings bulletSettingsProvideBulletSettings;
        List<MethodFinder> listCreateMethodFinder;
        AnnieXLynxModel.CompactConfig compactConfig;
        IAnnieXContextProvider iAnnieXContextProvider;
        Context context = annieXLynxView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerWeakHolder(Context.class, context);
        contextProviderFactory.registerWeakHolder(LynxView.class, annieXLynxView);
        contextProviderFactory.registerWeakHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0NI7
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                AnnieXLynxView annieXLynxView2 = annieXLynxView;
                if (xReadableMap == null || (jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)) == null) {
                    jSONObject = new JSONObject();
                }
                annieXLynxView2.sendEvent(eventName, jSONObject, true);
            }
        });
        contextProviderFactory.registerWeakHolder(IDLXBridgeMethod.JSEventDelegate.class, new IDLXBridgeMethod.JSEventDelegate() { // from class: X.0NIK
            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
            public final void sendJSEvent(String eventName, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                annieXLynxView.sendEvent(eventName, map, true);
            }
        });
        lynxBDXBridge.registerService(ContextProviderFactory.class, contextProviderFactory);
        AnnieX annieX = AnnieX.INSTANCE;
        String str = annieXLynxModel.LIZJ;
        annieX.getClass();
        IAnnieXService iAnnieXServiceLJI = AnnieX.LJI(IAnnieXCustomActivityService.class, str);
        if (iAnnieXServiceLJI != null) {
            lynxBDXBridge.registerService(IAnnieXCustomActivityService.class, iAnnieXServiceLJI);
        }
        lynxBDXBridge.registerService(InterfaceC522390KTy.class, new InterfaceC522390KTy() { // from class: X.0pb9
            @Override // X.InterfaceC522390KTy
            public final String LIZ() {
                String queryParameter = annieXLynxModel.getOriginalUri().getQueryParameter(Constants.APP_ID);
                if (queryParameter == null) {
                    return "";
                }
                return queryParameter;
            }
        });
        IContainerInstance iContainerInstance = new IContainerInstance() { // from class: X.0pat
            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final View view() {
                return annieXLynxView;
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final String bid() {
                return annieXLynxModel.LIZJ;
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final String sessionId() {
                return annieXLynxModel.getSessionId();
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final Uri uri() {
                return annieXLynxModel.getOriginalUri();
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final Context context() {
                if (IConditionCallKt.enableFlowUpdateContext()) {
                    Context context2 = annieXLynxView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "{\n                    ly…context\n                }");
                    return context2;
                }
                return lynxBDXBridge.getContext();
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final void sendEvent(String eventName, Object obj) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                annieXLynxView.sendEvent(eventName, obj, true);
            }
        };
        lynxBDXBridge.LIZJ().registerService(IContainerInstance.class, iContainerInstance);
        final ContextProviderFactory contextProviderFactory2 = (ContextProviderFactory) lynxBDXBridge.LIZJ().getService(ContextProviderFactory.class);
        if (contextProviderFactory2 != null) {
            if (!annieXLynxModel.LJIIJ && ((compactConfig = annieXLynxModel.LJIILJJIL) == null || !compactConfig.LIZ)) {
                String str2 = annieXLynxModel.LIZJ;
                if (AnnieXSettings.LIZIZ()) {
                    iAnnieXContextProvider = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, str2);
                } else {
                    iAnnieXContextProvider = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, str2);
                    if (iAnnieXContextProvider == null) {
                        iAnnieXContextProvider = (IAnnieXContextProvider) ServiceCenter.Companion.instance().get(str2, IAnnieXContextProvider.class);
                    }
                    iAnnieXContextProvider.LJJIL(iContainerInstance, lynxBDXBridge.getContext(), contextProviderFactory2);
                }
                if (iAnnieXContextProvider != null) {
                    iAnnieXContextProvider.LJJIL(iContainerInstance, lynxBDXBridge.getContext(), contextProviderFactory2);
                }
            }
            contextProviderFactory2.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0pbA
                @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
                public final String provideContainerID() {
                    return annieXLynxModel.getSessionId();
                }
            });
            contextProviderFactory2.registerHolder(IContainerInstance.class, iContainerInstance);
            contextProviderFactory2.registerHolder(IBulletContainer.class, new C1154630g2k(contextProviderFactory2, annieXLynxModel, annieXLynxView, lynxBDXBridge) { // from class: X.0par
                public final ContextProviderFactory b;
                public final /* synthetic */ AnnieXLynxModel c;
                public final /* synthetic */ AnnieXLynxView d;
                public final /* synthetic */ LynxBDXBridge e;

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final ContextProviderFactory getProviderFactory() {
                    return this.b;
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final Uri getCurrentUri() {
                    return this.c.getOriginalUri();
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final Uri getProcessingUri() {
                    return this.c.getOriginalUri();
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final String getSessionId() {
                    return this.c.getSessionId();
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final IKitViewService getKitView() {
                    final AnnieXLynxView annieXLynxView2 = this.d;
                    final AnnieXLynxModel annieXLynxModel2 = this.c;
                    return new AbstractC1523510pdi(annieXLynxModel2) { // from class: X.0pas
                        public IServiceToken c;
                        public final /* synthetic */ AnnieXLynxModel e;

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final String getViewTag() {
                            return "annie-x";
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final IServiceToken getContext() {
                            return this.c;
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final View realView() {
                            return this.d;
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final String getSessionId() {
                            return this.e.getSessionId();
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void onHide() {
                            this.d.sendEvent("viewAppeared", new JavaOnlyArray(), true);
                            this.d.onEnterBackground();
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void onShow() {
                            this.d.sendEvent("viewDisappeared", new JavaOnlyArray(), true);
                            this.d.onEnterForeground();
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void destroy(boolean z) {
                            this.d.destroy();
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void setContext(IServiceToken iServiceToken) {
                            Intrinsics.checkNotNullParameter(iServiceToken, "<set-?>");
                            this.c = iServiceToken;
                        }

                        {
                            this.e = annieXLynxModel2;
                            this.c = new IServiceToken(this.d, annieXLynxModel2) { // from class: X.0paq
                                public final BaseServiceContext a;
                                public final /* synthetic */ AnnieXLynxModel b;

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final IServiceContext getServiceContext() {
                                    return this.a;
                                }

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final Map<Class<?>, Object> getAllDependency() {
                                    return IServiceToken.DefaultImpls.getAllDependency(this);
                                }

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final String getBid() {
                                    return this.b.LIZJ;
                                }

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final <T> T getDependency(Class<T> cls) {
                                    return (T) IServiceToken.DefaultImpls.getDependency(this, cls);
                                }

                                @Override // com.bytedance.ies.bullet.service.base.api.IServiceToken
                                public final <T extends IBulletService> T getService(Class<T> cls) {
                                    return (T) IServiceToken.DefaultImpls.getService(this, cls);
                                }

                                {
                                    this.b = annieXLynxModel2;
                                    this.a = new BaseServiceContext(annieXLynxView.getContext(), BulletEnv.Companion.getInstance().LIZ);
                                }
                            };
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void sendEvent(String eventName, Object obj) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            this.d.sendEvent(eventName, obj, true);
                        }

                        @Override // com.bytedance.ies.bullet.service.base.IKitViewService
                        public final void sendEvent(String eventName, Object obj, boolean z) {
                            Intrinsics.checkNotNullParameter(eventName, "eventName");
                            this.d.sendEvent(eventName, obj, true);
                        }
                    };
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final BulletContext getBulletContext() {
                    Context context2;
                    BulletContext bulletContextCreateBulletContext = BulletContextManager.Companion.getInstance().createBulletContext();
                    AnnieXLynxModel annieXLynxModel2 = this.c;
                    AnnieXLynxView annieXLynxView2 = this.d;
                    LynxBDXBridge lynxBDXBridge2 = this.e;
                    bulletContextCreateBulletContext.setSessionId(annieXLynxModel2.getSessionId());
                    bulletContextCreateBulletContext.setBid(annieXLynxModel2.LIZJ);
                    if (IConditionCallKt.enableFlowUpdateContext()) {
                        context2 = annieXLynxView2.getContext();
                    } else {
                        context2 = lynxBDXBridge2.getContext();
                    }
                    bulletContextCreateBulletContext.setContext(context2);
                    bulletContextCreateBulletContext.setSimpleCard(true);
                    return bulletContextCreateBulletContext;
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public final <T extends IBulletService> T getBulletService(Class<T> clazz) {
                    Intrinsics.checkNotNullParameter(clazz, "clazz");
                    return (T) ServiceCenter.Companion.instance().get(this.c.LIZJ, clazz);
                }

                @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
                public void onEvent(IEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    this.d.sendEvent(event.getName(), event.getParams(), true);
                }

                {
                    this.c = annieXLynxModel;
                    this.d = annieXLynxView;
                    this.e = lynxBDXBridge;
                    this.b = contextProviderFactory2;
                }
            });
        }
        IBridgeService iBridgeService = (IBridgeService) ServiceCenter.Companion.instance().get(annieXLynxModel.LIZJ, IBridgeService.class);
        if (iBridgeService != null) {
            ContextProviderFactory contextProviderFactory3 = (ContextProviderFactory) lynxBDXBridge.LIZJ().getService(ContextProviderFactory.class);
            if (contextProviderFactory3 != null && (listCreateMethodFinder = iBridgeService.createMethodFinder(contextProviderFactory3)) != null) {
                Iterator<T> it = listCreateMethodFinder.iterator();
                while (it.hasNext()) {
                    lynxBDXBridge.addCustomMethodFinder((MethodFinder) it.next());
                }
            }
            if (iBridgeService instanceof BaseBridgeService) {
                BaseBridgeService baseBridgeService = (BaseBridgeService) iBridgeService;
                ContextProviderFactory contextProviderFactory4 = (ContextProviderFactory) lynxBDXBridge.LIZJ().getService(ContextProviderFactory.class);
                if (contextProviderFactory4 == null) {
                    contextProviderFactory4 = new ContextProviderFactory();
                }
                MethodFinder methodFinderCreateFirstFinder = baseBridgeService.createFirstFinder(contextProviderFactory4);
                if (methodFinderCreateFirstFinder != null) {
                    lynxBDXBridge.addCustomMethodFinder(methodFinderCreateFirstFinder, 0);
                }
                if (Intrinsics.areEqual(annieXLynxModel.getOriginalUri().getQueryParameter("enable_annie_jsb_for_common"), ProfileManager.VERSION)) {
                    ContextProviderFactory contextProviderFactory5 = (ContextProviderFactory) lynxBDXBridge.LIZJ().getService(ContextProviderFactory.class);
                    if (contextProviderFactory5 == null) {
                        contextProviderFactory5 = new ContextProviderFactory();
                    }
                    WebcastContainerInitializerInAnnieX.LIZ(annieXLynxModel, annieXLynxView, lynxBDXBridge, contextProviderFactory5);
                }
            }
        }
        if (IConditionCallKt.enableAnnieXBridgeThreadOpt()) {
            ISettingService iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class);
            if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null) {
                lynxBDXBridge.LJFF(bulletSettingsProvideBulletSettings.getJsbThreadOptConfig(), bulletSettingsProvideBulletSettings.isJSBThreadOptEnable());
            }
            if (Intrinsics.areEqual(annieXLynxModel.LIZJ, "webcast")) {
                lynxBDXBridge.LJFF(CollectionsKt__CollectionsJVMKt.listOf(new C1520830pZO(SetsKt__SetsKt.hashSetOf("bdx_thread_opt_all_schema"), SetsKt__SetsKt.hashSetOf("sendLogV3", "setStorage"), 26)), true);
            }
        }
    }
}
