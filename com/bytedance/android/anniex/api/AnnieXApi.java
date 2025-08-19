package com.bytedance.android.anniex.api;

import X.C1526940pjF;
import X.C1527630pkM;
import X.C1527640pkN;
import X.C1547970qHA;
import X.C1804620wx7;
import X.InterfaceC1527610pkK;
import X.InterfaceC1527650pkO;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Point;
import android.net.Uri;
import android.view.Display;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.ability.XBridgeHelper;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.engine.AnnieXLynxEngine;
import com.bytedance.android.anniex.engine.AnnieXLynxEngineManager;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.optimize.UsageLynxOptimize;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.utils.IAnnieXLatchService;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewMonitorModule;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.android.monitorV2.standard.ContainerStandardApi;
import com.bytedance.android.monitorV2.standard.ContainerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.PreloadType;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.lynx.tasm.LynxEngineBuilder;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper;
import com.lynx.tasm.navigator.NavigationModule;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXApi {
    public static final AnnieXApi INSTANCE = new AnnieXApi();

    public static void LJFF(AnnieXLynxModel annieXLynxModel, LynxViewBuilder lynxViewBuilder) {
        InterfaceC1527610pkK interfaceC1527610pkKLJJIIZI;
        List<InterfaceC1527650pkO> listLLJJIII;
        AnnieX annieX = AnnieX.INSTANCE;
        String str = annieXLynxModel.LIZJ;
        annieX.getClass();
        IAnnieXLatchService iAnnieXLatchService = (IAnnieXLatchService) AnnieX.LJI(IAnnieXLatchService.class, str);
        if (iAnnieXLatchService != null && (interfaceC1527610pkKLJJIIZI = iAnnieXLatchService.LJJIIZI(annieXLynxModel.getSessionId())) != null && (listLLJJIII = interfaceC1527610pkKLJJIIZI.LLJJIII()) != null) {
            for (InterfaceC1527650pkO interfaceC1527650pkO : listLLJJIII) {
                lynxViewBuilder.registerModule(interfaceC1527650pkO.getName(), interfaceC1527650pkO.LIZ(), interfaceC1527650pkO.getParams());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004b A[Catch: all -> 0x00ac, TryCatch #1 {all -> 0x00ac, blocks: (B:8:0x003a, B:10:0x004b, B:11:0x004f, B:13:0x0053, B:15:0x0057, B:17:0x005d, B:26:0x008c, B:7:0x001f, B:19:0x0063, B:20:0x006b, B:22:0x0071, B:24:0x0087, B:3:0x000d, B:5:0x0013), top: B:34:0x000d, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071 A[Catch: all -> 0x008b, TryCatch #0 {all -> 0x008b, blocks: (B:19:0x0063, B:20:0x006b, B:22:0x0071, B:24:0x0087), top: B:32:0x0063, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r10, com.bytedance.android.anniex.ui.AnnieXLynxView r11) {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/lang/Throwable"
            java.lang.String r6 = "incan2set1"
            java.lang.String r5 = "c.b.a.ann1.api.ann11"
            java.lang.String r9 = "AnnieXApi:initCanvasSettings"
            com.lynx.tasm.base.TraceEvent.beginSection(r9)
            com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper r2 = X.C1804620wx7.LIZ(r11)     // Catch: java.lang.Throwable -> L1e
            if (r2 == 0) goto L3a
            java.lang.Class<com.lynx.canvas.KryptonVideoPlayerService> r1 = com.lynx.canvas.KryptonVideoPlayerService.class
            X.0wiZ r0 = new X.0wiZ     // Catch: java.lang.Throwable -> L1e
            r0.<init>(r10)     // Catch: java.lang.Throwable -> L1e
            r2.registerService(r1, r0)     // Catch: java.lang.Throwable -> L1e
            goto L3a
        L1e:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lac
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE     // Catch: java.lang.Throwable -> Lac
            java.lang.String r2 = "AnnieX"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "take it easy. just check ttvideo engine sdk is not exist: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lac
            r1.append(r4)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lac
            r0 = 0
            r3.e(r2, r1, r0, r0)     // Catch: java.lang.Throwable -> Lac
        L3a:
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion     // Catch: java.lang.Throwable -> Lac
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r1 = r0.instance()     // Catch: java.lang.Throwable -> Lac
            java.lang.Class<com.bytedance.ies.bullet.service.base.lynx.ILynxKitService> r0 = com.bytedance.ies.bullet.service.base.lynx.ILynxKitService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r0 = r1.get(r0)     // Catch: java.lang.Throwable -> Lac
            com.bytedance.ies.bullet.service.base.lynx.ILynxKitService r0 = (com.bytedance.ies.bullet.service.base.lynx.ILynxKitService) r0     // Catch: java.lang.Throwable -> Lac
            r1 = 0
            if (r0 == 0) goto L4f
            com.bytedance.ies.bullet.service.base.IKitConfig r1 = r0.getKitConfig()     // Catch: java.lang.Throwable -> Lac
        L4f:
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.lynx.init.LynxConfig     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto La8
            com.bytedance.ies.bullet.lynx.init.LynxConfig r1 = (com.bytedance.ies.bullet.lynx.init.LynxConfig) r1     // Catch: java.lang.Throwable -> Lac
            if (r1 == 0) goto La8
            com.bytedance.ies.bullet.lynx.init.ILynxCanvasConfig r0 = r1.canvasInitConfig()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto La8
            java.util.Map r0 = r0.LIZ()     // Catch: java.lang.Throwable -> Lac
            if (r0 == 0) goto La8
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L8b
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Throwable -> L8b
        L6b:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto La8
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Throwable -> L8b
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> L8b
            java.lang.Class r2 = (java.lang.Class) r2     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L8b
            com.lynx.tasm.behavior.ui.krypton.LynxKryptonHelper r0 = X.C1804620wx7.LIZ(r11)     // Catch: java.lang.Throwable -> L8b
            if (r0 == 0) goto L6b
            r0.registerService(r2, r1)     // Catch: java.lang.Throwable -> L8b
            goto L6b
        L8b:
            r4 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> Lac
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE     // Catch: java.lang.Throwable -> Lac
            java.lang.String r2 = "AnnieX"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lac
            r1.<init>()     // Catch: java.lang.Throwable -> Lac
            java.lang.String r0 = "take it easy. Krypton Player require Lynx >= 2.10: "
            r1.append(r0)     // Catch: java.lang.Throwable -> Lac
            r1.append(r4)     // Catch: java.lang.Throwable -> Lac
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lac
            r0 = 0
            r3.e(r2, r1, r0, r0)     // Catch: java.lang.Throwable -> Lac
        La8:
            com.lynx.tasm.base.TraceEvent.endSection(r9)
            return
        Lac:
            r0 = move-exception
            com.lynx.tasm.base.TraceEvent.endSection(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.api.AnnieXApi.LIZJ(android.content.Context, com.bytedance.android.anniex.ui.AnnieXLynxView):void");
    }

    @Deprecated(message = "请使用AnnieX.createLynxView()代替", replaceWith = @ReplaceWith(expression = "AnnieX.createLynxView()", imports = {}))
    public final AnnieXLynxView createLynxView(Context context, AnnieXLynxModel lynxModel) {
        AnnieXLynxView annieXLynxView;
        InterfaceC1527610pkK interfaceC1527610pkKLJJIIZI;
        AnnieXLynxModel.CompactConfig compactConfig;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        TraceEvent.beginSection("AnnieXApi:createLynxView");
        try {
            if (Intrinsics.areEqual(lynxModel.LIZJ, "Loki")) {
                annieXLynxView = C1527630pkM.LIZIZ(context, lynxModel);
            } else {
                AnnieXLynxModel.CompactConfig compactConfig2 = lynxModel.LJIILJJIL;
                boolean z = false;
                if (compactConfig2 != null && compactConfig2.LIZJ) {
                    MonitorManager monitorManager = MonitorManager.LIZ;
                    String sessionId = lynxModel.getSessionId();
                    monitorManager.getClass();
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    MonitorManager.LJIIL.add(sessionId);
                }
                MonitorManager monitorManager2 = MonitorManager.LIZ;
                String sessionId2 = lynxModel.getSessionId();
                monitorManager2.getClass();
                MonitorManager.LJIILIIL(sessionId2);
                LynxViewProvider lynxViewProvider = new LynxViewProvider(0);
                LynxViewBuilder lynxViewBuilderLIZIZ = lynxModel.getLynxViewBuilderParams().LIZIZ(lynxModel.getSessionId());
                TraceEvent.beginSection("LynxViewBuilder:registerModule");
                LynxBDXBridge lynxBDXBridgeLIZ = null;
                lynxViewBuilderLIZIZ.registerModule(NavigationModule.NAME, NavigationModule.class, null);
                lynxViewBuilderLIZIZ.registerModule("hybridMonitor", LynxViewMonitorModule.class, lynxViewProvider);
                INSTANCE.getClass();
                LJFF(lynxModel, lynxViewBuilderLIZIZ);
                TraceEvent.endSection("LynxViewBuilder:registerModule");
                if (lynxModel.LJIILIIL) {
                    lynxBDXBridgeLIZ = XBridgeHelper.LIZ(context, lynxModel, lynxViewBuilderLIZIZ);
                }
                LynxViewBuilderParams lynxViewBuilderParams = lynxModel.getLynxViewBuilderParams();
                float f = lynxViewBuilderParams.LJIL;
                if (f != 1.0f) {
                    int i2 = lynxViewBuilderParams.LJIIJ;
                    if (i2 == -1) {
                        if (lynxViewBuilderParams.LJIIJJI == -1) {
                            BulletDeviceUtils.INSTANCE.getClass();
                            Display displayLIZJ = BulletDeviceUtils.LIZJ(context);
                            if (displayLIZJ != null) {
                                try {
                                    Point point = new Point();
                                    displayLIZJ.getSize(point);
                                    float f2 = point.x;
                                    float f3 = lynxViewBuilderParams.LJIL;
                                    lynxViewBuilderLIZIZ.setScreenSize((int) (f2 * f3), (int) (point.y * f3));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.ann1.api.ann11", "clyv", "java/lang/Exception", ProfileManager.VERSION);
                                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(": ");
                                    sb.append(e);
                                    hybridLogger.e("AnnieX", StringBuilderCache.release(sb), null, null);
                                }
                            }
                        }
                    } else if (i2 != -1 && (i = lynxViewBuilderParams.LJIIJJI) != -1) {
                        lynxViewBuilderLIZIZ.setScreenSize((int) (i2 * f), (int) (i * f));
                    }
                }
                UsageLynxOptimize.LIZ(lynxModel.getLynxViewBuilderParams(), lynxViewBuilderLIZIZ, lynxModel.getUrl());
                TraceEvent.endSection("LynxViewBuilderParams:toLynxViewBuilder");
                TraceEvent.beginSection("AnnieXLynxView:init");
                annieXLynxView = new AnnieXLynxView(context, lynxModel.getSessionId(), lynxModel.LIZJ, lynxViewBuilderLIZIZ);
                Uri uri = lynxModel.getOriginalUri();
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (uri.getBooleanQueryParameter("use_motion", false)) {
                    C1547970qHA c1547970qHA = new C1547970qHA();
                    LynxKryptonHelper lynxKryptonHelperLIZ = C1804620wx7.LIZ(annieXLynxView);
                    if (lynxKryptonHelperLIZ != null) {
                        lynxKryptonHelperLIZ.registerService(C1547970qHA.class, c1547970qHA);
                    }
                }
                if (lynxBDXBridgeLIZ != null) {
                    annieXLynxView.LJIILL(lynxBDXBridgeLIZ, lynxModel);
                }
                if (!lynxModel.LJIIJ && ((compactConfig = lynxModel.LJIILJJIL) == null || !compactConfig.LIZIZ)) {
                    INSTANCE.getClass();
                    LIZJ(context, annieXLynxView);
                }
                AnnieXLynxModel.CompactConfig compactConfig3 = lynxModel.LJIILJJIL;
                if (compactConfig3 != null && compactConfig3.LIZJ) {
                    AnnieXApi annieXApi = INSTANCE;
                    String str = compactConfig3.LJFF;
                    String sessionId3 = lynxModel.getSessionId();
                    annieXApi.getClass();
                    LJ(annieXLynxView, str, sessionId3);
                } else {
                    AnnieXApi annieXApi2 = INSTANCE;
                    String str2 = lynxModel.LIZJ;
                    if (!lynxModel.getOriginalUri().getBooleanQueryParameter("use_card_mode", true)) {
                        z = true;
                    }
                    boolean z2 = lynxModel.LJIIJ;
                    String sessionId4 = lynxModel.getSessionId();
                    annieXApi2.getClass();
                    LIZLLL(str2, annieXLynxView, z, z2, sessionId4);
                }
                lynxViewProvider.setView(annieXLynxView);
                annieXLynxView.setViewZoom(lynxModel.getLynxViewBuilderParams().LJIL);
                String lynxGroupName = lynxModel.getLynxViewBuilderParams().getLynxGroupName();
                if (lynxGroupName != null) {
                    annieXLynxView.setGroupName(lynxGroupName);
                }
                INSTANCE.getClass();
                AnnieX annieX = AnnieX.INSTANCE;
                String str3 = lynxModel.LIZJ;
                annieX.getClass();
                IAnnieXLatchService iAnnieXLatchService = (IAnnieXLatchService) AnnieX.LJI(IAnnieXLatchService.class, str3);
                if (iAnnieXLatchService != null && (interfaceC1527610pkKLJJIIZI = iAnnieXLatchService.LJJIIZI(lynxModel.getSessionId())) != null) {
                    interfaceC1527610pkKLJJIIZI.or(annieXLynxView);
                }
                TraceEvent.endSection("AnnieXLynxView:init");
                MonitorManager monitorManager3 = MonitorManager.LIZ;
                String sessionId5 = lynxModel.getSessionId();
                monitorManager3.getClass();
                MonitorManager.LJIILJJIL(annieXLynxView, sessionId5);
                MonitorManager.LJJJJLL(lynxModel.getSessionId());
            }
            return annieXLynxView;
        } finally {
            TraceEvent.endSection("AnnieXApi:createLynxView");
        }
    }

    public final void preloadTemplate(String url, boolean z, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        ForestLoader.LJ(ForestLoader.INSTANCE, null, url, z, str, PreloadType.LYNX, true, "AnnieX_card", null, true, 641);
    }

    public static void LJ(AnnieXLynxView container, String str, String sessionId) {
        TraceEvent.beginSection("AnnieXApi:initMonitorConfig");
        try {
            MonitorManager.LIZ.getClass();
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(container, "container");
            ContainerStandardApi containerStandardApi = ContainerStandardApi.INSTANCE;
            containerStandardApi.attach(sessionId, new ContainerType(container, "lynx"));
            containerStandardApi.collectString(sessionId, "container_name", "AnnieX");
            if (str == null) {
                str = "bullet_custom_bid";
            }
            LynxViewMonitorConfig lynxViewMonitorConfig = new LynxViewMonitorConfig(str);
            lynxViewMonitorConfig.setEnableMonitor(true);
            lynxViewMonitorConfig.LIZ = false;
            LynxViewMonitorHelper.registerLynxMonitor(container, lynxViewMonitorConfig);
        } finally {
            TraceEvent.endSection("AnnieXApi:initMonitorConfig");
        }
    }

    public static void LIZ(Context context, AnnieXLynxModel lynxModel, ContextProviderFactory contextProviderFactory) {
        LynxBDXBridge lynxBDXBridgeLIZ;
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        TraceEvent.beginSection("AnnieXApi:createLynxEngine");
        try {
            if (!LynxEnv.inst().hasInited()) {
                HybridLogger.INSTANCE.e("AnnieX", "LynxEnv.inst.hasInited == false", null, null);
            } else {
                LynxViewProvider lynxViewProvider = new LynxViewProvider(0);
                LynxEngineBuilder lynxEngineBuilderLIZ = lynxModel.getLynxViewBuilderParams().LIZ(lynxModel.getSessionId());
                TraceEvent.beginSection("LynxViewBuilder:registerModule");
                lynxEngineBuilderLIZ.registerModule(NavigationModule.NAME, NavigationModule.class, null);
                lynxEngineBuilderLIZ.registerModule("hybridMonitor", LynxViewMonitorModule.class, lynxViewProvider);
                INSTANCE.getClass();
                LJFF(lynxModel, lynxEngineBuilderLIZ);
                TraceEvent.endSection("LynxViewBuilder:registerModule");
                MutableContextWrapper mutableContextWrapper = new MutableContextWrapper(context.getApplicationContext());
                if (lynxModel.LJIILIIL) {
                    lynxBDXBridgeLIZ = XBridgeHelper.LIZ(mutableContextWrapper, lynxModel, lynxEngineBuilderLIZ);
                } else {
                    lynxBDXBridgeLIZ = null;
                }
                LynxViewBuilderParams lynxViewBuilderParams = lynxModel.getLynxViewBuilderParams();
                float f = lynxViewBuilderParams.LJIL;
                if (f != 1.0f) {
                    int i2 = lynxViewBuilderParams.LJIIJ;
                    if (i2 == -1) {
                        if (lynxViewBuilderParams.LJIIJJI == -1) {
                            BulletDeviceUtils.INSTANCE.getClass();
                            Display displayLIZJ = BulletDeviceUtils.LIZJ(context);
                            if (displayLIZJ != null) {
                                try {
                                    Point point = new Point();
                                    displayLIZJ.getSize(point);
                                    float f2 = point.x;
                                    float f3 = lynxViewBuilderParams.LJIL;
                                    lynxEngineBuilderLIZ.setScreenSize((int) (f2 * f3), (int) (point.y * f3));
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.ann1.api.ann11", "clyeng", "java/lang/Exception", ProfileManager.VERSION);
                                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(": ");
                                    sb.append(e);
                                    hybridLogger.e("AnnieX", StringBuilderCache.release(sb), null, null);
                                }
                            }
                        }
                    } else if (i2 != -1 && (i = lynxViewBuilderParams.LJIIJJI) != -1) {
                        lynxEngineBuilderLIZ.setScreenSize((int) (i2 * f), (int) (i * f));
                    }
                }
                UsageLynxOptimize.LIZ(lynxModel.getLynxViewBuilderParams(), lynxEngineBuilderLIZ, lynxModel.getUrl());
                TraceEvent.endSection("LynxViewBuilderParams:toLynxEngineBuilder");
                C1527640pkN c1527640pkN = new C1527640pkN(0);
                if (lynxBDXBridgeLIZ != null) {
                    c1527640pkN.LIZ = lynxBDXBridgeLIZ;
                }
                c1527640pkN.LIZIZ = lynxViewProvider;
                AnnieXLynxEngine annieXLynxEngineLIZ = c1527640pkN.LIZ(lynxModel.LIZJ, mutableContextWrapper, lynxEngineBuilderLIZ, lynxModel.getSessionId());
                AnnieXLynxEngineManager.LIZ.LIZLLL(lynxModel.LIZJ, lynxModel.getSessionId(), annieXLynxEngineLIZ);
                annieXLynxEngineLIZ.LIZIZ(lynxModel, contextProviderFactory);
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new AnnieXApi$createLynxEngine$1$2(annieXLynxEngineLIZ, null), 3, null);
            }
        } finally {
            TraceEvent.endSection("AnnieXApi:createLynxEngine");
        }
    }

    public static AnnieXLynxView LIZIZ(AnnieXApi annieXApi, Context context, AnnieXLynxModel lynxModel) {
        AnnieXLynxView annieXLynxViewCreateLynxView;
        boolean z;
        InterfaceC1527610pkK interfaceC1527610pkKLJJIIZI;
        annieXApi.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        TraceEvent.beginSection("AnnieXApi:createLynxViewFromEngine");
        try {
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = lynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJIILIIL(sessionId);
            TraceEvent.beginSection("AnnieXLynxView:init");
            AnnieXLynxEngine annieXLynxEngineLIZ = AnnieXLynxEngineManager.LIZ.LIZ(lynxModel.LIZJ, lynxModel.getSessionId());
            if (annieXLynxEngineLIZ != null) {
                MutableContextWrapper mutableContextWrapper = annieXLynxEngineLIZ.LIZ;
                LynxViewProvider lynxViewProvider = annieXLynxEngineLIZ.LIZLLL;
                annieXLynxViewCreateLynxView = new AnnieXLynxView(context, lynxModel.getSessionId(), lynxModel.LIZJ, annieXLynxEngineLIZ);
                ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
                String sessionId2 = lynxModel.getSessionId();
                containerStandardMonitorWrapper.getClass();
                ContainerStandardMonitorWrapper.LIZ(sessionId2, "is_from_engine", "true");
                if (lynxViewProvider != null) {
                    lynxViewProvider.setView(annieXLynxViewCreateLynxView);
                }
                GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
                Map<String, Object> pageGlobalPropsByActivity = globalPropsHelper.getPageGlobalPropsByActivity(annieXLynxViewCreateLynxView.getContext());
                if (!Intrinsics.areEqual(pageGlobalPropsByActivity, globalPropsHelper.getPageGlobalPropsByActivity(mutableContextWrapper.getBaseContext())) && pageGlobalPropsByActivity != null) {
                    annieXLynxViewCreateLynxView.updateGlobalProps(pageGlobalPropsByActivity);
                }
                mutableContextWrapper.setBaseContext(context);
                LynxBDXBridge lynxBDXBridge = annieXLynxEngineLIZ.LIZJ;
                if (lynxBDXBridge != null) {
                    annieXLynxViewCreateLynxView.LJIILL(lynxBDXBridge, lynxModel);
                }
                annieXLynxViewCreateLynxView.setResourceInfo$anniex_release(annieXLynxEngineLIZ.LJIIJJI);
                if (!lynxModel.LJIIJ) {
                    INSTANCE.getClass();
                    LIZJ(context, annieXLynxViewCreateLynxView);
                }
                AnnieXApi annieXApi2 = INSTANCE;
                String str = lynxModel.LIZJ;
                if (!lynxModel.getOriginalUri().getBooleanQueryParameter("use_card_mode", true)) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = lynxModel.LJIIJ;
                String sessionId3 = lynxModel.getSessionId();
                annieXApi2.getClass();
                LIZLLL(str, annieXLynxViewCreateLynxView, z, z2, sessionId3);
                annieXLynxViewCreateLynxView.setViewZoom(lynxModel.getLynxViewBuilderParams().LJIL);
                String lynxGroupName = lynxModel.getLynxViewBuilderParams().getLynxGroupName();
                if (lynxGroupName != null) {
                    annieXLynxViewCreateLynxView.setGroupName(lynxGroupName);
                }
                AnnieX annieX = AnnieX.INSTANCE;
                String str2 = lynxModel.LIZJ;
                annieX.getClass();
                IAnnieXLatchService iAnnieXLatchService = (IAnnieXLatchService) AnnieX.LJI(IAnnieXLatchService.class, str2);
                if (iAnnieXLatchService != null && (interfaceC1527610pkKLJJIIZI = iAnnieXLatchService.LJJIIZI(lynxModel.getSessionId())) != null) {
                    interfaceC1527610pkKLJJIIZI.or(annieXLynxViewCreateLynxView);
                }
                annieXLynxEngineLIZ.LJFF = true;
                TraceEvent.endSection("AnnieXLynxView:init");
                MonitorManager.LJIILJJIL(annieXLynxViewCreateLynxView, lynxModel.getSessionId());
                MonitorManager.LJJJJLL(lynxModel.getSessionId());
            } else {
                annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, lynxModel);
            }
            return annieXLynxViewCreateLynxView;
        } finally {
            TraceEvent.endSection("AnnieXApi:createLynxViewFromEngine");
        }
    }

    public static void LIZLLL(String str, AnnieXLynxView annieXLynxView, boolean z, boolean z2, String str2) {
        Iterator<String> itKeys;
        TraceEvent.beginSection("AnnieXApi:initMonitorConfig");
        try {
            IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) ServiceCenter.Companion.instance().get(str, IMonitorReportService.class);
            if (iMonitorReportServiceLIZ == null) {
                MonitorReportService.Companion.getClass();
                iMonitorReportServiceLIZ = C1526940pjF.LIZ();
            }
            MonitorConfig monitorConfig = iMonitorReportServiceLIZ.getMonitorConfig();
            LynxViewMonitorConfig lynxViewMonitorConfig = new LynxViewMonitorConfig(monitorConfig.getBizTag());
            lynxViewMonitorConfig.setVirtualAID(monitorConfig.getVirtualAID());
            lynxViewMonitorConfig.setEnableMonitor(monitorConfig.getLogSwitch());
            lynxViewMonitorConfig.LIZ = z;
            lynxViewMonitorConfig.LJFF = z2;
            lynxViewMonitorConfig.LJI = str2;
            LynxViewMonitorHelper.registerLynxMonitor(annieXLynxView, lynxViewMonitorConfig);
            JSONObject category = monitorConfig.getCategory();
            if (category != null && (itKeys = category.keys()) != null) {
                while (itKeys.hasNext()) {
                    String it = itKeys.next();
                    LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    JSONObject category2 = monitorConfig.getCategory();
                    Intrinsics.checkNotNull(category2);
                    instance.LIZ(annieXLynxView, it, category2.get(it).toString());
                }
            }
        } finally {
            TraceEvent.endSection("AnnieXApi:initMonitorConfig");
        }
    }
}
