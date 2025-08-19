package X;

import android.app.Activity;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.app.miniapp.anniex.renderer.AnnieRenderViewLifeCycle;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.bdp.appbase.service.protocol.ui.TitleBarService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.ies.bullet.ui.common.utils.ScreenInfo;
import com.bytedance.ies.bullet.ui.common.utils.ViewUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.RouteData;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.page.AppbrandViewWindowBase;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.view.BaseAnniePageView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0J3p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490060J3p extends BaseAnniePageView {
    public final BdpAppContext a;
    public final PageRouteParams b;
    public final AnnieXLynxModel c;
    public final int d;
    public AppbrandSinglePage e;
    public final C2059207vH f;
    public final AnnieXLynxView g;
    public final MutableContextWrapper h;
    public boolean i;
    public final AnnieRenderViewLifeCycle j;
    public final RenderType k;
    public final AbsentValue<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1612m;
    public boolean n;
    public final String o;
    public final boolean p;
    public final AtomicBoolean q;

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final boolean enableFullScreenSlide() {
        return true;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final boolean interceptHideKeyBoard(ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final boolean onBackPressed() {
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final void onKeyBoardHide() {
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final void onKeyBoardShow(int i) {
    }

    public final AnnieXLynxView getAnnieView() {
        return this.g;
    }

    public final AbsentValue<Boolean> getMRuntimeReady() {
        return this.l;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public AppbrandSinglePage getPage() {
        return this.e;
    }

    public final PageRouteParams getParams() {
        return this.b;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public RenderType getRenderType() {
        return this.k;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public int getRenderViewId() {
        return this.d;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public PageRouteParams getRouteParams() {
        return this.b;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public int getRenderHeight() {
        return getMeasuredHeight();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public int getRenderWidth() {
        return getMeasuredWidth();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public String getRouteId() {
        return this.b.routeId;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final View targetRenderView() {
        return getAnnieView();
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public List<View> getShotViews() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.g);
        return arrayList;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final boolean isPageDomReady() {
        if (this.f.LIZ > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final void setupRouter() {
        if (!this.q.compareAndSet(false, true)) {
            return;
        }
        sendOnAppRoute(this.b.routeType.name);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h.setBaseContext(this.a.getApplicationContext());
        this.i = false;
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetachedFromWindow AnnieRenderView(");
            sb.append(getRenderViewId());
            sb.append(") unbound activity");
            logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final void onViewPause() {
        super.onViewPause();
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnnieRenderView(");
            sb.append(getRenderViewId());
            sb.append(") pause");
            logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
        }
        this.g.onHide();
        ((PageTimeline) this.a.getService(PageTimeline.class)).pagePause(getRouteId());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = DebugUtil.DEBUG;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttachedToWindow: ");
            sb.append(this.i);
            sb.append(' ');
            sb.append(this.h.getBaseContext());
            logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
        }
        FragmentActivity activity = ((MiniAppViewService) this.a.getService(MiniAppViewService.class)).getMiniAppView().getViewWindowRoot().getActivity();
        if (activity != null && !Intrinsics.areEqual(activity, this.h.getBaseContext())) {
            LIZ(activity);
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("AnnieRenderView(");
                sb2.append(getRenderViewId());
                sb2.append(") bound new activity(");
                sb2.append(activity);
                sb2.append(')');
                logInfo("AnniePageRenderView", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final void onDestroy() {
        boolean z;
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieRenderView(");
        sb.append(getRenderViewId());
        sb.append(") destroy");
        logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
        PageTimeline pageTimeline = (PageTimeline) this.a.getService(PageTimeline.class);
        String routeId = getRouteId();
        if (getMiniAppContainer() != null) {
            z = true;
        } else {
            z = false;
        }
        pageTimeline.pageDestroy(routeId, null, z);
        this.g.destroy();
        ((AnnieContainerContextService) this.a.getService(AnnieContainerContextService.class)).unregisterRenderView(this);
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final void onViewResume() throws JSONException {
        super.onViewResume();
        boolean z = DebugUtil.DEBUG;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AnnieRenderView(");
            sb.append(getRenderViewId());
            sb.append(") resume");
            logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
        }
        this.g.onShow();
        ViewUtil viewUtil = ViewUtil.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ScreenInfo screenInfo = viewUtil.getScreenInfo(context);
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onViewResume: ");
            sb2.append(screenInfo);
            logInfo("AnniePageRenderView", StringBuilderCache.release(sb2));
        }
        if (screenInfo != null) {
            this.g.updateScreenMetrics(screenInfo.LIZ, screenInfo.getHeight());
        }
        ((PageTimeline) this.a.getService(PageTimeline.class)).pageResume(getRouteId());
    }

    @Override // com.tt.miniapp.view.BaseAnniePageView
    public final void tryToLoad() {
        this.n = true;
        if (this.p) {
            if (!this.f1612m) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#startLynxViewLoadTask ");
                sb.append(this.i);
                logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
                if (this.i) {
                    setBeforeWaitAppServiceTs(System.currentTimeMillis());
                    Chain<Throwable> chainWaitStartAppServiceTaskPost = ((JscCoreService) this.a.getService(JscCoreService.class)).waitStartAppServiceTaskPost();
                    BdpTask.Builder builder = new BdpTask.Builder();
                    builder.onMainUrgent();
                    chainWaitStartAppServiceTaskPost.runOnTask(builder);
                    chainWaitStartAppServiceTaskPost.map(new ALambdaS948S0100000_11(this, 73)).start();
                    return;
                }
                return;
            }
            return;
        }
        if (this.f1612m || !this.i) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("load lynx model id:");
        sb2.append(getRenderViewId());
        sb2.append(" sessionId: ");
        sb2.append(this.c.getSessionId());
        logInfo("AnniePageRenderView", StringBuilderCache.release(sb2));
        setLoadStartTimeStamp(System.currentTimeMillis());
        LIZIZ();
        setLoadEndTimeStamp(System.currentTimeMillis());
        this.f1612m = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        float currentPageRatio;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Rect menuButtonBoundingClientRect = ((TitleBarService) this.a.getService(TitleBarService.class)).getMenuButtonBoundingClientRect();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("left", Long.valueOf(menuButtonBoundingClientRect.left));
        linkedHashMap2.put("top", Long.valueOf(menuButtonBoundingClientRect.top));
        linkedHashMap2.put("right", Long.valueOf(menuButtonBoundingClientRect.right));
        linkedHashMap2.put("bottom", Long.valueOf(menuButtonBoundingClientRect.bottom));
        linkedHashMap2.put("width", Long.valueOf(menuButtonBoundingClientRect.width()));
        linkedHashMap2.put("height", Long.valueOf(menuButtonBoundingClientRect.height()));
        linkedHashMap.put("mpCapsule", linkedHashMap2);
        if (((MiniAppStatusService) this.a.getService(MiniAppStatusService.class)).isFloatState()) {
            currentPageRatio = ((MiniAppViewService) this.a.getService(MiniAppViewService.class)).getCurrentPageRatio();
        } else {
            currentPageRatio = 1.0f;
        }
        linkedHashMap.put("mpSystemInfo", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("screenRatio", Float.valueOf(currentPageRatio))));
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("menuRect: ");
            sb.append(linkedHashMap2);
            sb.append(", screenRatio:");
            sb.append(currentPageRatio);
            logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
        }
        Map<Object, Object> map = null;
        if (((Boolean) BdpAnnieConfig.LJI.getValue()).booleanValue()) {
            logInfo("AnniePageRenderView", "updateGlobalProps before Load");
            Context baseContext = this.h.getBaseContext();
            if (!(baseContext instanceof Activity)) {
                baseContext = null;
            }
            Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(baseContext);
            if (pageGlobalPropsByActivity != null) {
                for (Map.Entry<String, Object> entry : pageGlobalPropsByActivity.entrySet()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        this.g.updateGlobalProps(linkedHashMap);
        AnnieXLynxView annieXLynxView = this.g;
        AnnieXLynxModel annieXLynxModel = this.c;
        TemplateData templateDataEmpty = TemplateData.empty();
        templateDataEmpty.markConcurrent();
        TemplateData globalProps = this.c.getGlobalProps();
        if (globalProps != null) {
            map = globalProps.toMap();
        }
        if ((map instanceof Map) && map != null) {
            templateDataEmpty.updateData(map);
        }
        templateDataEmpty.updateData(PrefetchV2.INSTANCE.getPrefetchData(this.c.getOriginalUri()));
        annieXLynxView.load(AnnieXLynxModel.copy$default(annieXLynxModel, null, null, null, templateDataEmpty, null, null, null, null, null, false, false, null, null, false, null, 32759, null), null, this.j);
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final void bindPageLoadingDelegate(AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate) {
        super.bindPageLoadingDelegate(loadingViewDelegate);
        this.j.d = loadingViewDelegate;
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public void setPageRender(AppbrandSinglePage pageRender) {
        Intrinsics.checkNotNullParameter(pageRender, "pageRender");
        this.e = pageRender;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.g.getChildAt(0) == null) {
            return false;
        }
        return this.g.getChildAt(0).canScrollVertically(i);
    }

    public final void LIZ(final Activity activity) {
        this.h.setBaseContext(activity);
        this.i = true;
        if (!((Boolean) BdpAnnieConfig.LJI.getValue()).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0J3q
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    try {
                        try {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Map<String, Object> pageGlobalPropsByActivity = GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(activity);
                            if (pageGlobalPropsByActivity != null) {
                                for (Map.Entry<String, Object> entry : pageGlobalPropsByActivity.entrySet()) {
                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                }
                            }
                            if (!linkedHashMap.isEmpty()) {
                                this.g.updateGlobalProps(linkedHashMap);
                            }
                            if (DebugUtil.DEBUG) {
                                this.logInfo("AnniePageRenderView", "updateGlobalProps " + linkedHashMap);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.ren1.AnniePageRenderView$updateActivityGlobalProps$1", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                            BdpLogger.e("AnniePageRenderView", e);
                        }
                    } finally {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getViewTreeObserver(), this);
                    }
                }
            });
        }
    }

    @Override // com.tt.miniapp.view.BaseAnniePageView, com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ann1.ren1.ann51", "com_bytedance_bdp_app_miniapp_anniex_renderer_AnniePageRenderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView
    public final void sendOnAppRoute(String openType) {
        Intrinsics.checkNotNullParameter(openType, "openType");
        int i = this.d;
        PageRouteParams pageRouteParams = this.b;
        RouteData routeData = new RouteData(i, pageRouteParams.url, openType, RenderType.ANNIE, pageRouteParams.routeId, false, System.currentTimeMillis(), this.c.getSessionId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#sendOnAppRoute isMerge ");
        sb.append(this.p);
        logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
        JscCoreService jscCoreService = (JscCoreService) this.a.getService(JscCoreService.class);
        if (this.p) {
            jscCoreService.sendOnAppRoute(routeData).start();
        } else {
            jscCoreService.sendOnAppRouteForAnniePage(routeData).start();
            ((AnnieContainerContextService) this.a.getService(AnnieContainerContextService.class)).sendOnAppRoute(this, routeData);
        }
    }

    @Override // com.tt.miniapp.view.BaseAnniePageView
    public final void logInfo(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("renderView:");
        sb.append(this.d);
        sb.append(' ');
        BdpLogger.i(tag, StringBuilderCache.release(sb), msg);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C490060J3p(BdpAppContext appContext, PageRouteParams params, AnnieXLynxModel model, C484400IsN debugger, AppbrandViewWindowBase.LoadingViewDelegate loadingViewDelegate, boolean z) {
        long jLongValue;
        super(appContext, debugger, loadingViewDelegate, z);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(debugger, "debugger");
        this.a = appContext;
        this.b = params;
        this.c = model;
        this.d = BaseRenderView.CREATE_ORDER.incrementAndGet();
        this.f = new C2059207vH();
        this.h = new MutableContextWrapper(appContext.getApplicationContext());
        this.j = new AnnieRenderViewLifeCycle(appContext, this, params, loadingViewDelegate, new ALambdaS842S0100000_11(this, 24));
        this.k = RenderType.ANNIE;
        this.l = new AbsentValue<>();
        HashSet hashSet = new HashSet();
        this.p = ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).isLynxMergeRuntime();
        setCreateStartTimestamp(System.currentTimeMillis());
        MiniAppViewService miniAppViewService = (MiniAppViewService) appContext.getService(MiniAppViewService.class);
        Activity bindActivity = miniAppViewService.getBindActivity();
        if (bindActivity != null) {
            logInfo("AnniePageRenderView", "get current Activity");
            LIZ(bindActivity);
        } else {
            miniAppViewService.registerOnBindActivityListener(new MiniAppViewService.ActivityBindListener() { // from class: X.0Ish
                @Override // com.tt.miniapp.page.MiniAppViewService.ActivityBindListener
                public final void onBindActivity(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    C490060J3p c490060J3p = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onActivityCreate listener ");
                    sb.append(this.LIZ.n);
                    c490060J3p.logInfo("AnniePageRenderView", StringBuilderCache.release(sb));
                    this.LIZ.LIZ(activity);
                    C490060J3p c490060J3p2 = this.LIZ;
                    if (c490060J3p2.n) {
                        c490060J3p2.tryToLoad();
                    }
                }
            });
        }
        MutableContextWrapper mutableContextWrapper = this.h;
        ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).registerRenderView(this);
        Long routeStartTime = ((PageTimeline) appContext.getService(PageTimeline.class)).getRouteStartTime(params.routeId);
        if (routeStartTime != null) {
            jLongValue = routeStartTime.longValue();
        } else {
            BdpAppContextLogger log = appContext.getLog();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#getRouteStatTime  (failed: routeId exist) routeId=");
            sb.append(params.routeId);
            log.e("AnniePageRenderView", StringBuilderCache.release(sb));
            jLongValue = 0;
        }
        if (!hashSet.contains("open_time")) {
            try {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Sending event to annie: ");
                sb2.append("open_time");
                sb2.append(", ");
                sb2.append(jLongValue);
                logInfo("AnniePageRenderView", StringBuilderCache.release(sb2));
                hashSet.add("open_time");
                ContainerStandardMonitorWrapper.INSTANCE.collect(model.getSessionId(), "open_time", Long.valueOf(jLongValue));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ann1.ren1.ann51", "senetann", "java/lang/Throwable", ProfileManager.VERSION);
                BdpLogger.e("AnniePageRenderView", th);
            }
        }
        AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, mutableContextWrapper, this.c);
        annieXLynxViewCreateLynxView.LJJIFFI(new C0J40(this.a));
        this.g = annieXLynxViewCreateLynxView;
        if (this.b.getHasAttachRenderView()) {
            this.o = "PageRouteParams has attached";
        }
        this.b.setHasAttachRenderView(true);
        setCreateEndTimestamp(System.currentTimeMillis());
        BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 25));
        if (DebugUtil.DEBUG) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("AnnieRenderView(");
            sb3.append(getRenderViewId());
            sb3.append(") create view using app context");
            logInfo("AnniePageRenderView", StringBuilderCache.release(sb3));
        }
        addView(annieXLynxViewCreateLynxView);
        this.q = new AtomicBoolean(false);
    }
}
