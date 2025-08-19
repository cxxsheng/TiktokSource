package com.bytedance.android.anniex.ui;

import X.AbstractC1526600pih;
import X.C0HDP;
import X.C0XNL;
import X.C1157590g7W;
import X.C1252640iap;
import X.C1509930pHo;
import X.C1516840pSx;
import X.C1518800pW7;
import X.C1520690pZA;
import X.C1522480pc3;
import X.C1522490pc4;
import X.C1523660pdx;
import X.C1524030peY;
import X.C1524450pfE;
import X.C1524880pfv;
import X.C1527120pjX;
import X.C1527700pkT;
import X.C1527710pkU;
import X.C1527810pke;
import X.C1528420pld;
import X.C1528520pln;
import X.C1528810pmG;
import X.C1529640pnb;
import X.C1539480q3T;
import X.C1547050qFg;
import X.C1547190qFu;
import X.C504180JjB;
import X.C595810NIi;
import X.C789580UrR;
import X.C894320Yvz;
import X.InterfaceC1524380pf7;
import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Looper;
import android.view.MotionEvent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.ability.XBridgeHelper;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.engine.AnnieXLynxEngine;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.monitor.AnnieXCardScene;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.anniex.scene.core.UrlUsageTracker;
import com.bytedance.android.anniex.solutions.card.AirActionConstant$AirSolutionLifecycle;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.utils.DebugTagDrawable;
import com.bytedance.android.anniex.utils.IAnnieXLatchService;
import com.bytedance.android.anniex.utils.LynxViexExtKt;
import com.bytedance.android.anniex.utils.UrlExtKt;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.standard.ContainerType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.ResourceFrom;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.postprocessor.ProcessedData;
import com.bytedance.ies.argus.aspect.eventCenter.BaseEventCenter;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusLynxViewAspect;
import com.bytedance.ies.argus.bean.AspectContext;
import com.bytedance.ies.argus.repository.ArgusConfigManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.common.DebugConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.deprecate.fake.ContainerBidParam;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.forest.ForestResourceInfo;
import com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate;
import com.bytedance.ies.bullet.service.base.BulletPageUrl;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.ui.common.Orientation;
import com.bytedance.ies.bullet.ui.common.utils.ScreenInfo;
import com.bytedance.ies.bullet.ui.common.utils.ViewUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.optimize.OptimizeConfigKt;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBridgeContext;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.protocol.auth.AuthPriority;
import com.bytedance.sdk.xbridge.cn.registry.core.RefType;
import com.google.gson.Gson;
import com.lynx.devtoolwrapper.LynxDevtool;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxLoadMode;
import com.lynx.tasm.LynxLoadOption;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.LynxUpdateMeta;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.utils.CallStackUtil;
import com.lynx.tasm.utils.UIThreadUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS26S1400000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXLynxView extends LynxView {
    public static final /* synthetic */ int w = 0;
    public String a;
    public String b;
    public LynxBDXBridge c;
    public C1527710pkU d;
    public WeakReference<IAnnieXLifeCycle> e;
    public IAnnieXLifeCycle f;
    public C1539480q3T g;
    public C1539480q3T h;
    public String i;
    public String j;
    public Scenes k;
    public final Map<String, Object> l;

    /* renamed from: m, reason: collision with root package name */
    public Orientation f5278m;
    public float n;
    public boolean o;
    public String p;
    public boolean q;
    public int r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public ResourceInfo f5279t;
    public C1524880pfv u;
    public boolean v;

    public final String getBid() {
        return this.b;
    }

    public final boolean getIsFromEngine() {
        return this.s;
    }

    public final ResourceInfo getResourceInfo$anniex_release() {
        return this.f5279t;
    }

    public final String getSessionId() {
        return this.a;
    }

    public final LynxDevtool LJJ() {
        LynxTemplateRender lynxTemplateRender = this.mLynxTemplateRender;
        if (lynxTemplateRender != null) {
            return lynxTemplateRender.getDevTool();
        }
        return null;
    }

    @Override // com.lynx.tasm.LynxView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str = this.a;
        String str2 = this.i;
        monitorManager.getClass();
        MonitorManager.LJI(str, str2);
    }

    private final LynxViewClient getAirSolutionLynxViewClient() {
        final ALambdaS862S0100000_31 aLambdaS862S0100000_31 = new ALambdaS862S0100000_31(this, 46);
        final ALambdaS862S0100000_31 aLambdaS862S0100000_312 = new ALambdaS862S0100000_31(this, 47);
        return new LynxViewClient(aLambdaS862S0100000_31, aLambdaS862S0100000_312) { // from class: X.0pkb
            public final Function0<Unit> a;
            public final Function0<Unit> b;

            @Override // com.lynx.tasm.LynxViewClient
            public final void onFirstScreen() {
                super.onFirstScreen();
                this.b.invoke();
            }

            @Override // com.lynx.tasm.LynxViewClient
            public final void onLoadSuccess() {
                super.onLoadSuccess();
                this.a.invoke();
            }

            {
                Intrinsics.checkNotNullParameter(aLambdaS862S0100000_31, "onLoadSuccessOuter");
                Intrinsics.checkNotNullParameter(aLambdaS862S0100000_312, "onFirstScreenOuter");
                this.a = aLambdaS862S0100000_31;
                this.b = aLambdaS862S0100000_312;
            }
        };
    }

    public final ContextProviderFactory getBridgeContextProviderFactory$anniex_release() {
        LynxBridgeContext lynxBridgeContextLIZJ;
        LynxBDXBridge lynxBDXBridge = this.c;
        if (lynxBDXBridge != null && (lynxBridgeContextLIZJ = lynxBDXBridge.LIZJ()) != null) {
            return (ContextProviderFactory) lynxBridgeContextLIZJ.getService(ContextProviderFactory.class);
        }
        return null;
    }

    public final void LJIL() {
        XBridgeHelper.LIZLLL(this.b, this.c);
        C1509930pHo.LIZJ(this.a);
        C1539480q3T c1539480q3T = this.g;
        if (c1539480q3T != null) {
            removeLynxViewClient(c1539480q3T);
        }
        setAsyncImageInterceptor(null);
        ((LinkedHashMap) this.l).clear();
        LynxBDXBridge lynxBDXBridge = this.c;
        if (lynxBDXBridge != null) {
            lynxBDXBridge.release();
        }
        String str = this.p;
        if (str != null) {
            C595810NIi.LJFF(str);
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str2 = this.a;
        monitorManager.getClass();
        MonitorManager.LJJJJZ(str2);
        super.destroy();
    }

    @Override // com.lynx.tasm.LynxView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z;
        C894320Yvz c894320Yvz;
        TraceEvent.beginSection("AnnieXLynxView:onDetachedFromWindow");
        try {
            super.onDetachedFromWindow();
            TraceEvent.enableTrace();
            WeakReference<IAnnieXLifeCycle> weakReference = this.e;
            IAnnieXLifeCycle iAnnieXLifeCycle = null;
            if (weakReference != null) {
                iAnnieXLifeCycle = weakReference.get();
            }
            if ((iAnnieXLifeCycle instanceof C894320Yvz) && (c894320Yvz = (C894320Yvz) iAnnieXLifeCycle) != null) {
                c894320Yvz.LIZLLL(this);
            }
            MonitorManager monitorManager = MonitorManager.LIZ;
            String str = this.a;
            if (!IConditionCallKt.disableAnnieXCardDetachE2EReport()) {
                z = true;
            } else {
                z = false;
            }
            MonitorManager.LJJJLL(monitorManager, str, false, null, null, z, 14);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:onDetachedFromWindow");
        }
    }

    public final void onHide() {
        C1520690pZA runtimeConfig;
        sendEvent("viewDisappeared", null, true);
        onEnterBackground();
        LynxBDXBridge lynxBDXBridge = this.c;
        if (lynxBDXBridge != null && (runtimeConfig = lynxBDXBridge.getRuntimeConfig()) != null) {
            runtimeConfig.LIZ = false;
        }
        C0HDP.LJ.set(true);
        C1527710pkU c1527710pkU = this.d;
        if (c1527710pkU != null) {
            c1527710pkU.LIZ(AirActionConstant$AirSolutionLifecycle.OnHide);
        }
    }

    public final void onShow() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isViewFirstAppeared", this.o);
        sendEvent("viewAppeared", jSONObject, true);
        onEnterForeground();
        this.o = false;
        C0HDP.LJ.set(false);
        C1527710pkU c1527710pkU = this.d;
        if (c1527710pkU != null) {
            c1527710pkU.LIZ(AirActionConstant$AirSolutionLifecycle.OnShow);
        }
    }

    @Override // com.lynx.tasm.LynxView
    public void destroy() {
        TraceEvent.beginSection("AnnieXLynxView:destroy");
        try {
            if (Intrinsics.areEqual(this.b, "Loki") && this.v) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AnnieXLynxView_destroy");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0pka
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIL();
                    }
                }, 20L);
            } else {
                TraceEvent.enableTrace();
                MonitorManager.LJJJLL(MonitorManager.LIZ, this.a, true, null, null, false, 28);
                XBridgeHelper.LIZLLL(this.b, this.c);
                C1509930pHo.LIZJ(this.a);
                C1539480q3T c1539480q3T = this.g;
                if (c1539480q3T != null) {
                    removeLynxViewClient(c1539480q3T);
                }
                setAsyncImageInterceptor(null);
                ((LinkedHashMap) this.l).clear();
                LynxBDXBridge lynxBDXBridge = this.c;
                if (lynxBDXBridge != null) {
                    lynxBDXBridge.release();
                }
                if (IConditionCallKt.enableJsbBridgeReleaseOpt()) {
                    this.c = null;
                }
                String str = this.p;
                if (str != null) {
                    C595810NIi.LJFF(str);
                }
                HybridLogger.INSTANCE.getClass();
                HybridLogger.LIZIZ("AnnieX", "removeScreenCaptureListener", null, null);
                C1524880pfv c1524880pfvLJIIJJI = LJIIJJI(null);
                if (c1524880pfvLJIIJJI != null) {
                    c1524880pfvLJIIJJI.LIZIZ();
                }
                AnnieX annieX = AnnieX.INSTANCE;
                String str2 = this.b;
                annieX.getClass();
                IAnnieXLatchService iAnnieXLatchService = (IAnnieXLatchService) AnnieX.LJI(IAnnieXLatchService.class, str2);
                if (iAnnieXLatchService != null) {
                    iAnnieXLatchService.LJ(this.a);
                }
                C1527120pjX.LIZ.LIZ(this.a);
                if (IConditionCallKt.enableFixDestroyWithOutForestRelease()) {
                    ForestLoader.INSTANCE.release(this.a);
                }
                MonitorManager.LJJJJZ(this.a);
                super.destroy();
            }
        } finally {
            TraceEvent.endSection("AnnieXLynxView:destroy");
        }
    }

    public final void setResourceInfo$anniex_release(ResourceInfo resourceInfo) {
        this.f5279t = resourceInfo;
    }

    public final void setViewZoom(float f) {
        this.n = f;
    }

    public final void setGroupName(String groupName) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        this.p = groupName;
    }

    public final void setViewScene$anniex_release(Scenes scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.k = scene;
    }

    @Override // com.lynx.tasm.LynxView
    public void addLynxViewClient(LynxViewClient lynxViewClient) {
        if (this.s) {
            C1539480q3T c1539480q3T = this.g;
            if (c1539480q3T != null) {
                c1539480q3T.addClient(lynxViewClient);
                return;
            }
            return;
        }
        super.addLynxViewClient(lynxViewClient);
    }

    public final <T> void unRegisterService(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        LynxBDXBridge lynxBDXBridge = this.c;
        if (lynxBDXBridge != null) {
            lynxBDXBridge.unRegisterService(clazz);
        }
    }

    @Override // com.lynx.tasm.LynxView
    public void updateData(TemplateData templateData) {
        C1527710pkU c1527710pkU = this.d;
        if (c1527710pkU != null) {
            c1527710pkU.LIZIZ(templateData, false);
        }
        super.updateData(templateData);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1524880pfv LJIIJJI(com.bytedance.android.anniex.model.AnnieXLynxModel r3) {
        /*
            r2 = this;
            if (r3 == 0) goto Lf
            com.bytedance.android.anniex.model.AnnieXLynxModel$CompactConfig r0 = r3.LJIILJJIL
            if (r0 == 0) goto Lf
            boolean r1 = r0.LIZLLL
            r0 = 1
            if (r1 != r0) goto Lf
        Lb:
            r1 = 0
            if (r0 == 0) goto L11
            return r1
        Lf:
            r0 = 0
            goto Lb
        L11:
            X.0pfv r0 = r2.u
            if (r0 != 0) goto L1b
            X.0pfv r0 = X.C1524910pfy.LIZ(r1, r2)
            r2.u = r0
        L1b:
            X.0pfv r0 = r2.u
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.ui.AnnieXLynxView.LJIIJJI(com.bytedance.android.anniex.model.AnnieXLynxModel):X.0pfv");
    }

    public final <T> T LJIIL(Class<T> clazz) {
        LynxBridgeContext lynxBridgeContextLIZJ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        LynxBDXBridge lynxBDXBridge = this.c;
        if (lynxBDXBridge != null && (lynxBridgeContextLIZJ = lynxBDXBridge.LIZJ()) != null) {
            return (T) lynxBridgeContextLIZJ.getService(clazz);
        }
        return null;
    }

    public final void LJJIFFI(AbstractC1526600pih service) {
        C1524450pfE c1524450pfE;
        Intrinsics.checkNotNullParameter(service, "service");
        C1524880pfv c1524880pfvLJIIJJI = LJIIJJI(null);
        if (c1524880pfvLJIIJJI != null && (c1524450pfE = c1524880pfvLJIIJJI.LIZ) != null) {
            c1524450pfE.LIZIZ.LJI(service.LIZ(), "biz service");
        }
    }

    @Override // com.lynx.tasm.LynxView
    public void updateGlobalProps(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
        TraceEvent.beginSection("LynxView:updateGlobalProps");
        try {
            super.updateGlobalProps(props);
        } finally {
            TraceEvent.endSection("LynxView:updateGlobalProps");
        }
    }

    public final Map<String, Object> LJIILIIL(AnnieXLynxModel annieXLynxModel) {
        Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(getContext());
        if (pageGlobalPropsByActivity != null) {
            AnnieXLynxModel.CompactConfig compactConfig = annieXLynxModel.LJIILJJIL;
            if (compactConfig != null && compactConfig.LJI) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(pageGlobalPropsByActivity);
                linkedHashMap.remove("bottomHeight");
                linkedHashMap.remove("contentHeight");
                linkedHashMap.remove("contentWidth");
                linkedHashMap.remove("safeAreaHeight");
                linkedHashMap.remove("topHeight");
                return linkedHashMap;
            }
            return pageGlobalPropsByActivity;
        }
        return null;
    }

    @Override // com.lynx.tasm.LynxView, com.lynx.tasm.behavior.ui.UIBody.UIBodyView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann1.ui.ann25", "com_bytedance_android_anniex_ui_AnnieXLynxView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.lynx.tasm.LynxView
    public void resetData(TemplateData templateData) {
        TraceEvent.beginSection("AnnieXLynxView:resetData");
        try {
            C1527710pkU c1527710pkU = this.d;
            if (c1527710pkU != null) {
                c1527710pkU.LIZIZ(templateData, true);
            }
            if (templateData == null) {
                templateData = null;
            } else {
                templateData.put("bullet_update_type", 0);
            }
            super.resetData(templateData);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:resetData");
        }
    }

    @Override // com.lynx.tasm.LynxView
    public void setGlobalProps(Map<String, Object> map) {
        if (map != null && Intrinsics.areEqual(this.b, "Loki")) {
            Object obj = map.get("opt_loki_destroy");
            if (obj == null) {
                obj = Boolean.FALSE;
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            this.v = ((Boolean) obj).booleanValue();
        }
        super.setGlobalProps(map);
    }

    @Override // com.lynx.tasm.LynxView
    public void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TraceEvent.beginSection("AnnieXLynxView:updateData");
        try {
            C1527710pkU c1527710pkU = this.d;
            if (c1527710pkU != null) {
                c1527710pkU.LIZJ(data, false);
            }
            TemplateData templateDataFromMap = TemplateData.fromMap(data);
            templateDataFromMap.put("bullet_update_type", 1);
            templateDataFromMap.markReadOnly();
            super.updateData(templateDataFromMap);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:updateData");
        }
    }

    @Override // com.lynx.tasm.LynxView
    public void updateGlobalProps(TemplateData props) {
        Intrinsics.checkNotNullParameter(props, "props");
        TraceEvent.beginSection("LynxView:updateGlobalProps");
        try {
            super.updateGlobalProps(props);
        } finally {
            TraceEvent.endSection("LynxView:updateGlobalProps");
        }
    }

    public final void setNpthLastUrl(String str) {
        String str2;
        List listSplit$default;
        TraceEvent.beginSection("AnnieXLynxView:setNpthLastUrl");
        try {
            HashMap map = new HashMap();
            if (str == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"?"}, false, 0, 6, (Object) null)) == null || (str2 = (String) listSplit$default.get(0)) == null) {
                str2 = "";
            }
            map.put("last_lynx_url", str2);
            String lynxVersion = LynxEnv.inst().getLynxVersion();
            Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
            map.put("lynx_sdk_version", lynxVersion);
            Npth.addTags(map);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } finally {
            try {
            } finally {
            }
        }
    }

    public final void LJII(String bid) {
        String strRelease;
        String strRelease2;
        DebugTagDrawable debugTagDrawable;
        Intrinsics.checkNotNullParameter(bid, "bid");
        TraceEvent.beginSection("AnnieXLynxView:addTagView");
        try {
            DebugConfig.INSTANCE.getClass();
            DebugInfo debugInfoLIZ = DebugConfig.LIZ(bid);
            BulletEnv.Companion companion = BulletEnv.Companion;
            if (companion.getInstance().LIZ && companion.getInstance().LIZIZ && debugInfoLIZ.getShowDebugTagView() && 1 != 0 && debugInfoLIZ != null) {
                if (C1157590g7W.LIZ[this.k.ordinal()] == 1) {
                    strRelease = "annieX_card";
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("annieX_card_");
                    sb.append(this.k.getTag());
                    strRelease = StringBuilderCache.release(sb);
                }
                String debugTagPrefix = debugInfoLIZ.getDebugTagPrefix();
                if (debugTagPrefix != null && debugTagPrefix.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(debugInfoLIZ.getDebugTagPrefix());
                    sb2.append(" - ");
                    strRelease2 = StringBuilderCache.release(sb2);
                } else {
                    strRelease2 = "";
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append('_');
                sb3.append(strRelease2);
                sb3.append(this.j);
                String strRelease3 = StringBuilderCache.release(sb3);
                if (getForeground() == null) {
                    TraceEvent.beginSection("AnnieXLynxView:init_debug_tag");
                    try {
                        setForeground(new DebugTagDrawable(0));
                    } finally {
                        TraceEvent.endSection("AnnieXLynxView:init_debug_tag");
                    }
                }
                Drawable foreground = getForeground();
                if ((foreground instanceof DebugTagDrawable) && (debugTagDrawable = (DebugTagDrawable) foreground) != null) {
                    debugTagDrawable.setText(strRelease3);
                    companion.getInstance().getClass();
                }
            }
        } finally {
            TraceEvent.endSection("AnnieXLynxView:addTagView");
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) throws JSONException {
        Orientation orientation;
        super.onConfigurationChanged(configuration);
        if (configuration == null) {
            return;
        }
        Orientation[] orientationArrValues = Orientation.values();
        int length = orientationArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                orientation = orientationArrValues[i];
                if (orientation.ordinal() == configuration.orientation) {
                    break;
                } else {
                    i++;
                }
            } else {
                orientation = Orientation.UNKNOWN;
                break;
            }
        }
        if (orientation != this.f5278m) {
            ViewUtil viewUtil = ViewUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            ScreenInfo screenInfo = viewUtil.getScreenInfo(context);
            JSONObject jSONObject = new JSONObject();
            String strName = orientation.name();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = strName.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            jSONObject.put("screenOrientation", lowerCase);
            if (screenInfo != null) {
                UIUtils uIUtils = UIUtils.INSTANCE;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                int iPx2dip = uIUtils.px2dip(context2, screenInfo.getHeight());
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                int iPx2dip2 = uIUtils.px2dip(context3, screenInfo.LIZ);
                if (orientation == Orientation.LANDSCAPE) {
                    jSONObject.put("screenHeight", Math.min(iPx2dip2, iPx2dip));
                    jSONObject.put("screenWidth", Math.max(iPx2dip2, iPx2dip));
                } else {
                    jSONObject.put("screenHeight", Math.max(iPx2dip2, iPx2dip));
                    jSONObject.put("screenWidth", Math.min(iPx2dip2, iPx2dip));
                }
                jSONObject.put("kitViewHeight", (Object) null);
                jSONObject.put("kitViewWidth", (Object) null);
            }
            sendEvent("screenOrientationChange", jSONObject, true);
            if (screenInfo != null) {
                updateScreenMetrics(screenInfo.LIZ, screenInfo.getHeight());
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateLynxScreenMetrics: width ");
                sb.append(screenInfo.LIZ);
                sb.append(" , height ");
                sb.append(screenInfo.getHeight());
                hybridLogger.i("AnnieX", StringBuilderCache.release(sb), null, null);
            }
            this.f5278m = orientation;
            GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
            Context context4 = getContext();
            globalPropsHelper.getClass();
            GlobalPropsHelper.LJIL(context4);
        }
    }

    public final void renderSSRHydrate(AnnieXLynxModel annieXLynxModel) {
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        TraceEvent.beginSection("AnnieXLynxView:renderSSRHydrate");
        try {
            boolean z = false;
            if (annieXLynxModel.isSSR() && annieXLynxModel.LJIIJJI != null) {
                TemplateData globalProps = annieXLynxModel.getGlobalProps();
                if (globalProps != null) {
                    Map<String, Object> mapLJIILIIL = LJIILIIL(annieXLynxModel);
                    if (mapLJIILIIL != null) {
                        for (Map.Entry<String, Object> entry : mapLJIILIIL.entrySet()) {
                            globalProps.put(entry.getKey(), entry.getValue());
                        }
                    }
                    LJIIZILJ(globalProps, false);
                    globalProps.markConcurrent();
                    updateGlobalProps(globalProps);
                }
                MonitorManager monitorManager = MonitorManager.LIZ;
                String sessionId = annieXLynxModel.getSessionId();
                monitorManager.getClass();
                MonitorManager.LJJIJLIJ(sessionId);
                AnnieXLynxModel.SSRHydrateConfig sSRHydrateConfig = annieXLynxModel.LJIIJJI;
                TraceEvent.enableTrace();
                AnnieXLynxModel.ComparableByteArray comparableByteArray = sSRHydrateConfig.LIZ;
                if (comparableByteArray != null && comparableByteArray.LIZ != null) {
                    ssrHydrate(comparableByteArray.LIZ, annieXLynxModel.getUrl(), sSRHydrateConfig.LIZJ);
                } else {
                    String str = sSRHydrateConfig.LIZIZ;
                    if (str != null) {
                        ssrHydrateUrl(str, sSRHydrateConfig.LIZJ);
                    } else {
                        HybridLogger.INSTANCE.e("AnnieX", "invalid params in ssrHydrateConfig. check if template or baseUrl is NULL", null, null);
                    }
                }
                MonitorManager.LJJIJL(annieXLynxModel.getSessionId());
                SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
                String str2 = this.a;
                Uri originalUri = annieXLynxModel.getOriginalUri();
                String value = SLMonitorCompat.ContainerType.Lynx.getValue();
                sLMonitorCompat.getClass();
                SLMonitorCompat.LJIIJ(originalUri, str2, value, null);
            } else {
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invalid params in renderSSRHydrate. isSSR: ");
                sb.append(annieXLynxModel.isSSR());
                sb.append(", check if ssrHydrateConfig is NULL: ");
                if (annieXLynxModel.LJIIJJI == null) {
                    z = true;
                }
                sb.append(z);
                hybridLogger.e("AnnieX", StringBuilderCache.release(sb), null, null);
            }
        } finally {
            TraceEvent.endSection("AnnieXLynxView:renderSSRHydrate");
        }
    }

    public final void resetData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TraceEvent.beginSection("AnnieXLynxView:resetData");
        try {
            C1527710pkU c1527710pkU = this.d;
            if (c1527710pkU != null) {
                c1527710pkU.LIZJ(data, true);
            }
            TemplateData templateDataFromMap = TemplateData.fromMap(data);
            templateDataFromMap.put("bullet_update_type", 0);
            super.resetData(templateDataFromMap);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:resetData");
        }
    }

    public final void addCustomMethodFinder(MethodFinder finder, Integer num) {
        Intrinsics.checkNotNullParameter(finder, "finder");
        LynxBDXBridge lynxBDXBridge = this.c;
        if (lynxBDXBridge != null) {
            lynxBDXBridge.addCustomMethodFinder(finder, num);
        }
    }

    public final void dispatchAirSolutionAction(String actionName, Map<String, ? extends Object> realArguments) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(realArguments, "realArguments");
        C1527710pkU c1527710pkU = this.d;
        if (c1527710pkU != null) {
            C1527700pkT c1527700pkT = C1527700pkT.LIZ;
            AnnieXLynxView annieXLynxView = c1527710pkU.LIZ;
            c1527700pkT.getClass();
            C1527700pkT.LIZIZ(annieXLynxView, c1527710pkU);
            c1527710pkU.LIZJ.LIZIZ(actionName, realArguments, c1527710pkU.LIZIZ);
        }
    }

    public final void markOpenTime(AnnieXLynxModel annieXLynxModel, Long l) {
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        MonitorManager monitorManager = MonitorManager.LIZ;
        String sessionId = annieXLynxModel.getSessionId();
        monitorManager.getClass();
        MonitorManager.LJ(l, sessionId);
        if (!Intrinsics.areEqual(annieXLynxModel.getSessionId(), this.a)) {
            String sessionId2 = annieXLynxModel.getSessionId();
            Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
            ContainerStandardApi.INSTANCE.attach(sessionId2, new ContainerType(this, "lynx"));
        }
    }

    @Override // com.lynx.tasm.LynxView
    public void updateScreenMetrics(int i, int i2) {
        if (i > 0 && i2 > 0) {
            float f = this.n;
            int i3 = (int) (i * f);
            int i4 = (int) (i2 * f);
            super.updateScreenMetrics(i3, i4);
            requestLayout();
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateScreenMetrics w:");
            sb.append(i3);
            sb.append(" h:");
            sb.append(i4);
            sb.append(" view:");
            sb.append(this);
            hybridLogger.i("AnnieX", StringBuilderCache.release(sb), null, null);
        }
    }

    public final void LJIILLIIL(String sessionId, String bid) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        TraceEvent.beginSection("AnnieXLynxView:init_block");
        TraceEvent.enableTrace();
        this.a = sessionId;
        this.b = bid;
        if (!Intrinsics.areEqual("Loki", bid)) {
            if (!this.s) {
                C1539480q3T c1539480q3T = new C1539480q3T(this, sessionId, bid);
                this.g = c1539480q3T;
                addLynxViewClient(c1539480q3T);
            }
            this.h = new C1539480q3T(this, sessionId, bid);
            C1539480q3T c1539480q3T2 = this.h;
            Intrinsics.checkNotNull(c1539480q3T2);
            setAsyncImageInterceptor(new C1528810pmG(c1539480q3T2));
            addLynxViewClient(getAirSolutionLynxViewClient());
            addLynxViewClientV2(new C1547050qFg(sessionId));
        }
        TraceEvent.endSection("AnnieXLynxView:init_block");
    }

    public final void LJIIZILJ(TemplateData templateData, boolean z) {
        boolean z2;
        C1518800pW7 c1518800pW7;
        C1252640iap c1252640iap;
        Map<String, Object> map;
        int i = this.r;
        boolean z3 = false;
        if ((i & 1) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 2) > 0) {
            z3 = true;
        }
        if (z) {
            this.l.put("isColdStart", Boolean.valueOf(this.q));
            this.l.put("isPreCreate", Boolean.valueOf(z2));
            this.l.put("isAsyncLayout", Boolean.valueOf(z3));
        }
        templateData.put("isColdStart", Boolean.valueOf(this.q));
        templateData.put("isPreCreate", Boolean.valueOf(z2));
        templateData.put("isAsyncLayout", Boolean.valueOf(z3));
        templateData.put("isFromEngine", Boolean.valueOf(this.s));
        C1527710pkU c1527710pkU = this.d;
        if (c1527710pkU != null && (c1518800pW7 = c1527710pkU.LIZIZ) != null && (c1252640iap = c1518800pW7.LIZJ) != null && (map = c1252640iap.LIZIZ) != null) {
            map.putAll(this.l);
        }
    }

    public final void LJIILL(LynxBDXBridge lynxBDXBridge, AnnieXLynxModel lynxViewModel) {
        C1524450pfE c1524450pfE;
        Intrinsics.checkNotNullParameter(lynxBDXBridge, "lynxBDXBridge");
        Intrinsics.checkNotNullParameter(lynxViewModel, "lynxViewModel");
        TraceEvent.beginSection("AnnieXLynxView:initBridge");
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Lazy lazy = OptimizeConfigKt.LIZ;
            linkedHashMap.put("loki_jsb_opt_switch", Boolean.valueOf(IConditionCallKt.lokiJsbOptSwitch()));
            linkedHashMap.put("loki_jsb_log_drop_switch", Boolean.valueOf(IConditionCallKt.lokiJsbLogDropSwitch()));
            linkedHashMap.put("can_run_in_background_fix", Boolean.valueOf(IConditionCallKt.enableBridgeCanRunInBackgroundFix()));
            linkedHashMap.put("xbridge_model_proxy_enhancement", Boolean.valueOf(IConditionCallKt.enableXBridgeParamProxyEnhancement()));
            lynxBDXBridge.addSettings(linkedHashMap);
            this.c = lynxBDXBridge;
            XBridge xBridge = XBridge.INSTANCE;
            boolean zEnableAnnieXJsbParamInNumberAdapterFix = IConditionCallKt.enableAnnieXJsbParamInNumberAdapterFix();
            xBridge.getClass();
            XBridge.LJ = zEnableAnnieXJsbParamInNumberAdapterFix;
            XBridgeHelper.LIZIZ(lynxBDXBridge, this, lynxViewModel);
            C1524880pfv c1524880pfvLJIIJJI = LJIIJJI(lynxViewModel);
            if (c1524880pfvLJIIJJI != null && (c1524450pfE = c1524880pfvLJIIJJI.LIZ) != null) {
                lynxBDXBridge.addAuthenticator(new C1522480pc3(c1524450pfE), AuthPriority.LOW);
            }
            C1527700pkT.LIZ.getClass();
            C1527710pkU c1527710pkULIZ = C1527700pkT.LIZ(lynxBDXBridge, this, lynxViewModel);
            if (c1527710pkULIZ != null) {
                this.d = c1527710pkULIZ;
            }
        } finally {
            TraceEvent.endSection("AnnieXLynxView:initBridge");
        }
    }

    public final void load(AnnieXLynxModel annieXLynxModel, ContextProviderFactory contextProviderFactory, IAnnieXLifeCycle iAnnieXLifeCycle) {
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        TraceEvent.beginSection("AnnieXLynxView:load");
        try {
            LJIJ(annieXLynxModel, contextProviderFactory, iAnnieXLifeCycle, false);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:load");
        }
    }

    public final <T> void registerService(Class<T> clazz, T t2, RefType refType) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(refType, "refType");
        LynxBDXBridge lynxBDXBridge = this.c;
        if (lynxBDXBridge != null) {
            lynxBDXBridge.registerService(clazz, t2, refType);
        }
    }

    public final void reloadTemplate(AnnieXLynxModel annieXLynxModel, ContextProviderFactory contextProviderFactory, IAnnieXLifeCycle iAnnieXLifeCycle) {
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        TraceEvent.beginSection("AnnieXLynxView:reloadTemplate");
        try {
            LJJII(annieXLynxModel, contextProviderFactory, iAnnieXLifeCycle, false);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:reloadTemplate");
        }
    }

    @Override // com.lynx.tasm.LynxView
    public final void renderTemplateBundle(TemplateBundle bundle, TemplateData templateData, String str) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        TraceEvent.beginSection("AnnieXLynxView:renderTemplateBundle");
        try {
            super.renderTemplateBundle(bundle, templateData, str);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:renderTemplateBundle");
        }
    }

    @Override // com.lynx.tasm.LynxView
    public final void renderTemplateWithBaseUrl(byte[] bArr, TemplateData templateData, String str) {
        TraceEvent.beginSection("LynxView:renderTemplateWithBaseUrl");
        try {
            C1527710pkU c1527710pkU = this.d;
            if (c1527710pkU != null) {
                c1527710pkU.LIZIZ(templateData, false);
            }
            super.renderTemplateWithBaseUrl(bArr, templateData, str);
        } finally {
            TraceEvent.endSection("LynxView:renderTemplateWithBaseUrl");
        }
    }

    public final void LJJIIJ(AnnieXLynxModel annieXLynxModel, ContextProviderFactory contextProviderFactory, IAnnieXLifeCycle iAnnieXLifeCycle) {
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        TraceEvent.beginSection("AnnieXLynxView:updateData");
        try {
            TraceEvent.enableTrace();
            LJIIIIZZ(annieXLynxModel, contextProviderFactory, iAnnieXLifeCycle, AnnieXCardScene.UPDATE_DATA);
            LJII(this.b);
            setNpthLastUrl(annieXLynxModel.getUrl());
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJI(sessionId);
            LynxUpdateMeta.Builder builder = new LynxUpdateMeta.Builder();
            TemplateData templateData = annieXLynxModel.getTemplateData();
            if (templateData != null) {
                templateData.put("bullet_update_type", 1);
            } else {
                templateData = null;
            }
            builder.setUpdatedData(templateData);
            builder.setUpdatedGlobalProps(annieXLynxModel.getGlobalProps());
            updateMetaData(builder.build());
            MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
        } finally {
            TraceEvent.endSection("AnnieXLynxView:updateData");
        }
    }

    public final void resetData(AnnieXLynxModel annieXLynxModel, ContextProviderFactory contextProviderFactory, IAnnieXLifeCycle iAnnieXLifeCycle) {
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        TraceEvent.beginSection("AnnieXLynxView:resetData");
        try {
            TraceEvent.enableTrace();
            LJIIIIZZ(annieXLynxModel, contextProviderFactory, iAnnieXLifeCycle, AnnieXCardScene.RESET_DATA);
            LJII(this.b);
            setNpthLastUrl(annieXLynxModel.getUrl());
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJI(sessionId);
            TemplateData templateData = annieXLynxModel.getTemplateData();
            if (templateData != null) {
                templateData.put("bullet_update_type", 1);
            } else {
                templateData = null;
            }
            resetData(templateData);
            MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
        } finally {
            TraceEvent.endSection("AnnieXLynxView:resetData");
        }
    }

    public final void updateData(AnnieXLynxModel annieXLynxModel, ContextProviderFactory contextProviderFactory, IAnnieXLifeCycle iAnnieXLifeCycle) {
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        TraceEvent.beginSection("AnnieXLynxView:updateData");
        try {
            TraceEvent.enableTrace();
            LJIIIIZZ(annieXLynxModel, contextProviderFactory, iAnnieXLifeCycle, AnnieXCardScene.UPDATE_DATA);
            LJII(this.b);
            setNpthLastUrl(annieXLynxModel.getUrl());
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJI(sessionId);
            TemplateData templateData = annieXLynxModel.getTemplateData();
            if (templateData != null) {
                templateData.put("bullet_update_type", 1);
            } else {
                templateData = null;
            }
            updateData(templateData);
            MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
        } finally {
            TraceEvent.endSection("AnnieXLynxView:updateData");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0015, B:9:0x001b, B:16:0x002d, B:17:0x0030, B:18:0x0047, B:21:0x004f, B:22:0x005b, B:24:0x0062, B:26:0x006f, B:27:0x0071, B:29:0x0077, B:31:0x0084, B:32:0x0087, B:34:0x0092, B:38:0x009e, B:40:0x00a4, B:42:0x00a9, B:43:0x00ae, B:45:0x00bb, B:46:0x00be, B:48:0x00c9, B:49:0x00cc, B:37:0x0099), top: B:55:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0092 A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0015, B:9:0x001b, B:16:0x002d, B:17:0x0030, B:18:0x0047, B:21:0x004f, B:22:0x005b, B:24:0x0062, B:26:0x006f, B:27:0x0071, B:29:0x0077, B:31:0x0084, B:32:0x0087, B:34:0x0092, B:38:0x009e, B:40:0x00a4, B:42:0x00a9, B:43:0x00ae, B:45:0x00bb, B:46:0x00be, B:48:0x00c9, B:49:0x00cc, B:37:0x0099), top: B:55:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099 A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0015, B:9:0x001b, B:16:0x002d, B:17:0x0030, B:18:0x0047, B:21:0x004f, B:22:0x005b, B:24:0x0062, B:26:0x006f, B:27:0x0071, B:29:0x0077, B:31:0x0084, B:32:0x0087, B:34:0x0092, B:38:0x009e, B:40:0x00a4, B:42:0x00a9, B:43:0x00ae, B:45:0x00bb, B:46:0x00be, B:48:0x00c9, B:49:0x00cc, B:37:0x0099), top: B:55:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4 A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0015, B:9:0x001b, B:16:0x002d, B:17:0x0030, B:18:0x0047, B:21:0x004f, B:22:0x005b, B:24:0x0062, B:26:0x006f, B:27:0x0071, B:29:0x0077, B:31:0x0084, B:32:0x0087, B:34:0x0092, B:38:0x009e, B:40:0x00a4, B:42:0x00a9, B:43:0x00ae, B:45:0x00bb, B:46:0x00be, B:48:0x00c9, B:49:0x00cc, B:37:0x0099), top: B:55:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a9 A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0015, B:9:0x001b, B:16:0x002d, B:17:0x0030, B:18:0x0047, B:21:0x004f, B:22:0x005b, B:24:0x0062, B:26:0x006f, B:27:0x0071, B:29:0x0077, B:31:0x0084, B:32:0x0087, B:34:0x0092, B:38:0x009e, B:40:0x00a4, B:42:0x00a9, B:43:0x00ae, B:45:0x00bb, B:46:0x00be, B:48:0x00c9, B:49:0x00cc, B:37:0x0099), top: B:55:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bb A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0015, B:9:0x001b, B:16:0x002d, B:17:0x0030, B:18:0x0047, B:21:0x004f, B:22:0x005b, B:24:0x0062, B:26:0x006f, B:27:0x0071, B:29:0x0077, B:31:0x0084, B:32:0x0087, B:34:0x0092, B:38:0x009e, B:40:0x00a4, B:42:0x00a9, B:43:0x00ae, B:45:0x00bb, B:46:0x00be, B:48:0x00c9, B:49:0x00cc, B:37:0x0099), top: B:55:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c9 A[Catch: all -> 0x00e7, TryCatch #0 {all -> 0x00e7, blocks: (B:3:0x000c, B:5:0x0010, B:7:0x0015, B:9:0x001b, B:16:0x002d, B:17:0x0030, B:18:0x0047, B:21:0x004f, B:22:0x005b, B:24:0x0062, B:26:0x006f, B:27:0x0071, B:29:0x0077, B:31:0x0084, B:32:0x0087, B:34:0x0092, B:38:0x009e, B:40:0x00a4, B:42:0x00a9, B:43:0x00ae, B:45:0x00bb, B:46:0x00be, B:48:0x00c9, B:49:0x00cc, B:37:0x0099), top: B:55:0x000c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.bytedance.android.anniex.model.AnnieXLynxModel r9, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r10, com.bytedance.android.anniex.ui.IAnnieXLifeCycle r11) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.ui.AnnieXLynxView.LJIIJ(com.bytedance.android.anniex.model.AnnieXLynxModel, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.ui.IAnnieXLifeCycle):void");
    }

    public final void sendEvent(String eventName, Object obj, boolean z) {
        List arrayList;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        TraceEvent.beginSection("AnnieXLynxView:sendEvent");
        try {
            if (z) {
                C1516840pSx.LIZ(eventName, obj, this, this.b, this.a);
            } else {
                if (BulletEnv.Companion.getInstance().LIZ) {
                    try {
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("send event: ");
                        sb.append(eventName);
                        sb.append(" with params: ");
                        sb.append(new Gson().toJson(obj));
                        String strRelease = StringBuilderCache.release(sb);
                        hybridLogger.getClass();
                        HybridLogger.LIZIZ("AnnieX", strRelease, null, null);
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann1.ui.ann25", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                } else {
                    HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("send event: ");
                    sb2.append(eventName);
                    hybridLogger2.i("AnnieX", StringBuilderCache.release(sb2), null, null);
                }
                if (obj == null) {
                    JavaOnlyArray javaOnlyArrayFrom = JavaOnlyArray.from(new ArrayList());
                    Intrinsics.checkNotNullExpressionValue(javaOnlyArrayFrom, "from(mutableListOf<Any>())");
                    LynxViexExtKt.sendGlobalEventInternal(this, eventName, javaOnlyArrayFrom);
                } else if (obj instanceof List) {
                    if (!(obj instanceof List) || (arrayList = (List) obj) == null) {
                        arrayList = new ArrayList();
                    }
                    JavaOnlyArray javaOnlyArrayFrom2 = JavaOnlyArray.from(arrayList);
                    Intrinsics.checkNotNullExpressionValue(javaOnlyArrayFrom2, "from(params as? List<Any… ?: mutableListOf<Any>())");
                    LynxViexExtKt.sendGlobalEventInternal(this, eventName, javaOnlyArrayFrom2);
                } else {
                    JavaOnlyArray javaOnlyArrayOf = JavaOnlyArray.of(obj);
                    Intrinsics.checkNotNullExpressionValue(javaOnlyArrayOf, "of(params)");
                    LynxViexExtKt.sendGlobalEventInternal(this, eventName, javaOnlyArrayOf);
                }
            }
        } finally {
            TraceEvent.endSection("AnnieXLynxView:sendEvent");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLynxView(Context context, String sessionId, String bid, LynxViewBuilder builder) {
        super(context, builder);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = "";
        this.b = "";
        this.j = "";
        this.k = Scenes.Card;
        this.l = new LinkedHashMap();
        this.f5278m = Orientation.UNKNOWN;
        this.n = 1.0f;
        this.o = true;
        LJIILLIIL(sessionId, bid);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieXLynxView(Context context, String sessionId, String bid, AnnieXLynxEngine annieXLynxEngine) {
        super(context, annieXLynxEngine.LIZIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(annieXLynxEngine, "annieXLynxEngine");
        this.a = "";
        this.b = "";
        this.j = "";
        this.k = Scenes.Card;
        this.l = new LinkedHashMap();
        this.f5278m = Orientation.UNKNOWN;
        this.n = 1.0f;
        this.o = true;
        this.g = annieXLynxEngine.LJIIIZ;
        this.s = true;
        this.j = "engine";
        C1524880pfv c1524880pfv = (C1524880pfv) annieXLynxEngine.LJIIL.getValue();
        if (c1524880pfv != null) {
            c1524880pfv.LIZ.LIZ(this);
        } else {
            c1524880pfv = null;
        }
        this.u = c1524880pfv;
        LJIILLIIL(sessionId, bid);
    }

    public final void LJIJ(AnnieXLynxModel annieXLynxModel, ContextProviderFactory contextProviderFactory, IAnnieXLifeCycle iAnnieXLifeCycle, boolean z) {
        AnnieXCardScene annieXCardScene;
        LynxLoadMode lynxLoadMode;
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        TraceEvent.beginSection("AnnieXLynxView:load");
        try {
            TraceEvent.enableTrace();
            DefaultLynxDelegate.Companion.getClass();
            if (DefaultLynxDelegate.globalColdStart) {
                this.q = true;
                DefaultLynxDelegate.globalColdStart = false;
            }
            if (annieXLynxModel.isSSR()) {
                annieXCardScene = AnnieXCardScene.SSR;
            } else {
                annieXCardScene = AnnieXCardScene.NEW;
            }
            LJIIIIZZ(annieXLynxModel, contextProviderFactory, iAnnieXLifeCycle, annieXCardScene);
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            String str = this.a;
            Uri originalUri = annieXLynxModel.getOriginalUri();
            String value = SLMonitorCompat.ContainerType.Lynx.getValue();
            sLMonitorCompat.getClass();
            TemplateBundle templateBundle = null;
            SLMonitorCompat.LJIIJ(originalUri, str, value, null);
            if (contextProviderFactory != null) {
                templateBundle = (TemplateBundle) contextProviderFactory.provideInstance(TemplateBundle.class);
            }
            if (contextProviderFactory == null || (lynxLoadMode = (LynxLoadMode) contextProviderFactory.provideInstance(LynxLoadMode.class)) == null) {
                lynxLoadMode = LynxLoadMode.NORMAL;
            }
            C1527710pkU c1527710pkU = this.d;
            if (c1527710pkU != null) {
                c1527710pkU.LIZIZ(annieXLynxModel.getTemplateData(), false);
            }
            if (templateBundle == null) {
                AnnieXLynxModel.ComparableByteArray comparableByteArray = annieXLynxModel.LJIIIIZZ;
                if (comparableByteArray != null && comparableByteArray.LIZ.length != 0) {
                    LJIJI(annieXLynxModel, lynxLoadMode, iAnnieXLifeCycle, z);
                } else {
                    LJIJJLI(annieXLynxModel, lynxLoadMode, iAnnieXLifeCycle, z);
                }
            } else {
                LJIJJ(annieXLynxModel, templateBundle, lynxLoadMode, iAnnieXLifeCycle, z);
            }
            AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
            Context applicationContext = getContext().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            annieXJSWorkerManager.LJ((Application) applicationContext);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:load");
        }
    }

    public final void LJIJI(AnnieXLynxModel annieXLynxModel, LynxLoadMode lynxLoadMode, IAnnieXLifeCycle iAnnieXLifeCycle, boolean z) {
        AnnieXLynxModel.ComparableByteArray comparableByteArray = annieXLynxModel.LJIIIIZZ;
        if (comparableByteArray != null && comparableByteArray.LIZ.length != 0) {
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJIIJ(sessionId);
            MonitorManager.LJJIIJZLJL(annieXLynxModel.getSessionId());
            MonitorManager.LJIJJLI(annieXLynxModel.getSessionId());
            String sessionId2 = annieXLynxModel.getSessionId();
            TemplateData templateDataLJIIIZ = null;
            monitorManager.getClass();
            MonitorManager.LJIL(sessionId2, null, "custom", 0L, 0.0d);
            setNpthLastUrl(annieXLynxModel.getUrl());
            if (annieXLynxModel.isSSR()) {
                MonitorManager.LJJI(annieXLynxModel.getSessionId());
                TraceEvent.beginSection("AnnieXLynxView:renderSSR");
                renderSSR(annieXLynxModel.LJIIIIZZ.LIZ, annieXLynxModel.getUrl(), annieXLynxModel.getTemplateData());
                TraceEvent.endSection("AnnieXLynxView:renderSSR");
                LJII(this.b);
                MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
                return;
            }
            if (iAnnieXLifeCycle != null) {
                iAnnieXLifeCycle.onTemplateReady("custom", true);
            }
            if (!annieXLynxModel.LJIIJ) {
                templateDataLJIIIZ = LJIIIZ(annieXLynxModel, z, "custom", null, false);
            }
            LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
            builder.setUrl(annieXLynxModel.getUrl());
            builder.setBinaryData(annieXLynxModel.LJIIIIZZ.LIZ);
            builder.setInitialData(annieXLynxModel.getTemplateData());
            if (templateDataLJIIIZ != null) {
                builder.setGlobalProps(templateDataLJIIIZ);
            }
            builder.setLoadMode(lynxLoadMode);
            LynxLoadMeta lynxLoadMetaBuild = builder.build();
            MonitorManager.LJJI(annieXLynxModel.getSessionId());
            UrlUsageTracker.LJ(C789580UrR.LIZ(), this.i, Integer.valueOf(annieXLynxModel.LJIIIIZZ.LIZ.length));
            loadTemplate(lynxLoadMetaBuild);
            MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
        }
    }

    public final void LJIJJLI(final AnnieXLynxModel annieXLynxModel, final LynxLoadMode lynxLoadMode, final IAnnieXLifeCycle iAnnieXLifeCycle, final boolean z) {
        final boolean z2;
        Integer intOrNull;
        TraceEvent.beginSection("AnnieXLynxView:loadTemplateWithUrl");
        try {
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJIIJ(sessionId);
            final boolean booleanQueryParameter = annieXLynxModel.getOriginalUri().getBooleanQueryParameter("enable_lynx_predecode", false);
            if (annieXLynxModel.isSSR() && annieXLynxModel.LJIILL) {
                z2 = true;
            } else {
                z2 = false;
            }
            final boolean z3 = z2;
            Function1<Response, Unit> function1 = new Function1<Response, Unit>() { // from class: com.bytedance.android.anniex.ui.AnnieXLynxView$loadTemplateWithUrl$1$callback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Response response) throws Throwable {
                    Response resp = response;
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    if (z3 && !(resp instanceof C1529640pnb) && !resp.isSucceed()) {
                        this.LJJIII(annieXLynxModel, lynxLoadMode, iAnnieXLifeCycle, z);
                    } else {
                        this.LJIILJJIL(resp, annieXLynxModel, lynxLoadMode, iAnnieXLifeCycle, z);
                    }
                    return Unit.INSTANCE;
                }
            };
            TaskConfig taskConfig = new TaskConfig("");
            String queryParameter = annieXLynxModel.getOriginalUri().getQueryParameter("dynamic");
            if (queryParameter != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
            } else {
                intOrNull = null;
            }
            taskConfig.setDynamic(intOrNull);
            Function1<RequestParams, Unit> function12 = new Function1<RequestParams, Unit>() { // from class: com.bytedance.android.anniex.ui.AnnieXLynxView$loadTemplateWithUrl$1$onRequestParamsBuilt$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(RequestParams requestParams) {
                    RequestParams params = requestParams;
                    Intrinsics.checkNotNullParameter(params, "params");
                    params.setDisableCdn(z2);
                    return Unit.INSTANCE;
                }
            };
            if (Intrinsics.areEqual(annieXLynxModel.LJIILLIIL, "ssr")) {
                LJJIII(annieXLynxModel, lynxLoadMode, iAnnieXLifeCycle, z);
            } else if (booleanQueryParameter) {
                TraceEvent.enableTrace();
                ForestLoader forestLoader = ForestLoader.INSTANCE;
                String string = annieXLynxModel.getOriginalUri().toString();
                Intrinsics.checkNotNullExpressionValue(string, "annieXLynxModel.originalUri.toString()");
                ForestLoader.LIZJ(forestLoader, string, "ttnet", Scene.LYNX_TEMPLATE, annieXLynxModel.getSessionId(), taskConfig, new C1528520pln(null, 3), function12, function1, 65);
            } else {
                ForestLoader forestLoader2 = ForestLoader.INSTANCE;
                String string2 = annieXLynxModel.getOriginalUri().toString();
                Intrinsics.checkNotNullExpressionValue(string2, "annieXLynxModel.originalUri.toString()");
                ForestLoader.loadAsync$default(forestLoader2, null, string2, "ttnet", Scene.LYNX_TEMPLATE, annieXLynxModel.getSessionId(), taskConfig, false, function12, function1, 65, null);
            }
        } finally {
            TraceEvent.endSection("AnnieXLynxView:loadTemplateWithUrl");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(com.bytedance.android.anniex.model.AnnieXLynxModel r7, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r8, com.bytedance.android.anniex.ui.IAnnieXLifeCycle r9, boolean r10) {
        /*
            r6 = this;
            java.lang.String r0 = "annieXLynxModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r5 = "AnnieXLynxView:reloadTemplate"
            com.lynx.tasm.base.TraceEvent.beginSection(r5)
            com.lynx.tasm.base.TraceEvent.enableTrace()     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.anniex.monitor.AnnieXCardScene r0 = com.bytedance.android.anniex.monitor.AnnieXCardScene.REUSE     // Catch: java.lang.Throwable -> L8c
            r6.LJIIIIZZ(r7, r8, r9, r0)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = r7.getUrl()     // Catch: java.lang.Throwable -> L8c
            r6.setNpthLastUrl(r0)     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.anniex.monitor.MonitorManager r1 = com.bytedance.android.anniex.monitor.MonitorManager.LIZ     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = r7.getSessionId()     // Catch: java.lang.Throwable -> L8c
            r1.getClass()     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.anniex.monitor.MonitorManager.LJJI(r0)     // Catch: java.lang.Throwable -> L8c
            r4 = 0
            if (r10 == 0) goto L45
            com.lynx.tasm.TemplateData r1 = r7.getGlobalProps()     // Catch: java.lang.Throwable -> L8c
            if (r1 == 0) goto L57
            com.lynx.tasm.TemplateData r3 = com.lynx.tasm.TemplateData.empty()     // Catch: java.lang.Throwable -> L8c
            r3.markConcurrent()     // Catch: java.lang.Throwable -> L8c
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.l     // Catch: java.lang.Throwable -> L8c
            r3.updateData(r0)     // Catch: java.lang.Throwable -> L8c
            java.util.Map r1 = r1.toMap()     // Catch: java.lang.Throwable -> L8c
            boolean r0 = r1 instanceof java.util.Map     // Catch: java.lang.Throwable -> L8c
            if (r0 == 0) goto L5c
            if (r1 == 0) goto L5c
            goto L59
        L45:
            com.lynx.tasm.TemplateData r3 = r7.getGlobalProps()     // Catch: java.lang.Throwable -> L8c
            if (r3 == 0) goto L57
            r3.markConcurrent()     // Catch: java.lang.Throwable -> L8c
            java.util.Map<java.lang.String, java.lang.Object> r0 = r6.l     // Catch: java.lang.Throwable -> L8c
            r3.updateData(r0)     // Catch: java.lang.Throwable -> L8c
            r3.markConcurrent()     // Catch: java.lang.Throwable -> L8c
            goto L5f
        L57:
            r3 = r4
            goto L5f
        L59:
            r3.updateData(r1)     // Catch: java.lang.Throwable -> L8c
        L5c:
            r3.markConcurrent()     // Catch: java.lang.Throwable -> L8c
        L5f:
            com.lynx.tasm.TemplateData r2 = r7.getTemplateData()     // Catch: java.lang.Throwable -> L8c
            if (r2 == 0) goto L86
            java.lang.String r1 = "bullet_update_type"
            r0 = 0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L8c
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L8c
        L6f:
            super.reloadTemplate(r2, r3)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r0 = r7.getSessionId()     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.anniex.monitor.MonitorManager.LJJIFFI(r0)     // Catch: java.lang.Throwable -> L8c
            com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat r3 = com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat.LIZ     // Catch: java.lang.Throwable -> L8c
            java.lang.String r2 = r6.a     // Catch: java.lang.Throwable -> L8c
            java.lang.String r1 = r7.getUrl()     // Catch: java.lang.Throwable -> L8c
            r0 = 4
            com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat.LJIIJJI(r3, r2, r1, r4, r0)     // Catch: java.lang.Throwable -> L8c
            goto L88
        L86:
            r2 = r4
            goto L6f
        L88:
            com.lynx.tasm.base.TraceEvent.endSection(r5)
            return
        L8c:
            r0 = move-exception
            com.lynx.tasm.base.TraceEvent.endSection(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.ui.AnnieXLynxView.LJJII(com.bytedance.android.anniex.model.AnnieXLynxModel, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.android.anniex.ui.IAnnieXLifeCycle, boolean):void");
    }

    public final void LJIIIIZZ(AnnieXLynxModel annieXLynxModel, ContextProviderFactory contextProviderFactory, IAnnieXLifeCycle iAnnieXLifeCycle, AnnieXCardScene annieXCardScene) {
        LynxBridgeContext lynxBridgeContextLIZJ;
        WeakReference<IAnnieXLifeCycle> weakReference;
        AnnieXCardScene annieXCardScene2;
        if (!Intrinsics.areEqual(this.a, annieXLynxModel.getSessionId())) {
            if (annieXCardScene == AnnieXCardScene.NEW) {
                annieXCardScene2 = AnnieXCardScene.RELOAD;
            } else {
                annieXCardScene2 = annieXCardScene;
            }
            TraceEvent.enableTrace();
            MonitorManager monitorManager = MonitorManager.LIZ;
            String str = this.a;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJII(str, sessionId, annieXCardScene2);
            this.j = annieXCardScene2.getValue();
            MonitorManager.LJJJLL(monitorManager, this.a, true, null, null, false, 28);
            MonitorManager.LJJJJZ(this.a);
            C1509930pHo.LIZJ(this.a);
        } else {
            this.j = annieXCardScene.getValue();
        }
        this.a = annieXLynxModel.getSessionId();
        C1539480q3T c1539480q3T = this.g;
        ContextProviderFactory contextProviderFactory2 = null;
        if (c1539480q3T != null) {
            String sessionId2 = annieXLynxModel.getSessionId();
            Intrinsics.checkNotNullParameter(sessionId2, "<set-?>");
            c1539480q3T.a = sessionId2;
            String str2 = annieXLynxModel.LIZJ;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c1539480q3T.b = str2;
            WeakReference<IAnnieXLifeCycle> weakReference2 = c1539480q3T.e;
            if (weakReference2 != null) {
                weakReference2.clear();
            }
            if (iAnnieXLifeCycle == null) {
                weakReference = null;
            } else {
                weakReference = new WeakReference<>(iAnnieXLifeCycle);
            }
            c1539480q3T.e = weakReference;
        }
        C1539480q3T c1539480q3T2 = this.h;
        if (c1539480q3T2 != null) {
            String sessionId3 = annieXLynxModel.getSessionId();
            Intrinsics.checkNotNullParameter(sessionId3, "<set-?>");
            c1539480q3T2.a = sessionId3;
            String str3 = annieXLynxModel.LIZJ;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c1539480q3T2.b = str3;
        }
        this.i = annieXLynxModel.getUrl();
        MonitorManager monitorManager2 = MonitorManager.LIZ;
        String str4 = this.a;
        monitorManager2.getClass();
        MonitorManager.LJIIZILJ(annieXCardScene, str4);
        LynxBDXBridge lynxBDXBridge = this.c;
        if (lynxBDXBridge != null && (lynxBridgeContextLIZJ = lynxBDXBridge.LIZJ()) != null) {
            contextProviderFactory2 = (ContextProviderFactory) lynxBridgeContextLIZJ.getService(ContextProviderFactory.class);
        }
        if (contextProviderFactory != null) {
            if (contextProviderFactory2 != null) {
                contextProviderFactory2.merge(contextProviderFactory);
                String string = annieXLynxModel.getOriginalUri().toString();
                Intrinsics.checkNotNullExpressionValue(string, "annieXLynxModel.originalUri.toString()");
                contextProviderFactory2.registerHolder(BulletPageUrl.class, new BulletPageUrl(string));
            }
        } else if (contextProviderFactory2 != null) {
            String string2 = annieXLynxModel.getOriginalUri().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "annieXLynxModel.originalUri.toString()");
            contextProviderFactory2.registerHolder(BulletPageUrl.class, new BulletPageUrl(string2));
        }
        if (IConditionCallKt.enableCardBidParamRegister() && contextProviderFactory2 != null) {
            contextProviderFactory2.registerHolder(ContainerBidParam.class, new ContainerBidParam(this.b));
        }
        C1509930pHo.LIZIZ(contextProviderFactory, this.a);
        if (iAnnieXLifeCycle != null) {
            this.e = new WeakReference<>(iAnnieXLifeCycle);
            if (IConditionCallKt.enableLynxCardLifeCycleFix()) {
                this.f = iAnnieXLifeCycle;
            }
            iAnnieXLifeCycle.onLoadStart(annieXLynxModel.getOriginalUri(), this);
        }
    }

    public final void LJJIII(final AnnieXLynxModel annieXLynxModel, final LynxLoadMode lynxLoadMode, final IAnnieXLifeCycle iAnnieXLifeCycle, final boolean z) throws Throwable {
        C1524030peY c1524030peYLIZIZ;
        C1524880pfv c1524880pfvLJIIJJI = LJIIJJI(annieXLynxModel);
        Integer intOrNull = null;
        if (c1524880pfvLJIIJJI != null) {
            String ssrUrl = annieXLynxModel.getUrl();
            Intrinsics.checkNotNullParameter(ssrUrl, "ssrUrl");
            C1523660pdx c1523660pdx = new C1523660pdx(ssrUrl);
            C1524450pfE c1524450pfE = c1524880pfvLJIIJJI.LIZ;
            c1524450pfE.getClass();
            Lazy<ArgusConfigManager> lazy = ArgusConfigManager.LJIIJJI;
            ArgusConfigManager argusConfigManagerLIZ = C1522490pc4.LIZ();
            InterfaceC1524380pf7 interfaceC1524380pf7 = ArgusLynxViewAspect.ABOUT_TO_REQUEST_LYNX_SSR_URL;
            if (argusConfigManagerLIZ.LIZ(interfaceC1524380pf7)) {
                c1524030peYLIZIZ = new C1524030peY(null, 3);
                C1524030peY.LJFF(c1524030peYLIZIZ, ArgusCommonVerifyReason.DISABLE_BY_RECOVERY, null, 6);
            } else {
                BaseEventCenter.VerifyHandler verifyHandlerLJ = c1524450pfE.LJ(interfaceC1524380pf7, c1523660pdx);
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext = verifyHandlerLJ.LIZIZ;
                aspectContext.LJ = false;
                AspectContext.Companion.TraceType traceType = AspectContext.Companion.TraceType.ASPECT_VERIFY;
                aspectContext.LIZJ(traceType, AspectContext.Companion.TraceStage.START, null);
                AspectContext<PARAMS, REWRITE_PAYLOAD> aspectContext2 = verifyHandlerLJ.LIZIZ;
                verifyHandlerLJ.LIZIZ();
                c1524450pfE.LIZIZ(aspectContext2);
                verifyHandlerLJ.LIZIZ.LIZJ(traceType, AspectContext.Companion.TraceStage.END, null);
                verifyHandlerLJ.LIZ(null);
                c1524030peYLIZIZ = verifyHandlerLJ.LIZIZ();
            }
            if (!c1524030peYLIZIZ.LIZJ()) {
                String str = annieXLynxModel.LIZJ;
                String sessionId = annieXLynxModel.getSessionId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[argus security check] ssr url ");
                sb.append(annieXLynxModel.getUrl());
                sb.append(" is not allowed");
                LJJI(str, sessionId, -3, StringBuilderCache.release(sb), iAnnieXLifeCycle);
                return;
            }
        }
        MonitorManager monitorManager = MonitorManager.LIZ;
        String sessionId2 = annieXLynxModel.getSessionId();
        monitorManager.getClass();
        MonitorManager.LJJIJIL(sessionId2);
        ForestLoader forestLoader = ForestLoader.INSTANCE;
        String string = annieXLynxModel.getOriginalUri().toString();
        Intrinsics.checkNotNullExpressionValue(string, "annieXLynxModel.originalUri.toString()");
        Scene scene = Scene.LYNX_TEMPLATE;
        String sessionId3 = annieXLynxModel.getSessionId();
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setCdnUrl(annieXLynxModel.getUrl());
        taskConfig.setBid(annieXLynxModel.LIZJ);
        taskConfig.setLoadToMemory(false);
        taskConfig.setInjectedHttpHeaders(MapsKt__MapsKt.mapOf(TuplesKt.to("X-Accept-Engine-Version", LynxEnv.inst().getSSRApiVersion()), TuplesKt.to("X-Lynx-Ssr-Accept-Type", "binary_v1")));
        String queryParameter = annieXLynxModel.getOriginalUri().getQueryParameter("dynamic");
        if (queryParameter != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
        }
        taskConfig.setDynamic(intOrNull);
        ForestLoader.LIZJ(forestLoader, string, "ttnet", scene, sessionId3, taskConfig, new C1528420pld(annieXLynxModel.getSessionId(), false, annieXLynxModel.LIZJ, false, 28), null, new Function1<C1529640pnb<C504180JjB>, Unit>() { // from class: com.bytedance.android.anniex.ui.AnnieXLynxView$requestLynxSSRData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C1529640pnb<C504180JjB> c1529640pnb) throws Throwable {
                boolean z2;
                String str2;
                C1529640pnb<C504180JjB> response = c1529640pnb;
                Intrinsics.checkNotNullParameter(response, "response");
                AnnieXLynxView annieXLynxView = this.this$0;
                AnnieXLynxModel annieXLynxModel2 = annieXLynxModel;
                LynxLoadMode lynxLoadMode2 = lynxLoadMode;
                IAnnieXLifeCycle iAnnieXLifeCycle2 = iAnnieXLifeCycle;
                boolean z3 = z;
                annieXLynxView.getClass();
                if (response.LJIL && response.LJIJ() != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ResourceFrom from = response.getFrom();
                if ((from == null || from == ResourceFrom.MEMORY) && (from = response.getOriginFrom()) == null) {
                    from = ResourceFrom.CDN;
                }
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ssr request ");
                if (z2) {
                    str2 = "failed";
                } else {
                    str2 = "success";
                }
                sb2.append(str2);
                hybridLogger.i("AnnieX", StringBuilderCache.release(sb2), MapsKt__MapsKt.mapOf(TuplesKt.to("ssr_url", annieXLynxModel2.getUrl()), TuplesKt.to("res_from", from)), null);
                MonitorManager monitorManager2 = MonitorManager.LIZ;
                String sessionId4 = annieXLynxModel2.getSessionId();
                monitorManager2.getClass();
                MonitorManager.LJJIJIIJIL(sessionId4);
                if (z2) {
                    annieXLynxView.LJIILJJIL(response, annieXLynxModel2, lynxLoadMode2, iAnnieXLifeCycle2, z3);
                } else if (response.isSucceed() && (from == ResourceFrom.GECKO || from == ResourceFrom.BUILTIN)) {
                    annieXLynxView.LJIILJJIL(response, AnnieXLynxModel.copy$default(annieXLynxModel2, null, null, null, null, null, null, null, null, null, false, false, null, null, false, null, 32255, null), lynxLoadMode2, iAnnieXLifeCycle2, z3);
                } else {
                    String subUrl = UrlExtKt.getSubUrl(annieXLynxModel2.getOriginalUri());
                    if (subUrl == null) {
                        subUrl = annieXLynxModel2.getOriginalUri().toString();
                        Intrinsics.checkNotNullExpressionValue(subUrl, "annieXLynxModel.originalUri.toString()");
                    }
                    annieXLynxView.LJIJJLI(AnnieXLynxModel.copy$default(annieXLynxModel2, subUrl, null, null, null, null, null, null, null, null, false, false, null, null, false, null, 32254, null), lynxLoadMode2, iAnnieXLifeCycle2, z3);
                    SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
                    String sessionId5 = annieXLynxView.a;
                    String string2 = annieXLynxModel2.getOriginalUri().toString();
                    String subUrl2 = UrlExtKt.getSubUrl(annieXLynxModel2.getOriginalUri());
                    sLMonitorCompat.getClass();
                    Intrinsics.checkNotNullParameter(sessionId5, "sessionId");
                    if (SLMonitorCompat.LIZIZ) {
                        C1547190qFu.LIZ.LIZ(sessionId5).LJIJ(new C1527810pke(), subUrl2, string2);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 321);
    }

    public final void LJJI(String str, String str2, final int i, final String errorMsg, final IAnnieXLifeCycle iAnnieXLifeCycle) {
        TraceEvent.beginSection("AnnieXLynxView:onLoadFail");
        try {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            if (BulletEnv.Companion.getInstance().LIZ) {
                final String stackTraceStringTrimmed = CallStackUtil.getStackTraceStringTrimmed(new Throwable("Fetch template resource failed"));
                UIThreadUtils.runOnUiThreadImmediately(new Runnable(this) { // from class: X.0quC
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ AnnieXLynxView c;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LynxError lynxError = new LynxError(10203, "Error occurred while fetching app bundle resource");
                        lynxError.setRootCause(errorMsg);
                        lynxError.setCallStack(stackTraceStringTrimmed);
                        LynxDevtool lynxDevtoolLJJ = this.c.LJJ();
                        if (lynxDevtoolLJJ != null) {
                            lynxDevtoolLJJ.LJIILL(lynxError);
                        }
                    }

                    {
                        this.c = this;
                    }
                });
            }
            final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.anniex.ui.AnnieXLynxView$onLoadFail$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C894320Yvz c894320Yvz;
                    IAnnieXLifeCycle iAnnieXLifeCycle2 = iAnnieXLifeCycle;
                    if (iAnnieXLifeCycle2 != null) {
                        iAnnieXLifeCycle2.onLoadFailed(this, errorMsg);
                    }
                    IAnnieXLifeCycle iAnnieXLifeCycle3 = iAnnieXLifeCycle;
                    if ((iAnnieXLifeCycle3 instanceof C894320Yvz) && (c894320Yvz = (C894320Yvz) iAnnieXLifeCycle3) != null) {
                        c894320Yvz.LIZ(this, i, errorMsg);
                    }
                    return Unit.INSTANCE;
                }
            };
            if (IConditionCallKt.enableLoadFailedOnUIThread() && !Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                Task.call(new Callable() { // from class: X.01iZ
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        function0.invoke();
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            } else {
                function0.invoke();
            }
            HybridLogger.INSTANCE.e("XResourceLoader", errorMsg, null, null);
            MonitorManager monitorManager = MonitorManager.LIZ;
            AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.RL;
            monitorManager.getClass();
            MonitorManager.LJIILLIIL(str, errStage, str2, errorMsg, this);
        } finally {
            TraceEvent.endSection("AnnieXLynxView:onLoadFail");
        }
    }

    public final void LJIJJ(AnnieXLynxModel annieXLynxModel, TemplateBundle templateBundle, LynxLoadMode lynxLoadMode, IAnnieXLifeCycle iAnnieXLifeCycle, boolean z) {
        MonitorManager monitorManager = MonitorManager.LIZ;
        String sessionId = annieXLynxModel.getSessionId();
        monitorManager.getClass();
        MonitorManager.LJJIIJ(sessionId);
        MonitorManager.LJJIIJZLJL(annieXLynxModel.getSessionId());
        MonitorManager.LJIJJLI(annieXLynxModel.getSessionId());
        if (iAnnieXLifeCycle != null) {
            iAnnieXLifeCycle.onTemplateReady("externalTemplateBundle", true);
        }
        String sessionId2 = annieXLynxModel.getSessionId();
        TemplateData templateDataLJIIIZ = null;
        monitorManager.getClass();
        MonitorManager.LJIL(sessionId2, null, "externalTemplateBundle", 0L, 0.0d);
        setNpthLastUrl(annieXLynxModel.getUrl());
        if (!annieXLynxModel.LJIIJ) {
            templateDataLJIIIZ = LJIIIZ(annieXLynxModel, z, "externalTemplateBundle", null, false);
        }
        LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
        builder.setUrl(annieXLynxModel.getUrl());
        builder.setInitialData(annieXLynxModel.getTemplateData());
        if (templateDataLJIIIZ != null) {
            builder.setGlobalProps(templateDataLJIIIZ);
        }
        builder.setTemplateBundle(templateBundle);
        if (annieXLynxModel.LJIIZILJ && templateBundle.isValid() && !templateBundle.isElementBundleValid()) {
            builder.addLoadOption(LynxLoadOption.DUMP_ELEMENT);
        }
        builder.setLoadMode(lynxLoadMode);
        LynxLoadMeta lynxLoadMetaBuild = builder.build();
        MonitorManager.LJJI(annieXLynxModel.getSessionId());
        UrlUsageTracker.LJ(C789580UrR.LIZ(), this.i, Integer.valueOf(templateBundle.getTemplateSize()));
        loadTemplate(lynxLoadMetaBuild);
        MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TemplateData LJIIIZ(AnnieXLynxModel annieXLynxModel, boolean z, String str, ForestResourceInfo forestResourceInfo, boolean z2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("res_from", str);
        if (forestResourceInfo != null) {
            linkedHashMap.put("geckoId", String.valueOf(forestResourceInfo.getVersion()));
            linkedHashMap.put("geckoChannel", forestResourceInfo.getChannel());
        }
        if (z2) {
            this.l.putAll(linkedHashMap);
        }
        TemplateData templateData = null;
        templateData = null;
        if (z) {
            TemplateData globalProps = annieXLynxModel.getGlobalProps();
            if (globalProps != null) {
                TemplateData templateDataEmpty = TemplateData.empty();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    templateDataEmpty.put((String) entry.getKey(), entry.getValue());
                }
                Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "this@apply");
                LJIIZILJ(templateDataEmpty, z2);
                Map<String, Object> mapLJIILIIL = LJIILIIL(annieXLynxModel);
                if (mapLJIILIIL != null) {
                    for (Map.Entry<String, Object> entry2 : mapLJIILIIL.entrySet()) {
                        templateDataEmpty.put(entry2.getKey(), entry2.getValue());
                        if (z2) {
                            this.l.put(entry2.getKey(), entry2.getValue());
                        }
                    }
                }
                Map<Object, Object> map = globalProps.toMap();
                if ((map instanceof Map) && map != null) {
                    templateDataEmpty.updateData(map);
                }
                templateDataEmpty.markConcurrent();
                templateData = templateDataEmpty;
            }
        } else {
            TemplateData globalProps2 = annieXLynxModel.getGlobalProps();
            if (globalProps2 != null) {
                for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                    globalProps2.put((String) entry3.getKey(), entry3.getValue());
                }
                LJIIZILJ(globalProps2, z2);
                Map<String, Object> mapLJIILIIL2 = LJIILIIL(annieXLynxModel);
                if (mapLJIILIIL2 != null) {
                    for (Map.Entry<String, Object> entry4 : mapLJIILIIL2.entrySet()) {
                        globalProps2.put(entry4.getKey(), entry4.getValue());
                        if (z2) {
                            this.l.put(entry4.getKey(), entry4.getValue());
                        }
                    }
                }
                globalProps2.markConcurrent();
                return globalProps2;
            }
        }
        return templateData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [com.bytedance.ies.bullet.base.utils.logger.LoggerContext, java.util.Map] */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r48v0, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v10, types: [com.bytedance.ies.bullet.base.utils.logger.HybridLogger] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.Object] */
    public final void LJIILJJIL(Response response, AnnieXLynxModel annieXLynxModel, LynxLoadMode lynxLoadMode, IAnnieXLifeCycle iAnnieXLifeCycle, boolean z) throws Throwable {
        ?? r13;
        boolean z2;
        Forest forest;
        AnnieXLynxModel annieXLynxModelCopy$default;
        byte[] bArr;
        boolean z3;
        byte[] bArr2;
        String filePath;
        C504180JjB c504180JjB;
        byte[] bArrProvideByteArray;
        int size;
        C894320Yvz c894320Yvz;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed to load template. url: ");
        sb.append(annieXLynxModel.getOriginalUri());
        sb.append(", error message: ");
        String strRelease = StringBuilderCache.release(sb);
        if (response.isSucceed()) {
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJIIJZLJL(sessionId);
            MonitorManager.LJIJJLI(annieXLynxModel.getSessionId());
            ForestResourceInfo forestResourceInfo = new ForestResourceInfo(Uri.parse(annieXLynxModel.getUrl()), response);
            this.f5279t = forestResourceInfo;
            LynxViewMonitor.Companion companion = LynxViewMonitor.Companion;
            companion.getINSTANCE().LIZ(this, "geckoId", String.valueOf(forestResourceInfo.getVersion()));
            companion.getINSTANCE().LIZ(this, "channel", forestResourceInfo.getChannel());
            if ((iAnnieXLifeCycle instanceof C894320Yvz) && (c894320Yvz = (C894320Yvz) iAnnieXLifeCycle) != null) {
                c894320Yvz.LIZIZ(response);
            }
            Object objLIZ = forestResourceInfo.LIZ();
            if (objLIZ instanceof TemplateBundle) {
                if (iAnnieXLifeCycle != null) {
                    iAnnieXLifeCycle.onTemplateReady("internalTemplateBundle", forestResourceInfo.isFromMemory());
                }
                String sessionId2 = annieXLynxModel.getSessionId();
                long version = forestResourceInfo.getVersion();
                Intrinsics.checkNotNull(response, "null cannot be cast to non-null type com.bytedance.forest.postprocessor.ProcessedResponse<*>");
                C1529640pnb c1529640pnb = (C1529640pnb) response;
                ProcessedData processedData = c1529640pnb.LJIJJLI;
                if (processedData != null) {
                    size = processedData.getSize();
                } else {
                    size = 0;
                }
                MonitorManager.LJIL(sessionId2, null, "internalTemplateBundle", version, size);
                String url = annieXLynxModel.getUrl();
                setNpthLastUrl(annieXLynxModel.getUrl());
                TemplateData templateDataLJIIIZ = LJIIIZ(annieXLynxModel, z, "internalTemplateBundle", forestResourceInfo, true);
                LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
                builder.setUrl(url);
                TemplateBundle templateBundle = (TemplateBundle) c1529640pnb.LJIJ();
                builder.setTemplateBundle(templateBundle);
                if (annieXLynxModel.LJIIZILJ && templateBundle != null && templateBundle.isValid() && !templateBundle.isElementBundleValid()) {
                    builder.addLoadOption(LynxLoadOption.DUMP_ELEMENT);
                }
                builder.setInitialData(annieXLynxModel.getTemplateData());
                if (templateDataLJIIIZ != null) {
                    builder.setGlobalProps(templateDataLJIIIZ);
                }
                builder.setLoadMode(lynxLoadMode);
                if (templateBundle != null) {
                    UrlUsageTracker.LJ(C789580UrR.LIZ(), this.i, Integer.valueOf(templateBundle.getTemplateSize()));
                }
                LynxLoadMeta lynxLoadMetaBuild = builder.build();
                MonitorManager.LJJI(annieXLynxModel.getSessionId());
                loadTemplate(lynxLoadMetaBuild);
                MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
                return;
            }
            if (objLIZ instanceof C504180JjB) {
                r13 = 0;
                z2 = false;
                forest = null;
                annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(annieXLynxModel, response.LJIILLIIL.getOriginUrl(), null, null, null, null, null, null, null, null, true, false, null, null, false, null, 32254, null);
                annieXLynxModelCopy$default.LJIILL = annieXLynxModel.LJIILL;
                String str = annieXLynxModel.LJIILLIIL;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                annieXLynxModelCopy$default.LJIILLIIL = str;
            } else {
                String string = annieXLynxModel.getOriginalUri().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString()");
                r13 = 0;
                z2 = false;
                forest = null;
                annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(annieXLynxModel, string, null, null, null, null, null, null, null, null, false, false, null, null, false, null, 32254, null);
            }
            try {
                if (objLIZ instanceof C504180JjB) {
                    bArrProvideByteArray = ((C504180JjB) objLIZ).LIZJ;
                } else {
                    bArrProvideByteArray = forestResourceInfo.provideByteArray();
                }
                Result.m1866constructorimpl(bArrProvideByteArray);
                bArr = bArrProvideByteArray;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.ui.ann25", "hres1wlotemwur", "java/lang/Throwable", ProfileManager.VERSION);
                ?? CreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(CreateFailure);
                bArr = CreateFailure;
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(bArr);
            if (thM1869exceptionOrNullimpl != null) {
                String str2 = annieXLynxModel.LIZJ;
                String sessionId3 = annieXLynxModel.getSessionId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                String strRelease2 = StringBuilderCache.release(sb2);
                z3 = true;
                bArr2 = null;
                LJJI(str2, sessionId3, -3, strRelease2, iAnnieXLifeCycle);
            } else {
                z3 = true;
                bArr2 = null;
            }
            if (!Result.m1872isFailureimpl(bArr)) {
                bArr2 = bArr;
            }
            byte[] bArr3 = bArr2;
            if (iAnnieXLifeCycle != null) {
                iAnnieXLifeCycle.onTemplateReady(forestResourceInfo.getStatisticFrom(), forestResourceInfo.isFromMemory());
            }
            MonitorManager monitorManager2 = MonitorManager.LIZ;
            String sessionId4 = annieXLynxModel.getSessionId();
            monitorManager2.getClass();
            MonitorManager.LJIL(sessionId4, forestResourceInfo, "userInput", 0L, 0.0d);
            if (bArr3 == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("byte array is null. url: ");
                sb3.append(annieXLynxModelCopy$default.getOriginalUri());
                LJJI(annieXLynxModelCopy$default.LIZJ, annieXLynxModelCopy$default.getSessionId(), -2, StringBuilderCache.release(sb3), iAnnieXLifeCycle);
            } else {
                if (forestResourceInfo.getFrom() == com.bytedance.ies.bullet.service.base.ResourceFrom.CDN || (filePath = forestResourceInfo.getFilePath()) == null) {
                    filePath = annieXLynxModelCopy$default.getUrl();
                }
                setNpthLastUrl(annieXLynxModelCopy$default.getUrl());
                TemplateData templateDataLJIIIZ2 = LJIIIZ(annieXLynxModelCopy$default, z, forestResourceInfo.getStatisticFrom(), forestResourceInfo, z3);
                if (annieXLynxModelCopy$default.isSSR()) {
                    if (templateDataLJIIIZ2 != null) {
                        updateGlobalProps(templateDataLJIIIZ2);
                    }
                    MonitorManager.LJJI(annieXLynxModelCopy$default.getSessionId());
                    MonitorManager.LJJIIZI(annieXLynxModelCopy$default.getSessionId());
                    renderSSR(bArr3, annieXLynxModelCopy$default.getUrl(), annieXLynxModelCopy$default.getTemplateData());
                    MonitorManager.LJJIIZ(annieXLynxModelCopy$default.getSessionId());
                } else {
                    C1524880pfv c1524880pfvLJIIJJI = LJIIJJI(annieXLynxModelCopy$default);
                    if (c1524880pfvLJIIJJI != null) {
                        c1524880pfvLJIIJJI.LIZ(forestResourceInfo, "AnnieXLynxView");
                    }
                    LynxLoadMeta.Builder builder2 = new LynxLoadMeta.Builder();
                    builder2.setUrl(filePath);
                    builder2.setBinaryData(bArr3);
                    builder2.setInitialData(annieXLynxModelCopy$default.getTemplateData());
                    if (templateDataLJIIIZ2 != null) {
                        builder2.setGlobalProps(templateDataLJIIIZ2);
                    }
                    builder2.setLoadMode(lynxLoadMode);
                    LynxLoadMeta lynxLoadMetaBuild2 = builder2.build();
                    UrlUsageTracker.LJ(C789580UrR.LIZ(), this.i, Integer.valueOf(bArr3.length));
                    MonitorManager.LJJI(annieXLynxModelCopy$default.getSessionId());
                    loadTemplate(lynxLoadMetaBuild2);
                }
                MonitorManager.LJJIFFI(annieXLynxModelCopy$default.getSessionId());
            }
            if (!annieXLynxModelCopy$default.isSSR() || !annieXLynxModelCopy$default.LJIILL || bArr3 == null) {
                return;
            }
            Object objLIZ2 = forestResourceInfo.LIZ();
            if ((objLIZ2 instanceof C504180JjB) && (c504180JjB = (C504180JjB) objLIZ2) != null) {
                if (c504180JjB.LIZLLL.length() != 0 && c504180JjB.LIZIZ.length() != 0) {
                    ForestLoader forestLoader = ForestLoader.INSTANCE;
                    String str3 = c504180JjB.LIZIZ;
                    Scene scene = Scene.LYNX_TEMPLATE;
                    String sessionId5 = annieXLynxModelCopy$default.getSessionId();
                    TaskConfig taskConfig = new TaskConfig("");
                    taskConfig.setBid(annieXLynxModelCopy$default.LIZJ);
                    taskConfig.setCdnUrl(c504180JjB.LIZIZ);
                    taskConfig.setLoadToMemory(z3);
                    ForestLoader.loadAsync$default(forestLoader, forest, str3, "ttnet", scene, sessionId5, taskConfig, z2, forest, new ALambdaS26S1400000_31(annieXLynxModelCopy$default, strRelease, c504180JjB, this, iAnnieXLifeCycle, 2), 193, forest);
                    return;
                }
                ?? r5 = HybridLogger.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append("initData or hydrateUrl is empty, ssr_url:");
                sb4.append(annieXLynxModelCopy$default.getUrl());
                r5.i("AnnieX", StringBuilderCache.release(sb4), r13, r13);
                return;
            }
            String str4 = annieXLynxModelCopy$default.LIZJ;
            String sessionId6 = annieXLynxModelCopy$default.getSessionId();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append("can not get ssrData from forest response, ssr_url:");
            sb5.append(annieXLynxModelCopy$default.getUrl());
            LJJI(str4, sessionId6, -3, StringBuilderCache.release(sb5), iAnnieXLifeCycle);
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strRelease);
        sb6.append(response.getErrorInfo());
        LJJI(annieXLynxModel.LIZJ, annieXLynxModel.getSessionId(), -3, StringBuilderCache.release(sb6), iAnnieXLifeCycle);
    }
}
