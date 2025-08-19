package com.bytedance.android.anniex.container;

import X.AbstractC1535220pwb;
import X.AbstractC1535330pwm;
import X.C0W8A;
import X.C10MN;
import X.C1154630g2k;
import X.C1226520huh;
import X.C1252650iaq;
import X.C1509930pHo;
import X.C1524020peX;
import X.C1525550ph0;
import X.C1525570ph2;
import X.C1526220pi5;
import X.C1534810pvw;
import X.C1534820pvx;
import X.C1534950pwA;
import X.C1535140pwT;
import X.C1535160pwV;
import X.C1535190pwY;
import X.C1535200pwZ;
import X.C1535260pwf;
import X.C1535440pwx;
import X.C1535500px3;
import X.C1539930q4C;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.ContextThemeWrapper;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.depend.DeviceDepend;
import com.bytedance.android.anniex.base.lifecycle.AnnieXLynxViewClientProxy;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.android.anniex.container.util.AnnieXContainerManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.argus.api.ArgusContainerDelegate;
import com.bytedance.ies.argus.api.params.ArgusContainerCreateType;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContainerContext;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.common.DebugConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.deprecate.fake.ContainerBidParam;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IErrorView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.base.IPreRenderServiceKt;
import com.bytedance.ies.bullet.service.base.api.BaseServiceContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelTransformer;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.SchemaService;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.DebugTagTextView;
import com.bytedance.ies.bullet.ui.common.loader.BulletContainerLoader;
import com.bytedance.ies.bullet.ui.common.utils.ScreenInfo;
import com.bytedance.ies.bullet.ui.common.utils.ViewUtil;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class AnnieXContainer implements IContainer {
    public static final C1535440pwx Companion = new Object() { // from class: X.0pwx
    };
    public String __containerId;
    public final AnnieXLynxViewClientProxy annieXLynxViewClientProxy;
    public final C0W8A annieXWebViewClientProxy;
    public final C1535160pwV builder;
    public BulletContext bulletContext;
    public IKitViewService bulletKitView;
    public C1535140pwT bulletLifecycle;
    public final Bundle bundle;
    public final C1535260pwf containerInstance;
    public final BulletContainerLoader containerLoader;
    public volatile boolean containerVisible;
    public final Context context;
    public final ContextProviderFactory contextProviderFactory;
    public long createViewTime;
    public Integer curHorizontalBreakPoint;
    public Integer curVerticalBreakPoint;
    public String currentBid;
    public String currentSchema;
    public Uri currentUri;
    public final Lazy decorView$delegate;
    public View denyView;
    public final C1535190pwY deprecatedBulletContainer;
    public View errorView;
    public boolean errorViewAdded;
    public String foldStatus;
    public final Map<String, Object> globalProps;
    public boolean isNotRelease;
    public boolean isResuming;
    public boolean isRootViewFirstLayout;
    public boolean isRuntimeReady;
    public volatile boolean isVisibility;
    public boolean isWebViewScrollReachTop;
    public boolean kitViewHasBinded;
    public final C1535200pwZ lifecycleDispatcher;
    public boolean loadSuccess;
    public View loadingView;
    public View lynxWithScrollView;
    public final Lazy mainHandler$delegate;
    public View noticeView;
    public final Function1<Boolean, Unit> onSoftInputChangeListener;
    public int orientation;
    public Drawable originBackground;
    public Integer padAdapterHeight;
    public Integer padAdapterWidth;
    public ViewGroup parentViewGroup;
    public final List<IEvent> pendingEvent;
    public View rootView;
    public View.OnLayoutChangeListener rootViewLayoutListener;
    public Map<String, ? extends Object> screenProps;
    public final BaseServiceContext serviceContext;
    public ArrayBlockingQueue<Integer> stateBlockingQueue;
    public final Object synchronizedObj;
    public AbstractC1535330pwm uiComponent;
    public int usableHeightPrevious;
    public boolean useCustomBackground;
    public final Lazy windowInsetsCompat$delegate;

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void finish() {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public String getViewType() {
        return "card";
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public abstract /* synthetic */ void onCreate(Bundle bundle);

    public void onWebPageFinish(WebView webView, String str) {
    }

    public void onWebScrollChanged(int i, int i2, int i3, int i4) {
    }

    public void postFirstVisibleEvent() {
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public String getBid() {
        return this.currentBid;
    }

    public final C1535160pwV getBuilder() {
        return this.builder;
    }

    public final BulletContext getBulletContext() {
        return this.bulletContext;
    }

    public final boolean getContainerVisible() {
        return this.containerVisible;
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public ContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public String getCurrentUrl() {
        return this.currentSchema;
    }

    public final View getLynxWithScrollView$anniex_release() {
        return this.lynxWithScrollView;
    }

    public final Function1<Boolean, Unit> getOnSoftInputChangeListener$anniex_release() {
        return this.onSoftInputChangeListener;
    }

    public final View getRootView() {
        return this.rootView;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public Context getSystemContext() {
        return this.context;
    }

    public boolean isVisibility() {
        return this.isVisibility;
    }

    public final BDXContainerModel getAnnieXContainerModel$anniex_release() {
        return getContainerModel();
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public ISchemaData getCurrentSchema() {
        return this.bulletContext.getSchemaData();
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public ISchemaData getSchemaData() {
        return this.bulletContext.getSchemaData();
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public WeakReference<Context> getWeakContext() {
        return new WeakReference<>(this.context);
    }

    private final Handler getMainHandler() {
        return (Handler) this.mainHandler$delegate.getValue();
    }

    private final String getSchemaWithBundle() {
        String string = this.bundle.getString("annie_x_inner_bundle_schema");
        if (string == null) {
            return "unknown";
        }
        return string;
    }

    private final String getSessionIdWithBundle() {
        String string = this.bundle.getString("__x_session_id");
        if (string == null) {
            return "unknown";
        }
        return string;
    }

    private final boolean supportScreenProps() {
        if (!(this instanceof C1535500px3) && !(this instanceof C1539930q4C)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public boolean canGoBack() {
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null) {
            return iKitViewService.onBackPressed();
        }
        return false;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public String getContainerId() {
        String str = this.__containerId;
        if (str == null) {
            return this.bulletContext.getSessionId();
        }
        return str;
    }

    public final View getDecorView() {
        return (View) this.decorView$delegate.getValue();
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public KitType getKitType() {
        KitType kitType;
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService == null || (kitType = iKitViewService.getKitType()) == null) {
            return KitType.LYNX;
        }
        return kitType;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public View getKitView() {
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null) {
            return iKitViewService.realView();
        }
        return null;
    }

    public final ViewGroup getParentViewGroup() {
        ViewGroup viewGroup = this.parentViewGroup;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parentViewGroup");
        return null;
    }

    public final String getUrl() {
        String str;
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel == null || (str = containerModel.LJI) == null) {
            return "unknown";
        }
        return str;
    }

    public final WindowInsetsCompat getWindowInsetsCompat() {
        return (WindowInsetsCompat) this.windowInsetsCompat$delegate.getValue();
    }

    public void observerKeyboardStatusChange() {
        HybridLogger.INSTANCE.i("AnnieXContainer", "===observerKeyboardStatusChange====", null, null);
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void onAttachToWindow() {
        AbsBulletMonitorCallback monitorCallback = this.bulletContext.getMonitorCallback();
        this.currentUri.getPath();
        monitorCallback.LJJII();
    }

    private final BDXContainerModel getContainerModel() {
        ISchemaModel iSchemaModel = this.bulletContext.getSchemaModelUnion().LIZIZ;
        if (iSchemaModel instanceof BDXContainerModel) {
            return (BDXContainerModel) iSchemaModel;
        }
        return null;
    }

    private final void hideDeny() {
        View view = this.denyView;
        if (view != null) {
            view.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getParentViewGroup(), view);
        }
    }

    private final void hideNotice() {
        View view = this.noticeView;
        if (view != null) {
            view.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(getParentViewGroup(), view);
        }
    }

    private final boolean kitViewCreateOpt() {
        return Intrinsics.areEqual(Uri.parse(getSchemaWithBundle()).getQueryParameter("anniex_kitview_create_opt"), ProfileManager.VERSION);
    }

    private final void transferToTargetState() throws Throwable {
        while (!this.stateBlockingQueue.isEmpty()) {
            Integer statue = this.stateBlockingQueue.take();
            Intrinsics.checkNotNullExpressionValue(statue, "statue");
            changeState(statue.intValue());
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public LaunchMode getBDXLaunchMode() {
        LaunchMode value;
        ISchemaData schemaData = this.bulletContext.getSchemaData();
        if (schemaData == null || (value = new C1534820pvx(schemaData, null).getValue()) == null) {
            return LaunchMode.MODE_UNSPECIFIED;
        }
        return value;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public String getBDXTag() {
        ISchemaData schemaData = this.bulletContext.getSchemaData();
        if (schemaData == null) {
            return null;
        }
        return new StringParam(schemaData, "bdx_tag", null).getValue();
    }

    public final int getNavigationBarHeight() {
        WindowInsetsCompat windowInsetsCompat;
        Insets insets;
        if (!hasSystemNavBar() || (windowInsetsCompat = getWindowInsetsCompat()) == null || (insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars())) == null) {
            return 0;
        }
        return insets.bottom;
    }

    @Deprecated(message = "该方法可能存在底部导航是否显示判断以及高度获取不准的问题，建议使用上面的getNavigationBarHeight()替代")
    public final int getRealNavigationBarHeight() {
        if (!hasSystemNavBar() || getActivity() == null) {
            return 0;
        }
        UIUtils uIUtils = UIUtils.INSTANCE;
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        return uIUtils.LIZLLL(activity);
    }

    public final int getStatusBarHeight() {
        WindowInsetsCompat windowInsetsCompat;
        Insets insets;
        if (!hasStatusBar() || (windowInsetsCompat = getWindowInsetsCompat()) == null || (insets = windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars())) == null) {
            return 0;
        }
        return insets.bottom;
    }

    public final boolean hasStatusBar() {
        WindowInsetsCompat windowInsetsCompat;
        if (getWindowInsetsCompat() == null || (windowInsetsCompat = getWindowInsetsCompat()) == null || !windowInsetsCompat.isVisible(WindowInsetsCompat.Type.statusBars())) {
            return false;
        }
        return true;
    }

    public final boolean hasSystemNavBar() {
        WindowInsetsCompat windowInsetsCompat;
        if (getWindowInsetsCompat() == null || (windowInsetsCompat = getWindowInsetsCompat()) == null || !windowInsetsCompat.isVisible(WindowInsetsCompat.Type.navigationBars())) {
            return false;
        }
        return true;
    }

    public final boolean isKitViewScrollReachTop() {
        if (getKitType() == KitType.WEB) {
            return this.isWebViewScrollReachTop;
        }
        View view = this.lynxWithScrollView;
        if (view != null && view.canScrollVertically(-1)) {
            return false;
        }
        return true;
    }

    public final boolean isPadOrFold() {
        if (!AnnieXRuntime.LIZIZ().LJFF() && !AnnieXRuntime.LIZIZ().LJ()) {
            return false;
        }
        return true;
    }

    public final void observerKitViewLayoutChanged() {
        IKitViewService iKitViewService;
        View viewRealView;
        if (IConditionCallKt.enableAnnieXPadGPContainerMigration() && supportScreenProps() && (iKitViewService = this.bulletKitView) != null && (viewRealView = iKitViewService.realView()) != null) {
            viewRealView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0pwW
                /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
                @Override // android.view.View.OnLayoutChangeListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onLayoutChange(android.view.View r10, int r11, int r12, int r13, int r14, int r15, int r16, int r17, int r18) {
                    /*
                        r9 = this;
                        int r13 = r13 - r11
                        if (r13 <= 0) goto L65
                        int r14 = r14 - r12
                        if (r14 <= 0) goto L65
                        com.bytedance.ies.bullet.core.device.BulletDeviceUtils r3 = com.bytedance.ies.bullet.core.device.BulletDeviceUtils.INSTANCE
                        double r1 = (double) r13
                        com.bytedance.android.anniex.container.AnnieXContainer r0 = r9.a
                        android.content.Context r0 = r0.getContext()
                        r3.getClass()
                        int r5 = com.bytedance.ies.bullet.core.device.BulletDeviceUtils.LJIIIZ(r0, r1)
                        double r1 = (double) r14
                        com.bytedance.android.anniex.container.AnnieXContainer r0 = r9.a
                        android.content.Context r0 = r0.getContext()
                        int r4 = com.bytedance.ies.bullet.core.device.BulletDeviceUtils.LJIIIZ(r0, r1)
                        com.bytedance.android.anniex.container.AnnieXContainer r0 = r9.a
                        java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.screenProps
                        if (r0 == 0) goto L56
                        java.lang.String r3 = "containerWidth"
                        java.lang.Object r1 = r0.get(r3)
                        boolean r0 = r1 instanceof java.lang.Integer
                        r8 = 1
                        r7 = 0
                        if (r0 == 0) goto La1
                        java.lang.Number r1 = (java.lang.Number) r1
                        int r0 = r1.intValue()
                        if (r5 != r0) goto La1
                        r0 = 1
                    L3c:
                        java.lang.String r2 = "containerHeight"
                        if (r0 == 0) goto L66
                        com.bytedance.android.anniex.container.AnnieXContainer r0 = r9.a
                        java.util.Map<java.lang.String, ? extends java.lang.Object> r0 = r0.screenProps
                        if (r0 == 0) goto L66
                        java.lang.Object r1 = r0.get(r2)
                        boolean r0 = r1 instanceof java.lang.Integer
                        if (r0 == 0) goto L66
                        java.lang.Number r1 = (java.lang.Number) r1
                        int r0 = r1.intValue()
                        if (r4 != r0) goto L66
                    L56:
                        com.bytedance.android.anniex.container.AnnieXContainer r0 = r9.a
                        com.bytedance.ies.bullet.service.base.IKitViewService r0 = r0.bulletKitView
                        if (r0 == 0) goto L65
                        android.view.View r0 = r0.realView()
                        if (r0 == 0) goto L65
                        r0.removeOnLayoutChangeListener(r9)
                    L65:
                        return
                    L66:
                        com.bytedance.android.anniex.container.AnnieXContainer r6 = r9.a
                        r0 = 2
                        kotlin.Pair[] r1 = new kotlin.Pair[r0]
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
                        r1[r7] = r0
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
                        r1[r8] = r0
                        java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r1)
                        r6.updateGlobalProps(r0)
                        com.bytedance.android.anniex.container.AnnieXContainer r0 = r9.a
                        java.util.Map<java.lang.String, ? extends java.lang.Object> r1 = r0.screenProps
                        boolean r0 = kotlin.jvm.internal.TypeIntrinsics.isMutableMap(r1)
                        if (r0 == 0) goto L56
                        if (r1 == 0) goto L56
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                        r1.put(r3, r0)
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                        r1.put(r2, r0)
                        goto L56
                    La1:
                        r0 = 0
                        goto L3c
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.ViewOnLayoutChangeListenerC1535170pwW.onLayoutChange(android.view.View, int, int, int, int, int, int, int, int):void");
                }
            });
        }
    }

    private final void addKitView() {
        View viewRealView;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===addKitView: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
            getParentViewGroup().addView(viewRealView);
            this.lifecycleDispatcher.LIZ(this.currentSchema, this);
        }
        sendPendingEvent();
    }

    private final void bindWebOnScrollChangeListener() {
        if (getKitView() != null && (getKitView() instanceof SSWebView)) {
            View kitView = getKitView();
            Intrinsics.checkNotNull(kitView, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
            ((SSWebView) kitView).setWebScrollListener(new SSWebView.WebScrollListener() { // from class: X.0pwn
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
                public final void onScrollChanged(int i, int i2, int i3, int i4) {
                    AnnieXContainer annieXContainer = this.a;
                    boolean z = false;
                    if (i3 <= i2 && i2 < 1) {
                        z = true;
                    }
                    annieXContainer.isWebViewScrollReachTop = z;
                    annieXContainer.onWebScrollChanged(i, i2, i3, i4);
                }
            });
        }
    }

    private final KitType getKitTypeWithSchema() {
        String schemaWithBundle = getSchemaWithBundle();
        if (!StringsKt__StringsKt.contains$default((CharSequence) schemaWithBundle, (CharSequence) "://lynxview", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) schemaWithBundle, (CharSequence) "://webcast_lynxview", false, 2, (Object) null)) {
            if (!StringsKt__StringsKt.contains$default((CharSequence) schemaWithBundle, (CharSequence) "://webview", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) schemaWithBundle, (CharSequence) "://webcast_webview", false, 2, (Object) null)) {
                return KitType.UNKNOWN;
            }
            return KitType.WEB;
        }
        return KitType.LYNX;
    }

    private final long getOpenTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.bundle.getLong("open_time");
        if (j > 0) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openTime:");
            sb.append(j);
            sb.append(", currentTime: ");
            sb.append(jCurrentTimeMillis);
            hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
            return Math.min(j, jCurrentTimeMillis);
        }
        return jCurrentTimeMillis;
    }

    private final void sendPendingEvent() {
        synchronized (this.synchronizedObj) {
            List<IEvent> pendingEvent = this.pendingEvent;
            Intrinsics.checkNotNullExpressionValue(pendingEvent, "pendingEvent");
            for (IEvent iEvent : pendingEvent) {
                IKitViewService iKitViewService = this.bulletKitView;
                if (iKitViewService != null) {
                    iKitViewService.sendEvent(iEvent.getName(), iEvent.getParams());
                }
            }
            this.pendingEvent.clear();
        }
    }

    private final void setBackgroundColor() {
        BDXContainerModel containerModel = getContainerModel();
        Intrinsics.checkNotNull(containerModel);
        Integer value = containerModel.LIZ().getValue();
        if (value != null) {
            getParentViewGroup().setBackgroundColor(value.intValue());
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        if (this.useCustomBackground) {
            getParentViewGroup().setBackground(this.originBackground);
            this.useCustomBackground = false;
        }
    }

    private final void setSecureInfo() {
        this.bulletContext.getMonitorCallback().LJJIIJ("on_container_created_start");
        ArgusContainerDelegate argusContainerDelegate = this.bulletContext.getArgusContainerDelegate();
        if (argusContainerDelegate != null) {
            argusContainerDelegate.LIZIZ(getActivity(), C1524020peX.LIZ(this.bulletContext, ArgusContainerCreateType.Activity));
        }
        this.bulletContext.getMonitorCallback().LJJIIJ("on_container_created_end");
    }

    private final void showDeny() {
        if (this.denyView == null && this.isNotRelease) {
            HybridLogger.INSTANCE.i("AnnieXContainer", "create deny view", null, null);
            AbstractC1535330pwm abstractC1535330pwm = this.uiComponent;
            if (abstractC1535330pwm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiComponent");
                abstractC1535330pwm = null;
            }
            abstractC1535330pwm.getClass();
            this.denyView = null;
        }
        View view = this.denyView;
        if (view != null) {
            getParentViewGroup().addView(view);
            view.setVisibility(0);
        }
    }

    private final void showNotice() {
        if (this.noticeView == null && this.isNotRelease) {
            HybridLogger.INSTANCE.i("AnnieXContainer", "create notice view", null, null);
            AbstractC1535330pwm abstractC1535330pwm = this.uiComponent;
            if (abstractC1535330pwm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiComponent");
                abstractC1535330pwm = null;
            }
            abstractC1535330pwm.getClass();
            this.noticeView = null;
        }
        View view = this.noticeView;
        if (view != null) {
            getParentViewGroup().addView(view);
            view.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public boolean canBackPress() {
        final boolean zAreEqual;
        final String str;
        BooleanParam booleanParamLIZLLL;
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null && (booleanParamLIZLLL = containerModel.LIZLLL()) != null) {
            zAreEqual = Intrinsics.areEqual(booleanParamLIZLLL.getValue(), Boolean.TRUE);
            if (zAreEqual) {
                str = "containerShouldClose";
            }
            sendEvent(new IEvent() { // from class: X.0pwi
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return str;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    if (zAreEqual) {
                        jSONObject.put("type", "systemBack");
                    }
                    return jSONObject;
                }
            });
            return !zAreEqual;
        }
        zAreEqual = false;
        str = "on_key_back";
        sendEvent(new IEvent() { // from class: X.0pwi
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return str;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                if (zAreEqual) {
                    jSONObject.put("type", "systemBack");
                }
                return jSONObject;
            }
        });
        return !zAreEqual;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void close() {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===close: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        if (this.isNotRelease) {
            AbstractC1535330pwm abstractC1535330pwm = this.uiComponent;
            if (abstractC1535330pwm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiComponent");
                abstractC1535330pwm = null;
            }
            abstractC1535330pwm.LIZ();
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void enterBackground() {
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null) {
            iKitViewService.onHide();
        }
        this.bulletContext.getMonitorCallback().LIZIZ().onEnterBackground(Uri.parse(this.currentSchema), this.bulletKitView);
        this.isVisibility = false;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===enterBackground: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
    }

    public final Activity getActivity() {
        Context context = this.context;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if ((context instanceof ContextThemeWrapper) && (((ContextWrapper) context).getBaseContext() instanceof Activity)) {
            Context baseContext = ((ContextWrapper) this.context).getBaseContext();
            Intrinsics.checkNotNull(baseContext, "null cannot be cast to non-null type android.app.Activity");
            return (Activity) baseContext;
        }
        return null;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void goBack() {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===goBack: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null && iKitViewService.onBackPressed()) {
            return;
        }
        close();
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void hideError() {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===hideError: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        View view = this.errorView;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void hideLoading() {
        ILoadingView iLoadingView;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===hideLoading: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        View view = this.loadingView;
        if (view instanceof ILoadingView) {
            if ((view instanceof ILoadingView) && (iLoadingView = (ILoadingView) view) != null) {
                iLoadingView.hide();
                return;
            }
            return;
        }
        if (view == 0) {
            return;
        }
        view.setVisibility(8);
    }

    public void parseSchema() throws InterruptedException {
        ISchemaData schemaData = this.bulletContext.getSchemaData();
        if (schemaData != null) {
            SchemaModelTransformer schemaModelTransformer = SchemaModelTransformer.INSTANCE;
            BulletContext bulletContext = this.bulletContext;
            schemaModelTransformer.getClass();
            SchemaModelTransformer.LIZ(bulletContext, schemaData);
        }
        putState(1);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===parseSchema: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void showLoading() {
        ILoadingView iLoadingView;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===showLoading: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        View view = this.loadingView;
        if (view instanceof ILoadingView) {
            if ((view instanceof ILoadingView) && (iLoadingView = (ILoadingView) view) != null) {
                iLoadingView.show();
                return;
            }
            return;
        }
        if (view == 0) {
            return;
        }
        view.setVisibility(0);
    }

    private final void closeCurrentPageWhenAfterPageOpen() {
        BDXContainerModel containerModel;
        BDXContainerModel containerModel2;
        if (((this instanceof C1535500px3) || (this instanceof C1539930q4C)) && (containerModel = getContainerModel()) != null) {
            StringParam stringParam = containerModel.LJJI;
            if (stringParam != null) {
                String value = stringParam.getValue();
                if (value != null && (containerModel2 = getContainerModel()) != null) {
                    BooleanParam booleanParam = containerModel2.LJJ;
                    if (booleanParam != null) {
                        if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE) && !Intrinsics.areEqual(value, "")) {
                            AnnieX.INSTANCE.closeContainerById(value);
                            return;
                        }
                        return;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("closeAfterOpenSuccess");
                    return;
                }
                return;
            }
            Intrinsics.throwUninitializedPropertyAccessException("openContainerID");
        }
    }

    private final void initContainerColor() {
        Drawable drawableNewDrawable;
        Drawable.ConstantState constantState;
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null) {
            Integer value = containerModel.LIZIZ().getValue();
            if (value != null || (value = containerModel.LIZ().getValue()) != null) {
                int iIntValue = value.intValue();
                Drawable background = getParentViewGroup().getBackground();
                if (background != null && (constantState = background.getConstantState()) != null) {
                    drawableNewDrawable = constantState.newDrawable();
                } else {
                    drawableNewDrawable = null;
                }
                this.originBackground = drawableNewDrawable;
                this.useCustomBackground = true;
                getParentViewGroup().setBackgroundColor(iIntValue);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean needAdapterKeyboard4Web() {
        /*
            r4 = this;
            com.bytedance.ies.bullet.service.base.IKitViewService r1 = r4.bulletKitView
            r0 = 0
            if (r1 == 0) goto L9
            android.view.View r0 = r1.realView()
        L9:
            boolean r0 = r0 instanceof com.lynx.tasm.LynxView
            r3 = 0
            if (r0 == 0) goto Lf
            return r3
        Lf:
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r0 = r4.getContainerModel()
            r1 = -1
            if (r0 == 0) goto L2e
            com.bytedance.ies.bullet.service.sdk.param.IntegerParam r0 = r0.LJJIFFI
            if (r0 == 0) goto L29
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L2e
            int r2 = r0.intValue()
            if (r2 <= r1) goto L2f
            return r3
        L29:
            java.lang.String r0 = "softInputMode"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L2e:
            r2 = -1
        L2f:
            boolean r0 = r4 instanceof X.C1535500px3
            if (r0 == 0) goto L70
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r0 = r4.getContainerModel()
            if (r0 == 0) goto L49
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LJJII
            if (r0 == 0) goto L64
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5f
        L49:
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r0 = r4.getContainerModel()
            if (r0 == 0) goto L63
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LJJIII
            if (r0 == 0) goto L6a
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L63
        L5f:
            r0 = -2
            if (r2 != r0) goto L63
            r3 = 1
        L63:
            return r3
        L64:
            java.lang.String r0 = "hideStatusBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L49
        L6a:
            java.lang.String r0 = "transStatusBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return r3
        L70:
            boolean r0 = r4 instanceof X.C1539930q4C
            if (r0 == 0) goto L77
            if (r2 != r1) goto L77
            r3 = 1
        L77:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.container.AnnieXContainer.needAdapterKeyboard4Web():boolean");
    }

    private final void observerRootViewLayoutChanged() {
        int width;
        int height;
        Configuration configuration;
        if (getDecorView() != null && supportScreenProps()) {
            final Ref.IntRef intRef = new Ref.IntRef();
            View decorView = getDecorView();
            int i = 0;
            if (decorView != null) {
                width = decorView.getWidth();
            } else {
                width = 0;
            }
            intRef.element = width;
            final Ref.IntRef intRef2 = new Ref.IntRef();
            View decorView2 = getDecorView();
            if (decorView2 != null) {
                height = decorView2.getHeight();
            } else {
                height = 0;
            }
            intRef2.element = height;
            if (AnnieXRuntime.LIZIZ().LJ()) {
                this.foldStatus = AnnieXRuntime.LIZIZ().LIZJ();
            }
            Resources resources = this.context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null) {
                i = configuration.orientation;
            }
            this.orientation = i;
            BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
            Context context = this.bulletContext.getContext();
            int i2 = this.orientation;
            bulletDeviceUtils.getClass();
            this.screenProps = BulletDeviceUtils.LJI(i2, context);
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener(this) { // from class: X.0pwh
                public final /* synthetic */ AnnieXContainer c;

                {
                    this.c = this;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                    int i11;
                    int i12 = i5 - i3;
                    if (i12 > 0 && (i11 = i6 - i4) > 0) {
                        Ref.IntRef intRef3 = intRef;
                        if (intRef3.element == i12 && intRef2.element == i11) {
                            return;
                        }
                        intRef3.element = i12;
                        intRef2.element = i11;
                        this.c.onRootViewLayoutChanged(i3, i4, i5, i6, i7, i8, i9, i10);
                    }
                }
            };
            this.rootViewLayoutListener = onLayoutChangeListener;
            View decorView3 = getDecorView();
            if (decorView3 != null) {
                decorView3.addOnLayoutChangeListener(onLayoutChangeListener);
            }
        }
    }

    private final void setContainerColor() {
        String skinName;
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null) {
            IHostContextDepend hostContextDepend = XBaseRuntime.INSTANCE.getHostContextDepend();
            if (hostContextDepend != null && (skinName = hostContextDepend.getSkinName()) != null) {
                String lowerCase = skinName.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (Intrinsics.areEqual(lowerCase, "light")) {
                    UIColorParam uIColorParam = containerModel.LJ;
                    if (uIColorParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("containerLightBgColor");
                        uIColorParam = null;
                    }
                    Integer value = uIColorParam.getValue();
                    if (value != null) {
                        getParentViewGroup().setBackgroundColor(value.intValue());
                        if (Unit.INSTANCE != null) {
                            return;
                        }
                    }
                    setBackgroundColor();
                    return;
                }
                UIColorParam uIColorParam2 = containerModel.LJFF;
                if (uIColorParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerDarkBgColor");
                    uIColorParam2 = null;
                }
                Integer value2 = uIColorParam2.getValue();
                if (value2 != null) {
                    getParentViewGroup().setBackgroundColor(value2.intValue());
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                setBackgroundColor();
                return;
            }
            setBackgroundColor();
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void enterForeground() {
        IKitViewService iKitViewService;
        this.isResuming = true;
        if (this.isRuntimeReady && (iKitViewService = this.bulletKitView) != null) {
            iKitViewService.onShow();
        }
        this.bulletContext.getMonitorCallback().LIZIZ().onEnterForeground(Uri.parse(this.currentSchema), this.bulletKitView);
        this.isVisibility = true;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===enterForeground: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
    }

    public final void initUi() {
        Object objCreateFailure;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===initUi: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        try {
            observerKeyboardStatusChange();
            observerRootViewLayoutChanged();
            putState(0);
            this.bulletContext.getMonitorCallback().LIZIZ().onBulletViewCreate();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ann30", "inui", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initUi===>");
            sb2.append(getUrl());
            sb2.append(" error:");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger2.e("AnnieXContainer", StringBuilderCache.release(sb2), null, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void showError() {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===showError: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        if (this.errorView == null && this.isNotRelease) {
            hybridLogger.i("AnnieXContainer", "create error view", null, null);
            AbstractC1535330pwm abstractC1535330pwm = this.uiComponent;
            if (abstractC1535330pwm == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiComponent");
                abstractC1535330pwm = null;
            }
            View viewLIZIZ = abstractC1535330pwm.LIZIZ();
            if (viewLIZIZ != null) {
                this.errorView = viewLIZIZ;
            }
        }
        View view = this.errorView;
        if (view != 0) {
            if (!this.errorViewAdded) {
                getParentViewGroup().addView(view);
                this.errorViewAdded = true;
            }
            if (view instanceof IErrorView) {
                ((IErrorView) view).show();
            } else {
                view.setVisibility(0);
            }
        }
    }

    private final void updateLynxScreenMetrics() {
        Scenes scenes;
        ScreenInfo screenInfo;
        if (this.bulletKitView != null) {
            SchemaModelUnion schemaModelUnion = this.bulletContext.getSchemaModelUnion();
            if (this instanceof C1535500px3) {
                scenes = Scenes.AbsActivity;
            } else {
                scenes = Scenes.PopupFragment;
            }
            boolean zLIZLLL = C1534950pwA.LIZLLL(schemaModelUnion, scenes, true);
            Integer num = this.padAdapterWidth;
            Integer num2 = this.padAdapterHeight;
            if (zLIZLLL && num != null && num2 != null) {
                updateScreenMetrics(num.intValue(), num2.intValue());
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateLynxScreenMetrics : enableIpadAdapter ");
                sb.append(zLIZLLL);
                sb.append(" , width ");
                sb.append(num);
                sb.append(" , height ");
                sb.append(num2);
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
                return;
            }
            Context context = this.bulletContext.getContext();
            if (context == null || (screenInfo = ViewUtil.INSTANCE.getScreenInfo(context)) == null) {
                return;
            }
            updateScreenMetrics(screenInfo.LIZ, screenInfo.getHeight());
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateLynxScreenMetrics : enableIpadAdapter ");
            sb2.append(zLIZLLL);
            sb2.append(" , width ");
            sb2.append(screenInfo.LIZ);
            sb2.append(" , height ");
            sb2.append(screenInfo.getHeight());
            hybridLogger2.i("AnnieXContainer", StringBuilderCache.release(sb2), null, null);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void release() {
        if (!this.isNotRelease) {
            return;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===release: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        this.lifecycleDispatcher.LJIIIZ(this.currentSchema);
        this.bulletContext.getMonitorCallback().LIZIZ().onBulletViewRelease();
        BulletContextManager.Companion.getInstance().removeContext(this.bulletContext);
        View.OnLayoutChangeListener onLayoutChangeListener = this.rootViewLayoutListener;
        if (onLayoutChangeListener != null) {
            View decorView = getDecorView();
            if (decorView != null) {
                decorView.removeOnLayoutChangeListener(onLayoutChangeListener);
            }
            this.rootViewLayoutListener = null;
        }
        getMainHandler().postDelayed(new Runnable() { // from class: X.0pwg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getBulletContext().release();
                this.a.contextProviderFactory.removeAll();
            }
        }, 1000L);
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null) {
            iKitViewService.destroy(true);
        }
        this.bulletKitView = null;
        this.containerLoader.d = null;
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String sessionId = this.bulletContext.getSessionId();
        sLMonitorCompat.getClass();
        SLMonitorCompat.LJIIIIZZ(sessionId);
        this.errorView = null;
        this.loadingView = null;
        this.noticeView = null;
        this.denyView = null;
        this.isNotRelease = false;
    }

    public final void sendWindowSizeEvent() {
        Display display;
        if ((!AnnieXRuntime.LIZIZ().LJ() && !AnnieXRuntime.LIZIZ().LJFF()) || (this instanceof C1539930q4C)) {
            return;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        if (Build.VERSION.SDK_INT >= 30) {
            Activity activityLIZ = C1226520huh.LIZ(this.context);
            if (activityLIZ != null && (display = activityLIZ.getDisplay()) != null) {
                intRef2.element = display.getMode().getPhysicalHeight();
                intRef.element = display.getMode().getPhysicalWidth();
            }
        } else {
            ScreenInfo screenInfo = ViewUtil.INSTANCE.getScreenInfo(this.context);
            if (screenInfo != null) {
                intRef.element = screenInfo.LIZ;
                intRef2.element = screenInfo.getHeight();
            }
        }
        try {
            sendEvent(new IEvent(this, intRef, intRef2) { // from class: X.0pwX
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "windowResize";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    int iPx2dip;
                    int iPx2dip2;
                    JSONObject jSONObject = new JSONObject();
                    if (this.getContext().getResources().getConfiguration().orientation == 2) {
                        UIUtils uIUtils = UIUtils.INSTANCE;
                        jSONObject.put("screenHeight", uIUtils.px2dip(this.getContext(), Math.min(intRef.element, intRef2.element)));
                        jSONObject.put("screenWidth", uIUtils.px2dip(this.getContext(), Math.max(intRef.element, intRef2.element)));
                    } else {
                        UIUtils uIUtils2 = UIUtils.INSTANCE;
                        jSONObject.put("screenHeight", uIUtils2.px2dip(this.getContext(), Math.max(intRef.element, intRef2.element)));
                        jSONObject.put("screenWidth", uIUtils2.px2dip(this.getContext(), Math.min(intRef.element, intRef2.element)));
                    }
                    if (this.padAdapterHeight != null) {
                        iPx2dip = UIUtils.INSTANCE.px2dip(this.getContext(), r0.intValue());
                    } else {
                        iPx2dip = this.getContext().getResources().getConfiguration().screenHeightDp;
                    }
                    jSONObject.put("contentHeight", iPx2dip);
                    if (this.padAdapterWidth != null) {
                        iPx2dip2 = UIUtils.INSTANCE.px2dip(this.getContext(), r0.intValue());
                    } else {
                        iPx2dip2 = this.getContext().getResources().getConfiguration().screenWidthDp;
                    }
                    jSONObject.put("contentWidth", iPx2dip2);
                    this.LIZ = jSONObject;
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ann30", "senwisie", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    private final void addTagView() throws Throwable {
        TextView textView;
        String strRelease;
        KitType kitType;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===addTagView: ");
        sb.append(getUrl());
        String viewTag = null;
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        DebugConfig debugConfig = DebugConfig.INSTANCE;
        String str = this.currentBid;
        debugConfig.getClass();
        DebugInfo debugInfoLIZ = DebugConfig.LIZ(str);
        String tag = null;
        if (showContainerTag(debugInfoLIZ) && debugInfoLIZ != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.context), R.layout.__res_0x7f0d05be, getParentViewGroup(), false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof DebugTagTextView) {
                textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                textView = null;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388661;
            getParentViewGroup().addView(textView, layoutParams);
            if (textView != null) {
                String viewType = getViewType();
                String debugTagPrefix = debugInfoLIZ.getDebugTagPrefix();
                if (debugTagPrefix != null && debugTagPrefix.length() != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(debugInfoLIZ.getDebugTagPrefix());
                    sb2.append(" - ");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "";
                }
                String strProvideSuffix = IPreRenderServiceKt.provideSuffix(this.bulletContext.getContainerContext().getCacheType());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("debug tag: ");
                sb3.append(viewType);
                sb3.append('_');
                sb3.append(strRelease);
                IKitViewService iKitViewService = this.bulletKitView;
                if (iKitViewService != null) {
                    viewTag = iKitViewService.getViewTag();
                }
                sb3.append(viewTag);
                sb3.append(strProvideSuffix);
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb3), null, null);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("x-");
                IKitViewService iKitViewService2 = this.bulletKitView;
                if (iKitViewService2 != null && (kitType = iKitViewService2.getKitType()) != null) {
                    tag = kitType.getTag();
                }
                sb4.append(tag);
                sb4.append('-');
                sb4.append(viewType);
                sb4.append('(');
                sb4.append(this.currentBid);
                sb4.append(')');
                textView.setText(StringBuilderCache.release(sb4));
                BulletEnv.Companion.getInstance().getClass();
            }
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public Map<String, Long> getPerfMap() {
        long j;
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null) {
            if (!Intrinsics.areEqual(this.bulletContext.getResourceContext().LIZ, "unknown") && !StringsKt__StringsKt.contains$default((CharSequence) this.bulletContext.getResourceContext().LIZ, (CharSequence) "cdn", false, 2, (Object) null)) {
                j = 0;
            } else {
                j = 1;
            }
            if (iKitViewService.getKitType() == KitType.LYNX) {
                long jLIZLLL = this.bulletContext.getMonitorCallback().LIZLLL("prepare_template_start");
                long jLIZLLL2 = this.bulletContext.getMonitorCallback().LIZLLL("read_template_end");
                long jLIZLLL3 = this.bulletContext.getMonitorCallback().LIZLLL("read_template_end");
                long jLIZLLL4 = this.bulletContext.getMonitorCallback().LIZLLL("render_template_start");
                long jLIZLLL5 = this.bulletContext.getMonitorCallback().LIZLLL("render_template_start");
                long jLIZLLL6 = this.bulletContext.getMonitorCallback().LIZLLL("render_template_end");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("prepare_template_start", Long.valueOf(jLIZLLL));
                linkedHashMap.put("prepare_template_end", Long.valueOf(jLIZLLL2));
                linkedHashMap.put("prepare_engine_load_start", Long.valueOf(jLIZLLL5));
                linkedHashMap.put("prepare_engine_load_end", Long.valueOf(jLIZLLL6));
                linkedHashMap.put("prepare_render_data_start", Long.valueOf(jLIZLLL3));
                linkedHashMap.put("prepare_render_data_end", Long.valueOf(jLIZLLL4));
                linkedHashMap.put("res_from", Long.valueOf(j));
                return linkedHashMap;
            }
            long jLIZLLL7 = this.bulletContext.getMonitorCallback().LIZLLL("prepare_template_start");
            long jLIZLLL8 = this.bulletContext.getMonitorCallback().LIZLLL("prepare_template_end");
            long jLIZLLL9 = this.bulletContext.getMonitorCallback().LIZLLL("prepare_component_end");
            long jLIZLLL10 = this.bulletContext.getMonitorCallback().LIZLLL("page_load");
            long jLIZLLL11 = this.bulletContext.getMonitorCallback().LIZLLL("page_load");
            long jLIZLLL12 = this.bulletContext.getMonitorCallback().LIZLLL("page_finish");
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (jLIZLLL7 > 0) {
                linkedHashMap2.put("prepare_template_start", Long.valueOf(jLIZLLL7));
            }
            if (jLIZLLL8 > 0) {
                linkedHashMap2.put("prepare_template_end", Long.valueOf(jLIZLLL8));
            }
            linkedHashMap2.put("prepare_engine_load_start", Long.valueOf(jLIZLLL11));
            linkedHashMap2.put("prepare_engine_load_end", Long.valueOf(jLIZLLL12));
            linkedHashMap2.put("prepare_render_data_start", Long.valueOf(jLIZLLL9));
            linkedHashMap2.put("prepare_render_data_end", Long.valueOf(jLIZLLL10));
            linkedHashMap2.put("res_from", Long.valueOf(j));
            return linkedHashMap2;
        }
        return MapsKt__MapsKt.emptyMap();
    }

    public final void setContainerVisible(boolean z) {
        this.containerVisible = z;
    }

    public final void setLynxWithScrollView$anniex_release(View view) {
        this.lynxWithScrollView = view;
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void bindContainerId(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        this.__containerId = containerId;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void onEngineReady(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    public final void setBulletContext(BulletContext bulletContext) {
        Intrinsics.checkNotNullParameter(bulletContext, "<set-?>");
        this.bulletContext = bulletContext;
    }

    public final void setParentViewGroup(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<set-?>");
        this.parentViewGroup = viewGroup;
    }

    public final void setUiComponent(AbstractC1535330pwm uiComponent) {
        Intrinsics.checkNotNullParameter(uiComponent, "uiComponent");
        this.uiComponent = uiComponent;
    }

    private final View getContentView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, android.R.id.content);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup)) {
            return null;
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    private final void createModel(Uri uri) throws InterruptedException {
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        this.bulletContext = initOrGetBulletContext(string, getSessionIdWithBundle());
        parseSchema();
    }

    private final boolean showContainerTag(DebugInfo debugInfo) {
        BulletEnv.Companion companion = BulletEnv.Companion;
        if (companion.getInstance().LIZ && companion.getInstance().LIZIZ && debugInfo.getShowDebugTagView()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void interceptBackPress(boolean z) {
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null) {
            containerModel.LJIIIIZZ = new BooleanParam(Boolean.valueOf(z));
        }
        AbstractC1535330pwm abstractC1535330pwm = this.uiComponent;
        if (abstractC1535330pwm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiComponent");
            abstractC1535330pwm = null;
        }
        abstractC1535330pwm.LIZLLL(z);
    }

    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        padAdaptation$default(this, this.bulletKitView, newConfig, false, 4, null);
        updateLynxScreenMetrics();
        sendWindowSizeEvent();
    }

    public final void putState(final int i) throws InterruptedException {
        if (this.parentViewGroup != null) {
            getMainHandler().post(new Runnable() { // from class: X.0pwk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.a.changeState(i);
                }
            });
        } else {
            this.stateBlockingQueue.put(Integer.valueOf(i));
        }
    }

    private final boolean canCreateNormalBulletContext(String str) {
        Object objCreateFailure;
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.ann30", "canCreateNormalBulletContext", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Uri.parse(str).getHost() == null) {
            return false;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public ISchemaData generateSchemaData(String schema) throws InterruptedException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!Intrinsics.areEqual(schema, this.currentSchema)) {
            this.currentSchema = schema;
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
            createModel(uri);
        }
        ISchemaData schemaData = this.bulletContext.getSchemaData();
        if (schemaData == null) {
            return SchemaService.Companion.getInstance().generateSchemaData(this.currentBid, this.currentUri, true);
        }
        return schemaData;
    }

    public void preloadSchema(String schema) throws InterruptedException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!Intrinsics.areEqual(schema, this.currentSchema)) {
            this.currentSchema = schema;
            Uri uri = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(schema)");
            createModel(uri);
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===preloadSchema: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void reload(Map<String, ? extends Object> map) throws InterruptedException {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===reload: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        loadSchema(this.currentSchema, map);
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void sendEvent(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null) {
            iKitViewService.sendEvent(event.getName(), event.getParams());
            return;
        }
        synchronized (this.synchronizedObj) {
            this.pendingEvent.add(event);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===updateData: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null) {
            iKitViewService.updateData(data);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void updateGlobalProps(Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===updateGlobalProps: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        this.globalProps.putAll(globalProps);
        IKitViewService iKitViewService = this.bulletKitView;
        if (iKitViewService != null) {
            iKitViewService.updateGlobalProps(this.globalProps);
        }
    }

    private final boolean isBreakPointChange(Map<String, Object> map) {
        Object obj;
        Map map2;
        Integer num;
        Integer num2 = null;
        if (map != null) {
            obj = map.get("aweBreakPoint");
        } else {
            obj = null;
        }
        if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
            Object obj2 = map2.get("horizontal");
            if (obj2 instanceof Integer) {
                num = (Integer) obj2;
            } else {
                num = null;
            }
            Object obj3 = map2.get("vertical");
            if (obj3 instanceof Integer) {
                num2 = (Integer) obj3;
            }
            if (num != null && num2 != null) {
                if (!Intrinsics.areEqual(num, this.curHorizontalBreakPoint) || !Intrinsics.areEqual(num2, this.curVerticalBreakPoint)) {
                    this.curHorizontalBreakPoint = num;
                    this.curVerticalBreakPoint = num2;
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void possiblyResizeChildOfContent4Web(int i) {
        ViewGroup.LayoutParams layoutParams;
        if (!needAdapterKeyboard4Web()) {
            return;
        }
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null) {
            BooleanParam booleanParam = containerModel.LJJIJ;
            if (booleanParam != null) {
                if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                    return;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("disableInputScroll");
            }
        }
        View rootView = getParentViewGroup().getRootView();
        int height = rootView.getHeight();
        int i2 = height - i;
        if (i2 != this.usableHeightPrevious) {
            View contentView = getContentView(rootView);
            if (IConditionCallKt.enableAnnieXWebcastWebPopupSoftInputAdapter() && (this instanceof C1539930q4C) && AnnieXContainerManager.LJ(this)) {
                if (i == 0) {
                    if (contentView != null) {
                        contentView.scrollTo(0, 0);
                    }
                } else if (contentView != null) {
                    contentView.scrollBy(0, i - getNavigationBarHeight());
                }
                this.usableHeightPrevious = i2;
                return;
            }
            if (contentView != null && (layoutParams = contentView.getLayoutParams()) != null) {
                if (i > height / 4) {
                    layoutParams.height = i2;
                } else {
                    layoutParams.height = height;
                }
                contentView.requestLayout();
                this.usableHeightPrevious = i2;
            }
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void reloadTemplate(Map<String, ? extends Object> map) {
        LynxView lynxView;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===reloadTemplate: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        Object obj = this.bulletKitView;
        LinkedHashMap linkedHashMap = null;
        if ((obj instanceof LynxView) && (lynxView = (LynxView) obj) != null) {
            this.lifecycleDispatcher.LJII(this.currentSchema, this);
            if (map != null) {
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        linkedHashMap.put(entry.getKey(), value);
                    }
                }
            }
            TemplateData templateDataFromMap = TemplateData.fromMap(linkedHashMap);
            templateDataFromMap.markReadOnly();
            lynxView.reloadTemplate(templateDataFromMap);
            this.lifecycleDispatcher.LJIIIIZZ(this.currentSchema, this);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void updateData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===updateData: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [X.0pwf] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0pwY] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0pwT] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.0W8A] */
    public AnnieXContainer(C1535160pwV builder) throws InterruptedException {
        IKitViewService iKitViewServiceLJ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        this.bundle = builder.LIZJ;
        this.contextProviderFactory = builder.LIZLLL;
        this.globalProps = builder.LJ;
        C1535200pwZ c1535200pwZ = new C1535200pwZ();
        AbstractC1535220pwb abstractC1535220pwb = builder.LJFF;
        if (abstractC1535220pwb != null) {
            c1535200pwZ.LIZ.add(abstractC1535220pwb);
        }
        this.lifecycleDispatcher = c1535200pwZ;
        Context contextLIZJ = builder.LIZJ();
        this.context = contextLIZJ;
        this.currentBid = builder.LIZIZ;
        this.currentSchema = "";
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.currentUri = EMPTY;
        BaseServiceContext baseServiceContext = new BaseServiceContext(contextLIZJ, BulletEnv.Companion.getInstance().LIZ);
        this.serviceContext = baseServiceContext;
        this.isWebViewScrollReachTop = true;
        this.bulletContext = initOrGetBulletContext(getSchemaWithBundle(), getSessionIdWithBundle());
        this.annieXLynxViewClientProxy = new AnnieXLynxViewClientProxy(this, builder.LJII);
        final WebViewClient webViewClient = builder.LJI;
        this.annieXWebViewClientProxy = new WebViewClient(this, webViewClient) { // from class: X.0W8A
            public final AnnieXContainer LIZ;
            public final WebViewClient LIZIZ;

            {
                Intrinsics.checkNotNullParameter(this, "container");
                this.LIZ = this;
                this.LIZIZ = webViewClient;
            }

            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView, String str) {
                super.onLoadResource(webView, str);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onLoadResource(webView, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageCommitVisible(WebView webView, String str) {
                super.onPageCommitVisible(webView, str);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onPageCommitVisible(webView, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onPageFinished(webView, str);
                }
                this.LIZ.onWebPageFinish(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
                super.onReceivedClientCertRequest(webView, clientCertRequest);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onReceivedClientCertRequest(webView, clientCertRequest);
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onRenderProcessGone(webView, renderProcessGoneDetail);
                }
                super.onRenderProcessGone(webView, renderProcessGoneDetail);
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
                super.onUnhandledKeyEvent(webView, keyEvent);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onUnhandledKeyEvent(webView, keyEvent);
                }
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.shouldOverrideKeyEvent(webView, keyEvent);
                }
                return super.shouldOverrideKeyEvent(webView, keyEvent);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                    return LIZIZ(this, webView, str);
                }
                if (LIZIZ(this, webView, str)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.ba.lif.AnnieXWebViewClientProxy", "com_bytedance_android_anniex_base_lifecycle_AnnieXWebViewClientProxy_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    WebViewClient webViewClient2 = this.LIZIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.shouldInterceptRequest(webView, webResourceRequest);
                    }
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
                InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequest.getResponse();
                }
                if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                    throw interceptContextOnShouldInterceptRequest.getException();
                }
                WebView webView2 = interceptContextOnShouldInterceptRequest.getWebView();
                WebResourceRequest request = interceptContextOnShouldInterceptRequest.getRequest();
                WebViewClient webViewClient3 = this.LIZIZ;
                if (webViewClient3 != null) {
                    webViewClient3.shouldInterceptRequest(webView2, request);
                }
                return super.shouldInterceptRequest(webView2, request);
            }

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                String string;
                if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                    WebViewClient webViewClient2 = this.LIZIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.shouldOverrideUrlLoading(webView, webResourceRequest);
                    }
                    return super.shouldOverrideUrlLoading(webView, webResourceRequest);
                }
                IWebApiProcessorV2 iWebApiProcessorV2BusinessMutiPlatformSafeCall = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall();
                Uri url = webResourceRequest.getUrl();
                if (url != null) {
                    string = url.toString();
                } else {
                    string = null;
                }
                boolean zShouldOverrideUrlLoading = iWebApiProcessorV2BusinessMutiPlatformSafeCall.shouldOverrideUrlLoading(webView, string);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0W8A.class.getCanonicalName());
                sb.append("@");
                sb.append(hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" originUrl: ");
                sb2.append(url);
                StringBuilderCache.release(sb2);
                if (!zShouldOverrideUrlLoading) {
                    if (url != null && TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, url.toString())) {
                        return true;
                    }
                    WebViewClient webViewClient3 = this.LIZIZ;
                    if (webViewClient3 != null) {
                        webViewClient3.shouldOverrideUrlLoading(webView, webResourceRequest);
                    }
                    return super.shouldOverrideUrlLoading(webView, webResourceRequest);
                }
                return true;
            }

            @Override // android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    WebViewClient webViewClient2 = this.LIZIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.shouldInterceptRequest(webView, str);
                    }
                    return super.shouldInterceptRequest(webView, str);
                }
                InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequestUrl.getResponse();
                }
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                    throw interceptContextOnShouldInterceptRequestUrl.getException();
                }
                WebView webView2 = interceptContextOnShouldInterceptRequestUrl.getWebView();
                String request = interceptContextOnShouldInterceptRequestUrl.getRequest();
                WebViewClient webViewClient3 = this.LIZIZ;
                if (webViewClient3 != null) {
                    webViewClient3.shouldInterceptRequest(webView2, request);
                }
                return super.shouldInterceptRequest(webView2, request);
            }

            @Override // android.webkit.WebViewClient
            public final void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
                super.doUpdateVisitedHistory(webView, str, z);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.doUpdateVisitedHistory(webView, str, z);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onFormResubmission(WebView webView, Message message, Message message2) {
                super.onFormResubmission(webView, message, message2);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onFormResubmission(webView, message, message2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onPageStarted(webView, str, bitmap);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onReceivedSslError(webView, sslErrorHandler, sslError);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onScaleChanged(WebView webView, float f, float f2) {
                super.onScaleChanged(webView, f, f2);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onScaleChanged(webView, f, f2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onTooManyRedirects(WebView webView, Message message, Message message2) {
                super.onTooManyRedirects(webView, message, message2);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onTooManyRedirects(webView, message, message2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onReceivedError(webView, webResourceRequest, webResourceError);
                }
            }

            public static boolean LIZ(C0W8A c0w8a, WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
                    WebViewClient webViewClient2 = c0w8a.LIZIZ;
                    if (webViewClient2 != null) {
                        webViewClient2.shouldOverrideUrlLoading(webView, str);
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    System.nanoTime();
                    boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
                    System.nanoTime();
                    if (zShouldOverrideUrlLoading) {
                        return true;
                    }
                }
                WebViewClient webViewClient3 = c0w8a.LIZIZ;
                if (webViewClient3 != null) {
                    webViewClient3.shouldOverrideUrlLoading(webView, str);
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }

            public static boolean LIZIZ(C0W8A c0w8a, WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                    return LIZ(c0w8a, webView, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c0w8a.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c0w8a.hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" url: ");
                sb2.append(str);
                StringBuilderCache.release(sb2);
                if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
                    return true;
                }
                return LIZ(c0w8a, webView, str);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onReceivedError(webView, i, str, str2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
                super.onReceivedLoginRequest(webView, str, str2, str3);
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onReceivedLoginRequest(webView, str, str2, str3);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
                WebViewClient webViewClient2 = this.LIZIZ;
                if (webViewClient2 != null) {
                    webViewClient2.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
                }
                super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
            }
        };
        this.containerInstance = new IContainerInstance() { // from class: X.0pwf
            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final String bid() {
                return this.LIZ.currentBid;
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final Context context() {
                return this.LIZ.getContext();
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final String sessionId() {
                return this.LIZ.getContainerId();
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final Uri uri() {
                return this.LIZ.currentUri;
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final View view() {
                IKitViewService iKitViewService = this.LIZ.bulletKitView;
                if (iKitViewService != null) {
                    return iKitViewService.realView();
                }
                return null;
            }

            @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
            public final void sendEvent(final String eventName, final Object obj) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                this.LIZ.sendEvent(new IEvent(eventName, obj) { // from class: X.0pwz
                    public final String LIZ;
                    public final Object LIZIZ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        this.LIZ = eventName;
                        this.LIZIZ = obj;
                    }
                });
            }
        };
        this.deprecatedBulletContainer = new C1154630g2k() { // from class: X.0pwY
            public final ContextProviderFactory b;

            @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
            public final ContextProviderFactory getProviderFactory() {
                return this.b;
            }

            @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
            public final BulletContext getBulletContext() {
                return this.c.getBulletContext();
            }

            @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
            public final Uri getCurrentUri() {
                return this.c.currentUri;
            }

            @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
            public final IKitViewService getKitView() {
                return this.c.bulletKitView;
            }

            @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
            public final Uri getProcessingUri() {
                return this.c.currentUri;
            }

            @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
            public final String getSessionId() {
                return this.c.getContainerId();
            }

            {
                this.b = this.c.contextProviderFactory;
            }

            @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
            public void onEvent(IEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.c.sendEvent(event);
            }

            @Override // X.C1154630g2k, com.bytedance.ies.bullet.core.container.IBulletContainer
            public final <T extends IBulletService> T getBulletService(Class<T> clazz) {
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                return (T) ServiceCenter.Companion.instance().get(this.c.currentBid, clazz);
            }
        };
        this.bulletLifecycle = new IBulletLifeCycle.Base() { // from class: X.0pwT
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) throws InterruptedException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.bindKitView(uri, iKitViewService);
                this.a.observerKitViewLayoutChanged();
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFallback(uri, e);
                AnnieXContainer annieXContainer = this.a;
                annieXContainer.lifecycleDispatcher.LIZJ(annieXContainer.currentSchema, annieXContainer, e);
                this.a.getBulletContext().getMonitorCallback().LIZIZ().onFallback(uri, e);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) throws InterruptedException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===onRuntimeReady:  ");
                sb.append(this.a.getUrl());
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
                this.a.putState(4);
                AnnieXContainer annieXContainer = this.a;
                annieXContainer.lifecycleDispatcher.LJIIJ(annieXContainer.currentSchema, annieXContainer);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws InterruptedException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadFail: schema===> ");
                sb.append(this.a.getUrl());
                sb.append(" error===> ");
                sb.append(e.getMessage());
                sb.append("  } ");
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
                AnnieXContainer annieXContainer = this.a;
                annieXContainer.loadSuccess = false;
                annieXContainer.putState(3);
                AnnieXContainer annieXContainer2 = this.a;
                annieXContainer2.lifecycleDispatcher.LJI(annieXContainer2.currentSchema, annieXContainer2, e);
                this.a.getBulletContext().getMonitorCallback().LIZIZ().onLoadFail(uri, e);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws InterruptedException {
                Intrinsics.checkNotNullParameter(uri, "uri");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadUriSuccess: ");
                sb.append(this.a.getUrl());
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
                this.a.sendWindowSizeEvent();
                AnnieXContainer annieXContainer = this.a;
                annieXContainer.loadSuccess = true;
                annieXContainer.putState(3);
                AnnieXContainer annieXContainer2 = this.a;
                annieXContainer2.lifecycleDispatcher.LJIIIIZZ(annieXContainer2.currentSchema, annieXContainer2);
                this.a.getBulletContext().getMonitorCallback().LIZIZ().onLoadUriSuccess(uri, iKitViewService);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                this.a.getBulletContext().getMonitorCallback().LIZIZ().onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                String message;
                Intrinsics.checkNotNullParameter(uri, "uri");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                Pair[] pairArr = new Pair[2];
                pairArr[0] = TuplesKt.to("url", uri.toString());
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                pairArr[1] = TuplesKt.to("message", message);
                hybridLogger.i("AnnieXContainer", "kit_view_destroy", MapsKt__MapsKt.mapOf(pairArr), this.a.getBulletContext().getLogContext());
                AnnieXContainer annieXContainer = this.a;
                annieXContainer.lifecycleDispatcher.LJFF(annieXContainer.currentSchema, annieXContainer);
                this.a.getBulletContext().getMonitorCallback().LIZIZ().onKitViewDestroy(uri, iKitViewService, th);
            }
        };
        this.isRootViewFirstLayout = true;
        this.foldStatus = "";
        this.decorView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 29));
        this.windowInsetsCompat$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 30));
        this.loadSuccess = true;
        this.stateBlockingQueue = new ArrayBlockingQueue<>(10);
        BulletContainerLoader bulletContainerLoader = new BulletContainerLoader(baseServiceContext, this.currentBid);
        this.containerLoader = bulletContainerLoader;
        if (kitViewCreateOpt()) {
            iKitViewServiceLJ = bulletContainerLoader.LJ(getSessionIdWithBundle(), getKitTypeWithSchema());
        } else {
            iKitViewServiceLJ = null;
        }
        this.bulletKitView = iKitViewServiceLJ;
        if (kitViewCreateOpt() && this.bulletKitView != null) {
            String schemaWithBundle = getSchemaWithBundle();
            IKitViewService iKitViewService = this.bulletKitView;
            if (iKitViewService != null) {
                iKitViewService.ensureViewCreated(schemaWithBundle);
            }
            bindKitView$default(this, Uri.parse(schemaWithBundle), null, 2, null);
        }
        this.createViewTime = System.currentTimeMillis();
        this.pendingEvent = Collections.synchronizedList(new ArrayList());
        this.synchronizedObj = new Object();
        this.onSoftInputChangeListener = new ALambdaS915S0100000_31(this, 31);
        this.isNotRelease = true;
        this.mainHandler$delegate = LazyKt__LazyJVMKt.lazy((AnnieXContainer$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.anniex.container.AnnieXContainer$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AnnieXContainer$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public final void changeState(int i) throws Throwable {
        FrameLayout.LayoutParams layoutParams;
        IKitViewService iKitViewService;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            this.isRuntimeReady = true;
                            if (this.isResuming && (iKitViewService = this.bulletKitView) != null) {
                                iKitViewService.onShow();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (this.loadSuccess) {
                        HybridLogger.INSTANCE.getClass();
                        HybridLogger.LIZIZ("AnnieXContainer", "load success", null, null);
                        setContainerColor();
                    } else {
                        HybridLogger.INSTANCE.getClass();
                        HybridLogger.LIZIZ("AnnieXContainer", "load fail", null, null);
                        showError();
                    }
                    hideLoading();
                    addTagView();
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getParentViewGroup());
                this.errorViewAdded = false;
                addKitView();
                IKitViewService iKitViewService2 = this.bulletKitView;
                Configuration configuration = this.context.getResources().getConfiguration();
                Intrinsics.checkNotNullExpressionValue(configuration, "context.resources.configuration");
                padAdaptation(iKitViewService2, configuration, true);
                BDXContainerModel containerModel = getContainerModel();
                if (containerModel == null) {
                    return;
                }
                BooleanParam booleanParam = containerModel.LJIILL;
                if (booleanParam != null) {
                    Boolean value = booleanParam.getValue();
                    if (value == null || !value.booleanValue()) {
                        return;
                    }
                    value.booleanValue();
                    if (this.loadingView == null && this.isNotRelease) {
                        HybridLogger.INSTANCE.i("AnnieXContainer", "create loading view", null, null);
                        AbstractC1535330pwm abstractC1535330pwm = this.uiComponent;
                        if (abstractC1535330pwm == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("uiComponent");
                            abstractC1535330pwm = null;
                        }
                        this.loadingView = abstractC1535330pwm.LIZJ();
                    }
                    View view = this.loadingView;
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.gravity = 17;
                        }
                        getParentViewGroup().addView(view);
                    }
                    showLoading();
                    return;
                }
                Intrinsics.throwUninitializedPropertyAccessException("showLoading");
                return;
            }
            if (Intrinsics.areEqual(getViewType(), "popup")) {
                AnnieX.INSTANCE.getClass();
                Set setEntrySet = AnnieX.LJ().entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "AnnieX.getAllContainer().entries");
                Iterator it = setEntrySet.iterator();
                while (it.hasNext()) {
                    IContainer iContainer = (IContainer) ((Reference) ((Map.Entry) it.next()).getValue()).get();
                    if (iContainer != null && Intrinsics.areEqual(iContainer.getWeakContext().get(), this.context)) {
                        iContainer.onVisibleChange(false, Boolean.FALSE);
                    }
                }
            }
            AnnieXContainerManager.LIZ(this);
            return;
        }
        transferToTargetState();
        initContainerColor();
    }

    private final void onFoldStatusChanged(String str, final Map<String, Object> map) {
        this.foldStatus = str;
        if (map != null) {
            sendEvent(new IEvent(map) { // from class: X.0pmg
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "screenFoldStateChange";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = new JSONObject(map);
                }
            });
        }
    }

    private final void onOrientationChanged(int i, final Map<String, Object> map) {
        this.orientation = i;
        if (map != null) {
            sendEvent(new IEvent(map) { // from class: X.0pow
                public final Object LIZ;

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    return "screenOrientationChange";
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return this.LIZ;
                }

                {
                    this.LIZ = new JSONObject(map);
                }
            });
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public <T> void registerWeakHolder(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.contextProviderFactory.registerWeakHolder(clazz, t2);
    }

    public final void sendKeyboardStatusChangeEvent(boolean z, int i) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", z);
        jSONObject.put("height", i);
        sendEvent(new IEvent(jSONObject) { // from class: X.0pwr
            public final JSONObject LIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "H5_keyboardStatusChange";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZ;
            }

            {
                this.LIZ = jSONObject;
            }
        });
        sendEvent(new IEvent(jSONObject) { // from class: X.0pwt
            public final JSONObject LIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "keyboardStatusChange";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZ;
            }

            {
                this.LIZ = jSONObject;
            }
        });
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void updateScreenMetrics(int i, int i2) {
        LynxView lynxView;
        IKitViewService iKitViewService = this.bulletKitView;
        View viewRealView = null;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        }
        if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
            lynxView.updateScreenMetrics(i, i2);
        }
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void onVisibleChange(final boolean z, Boolean bool) {
        if (z == this.containerVisible) {
            return;
        }
        this.containerVisible = z;
        sendEvent(new IEvent() { // from class: X.0pwd
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "pageVisibilityChange";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() throws JSONException {
                String str;
                JSONObject jSONObject = new JSONObject();
                boolean z2 = z;
                AnnieXContainer annieXContainer = this;
                jSONObject.put("visible", z2);
                if (!Intrinsics.areEqual(annieXContainer.getViewType(), "card")) {
                    AbstractC1535330pwm abstractC1535330pwm = annieXContainer.uiComponent;
                    if (abstractC1535330pwm == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("uiComponent");
                        abstractC1535330pwm = null;
                    }
                    if (abstractC1535330pwm.LJ()) {
                        str = "app";
                    } else {
                        str = "page";
                    }
                    jSONObject.put("source", str);
                }
                return jSONObject;
            }
        });
        if (bool == null || Intrinsics.areEqual(bool, Boolean.FALSE)) {
            if (z) {
                sendEvent(new IEvent() { // from class: X.0pwo
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "viewAppeared";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return new JSONObject();
                    }
                });
            } else {
                sendEvent(new IEvent() { // from class: X.0pwp
                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return "viewDisappeared";
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return new JSONObject();
                    }
                });
            }
        }
    }

    public final void bindKitView(Uri uri, IKitViewService iKitViewService) throws InterruptedException {
        View viewRealView;
        if (this.kitViewHasBinded) {
            return;
        }
        if (iKitViewService != null && !kitViewCreateOpt()) {
            this.bulletKitView = iKitViewService;
        }
        postFirstVisibleEvent();
        putState(2);
        IKitViewService iKitViewService2 = this.bulletKitView;
        if (iKitViewService2 != null && (viewRealView = iKitViewService2.realView()) != null) {
            BDXContainerModel containerModel = getContainerModel();
            if (containerModel != null) {
                UIColorParam uIColorParam = containerModel.LJIIZILJ;
                if (uIColorParam != null) {
                    Integer value = uIColorParam.getValue();
                    if (value != null) {
                        viewRealView.setBackgroundColor(value.intValue());
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("webBgColor");
                }
            }
            BDXContainerModel containerModel2 = getContainerModel();
            if (containerModel2 != null) {
                UIColorParam uIColorParam2 = containerModel2.LIZLLL;
                if (uIColorParam2 != null) {
                    Integer value2 = uIColorParam2.getValue();
                    if (value2 != null) {
                        viewRealView.setBackgroundColor(value2.intValue());
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("contentBgColor");
                }
            }
        }
        this.lifecycleDispatcher.LJ(this.currentSchema, this);
        this.bulletContext.getMonitorCallback().LIZIZ().onKitViewCreate(uri, this.bulletKitView);
        bindWebOnScrollChangeListener();
        this.kitViewHasBinded = true;
    }

    private final BulletContext initOrGetBulletContext(String str, String str2) {
        BulletContext bulletContext;
        if (canCreateNormalBulletContext(str)) {
            HybridLogger.INSTANCE.e("AnnieXContainer", "====init BulletContext with normal===", null, null);
            Uri uri = Uri.parse(str);
            this.currentUri = uri;
            String queryParameter = uri.getQueryParameter("bid");
            if (queryParameter != null) {
                this.currentBid = queryParameter;
            }
            bulletContext = BulletContextManager.Companion.getInstance().getOrCreateContext(this.currentBid, this.currentUri, this.bundle, false, null);
            bulletContext.setContext(this.context);
            if (!Intrinsics.areEqual(str2, "unknown")) {
                bulletContext.setSessionId(str2);
            }
            bulletContext.setBid(this.currentBid);
            bulletContext.getLynxContext().LIZLLL = this.annieXLynxViewClientProxy;
            bulletContext.getWebContext().LJ = WebViewClientUtils.getRealWebViewClient(this.annieXWebViewClientProxy);
            BulletContainerContext containerContext = bulletContext.getContainerContext();
            C1535160pwV c1535160pwV = this.builder;
            containerContext.LJIIIIZZ = c1535160pwV.LJ;
            containerContext.LJIIIZ = c1535160pwV.LJIIIIZZ;
            bulletContext.setServiceContext(this.serviceContext);
            bulletContext.getMonitorCallback().LJI(bulletContext);
        } else {
            HybridLogger.INSTANCE.e("AnnieXContainer", "====init BulletContext with default===", null, null);
            bulletContext = new BulletContext();
            bulletContext.setContext(this.context);
            bulletContext.setSessionId("unknown");
            bulletContext.setBid(this.builder.LIZIZ);
            bulletContext.getLynxContext().LIZLLL = this.annieXLynxViewClientProxy;
            bulletContext.getWebContext().LJ = WebViewClientUtils.getRealWebViewClient(this.annieXWebViewClientProxy);
            BulletContainerContext containerContext2 = bulletContext.getContainerContext();
            C1535160pwV c1535160pwV2 = this.builder;
            containerContext2.LJIIIIZZ = c1535160pwV2.LJ;
            containerContext2.LJIIIZ = c1535160pwV2.LJIIIIZZ;
            bulletContext.setServiceContext(this.serviceContext);
            bulletContext.getMonitorCallback().LJI(bulletContext);
        }
        bulletContext.getContainerContext().setGlobalProps(this.globalProps);
        return bulletContext;
    }

    @Override // com.bytedance.android.anniex.base.container.IContainer
    public void loadSchema(String schema, Map<String, ? extends Object> map) throws InterruptedException {
        String str;
        Map mutableMap;
        String value;
        Intrinsics.checkNotNullParameter(schema, "schema");
        long openTime = getOpenTime();
        Uri schemaUri = Uri.parse(schema);
        if (!Intrinsics.areEqual(schema, this.currentSchema)) {
            this.currentSchema = schema;
            Intrinsics.checkNotNullExpressionValue(schemaUri, "schemaUri");
            createModel(schemaUri);
        }
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String sessionId = getContainerId();
        sLMonitorCompat.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (SLMonitorCompat.LIZIZ) {
            Uri schemaUri2 = Uri.parse(schema);
            Intrinsics.checkNotNullExpressionValue(schemaUri2, "schemaUri");
            if (Intrinsics.areEqual(C1534810pvw.LIZIZ(schemaUri2), "_popup")) {
                value = SLMonitorCompat.ViewType.Popup.getValue();
            } else {
                value = SLMonitorCompat.ViewType.Page.getValue();
            }
            SLMonitorCompat.LJIIJ(schemaUri2, sessionId, SLMonitorCompat.LJI(schemaUri2), value);
        }
        if (!IConditionCallKt.enablePreloadBeforeLoad()) {
            C1525550ph0.LIZ(null, null, false, this.bulletContext);
        }
        Intrinsics.checkNotNullExpressionValue(schemaUri, "schemaUri");
        C1252650iaq.LIZIZ(schemaUri);
        Application application = BulletEnv.Companion.getInstance().getApplication();
        if (application != null) {
            AnnieXJSWorkerManager.LIZ.LJFF(application, this.currentSchema);
        }
        closeCurrentPageWhenAfterPageOpen();
        this.bulletContext.setContext(this.context);
        if (map != null && (mutableMap = MapsKt__MapsKt.toMutableMap(map)) != null) {
            C1526220pi5 lynxContext = this.bulletContext.getLynxContext();
            LynxInitDataWrapper.Companion.getClass();
            lynxContext.LIZIZ = LynxInitDataWrapper.Companion.LIZ(mutableMap);
        }
        setSecureInfo();
        this.contextProviderFactory.registerHolder(ContainerBidParam.class, new ContainerBidParam(this.currentBid));
        this.contextProviderFactory.registerWeakHolder(Context.class, this.context);
        this.contextProviderFactory.registerWeakHolder(BulletContext.class, this.bulletContext);
        this.contextProviderFactory.registerWeakHolder(IContainerInstance.class, this.containerInstance);
        this.contextProviderFactory.registerWeakHolder(IBulletContainer.class, this.deprecatedBulletContainer);
        this.contextProviderFactory.registerWeakHolder(IContainer.class, this);
        if (IConditionCallKt.enablePreloadBeforeLoad() && Intrinsics.areEqual(this.currentBid, "webcast") && (str = this.__containerId) != null) {
            this.contextProviderFactory.registerHolder(C1525570ph2.class, new C1525570ph2(str));
        }
        C1509930pHo.LIZIZ(this.contextProviderFactory, this.bulletContext.getSessionId());
        this.lifecycleDispatcher.LJII(this.currentSchema, this);
        this.bulletContext.getMonitorCallback().LJIILLIIL(openTime, false);
        this.bulletContext.getMonitorCallback().LJIIIZ(Long.valueOf(this.createViewTime));
        this.bulletContext.getMonitorCallback().LIZIZ().onLoadStart(this.currentUri, null);
        BulletContext bulletContext = this.bulletContext;
        bulletContext.setBulletLoadLifeCycleListener(bulletContext.getMonitorCallback().LIZIZ());
        this.serviceContext.putDependency(BulletContext.class, this.bulletContext);
        this.containerLoader.LJFF(this.bulletContext, this.currentUri, this.bundle, this.bulletLifecycle);
    }

    private final void padAdaptation(IKitViewService iKitViewService, Configuration configuration, boolean z) {
        Scenes scenes;
        FrameLayout.LayoutParams layoutParams;
        if (iKitViewService == null) {
            return;
        }
        if (this instanceof C1535500px3) {
            scenes = Scenes.AbsActivity;
        } else {
            scenes = Scenes.PopupFragment;
        }
        if (C1534950pwA.LIZLLL(this.bulletContext.getSchemaModelUnion(), scenes, true)) {
            if (z) {
                C1534950pwA.LJIIIZ(this.bulletContext.getBid(), this.bulletContext.getSchemaModelUnion(), configuration, false);
            }
            Pair pairLJII = C1534950pwA.LJII(this.bulletContext.getBid(), this.context, this.bulletContext.getSchemaModelUnion(), scenes, configuration, false);
            Integer num = (Integer) pairLJII.getFirst();
            Integer num2 = (Integer) pairLJII.getSecond();
            View viewRealView = iKitViewService.realView();
            if (viewRealView != null) {
                ViewGroup.LayoutParams layoutParams2 = viewRealView.getLayoutParams();
                if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                    if (num != null) {
                        layoutParams.width = num.intValue();
                    }
                    if (num2 != null) {
                        layoutParams.height = num2.intValue();
                    }
                    if (!C1534950pwA.LJFF(this.bulletContext.getSchemaData(), scenes) && !C1534950pwA.LJ(this.bulletContext.getSchemaData(), scenes)) {
                        if (!IConditionCallKt.enableAnnieXPadAdapterGravityFix()) {
                            layoutParams.gravity = 17;
                        } else {
                            BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
                            Context context = this.context;
                            bulletDeviceUtils.getClass();
                            Pair pairLJFF = BulletDeviceUtils.LJFF(context);
                            if (num != null && pairLJFF != null) {
                                if (num.intValue() < ((Number) pairLJFF.getFirst()).intValue()) {
                                    layoutParams.gravity = 17;
                                } else {
                                    layoutParams.gravity = 8388659;
                                }
                            }
                        }
                    } else {
                        layoutParams.gravity = 1;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewRealView, layoutParams);
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("kitView set size : width=");
                    sb.append(num);
                    sb.append(",height=");
                    sb.append(num2);
                    hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
                }
            }
            this.padAdapterWidth = C1534950pwA.LIZ;
            this.padAdapterHeight = C1534950pwA.LIZIZ;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("padAdaptation : current scenes=");
        sb2.append(this.bulletContext.getScene());
        sb2.append(",padAdapterWidth=");
        sb2.append(this.padAdapterWidth);
        sb2.append(",padAdapterHeight=");
        sb2.append(this.padAdapterHeight);
        hybridLogger2.i("AnnieXContainer", StringBuilderCache.release(sb2), null, null);
    }

    public void loadSchema(String schema, Map<String, ? extends Object> map, ContextProviderFactory contextProviderFactory, AbstractC1535220pwb abstractC1535220pwb) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    public static /* synthetic */ void bindKitView$default(AnnieXContainer annieXContainer, Uri uri, IKitViewService iKitViewService, int i, Object obj) throws InterruptedException {
        if (obj == null) {
            if ((i & 2) != 0) {
                iKitViewService = null;
            }
            annieXContainer.bindKitView(uri, iKitViewService);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bindKitView");
    }

    public static /* synthetic */ void padAdaptation$default(AnnieXContainer annieXContainer, IKitViewService iKitViewService, Configuration configuration, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = false;
            }
            annieXContainer.padAdaptation(iKitViewService, configuration, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: padAdaptation");
    }

    public final void onRootViewLayoutChanged(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Integer numValueOf;
        boolean z;
        int iIntValue;
        int i9;
        IKitViewService iKitViewService;
        View viewRealView;
        Configuration configuration;
        Resources resources = this.context.getResources();
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            numValueOf = Integer.valueOf(configuration.orientation);
        } else {
            numValueOf = null;
        }
        if (isPadOrFold() && IConditionCallKt.enableOrientationGPFix()) {
            z = true;
        } else {
            z = false;
        }
        if (z && numValueOf != null) {
            if (numValueOf.intValue() == 1 && i3 - i > i4 - i2) {
                numValueOf = 2;
            } else if (numValueOf.intValue() == 2 && i3 - i < i4 - i2) {
                numValueOf = 1;
            }
        }
        BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
        Context context = this.bulletContext.getContext();
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        bulletDeviceUtils.getClass();
        Map<String, ? extends Object> mapLJI = BulletDeviceUtils.LJI(iIntValue, context);
        if (IConditionCallKt.enableAnnieXPadGPContainerMigration() && mapLJI != null && (iKitViewService = this.bulletKitView) != null && (viewRealView = iKitViewService.realView()) != null && viewRealView.getWidth() > 0 && viewRealView.getHeight() > 0) {
            mapLJI.put("containerWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(this.context, viewRealView.getWidth())));
            mapLJI.put("containerHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(this.context, viewRealView.getHeight())));
        }
        if (z && mapLJI != null) {
            if (numValueOf != null && numValueOf.intValue() == 2) {
                i9 = 1;
            } else {
                i9 = 0;
            }
            mapLJI.put("isLandscape", Integer.valueOf(i9));
        }
        if (!Intrinsics.areEqual(this.screenProps, mapLJI)) {
            this.screenProps = mapLJI;
            if (mapLJI != null) {
                updateGlobalProps(mapLJI);
            }
        }
        if (IConditionCallKt.enableAnnieXOrientationEvent() && numValueOf != null) {
            if (numValueOf.intValue() != this.orientation) {
                onOrientationChanged(numValueOf.intValue(), mapLJI);
            }
        }
        if (AnnieXRuntime.LIZIZ().LJ()) {
            String strLIZJ = AnnieXRuntime.LIZIZ().LIZJ();
            if (!Intrinsics.areEqual(strLIZJ, this.foldStatus) && strLIZJ.length() > 0) {
                onFoldStatusChanged(strLIZJ, mapLJI);
            }
        }
        DeviceDepend deviceDependLIZIZ = AnnieXRuntime.LIZIZ();
        deviceDependLIZIZ.getClass();
        if ((deviceDependLIZIZ instanceof C10MN) && isBreakPointChange(mapLJI)) {
            AnnieXRuntime.LIZIZ().LJI(this, null, mapLJI);
        }
    }
}
