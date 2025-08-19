package com.bytedance.android.bst.impl;

import X.C0UWZ;
import X.C1257660iiv;
import X.C1F29;
import X.C1F2A;
import X.C1F2B;
import X.C1F2C;
import X.C1F2E;
import X.C1F2J;
import X.C1F2X;
import X.C2016407oN;
import X.C2304101F0r;
import X.C2304421F1x;
import X.C2304431F1y;
import X.C2304671F2w;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.BstBindItem;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.ab.IBstAbPageControl;
import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.android.bst.api.config.PageConfig;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.api.inner.IBstMonitorService;
import com.bytedance.android.bst.api.lynx.JsBridgeExposureData;
import com.bytedance.android.bst.api.lynx.LynxInjectData;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager;
import com.bytedance.android.bst.impl.click.BSTClickManager;
import com.bytedance.android.bst.impl.click.ClickCatchTask;
import com.bytedance.android.bst.impl.config.ConfigManagerProvider;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.filter.PageConfigManager;
import com.bytedance.android.bst.impl.lynx.LynxNodeManager;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.PipelineManager;
import com.bytedance.android.bst.impl.utils.UtilsKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.bst.IBstInnerService;
import com.bytedance.android.btm.api.claymore.ClaymoreServiceLoaderKt;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS166S0400000_50;
import kotlin.jvm.internal.ALambdaS187S1100000_11;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS81S2100000_47;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BstServiceImpl implements C1F2E {
    public static final C1F2J Companion = new Object() { // from class: X.1F2J
    };
    public final BSTClickManager clickManager;
    public volatile boolean hasInit;
    public final LynxNodeManager lynxNodeManager;
    public final BSTNodeCreatorManager nodeManager;
    public final PageConfigManager pageConfigManager;
    public final PipelineManager pipelineManager;

    public void updateSettings(String str) {
    }

    public final boolean getHasInit() {
        return this.hasInit;
    }

    @Override // X.C1F2E
    public void initOptBySpi() {
        initInternal();
    }

    private final boolean isEnable() {
        return SettingsManager.LJI();
    }

    @Override // X.C1F2E
    public C1F29 getClickCatchGlue() {
        return this.clickManager.LIZ;
    }

    @Override // X.C1F2E
    public void updateSettings() {
        SettingsManager.LJIIJJI();
    }

    private final synchronized boolean initInternal() {
        boolean z;
        if (!this.hasInit) {
            this.hasInit = initImpl();
            z = this.hasInit;
        } else {
            z = true;
        }
        return z;
    }

    public BstServiceImpl() {
        PipelineManager pipelineManager = new PipelineManager();
        this.pipelineManager = pipelineManager;
        this.lynxNodeManager = new LynxNodeManager();
        this.nodeManager = new BSTNodeCreatorManager(pipelineManager);
        this.clickManager = new BSTClickManager(pipelineManager);
        this.pageConfigManager = new PageConfigManager(pipelineManager);
    }

    private final boolean initImpl() {
        SettingsManager.LJ();
        if (!isEnable()) {
            ExtKt.LIZJ("BstServiceImpl", AFLambdaS348S0000000_50.get$arr$(20));
            return false;
        }
        IBstInnerService iBstInnerService = (IBstInnerService) ClaymoreServiceLoaderKt.load(IBstInnerService.class);
        if (iBstInnerService != null) {
            iBstInnerService.init();
        }
        int iLJII = SettingsManager.LIZJ.LJII();
        if (iLJII != 0) {
            this.pageConfigManager.LIZIZ();
        }
        this.pipelineManager.LJI();
        this.nodeManager.LIZLLL();
        BSTClickManager bSTClickManager = this.clickManager;
        C1F29 c1f29 = bSTClickManager.LIZ;
        c1f29.getClass();
        c1f29.LIZ = C2304421F1x.LIZ().LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useLancetHook: ");
        sb.append(c1f29.LIZ);
        ExtKt.bstLog("ClickCatchGlue", StringBuilderCache.release(sb));
        bSTClickManager.LIZIZ.LIZ(new C2304671F2w() { // from class: com.bytedance.android.bst.impl.click.BSTClickManager$init$1
            @Override // X.C2304671F2w
            public final void LIZ(final Pipeline pipeline) {
                pipeline.LIZ(new C1F2X() { // from class: com.bytedance.android.bst.impl.click.BSTClickManager$init$1$onPipelineCreate$1
                    @Override // X.C1F2X
                    public final void LJI(C1F2C c1f2c) {
                        View rootView;
                        View view = pipeline.LIZIZ;
                        if (view != null) {
                            rootView = view.getRootView();
                        } else {
                            rootView = null;
                        }
                        ExtKt.LIZ("root view should not be null", new ALambdaS881S0100000_50(rootView, 20));
                        if (rootView != null) {
                            TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
                            rootView.setTag(R.id.cb3, Boolean.TRUE);
                        }
                        if (c1f2c.LIZ) {
                            View view2 = c1f2c.LJI;
                            String str = c1f2c.LJFF;
                            TransmitHandler transmitHandler2 = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
                            view2.setTag(R.id.cb2, str);
                        }
                    }
                });
            }
        });
        this.lynxNodeManager.LIZIZ();
        if (iLJII == 0) {
            this.pageConfigManager.LIZIZ();
        }
        IBstMonitorService iBstMonitorService = (IBstMonitorService) ClaymoreServiceLoaderKt.load(IBstMonitorService.class);
        if (iBstMonitorService != null) {
            iBstMonitorService.init();
        }
        final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 15);
        TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
        BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new Runnable() { // from class: X.0lD7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS881S0100000_50.invoke();
            }
        }, false, 2, null);
        return true;
    }

    public final void setHasInit(boolean z) {
        this.hasInit = z;
    }

    @Override // X.C1F2E
    public void init(C1257660iiv c1257660iiv) {
        C2304421F1x.LIZ = c1257660iiv;
        initInternal();
    }

    @Override // X.C1F2E
    public LynxInjectData createLynxInjectRawData(Object obj) {
        this.lynxNodeManager.getClass();
        return LynxNodeManager.LIZ(obj);
    }

    public void addABConfig(final String str) {
        Lazy lazy = SettingsManager.LIZ;
        C2304431F1y c2304431F1y = new C2304431F1y() { // from class: X.1F1u
            @Override // X.C2304431F1y
            public final void LIZ() {
                Object objCreateFailure;
                SettingsManager.LJFF.remove(this);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("----addABConfig----");
                sb.append(str);
                ExtKt.bstLog("BstServiceImpl", StringBuilderCache.release(sb));
                try {
                    objCreateFailure = (C2304131F0u) ((Gson) SettingsManager.LJI.getValue()).fromJson(str, C2304131F0u.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bst.im.con1.SettingsManager", "mergeBusinessConfig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                C2304131F0u c2304131F0u = (C2304131F0u) objCreateFailure;
                if (c2304131F0u != null) {
                    C2304411F1w c2304411F1wLIZ = SettingsManager.LIZ(c2304131F0u);
                    SettingsManager.LJ.LIZJ().removeAll(CollectionsKt___CollectionsKt.toSet(c2304411F1wLIZ.LIZJ()));
                    SettingsManager.LJ.LIZJ().addAll(CollectionsKt___CollectionsKt.toSet(c2304411F1wLIZ.LIZJ()));
                    SettingsManager.LJ.LIZIZ().removeAll(CollectionsKt___CollectionsKt.toSet(c2304411F1wLIZ.LIZIZ()));
                    SettingsManager.LJ.LIZIZ().addAll(CollectionsKt___CollectionsKt.toSet(c2304411F1wLIZ.LIZIZ()));
                }
            }
        };
        if (!SettingsManager.LIZIZ) {
            SettingsManager.LJFF.add(c2304431F1y);
        } else {
            c2304431F1y.LIZ();
        }
    }

    public void excludeCoverView(View... viewArr) {
        if (isEnable() && initInternal()) {
            com.bytedance.android.bst.impl.ext.ExtKt.LJ(new ALambdaS575S0200000_50(this, viewArr, 4));
        }
    }

    @Override // X.C1F2E
    public void forbidBubble(View view) {
        if (isEnable() && SettingsManager.LJII() && initInternal()) {
            com.bytedance.android.bst.impl.ext.ExtKt.LJ(new ALambdaS575S0200000_50(this, view, 5));
        }
    }

    @Override // X.C1F2E
    public void initOpt(IBstConfigProvider iBstConfigProvider) {
        ConfigManagerProvider configManagerProvider = ConfigManagerProvider.LIZLLL;
        configManagerProvider.getClass();
        ConfigManagerProvider.LIZJ.setValue(configManagerProvider, ConfigManagerProvider.LIZ[0], iBstConfigProvider);
        initInternal();
    }

    @Override // X.C1F2E
    public String getBstTag(String str) {
        Object objLoad = ClaymoreServiceLoaderKt.load(IBstAbPageControl.class);
        if (objLoad == null) {
            Intrinsics.throwNpe();
        }
        if (((IBstAbPageControl) objLoad).isBstBindEnable(str) && isEnable()) {
            return SettingsManager.LIZLLL.LIZLLL();
        }
        return null;
    }

    @Override // X.C1F2E
    public void autoShowTrack(BstItem bstItem) {
        String str;
        if (isEnable() && initInternal()) {
            String str2 = bstItem.LJ;
            if (str2 != null && str2.length() != 0) {
                str = bstItem.LJ;
                if (str == null) {
                    Intrinsics.throwNpe();
                }
            } else {
                str = "shopping";
            }
            com.bytedance.android.bst.impl.ext.ExtKt.LJ(new ALambdaS166S0400000_50(this, bstItem, new C1F2A(str), new C1F2B(bstItem.LIZIZ, CollectionsKt__CollectionsKt.mutableListOf(EventType.INSTANCE.getCLICK()), null, bstItem.LJI, null, bstItem.LIZIZ(), bstItem.LIZ(), 40), 1));
            return;
        }
        bstItem.LIZIZ().report(bstItem.LIZ(), new LinkedHashMap());
    }

    @Override // X.C1F2E
    public void clickTrack(BstItem bstItem) {
        if (isEnable() && initInternal()) {
            if (SettingsManager.LIZJ.LJIIJ()) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                String strLIZJ = bstItem.LIZJ();
                PageFinder pageFinderVia = PageFinder.via(bstItem.LJIIIIZZ);
                Intrinsics.checkExpressionValueIsNotNull(pageFinderVia, "PageFinder.via(item.view)");
                Object obj = btmSDK.createReportParams(strLIZJ, pageFinderVia).get("btm");
                if (obj != null && (obj instanceof String)) {
                    String str = (String) obj;
                    boolean zLJFF = SettingsManager.LJFF(str);
                    boolean zLJIIIIZZ = SettingsManager.LJIIIIZZ(str);
                    ExtKt.LIZJ("BstServiceImpl", new ALambdaS873S0100000_42(bstItem, 0));
                    if (zLJIIIIZZ) {
                        bstItem.LIZIZ().report(bstItem.LIZ(), new LinkedHashMap());
                    }
                    if (zLJFF) {
                        com.bytedance.android.bst.impl.ext.ExtKt.LJ(new ALambdaS575S0200000_50(this, bstItem, 2));
                        return;
                    }
                    return;
                }
                return;
            }
            com.bytedance.android.bst.impl.ext.ExtKt.LJ(new ALambdaS575S0200000_50(this, bstItem, 3));
            return;
        }
        bstItem.LIZIZ().report(bstItem.LIZ(), new LinkedHashMap());
    }

    @Override // X.C1F2E
    public void configPage(Activity activity, PageConfig pageConfig) {
        if (isEnable() && initInternal()) {
            this.pageConfigManager.LIZJ(activity, pageConfig);
        }
    }

    @Override // X.C1F2E
    public void trackClick(BtmItemBuilder btmItemBuilder, BaseBstModel baseBstModel) {
        if (isEnable() && SettingsManager.LJII() && initInternal()) {
            com.bytedance.android.bst.impl.ext.ExtKt.LJ(new ALambdaS323S0300000_50(this, btmItemBuilder, baseBstModel, 0));
        }
    }

    @Override // X.C1F2E
    public void clearViewStatusCache(View view, int i) {
        if ((i >>> 24) >= 2) {
            if (i != -1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--clearViewStatusCache--\n view:");
                sb.append(com.bytedance.android.bst.impl.ext.ExtKt.LIZIZ(view));
                sb.append(" businessTag:");
                sb.append(view.getResources().getResourceEntryName(i));
                ExtKt.bstLog("BstServiceImpl", StringBuilderCache.release(sb));
                if (!initInternal()) {
                    return;
                }
                this.pipelineManager.LIZIZ(view, i);
                return;
            }
            "The key must can not be empty business tag".toString();
            throw new IllegalArgumentException("The key must can not be empty business tag");
        }
        "The key must be an application-specific resource id.".toString();
        throw new IllegalArgumentException("The key must be an application-specific resource id.");
    }

    public void updatePageConfig(Activity activity, Function1<? super PageConfig, Unit> function1) {
        Object objCreateFailure;
        if (isEnable() && initInternal()) {
            PageConfigManager pageConfigManager = this.pageConfigManager;
            pageConfigManager.getClass();
            if (!activity.isFinishing()) {
                PageConfig pageConfigLIZ = pageConfigManager.LIZ(activity);
                try {
                    Gson gson = pageConfigManager.LIZIZ;
                    objCreateFailure = (PageConfig) gson.fromJson(gson.toJson(pageConfigLIZ), PageConfig.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bst.im.fi.PageConfigManager", "updatePageConfig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                PageConfig pageConfig = (PageConfig) objCreateFailure;
                if (pageConfig != null) {
                    pageConfigLIZ = pageConfig;
                }
                function1.invoke(pageConfigLIZ);
                pageConfigManager.LIZJ(activity, pageConfigLIZ);
            }
        }
    }

    @Override // X.C1F2E
    public void sendBstExposureByJsBridge(View view, JsBridgeExposureData jsBridgeExposureData) throws JSONException {
        LynxNodeManager lynxNodeManager = this.lynxNodeManager;
        lynxNodeManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive invoke sendId:");
        sb.append(jsBridgeExposureData.getUniqueId());
        sb.append(" ids: ");
        sb.append(jsBridgeExposureData);
        sb.append(' ');
        ExtKt.LIZIZ("LynxNodeManager", "sendBstExposureByJsBridge", StringBuilderCache.release(sb));
        Activity activity = ExtKt.getActivity(view);
        if (activity == null) {
            ExtKt.LIZIZ("LynxNodeManager", "sendBstExposureByJsBridge", "activity is null");
        }
        List list = (List) ((LinkedHashMap) lynxNodeManager.LIZIZ).get(activity);
        Object obj = null;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C0UWZ c0uwz = (C0UWZ) next;
                if (c0uwz.LIZ == jsBridgeExposureData.getUniqueId() && Intrinsics.areEqual(c0uwz.LIZIZ, jsBridgeExposureData.getCardId())) {
                    obj = next;
                    break;
                }
            }
        }
        if (obj == null) {
            ExtKt.LIZIZ("LynxNodeManager", "sendBstExposureByJsBridge", "old node is null");
            String btm = jsBridgeExposureData.getBtm();
            String cardId = jsBridgeExposureData.getCardId();
            C0UWZ c0uwz2 = new C0UWZ(jsBridgeExposureData.getUniqueId(), cardId, btm, jsBridgeExposureData.getBiz(), jsBridgeExposureData.getModel());
            List list2 = (List) ((LinkedHashMap) lynxNodeManager.LIZIZ).get(activity);
            if (list2 != null) {
                list2.add(c0uwz2);
            }
            JSONObject data = jsBridgeExposureData.getData();
            Object obj2 = UtilsKt.LIZ;
            data.put("bst_first_show", 1);
            String btm2 = jsBridgeExposureData.getBtm();
            String eventName = jsBridgeExposureData.getEventName();
            JSONObject data2 = jsBridgeExposureData.getData();
            lynxNodeManager.LIZ.getClass();
            AppLogEmitter.LIZ(btm2, eventName, data2);
            return;
        }
        ExtKt.LIZIZ("LynxNodeManager", "sendBstExposureByJsBridge", "old node exits");
        JSONObject data3 = jsBridgeExposureData.getData();
        Object obj3 = UtilsKt.LIZ;
        data3.put("bst_first_show", 0);
        if (!jsBridgeExposureData.getExposureRepeatedly()) {
            return;
        }
        String btm3 = jsBridgeExposureData.getBtm();
        String eventName2 = jsBridgeExposureData.getEventName();
        JSONObject data4 = jsBridgeExposureData.getData();
        lynxNodeManager.LIZ.getClass();
        AppLogEmitter.LIZ(btm3, eventName2, data4);
    }

    @Override // X.C1F2E
    public void bindView(final View view, final String str, final BaseBstModel baseBstModel, BstBindItem bstBindItem, final Object obj) {
        if (isEnable() && SettingsManager.LJII() && initInternal()) {
            ExtKt.LIZJ("BstServiceImpl", new ALambdaS187S1100000_11(str, view, 1));
            final C1F2B c1f2b = new C1F2B(bstBindItem.LIZJ, bstBindItem.LJI, bstBindItem.LIZLLL, bstBindItem.LJFF, bstBindItem.LJ, null, null, 192);
            com.bytedance.android.bst.impl.ext.ExtKt.LJ(new Function0<Unit>() { // from class: com.bytedance.android.bst.impl.BstServiceImpl.bindView.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    BstServiceImpl.this.nodeManager.LIZ(view, str, baseBstModel, c1f2b, obj);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.C1F2E
    public void sendEvent(final View view, final String str, final Map<String, ? extends Object> map, final boolean z, String str2, BaseBstModel baseBstModel) {
        if (isEnable() && SettingsManager.LJII() && initInternal()) {
            ExtKt.LIZJ("BstServiceImpl", new ALambdaS81S2100000_47(str2, str, view, 0));
            com.bytedance.android.bst.impl.ext.ExtKt.LJ(new Function0<Unit>() { // from class: com.bytedance.android.bst.impl.BstServiceImpl.sendEvent.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (Intrinsics.areEqual(str, EventType.INSTANCE.getCLICK())) {
                        BstServiceImpl.this.clickManager.LIZ(new ClickCatchTask(view, true, new C2016407oN(map, z)));
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
