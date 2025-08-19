package com.bytedance.android.anniex.engine;

import X.C1524880pfv;
import X.C1527660pkP;
import X.C1528520pln;
import X.C1539550q3a;
import X.C789580UrR;
import android.content.MutableContextWrapper;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.scene.core.UrlUsageTracker;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.crash.Npth;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.forest.ForestResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.lynx.tasm.ILynxEngine;
import com.lynx.tasm.LynxEngineBuilder;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxLoadMeta;
import com.lynx.tasm.LynxLoadMode;
import com.lynx.tasm.LynxLoadOption;
import com.lynx.tasm.LynxTemplateRender;
import com.lynx.tasm.LynxUpdateMeta;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS207S1100000_31;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class AnnieXLynxEngine implements ILynxEngine {
    public final MutableContextWrapper LIZ;
    public final ILynxEngine LIZIZ;
    public LynxBDXBridge LIZJ;
    public LynxViewProvider LIZLLL;
    public C1527660pkP LJ;
    public boolean LJFF;
    public final long LJI;
    public int LJII;
    public long LJIIIIZZ;
    public final C1539550q3a LJIIIZ;
    public boolean LJIIJ;
    public ForestResourceInfo LJIIJJI;
    public final Lazy LJIIL;

    @Override // com.lynx.tasm.ILynxEngine
    public final void destroy() {
        C1524880pfv c1524880pfv = (C1524880pfv) this.LJIIL.getValue();
        if (c1524880pfv != null) {
            c1524880pfv.LIZIZ();
        }
        this.LIZIZ.destroy();
    }

    @Override // com.lynx.tasm.ILynxEngine
    public final void loadTemplate(LynxLoadMeta metaData) {
        Intrinsics.checkNotNullParameter(metaData, "metaData");
        this.LIZIZ.loadTemplate(metaData);
    }

    @Override // com.lynx.tasm.ILynxEngine
    public final void updateMetaData(LynxUpdateMeta meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.LIZIZ.updateMetaData(meta);
    }

    public static void LJI(String str) {
        String str2;
        List listSplit$default;
        TraceEvent.beginSection("AnnieXLynxEngine:setNpthLastUrl");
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

    @Override // com.lynx.tasm.ILynxEngine
    public final void updateViewport(int i, int i2) {
        this.LIZIZ.updateViewport(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x000a, B:5:0x0018, B:6:0x001c, B:10:0x0045, B:12:0x0057, B:14:0x005b, B:15:0x005f, B:17:0x0063, B:19:0x0068, B:20:0x006c), top: B:26:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005f A[Catch: all -> 0x0073, TryCatch #0 {all -> 0x0073, blocks: (B:3:0x000a, B:5:0x0018, B:6:0x001c, B:10:0x0045, B:12:0x0057, B:14:0x005b, B:15:0x005f, B:17:0x0063, B:19:0x0068, B:20:0x006c), top: B:26:0x000a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.anniex.model.AnnieXLynxModel r5, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r6) {
        /*
            r4 = this;
            java.lang.String r0 = "annieXLynxModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r3 = "AnnieXLynxEngine:load"
            com.lynx.tasm.base.TraceEvent.beginSection(r3)
            com.lynx.tasm.base.TraceEvent.enableTrace()     // Catch: java.lang.Throwable -> L73
            X.0pib r0 = com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate.Companion     // Catch: java.lang.Throwable -> L73
            r0.getClass()     // Catch: java.lang.Throwable -> L73
            boolean r2 = com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate.globalColdStart     // Catch: java.lang.Throwable -> L73
            r1 = 1
            r0 = 0
            if (r2 == 0) goto L1c
            r4.LJIIJ = r1     // Catch: java.lang.Throwable -> L73
            com.bytedance.ies.bullet.lynx.impl.DefaultLynxDelegate.globalColdStart = r0     // Catch: java.lang.Throwable -> L73
        L1c:
            com.bytedance.android.anniex.monitor.AnnieXCardScene r2 = com.bytedance.android.anniex.monitor.AnnieXCardScene.NEW     // Catch: java.lang.Throwable -> L73
            com.bytedance.android.anniex.monitor.MonitorManager r1 = com.bytedance.android.anniex.monitor.MonitorManager.LIZ     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = r5.getSessionId()     // Catch: java.lang.Throwable -> L73
            r1.getClass()     // Catch: java.lang.Throwable -> L73
            com.bytedance.android.anniex.monitor.MonitorManager.LJIIZILJ(r2, r0)     // Catch: java.lang.Throwable -> L73
            X.0q3a r2 = r4.LJIIIZ     // Catch: java.lang.Throwable -> L73
            android.net.Uri r1 = r5.getOriginalUri()     // Catch: java.lang.Throwable -> L73
            r2.getClass()     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L73
            X.0pkY r0 = new X.0pkY     // Catch: java.lang.Throwable -> L73
            r0.<init>()     // Catch: java.lang.Throwable -> L73
            r2.LJIL(r0)     // Catch: java.lang.Throwable -> L73
            if (r6 == 0) goto L43
            goto L45
        L43:
            r2 = 0
            goto L57
        L45:
            java.lang.Class<com.lynx.tasm.TemplateBundle> r0 = com.lynx.tasm.TemplateBundle.class
            java.lang.Object r2 = r6.provideInstance(r0)     // Catch: java.lang.Throwable -> L73
            com.lynx.tasm.TemplateBundle r2 = (com.lynx.tasm.TemplateBundle) r2     // Catch: java.lang.Throwable -> L73
            java.lang.Class<com.lynx.tasm.LynxLoadMode> r0 = com.lynx.tasm.LynxLoadMode.class
            java.lang.Object r1 = r6.provideInstance(r0)     // Catch: java.lang.Throwable -> L73
            com.lynx.tasm.LynxLoadMode r1 = (com.lynx.tasm.LynxLoadMode) r1     // Catch: java.lang.Throwable -> L73
            if (r1 != 0) goto L59
        L57:
            com.lynx.tasm.LynxLoadMode r1 = com.lynx.tasm.LynxLoadMode.NORMAL     // Catch: java.lang.Throwable -> L73
        L59:
            if (r2 == 0) goto L5f
            r4.LIZLLL(r5, r2, r1)     // Catch: java.lang.Throwable -> L73
            goto L6f
        L5f:
            com.bytedance.android.anniex.model.AnnieXLynxModel$ComparableByteArray r0 = r5.LJIIIIZZ     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L6c
            byte[] r0 = r0.LIZ     // Catch: java.lang.Throwable -> L73
            int r0 = r0.length     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L6c
            r4.LIZJ(r5, r1)     // Catch: java.lang.Throwable -> L73
            goto L6f
        L6c:
            r4.LJ(r5, r1)     // Catch: java.lang.Throwable -> L73
        L6f:
            com.lynx.tasm.base.TraceEvent.endSection(r3)
            return
        L73:
            r0 = move-exception
            com.lynx.tasm.base.TraceEvent.endSection(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.engine.AnnieXLynxEngine.LIZIZ(com.bytedance.android.anniex.model.AnnieXLynxModel, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }

    public final void LIZJ(AnnieXLynxModel annieXLynxModel, LynxLoadMode lynxLoadMode) {
        AnnieXLynxModel.ComparableByteArray comparableByteArray = annieXLynxModel.LJIIIIZZ;
        if (comparableByteArray != null && comparableByteArray.LIZ.length != 0) {
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJIIJ(sessionId);
            MonitorManager.LJJIIJZLJL(annieXLynxModel.getSessionId());
            MonitorManager.LJIJJLI(annieXLynxModel.getSessionId());
            String sessionId2 = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJIL(sessionId2, null, "custom", 0L, 0.0d);
            LJI(annieXLynxModel.getUrl());
            this.LJIIIZ.LJIJJLI("custom", true);
            if (!annieXLynxModel.LJIIJ) {
                LIZ(annieXLynxModel, "custom", null);
            }
            LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
            builder.setUrl(annieXLynxModel.getUrl());
            builder.setBinaryData(annieXLynxModel.LJIIIIZZ.LIZ);
            builder.setInitialData(annieXLynxModel.getTemplateData());
            builder.setLoadMode(lynxLoadMode);
            builder.addLoadOption(LynxLoadOption.RECYCLE_TEMPLATE_BUNDLE);
            if (!this.LJFF) {
                builder.addLoadOption(LynxLoadOption.PROCESS_LAYOUT_WITHOUT_UI_FLUSH);
            }
            LynxLoadMeta loadMeta = builder.build();
            UrlUsageTracker.LJ(C789580UrR.LIZ(), annieXLynxModel.getUrl(), Integer.valueOf(annieXLynxModel.LJIIIIZZ.LIZ.length));
            MonitorManager.LJJI(annieXLynxModel.getSessionId());
            Intrinsics.checkNotNullExpressionValue(loadMeta, "loadMeta");
            loadTemplate(loadMeta);
            MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
        }
    }

    public final void LJ(AnnieXLynxModel annieXLynxModel, LynxLoadMode lynxLoadMode) throws Throwable {
        Integer intOrNull;
        TraceEvent.beginSection("AnnieXLynxEngine:loadTemplateWithUrl");
        try {
            MonitorManager monitorManager = MonitorManager.LIZ;
            String sessionId = annieXLynxModel.getSessionId();
            monitorManager.getClass();
            MonitorManager.LJJIIJ(sessionId);
            boolean booleanQueryParameter = annieXLynxModel.getOriginalUri().getBooleanQueryParameter("enable_lynx_predecode", false);
            try {
                ALambdaS254S0300000_31 aLambdaS254S0300000_31 = new ALambdaS254S0300000_31(annieXLynxModel, this, lynxLoadMode, 1);
                Integer intOrNull2 = null;
                if (booleanQueryParameter) {
                    TraceEvent.enableTrace();
                    ForestLoader forestLoader = ForestLoader.INSTANCE;
                    String string = annieXLynxModel.getOriginalUri().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "annieXLynxModel.originalUri.toString()");
                    Scene scene = Scene.LYNX_TEMPLATE;
                    String sessionId2 = annieXLynxModel.getSessionId();
                    TaskConfig taskConfig = new TaskConfig("");
                    String queryParameter = annieXLynxModel.getOriginalUri().getQueryParameter("dynamic");
                    if (queryParameter != null) {
                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
                    } else {
                        intOrNull = null;
                    }
                    taskConfig.setDynamic(intOrNull);
                    ForestLoader.LIZJ(forestLoader, string, null, scene, sessionId2, taskConfig, new C1528520pln(null, 3), null, aLambdaS254S0300000_31, 325);
                } else {
                    ForestLoader forestLoader2 = ForestLoader.INSTANCE;
                    String string2 = annieXLynxModel.getOriginalUri().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "annieXLynxModel.originalUri.toString()");
                    Scene scene2 = Scene.LYNX_TEMPLATE;
                    String sessionId3 = annieXLynxModel.getSessionId();
                    TaskConfig taskConfig2 = new TaskConfig("");
                    String queryParameter2 = annieXLynxModel.getOriginalUri().getQueryParameter("dynamic");
                    if (queryParameter2 != null) {
                        intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2);
                    }
                    taskConfig2.setDynamic(intOrNull2);
                    ForestLoader.loadAsync$default(forestLoader2, null, string2, null, scene2, sessionId3, taskConfig2, false, null, aLambdaS254S0300000_31, 197, null);
                }
                TraceEvent.endSection("AnnieXLynxEngine:loadTemplateWithUrl");
            } catch (Throwable th) {
                th = th;
                TraceEvent.endSection("AnnieXLynxEngine:loadTemplateWithUrl");
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void LJFF(String str, String str2, final String str3) {
        TraceEvent.beginSection("AnnieXLynxEngine:onLoadFail");
        try {
            final C1539550q3a c1539550q3a = this.LJIIIZ;
            c1539550q3a.getClass();
            c1539550q3a.LJIL(new Runnable() { // from class: com.bytedance.android.anniex.engine.AnnieXDefaultLynxEngineClient$onEngineLoadFailed$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HybridMonitorExecutor.INSTANCE.runOnUiThread(new ALambdaS207S1100000_31(c1539550q3a, str3, 0));
                }
            });
            HybridLogger.INSTANCE.e("XResourceLoader", str3, null, null);
            MonitorManager monitorManager = MonitorManager.LIZ;
            AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.RL;
            monitorManager.getClass();
            MonitorManager.LJIILLIIL(str, errStage, str2, str3, null);
        } finally {
            TraceEvent.endSection("AnnieXLynxEngine:onLoadFail");
        }
    }

    public final void LIZ(AnnieXLynxModel annieXLynxModel, String str, ForestResourceInfo forestResourceInfo) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("res_from", str);
        if (forestResourceInfo != null) {
            linkedHashMap.put("geckoId", String.valueOf(forestResourceInfo.getVersion()));
            linkedHashMap.put("geckoChannel", forestResourceInfo.getChannel());
        }
        TemplateData globalProps = annieXLynxModel.getGlobalProps();
        if (globalProps != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                globalProps.put((String) entry.getKey(), entry.getValue());
            }
            Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(this.LIZ);
            if (pageGlobalPropsByActivity != null) {
                for (Map.Entry<String, Object> entry2 : pageGlobalPropsByActivity.entrySet()) {
                    globalProps.put(entry2.getKey(), entry2.getValue());
                }
            }
            globalProps.put("isColdStart", Boolean.valueOf(this.LJIIJ));
            Boolean bool = Boolean.FALSE;
            globalProps.put("isPreCreate", bool);
            globalProps.put("isAsyncLayout", bool);
            globalProps.put("isFromEngine", Boolean.TRUE);
            globalProps.markConcurrent();
            TraceEvent.beginSection("LynxView:updateGlobalProps");
            try {
                ILynxEngine iLynxEngine = this.LIZIZ;
                LynxUpdateMeta.Builder builder = new LynxUpdateMeta.Builder();
                builder.setUpdatedGlobalProps(globalProps);
                iLynxEngine.updateMetaData(builder.build());
            } finally {
                TraceEvent.endSection("LynxView:updateGlobalProps");
            }
        }
    }

    public final void LIZLLL(AnnieXLynxModel annieXLynxModel, TemplateBundle templateBundle, LynxLoadMode lynxLoadMode) {
        MonitorManager monitorManager = MonitorManager.LIZ;
        String sessionId = annieXLynxModel.getSessionId();
        monitorManager.getClass();
        MonitorManager.LJJIIJ(sessionId);
        MonitorManager.LJJIIJZLJL(annieXLynxModel.getSessionId());
        MonitorManager.LJIJJLI(annieXLynxModel.getSessionId());
        this.LJIIIZ.LJIJJLI("externalTemplateBundle", true);
        String sessionId2 = annieXLynxModel.getSessionId();
        monitorManager.getClass();
        MonitorManager.LJIL(sessionId2, null, "externalTemplateBundle", 0L, 0.0d);
        LJI(annieXLynxModel.getUrl());
        if (!annieXLynxModel.LJIIJ) {
            LIZ(annieXLynxModel, "externalTemplateBundle", null);
        }
        LynxLoadMeta.Builder builder = new LynxLoadMeta.Builder();
        builder.setUrl(annieXLynxModel.getUrl());
        builder.setInitialData(annieXLynxModel.getTemplateData());
        builder.setTemplateBundle(templateBundle);
        builder.setLoadMode(lynxLoadMode);
        builder.addLoadOption(LynxLoadOption.RECYCLE_TEMPLATE_BUNDLE);
        if (!this.LJFF) {
            builder.addLoadOption(LynxLoadOption.PROCESS_LAYOUT_WITHOUT_UI_FLUSH);
        }
        LynxLoadMeta loadMeta = builder.build();
        UrlUsageTracker.LJ(C789580UrR.LIZ(), annieXLynxModel.getUrl(), Integer.valueOf(templateBundle.getTemplateSize()));
        MonitorManager.LJJI(annieXLynxModel.getSessionId());
        Intrinsics.checkNotNullExpressionValue(loadMeta, "loadMeta");
        loadTemplate(loadMeta);
        MonitorManager.LJJIFFI(annieXLynxModel.getSessionId());
    }

    public AnnieXLynxEngine(String bid, MutableContextWrapper contextWrapper, LynxEngineBuilder builder, String sessionId) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(contextWrapper, "contextWrapper");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.LIZ = contextWrapper;
        this.LJI = System.currentTimeMillis();
        this.LJII = 5;
        this.LJIIIIZZ = 15000L;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 33));
        ILynxEngine iLynxEngineBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(iLynxEngineBuild, "builder.build()");
        this.LIZIZ = iLynxEngineBuild;
        C1539550q3a c1539550q3a = new C1539550q3a(bid, sessionId);
        this.LJIIIZ = c1539550q3a;
        c1539550q3a.h = true;
        Intrinsics.checkNotNull(iLynxEngineBuild, "null cannot be cast to non-null type com.lynx.tasm.LynxTemplateRender");
        ((LynxTemplateRender) iLynxEngineBuild).addLynxViewClient(c1539550q3a);
    }
}
