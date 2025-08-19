package com.bytedance.android.anniex.lite.container;

import X.AbstractC1535220pwb;
import X.AbstractC1535330pwm;
import X.C1525890phY;
import X.C1528280plP;
import X.C1534820pvx;
import X.C1534950pwA;
import X.C1534960pwB;
import X.C1535130pwS;
import X.C1535150pwU;
import X.C1535160pwV;
import X.C1535200pwZ;
import X.C1535450pwy;
import X.C1546760qFD;
import X.C21647119gw;
import X.InterfaceC1535210pwa;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.util.LruCache;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.util.AnnieXContainerManager;
import com.bytedance.android.anniex.lite.container.AnnieXLiteContainer;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.api.AnnieXWebApi;
import com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.anniex.worker.AnnieXJSWorkerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.common.DebugConfig;
import com.bytedance.ies.bullet.core.common.DebugInfo;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.service.BaseLynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.lynx.service.ILynxGlobalConfigService;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.ILoadingView;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContextKt;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.LaunchMode;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.service.sdk.param.UrlParam;
import com.bytedance.ies.bullet.ui.common.DebugTagTextView;
import com.bytedance.ies.bullet.ui.common.utils.ScreenInfo;
import com.bytedance.ies.bullet.ui.common.utils.ViewUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostContextDepend;
import com.bytedance.sdk.xbridge.cn.runtime.depend.XBaseRuntime;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public abstract class AnnieXLiteContainer extends C1535130pwS {
    public static final C1535450pwy Companion = new Object() { // from class: X.0pwy
    };
    public C1535150pwU annieLifeCycle;
    public final Lazy annieXContext$delegate;
    public final C1535160pwV builder;
    public final Lazy containerModel$delegate;
    public volatile boolean containerVisible;
    public final Context context;
    public final String currentBid;
    public int currentState;
    public View denyView;
    public final Lazy engine$delegate;
    public View errorView;
    public boolean isNotRelease;
    public boolean isResuming;
    public boolean isRuntimeReady;
    public volatile boolean isVisibility;
    public final C1535200pwZ lifecycleDispatcher;
    public boolean loadSuccess;
    public View loadingView;
    public View noticeView;
    public Drawable originBackground;
    public Integer padAdapterHeight;
    public Integer padAdapterWidth;
    public ViewGroup parentViewGroup;
    public ArrayBlockingQueue<Integer> stateBlockingQueue;
    public AbstractC1535330pwm uiComponent;
    public int usableHeightPrevious;
    public boolean useCustomBackground;

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public String getViewType() {
        return "card";
    }

    public void onWebScrollChanged(int i, int i2, int i3, int i4) {
    }

    public final C1535160pwV getBuilder() {
        return this.builder;
    }

    public final boolean getContainerVisible() {
        return this.containerVisible;
    }

    public final Context getContext() {
        return this.context;
    }

    public final C1535200pwZ getLifecycleDispatcher() {
        return this.lifecycleDispatcher;
    }

    public Scenes getScenes() {
        return Scenes.LitePage;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public Context getSystemContext() {
        return this.context;
    }

    @Override // X.C1535130pwS
    public boolean isVisibility() {
        return this.isVisibility;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public String getBid() {
        return getAnnieXContext().c;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public String getContainerId() {
        return getAnnieXContext().b;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public ContextProviderFactory getContextProviderFactory() {
        return getAnnieXContext().h;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public String getCurrentUrl() {
        return getAnnieXContext().e;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public KitType getKitType() {
        return getAnnieXContext().d;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public Map<String, Long> getPerfMap() {
        return new LinkedHashMap();
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public boolean canGoBack() {
        return getEngine().canGoBack();
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void enterBackground() {
        this.isVisibility = false;
        getEngine().enterBackground();
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void enterForeground() {
        this.isVisibility = true;
        getEngine().enterForeground();
    }

    public final C1528280plP getAnnieXContext() {
        return (C1528280plP) this.annieXContext$delegate.getValue();
    }

    public final BDXContainerModel getContainerModel() {
        return (BDXContainerModel) this.containerModel$delegate.getValue();
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public ISchemaData getCurrentSchema() {
        return getAnnieXContext().f.LIZ;
    }

    public final InterfaceC1535210pwa getEngine() {
        return (InterfaceC1535210pwa) this.engine$delegate.getValue();
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public View getKitView() {
        return getEngine().LIZIZ();
    }

    public final ViewGroup getParentViewGroup() {
        ViewGroup viewGroup = this.parentViewGroup;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("parentViewGroup");
        return null;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public ISchemaData getSchemaData() {
        return getAnnieXContext().f.LIZ;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public WeakReference<Context> getWeakContext() {
        return new WeakReference<>(getAnnieXContext().g);
    }

    private final void transferToTargetState() throws Throwable {
        while (!this.stateBlockingQueue.isEmpty()) {
            Integer statue = this.stateBlockingQueue.take();
            Intrinsics.checkNotNullExpressionValue(statue, "statue");
            changeState(statue.intValue());
        }
    }

    public final void bindWebOnScrollChangeListener() {
        if (getKitView() instanceof SSWebView) {
            View kitView = getKitView();
            Intrinsics.checkNotNull(kitView, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
            ((SSWebView) kitView).setWebScrollListener(new SSWebView.WebScrollListener() { // from class: X.0pwq
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
                public final void onScrollChanged(int i, int i2, int i3, int i4) {
                    this.a.onWebScrollChanged(i, i2, i3, i4);
                }
            });
        }
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public LaunchMode getBDXLaunchMode() {
        LaunchMode value = new C1534820pvx(getAnnieXContext().f.LIZ, null).getValue();
        if (value == null) {
            return LaunchMode.MODE_UNSPECIFIED;
        }
        return value;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public String getBDXTag() {
        return new StringParam(getAnnieXContext().f.LIZ, "bdx_tag", null).getValue();
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void goBack() {
        HybridLogger.INSTANCE.i("AnnieXContainer", "goBack", null, null);
        if (getEngine().canGoBack()) {
            getEngine().goBack();
        } else {
            close();
        }
    }

    @Override // X.C1535130pwS
    public void observerKeyboardStatusChange() {
        Activity activity;
        if (!Intrinsics.areEqual(getViewType(), "card")) {
            Context context = this.context;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                C21647119gw.LIZIZ(activity, new ALambdaS504S0200000_31(activity, this, 6));
            }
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

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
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
            sendEvent(new IEvent() { // from class: X.0pwj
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
        sendEvent(new IEvent() { // from class: X.0pwj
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

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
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

    public final String getUrl() {
        String string;
        BDXContainerModel containerModel = getContainerModel();
        if (containerModel != null) {
            UrlParam urlParam = containerModel.LIZJ;
            if (urlParam != null) {
                Uri value = urlParam.getValue();
                if (value != null && (string = value.toString()) != null) {
                    return string;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("url");
            }
        }
        return "unknown";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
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

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void release() {
        if (!this.isNotRelease) {
            return;
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===release: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        getEngine().release();
        getAnnieXContext().release();
        this.errorView = null;
        this.loadingView = null;
        this.noticeView = null;
        this.denyView = null;
        this.isNotRelease = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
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

    private final void addTagView() throws Throwable {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===addTagView: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        DebugConfig debugConfig = DebugConfig.INSTANCE;
        String str = this.currentBid;
        debugConfig.getClass();
        DebugInfo debugInfoLIZ = DebugConfig.LIZ(str);
        View view = null;
        if (showContainerTag(debugInfoLIZ) && debugInfoLIZ != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.context), R.layout.__res_0x7f0d05be, getParentViewGroup(), false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof DebugTagTextView) {
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 8388661;
            getParentViewGroup().addView(view, layoutParams);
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

    public void addKitView() {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===addKitView: ");
        sb.append(getUrl());
        hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(getParentViewGroup());
        View viewLIZIZ = getEngine().LIZIZ();
        if (viewLIZIZ != null) {
            getParentViewGroup().addView(viewLIZIZ);
            Configuration configuration = this.context.getResources().getConfiguration();
            Intrinsics.checkNotNullExpressionValue(configuration, "context.resources.configuration");
            padAdaptation(viewLIZIZ, configuration, true);
            this.lifecycleDispatcher.LIZ(getUrl(), this);
        }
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
            putState(0);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.lit.con.ann93", "inui", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initUi===>");
            sb2.append(thM1869exceptionOrNullimpl.getMessage());
            hybridLogger2.e("AnnieXContainer", StringBuilderCache.release(sb2), null, null);
        }
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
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
            this.errorView = abstractC1535330pwm.LIZIZ();
        }
        View view = this.errorView;
        if (view != null) {
            getParentViewGroup().addView(view);
            view.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean needAdapterKeyboard() {
        /*
            r5 = this;
            X.0pwa r0 = r5.getEngine()
            android.view.View r0 = r0.LIZIZ()
            boolean r0 = r0 instanceof com.lynx.tasm.LynxView
            r4 = 0
            if (r0 == 0) goto Le
            return r4
        Le:
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r0 = r5.getContainerModel()
            if (r0 == 0) goto L85
            com.bytedance.ies.bullet.service.sdk.param.IntegerParam r0 = r0.LJJIFFI
            if (r0 == 0) goto L80
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L85
            int r2 = r0.intValue()
            r3 = -1
            if (r2 > r3) goto L85
            java.lang.String r1 = r5.getViewType()
            java.lang.String r0 = "page"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L70
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r0 = r5.getContainerModel()
            if (r0 == 0) goto L49
            com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r0.LJJII
            if (r0 == 0) goto L64
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5f
        L49:
            com.bytedance.ies.bullet.service.schema.model.BDXContainerModel r0 = r5.getContainerModel()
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
            r4 = 1
        L63:
            return r4
        L64:
            java.lang.String r0 = "hideStatusBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            goto L49
        L6a:
            java.lang.String r0 = "transStatusBar"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return r4
        L70:
            java.lang.String r1 = r5.getViewType()
            java.lang.String r0 = "popup"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7f
            if (r2 != r3) goto L7f
            r4 = 1
        L7f:
            return r4
        L80:
            java.lang.String r0 = "softInputMode"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L85:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.lite.container.AnnieXLiteContainer.needAdapterKeyboard():boolean");
    }

    private final void updateLynxScreenMetrics() {
        Scenes scenes;
        ScreenInfo screenInfo;
        View viewLIZIZ = getEngine().LIZIZ();
        if (viewLIZIZ != null) {
            SchemaModelUnion schemaModelUnion = getAnnieXContext().f;
            if (Intrinsics.areEqual(getViewType(), "page")) {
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
            Context context = viewLIZIZ.getContext();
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

    public final void setContainerVisible(boolean z) {
        this.containerVisible = z;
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

    private final ContextProviderFactory mergeContext(ContextProviderFactory contextProviderFactory) {
        ContextProviderFactory contextProviderFactory2 = getAnnieXContext().h;
        if (contextProviderFactory != null) {
            contextProviderFactory2.merge(contextProviderFactory);
        }
        return contextProviderFactory2;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public ISchemaData generateSchemaData(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return getAnnieXContext().f.LIZ;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void sendEvent(IEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getEngine().sendEvent(event);
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getEngine().updateData(data);
    }

    private final Uri getUriByBundle(Bundle bundle) {
        Uri uri;
        String string = bundle.getString("__x_inner_schema");
        if (string == null || (uri = Uri.parse(string)) == null) {
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            return EMPTY;
        }
        return uri;
    }

    private final boolean showContainerTag(DebugInfo debugInfo) {
        BulletEnv.Companion companion = BulletEnv.Companion;
        if (companion.getInstance().LIZ && companion.getInstance().LIZIZ && debugInfo.getShowDebugTagView()) {
            return true;
        }
        return false;
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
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
        padAdaptation$default(this, getEngine().LIZIZ(), newConfig, false, 4, null);
        updateLynxScreenMetrics();
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void reload(Map<String, ? extends Object> map) {
        int i;
        if (this.loadSuccess && ((i = this.currentState) == 5 || i == 4)) {
            getEngine().reload();
        } else {
            loadSchema(getUrl(), map);
        }
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void updateData(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        getEngine().updateData(data);
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void updateGlobalProps(Map<String, ? extends Object> globalProps) {
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        getAnnieXContext().i.putAll(globalProps);
        getEngine().updateGlobalProps(globalProps);
    }

    public final void possiblyResizeChildOfContent(int i) {
        View rootView;
        int height;
        int height2;
        View contentView;
        ViewGroup.LayoutParams layoutParams;
        if (needAdapterKeyboard() && (height2 = (height = (rootView = getParentViewGroup().getRootView()).getHeight()) - i) != this.usableHeightPrevious && (contentView = getContentView(rootView)) != null && (layoutParams = contentView.getLayoutParams()) != null) {
            if (i > height / 4) {
                layoutParams.height = height2;
            } else {
                layoutParams.height = height;
            }
            contentView.requestLayout();
            this.usableHeightPrevious = height2;
        }
    }

    public final void putState(final int i) throws InterruptedException {
        Activity activity;
        if (this.parentViewGroup != null) {
            Context context = this.context;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                TimonTransmit.android_app_Activity_runOnUiThread(activity, new Runnable() { // from class: X.0pwl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.a.changeState(i);
                    }
                });
                return;
            }
            return;
        }
        this.stateBlockingQueue.put(Integer.valueOf(i));
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0pwU] */
    public AnnieXLiteContainer(C1535160pwV builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.builder = builder;
        C1535200pwZ c1535200pwZ = new C1535200pwZ();
        AbstractC1535220pwb abstractC1535220pwb = builder.LJFF;
        if (abstractC1535220pwb != null) {
            c1535200pwZ.LIZ.add(abstractC1535220pwb);
        }
        this.lifecycleDispatcher = c1535200pwZ;
        this.containerModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 40));
        this.currentBid = builder.LIZIZ;
        this.context = builder.LIZJ();
        this.annieXContext$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 39));
        this.engine$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 41));
        this.currentState = -1;
        this.stateBlockingQueue = new ArrayBlockingQueue<>(10);
        this.isNotRelease = true;
        this.annieLifeCycle = new AbstractC1535220pwb() { // from class: X.0pwU
            @Override // X.AbstractC1535220pwb
            public final void LIZLLL(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                this.LIZ.getLifecycleDispatcher().LIZLLL(schema, container);
            }

            @Override // X.AbstractC1535220pwb
            public final void LJFF(String schema, IContainer container) throws InterruptedException {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                HybridLogger.INSTANCE.i("AnnieXContainer", "kit_view_destroy", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", schema)), null);
                this.LIZ.putState(6);
                this.LIZ.getLifecycleDispatcher().LJFF(this.LIZ.getUrl(), this.LIZ);
            }

            @Override // X.AbstractC1535220pwb
            public final void LJII(String schema, IContainer container) throws InterruptedException {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===onLoadStart:  ");
                sb.append(schema);
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
                this.LIZ.putState(3);
                super.LJII(schema, container);
            }

            @Override // X.AbstractC1535220pwb
            public final void LJIIIIZZ(String schema, IContainer container) throws InterruptedException {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                AnnieXLiteContainer annieXLiteContainer = this.LIZ;
                annieXLiteContainer.loadSuccess = true;
                annieXLiteContainer.putState(4);
                this.LIZ.getLifecycleDispatcher().LJIIIIZZ(this.LIZ.getUrl(), this.LIZ);
            }

            @Override // X.AbstractC1535220pwb
            public final void LJIIJ(String schema, IContainer container) throws InterruptedException {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===onRuntimeReady:  ");
                sb.append(schema);
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
                this.LIZ.putState(5);
                this.LIZ.getLifecycleDispatcher().LJIIJ(this.LIZ.getUrl(), this.LIZ);
            }

            @Override // X.AbstractC1535220pwb
            public final void LJ(String schema, IContainer container) throws InterruptedException {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("===onKitViewCreate:  ");
                sb.append(schema);
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
                this.LIZ.putState(1);
                this.LIZ.putState(2);
                View kitView = container.getKitView();
                if (kitView != null) {
                    AnnieXLiteContainer annieXLiteContainer = this.LIZ;
                    BDXContainerModel containerModel = annieXLiteContainer.getContainerModel();
                    if (containerModel != null) {
                        UIColorParam uIColorParam = containerModel.LJIIZILJ;
                        if (uIColorParam != null) {
                            Integer value = uIColorParam.getValue();
                            if (value != null) {
                                kitView.setBackgroundColor(value.intValue());
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("webBgColor");
                        }
                    }
                    BDXContainerModel containerModel2 = annieXLiteContainer.getContainerModel();
                    if (containerModel2 != null) {
                        UIColorParam uIColorParam2 = containerModel2.LIZLLL;
                        if (uIColorParam2 != null) {
                            Integer value2 = uIColorParam2.getValue();
                            if (value2 != null) {
                                kitView.setBackgroundColor(value2.intValue());
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("contentBgColor");
                        }
                    }
                    ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
                    String containerId = container.getContainerId();
                    String tag = container.getKitType().getTag();
                    containerStandardMonitorWrapper.getClass();
                    ContainerStandardMonitorWrapper.LIZIZ(containerId, kitView, tag);
                }
                this.LIZ.getLifecycleDispatcher().LJ(this.LIZ.getUrl(), this.LIZ);
                this.LIZ.bindWebOnScrollChangeListener();
            }

            @Override // X.AbstractC1535220pwb
            public final void LJI(String schema, IContainer container, Throwable throwable) throws InterruptedException {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                AnnieXLiteContainer annieXLiteContainer = this.LIZ;
                annieXLiteContainer.loadSuccess = false;
                annieXLiteContainer.putState(4);
                this.LIZ.getLifecycleDispatcher().LJI(this.LIZ.getUrl(), this.LIZ, throwable);
            }
        };
    }

    private final Map<String, Object> completeRenderData(Map<String, ? extends Object> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = getAnnieXContext().b;
        if (str != null) {
            MonitorManager.LIZ.getClass();
            C1546760qFD c1546760qFD = (C1546760qFD) ((LinkedHashMap) MonitorManager.LIZIZ).get(str);
            if (c1546760qFD != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("open_time", Long.valueOf(c1546760qFD.LIZIZ("open_time")));
                linkedHashMap2.put("container_init_start", Long.valueOf(c1546760qFD.LIZIZ("container_init_start")));
                linkedHashMap2.put("container_init_end", Long.valueOf(c1546760qFD.LIZIZ("container_init_end")));
                linkedHashMap.putAll(linkedHashMap2);
                Object obj = linkedHashMap2.get("open_time");
                if (obj != null) {
                    if (Intrinsics.areEqual(this.builder.LIZIZ, "webcast")) {
                        linkedHashMap.put("initTimestamp", obj.toString());
                    } else {
                        linkedHashMap.put("containerInitTime", obj);
                    }
                }
            }
        }
        linkedHashMap.put("page_type_opt", "lite_page");
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        return linkedHashMap;
    }

    public final C1528280plP createAnnieXContext(C1535160pwV c1535160pwV) {
        Uri uriByBundle = getUriByBundle(c1535160pwV.LIZJ);
        String orCreateAnnieXSessionID = IServiceContextKt.getOrCreateAnnieXSessionID(uriByBundle, c1535160pwV.LIZJ);
        LruCache<String, AnnieXWebModel> lruCache = C1525890phY.LIZ;
        SchemaModelUnion schemaModelUnionLIZIZ = C1525890phY.LIZIZ(uriByBundle, this.currentBid, orCreateAnnieXSessionID);
        String string = schemaModelUnionLIZIZ.LIZ.getQueryItems().get("url");
        if (string == null) {
            string = uriByBundle.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        }
        AnnieXJSWorkerManager annieXJSWorkerManager = AnnieXJSWorkerManager.LIZ;
        Context applicationContext = this.context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        String string2 = uriByBundle.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "uri.toString()");
        annieXJSWorkerManager.LJFF((Application) applicationContext, string2);
        Scenes scenes = getScenes();
        String str = this.currentBid;
        Bundle bundle = c1535160pwV.LIZJ;
        Uri uri = Uri.parse(string);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(realUrl)");
        C1528280plP c1528280plP = new C1528280plP(scenes, orCreateAnnieXSessionID, str, bundle, string, C1534960pwB.LIZIZ(uri), schemaModelUnionLIZIZ);
        c1528280plP.g = c1535160pwV.LIZJ();
        return c1528280plP;
    }

    public final InterfaceC1535210pwa createEngine(final C1528280plP c1528280plP) {
        if (c1528280plP.d == KitType.LYNX) {
            return new InterfaceC1535210pwa(this, c1528280plP) { // from class: X.0pkS
                public final C1528280plP LIZ;
                public final IContainer LIZIZ;
                public AnnieXLynxView LIZJ;
                public AnnieXLynxModel LIZLLL;
                public InterfaceC1527760pkZ LJ;
                public TemplateData LJFF;
                public WeakReference<AbstractC1535220pwb> LJI;

                @Override // X.InterfaceC1535210pwa
                public final void LIZ() {
                }

                @Override // X.InterfaceC1535210pwa
                public final boolean canGoBack() {
                    return false;
                }

                @Override // X.InterfaceC1535210pwa
                public final void goBack() {
                }

                @Override // X.InterfaceC1535210pwa
                public final View LIZIZ() {
                    return this.LIZJ;
                }

                @Override // X.InterfaceC1535210pwa
                public final void enterBackground() {
                    AnnieXLynxView annieXLynxView = this.LIZJ;
                    if (annieXLynxView != null) {
                        annieXLynxView.onHide();
                    }
                }

                @Override // X.InterfaceC1535210pwa
                public final void enterForeground() throws JSONException {
                    AnnieXLynxView annieXLynxView = this.LIZJ;
                    if (annieXLynxView != null) {
                        annieXLynxView.onShow();
                    }
                }

                @Override // X.InterfaceC1535210pwa
                public final void release() {
                    AbstractC1535220pwb abstractC1535220pwb;
                    String string;
                    Uri originalUri;
                    AnnieXLynxView annieXLynxView = this.LIZJ;
                    if (annieXLynxView != null) {
                        annieXLynxView.destroy();
                    }
                    InterfaceC1527760pkZ interfaceC1527760pkZ = this.LJ;
                    if (interfaceC1527760pkZ != null) {
                        interfaceC1527760pkZ.onRelease();
                    }
                    WeakReference<AbstractC1535220pwb> weakReference = this.LJI;
                    if (weakReference != null && (abstractC1535220pwb = weakReference.get()) != null) {
                        AnnieXLynxModel annieXLynxModel = this.LIZLLL;
                        if (annieXLynxModel == null || (originalUri = annieXLynxModel.getOriginalUri()) == null || (string = originalUri.toString()) == null) {
                            string = "";
                        }
                        abstractC1535220pwb.LJFF(string, this.LIZIZ);
                    }
                    this.LJI = null;
                }

                @Override // X.InterfaceC1535210pwa
                public final boolean reload() {
                    AbstractC1535220pwb abstractC1535220pwb;
                    String string;
                    Uri originalUri;
                    AnnieXLynxView annieXLynxView = this.LIZJ;
                    if (annieXLynxView == null || this.LIZLLL == null || 1 == 0) {
                        return false;
                    }
                    AnnieXLynxModel annieXLynxModel = this.LIZLLL;
                    Intrinsics.checkNotNull(annieXLynxModel);
                    int i = AnnieXLynxView.w;
                    annieXLynxView.reloadTemplate(annieXLynxModel, null, null);
                    WeakReference<AbstractC1535220pwb> weakReference = this.LJI;
                    if (weakReference != null && (abstractC1535220pwb = weakReference.get()) != null) {
                        AnnieXLynxModel annieXLynxModel2 = this.LIZLLL;
                        if (annieXLynxModel2 == null || (originalUri = annieXLynxModel2.getOriginalUri()) == null || (string = originalUri.toString()) == null) {
                            string = "";
                        }
                        abstractC1535220pwb.LJIIIIZZ(string, this.LIZIZ);
                    }
                    return true;
                }

                @Override // X.InterfaceC1535210pwa
                public final void LIZJ(TemplateData data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    this.LJFF = data;
                }

                @Override // X.InterfaceC1535210pwa
                public final void updateData(Map<String, ? extends Object> data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    AnnieXLynxView annieXLynxView = this.LIZJ;
                    if (annieXLynxView != null) {
                        annieXLynxView.updateData(data);
                    }
                }

                @Override // X.InterfaceC1535210pwa
                public final void updateGlobalProps(Map<String, ? extends Object> globalProps) {
                    Intrinsics.checkNotNullParameter(globalProps, "globalProps");
                    AnnieXLynxView annieXLynxView = this.LIZJ;
                    if (annieXLynxView != null) {
                        annieXLynxView.updateGlobalProps(globalProps);
                    }
                }

                @Override // X.InterfaceC1535210pwa
                public final void sendEvent(IEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    AnnieXLynxView annieXLynxView = this.LIZJ;
                    if (annieXLynxView != null) {
                        annieXLynxView.sendEvent(event.getName(), event.getParams(), true);
                    }
                }

                @Override // X.InterfaceC1535210pwa
                public final void updateData(String data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    AnnieXLynxView annieXLynxView = this.LIZJ;
                    if (annieXLynxView != null) {
                        annieXLynxView.updateData(data);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(c1528280plP, "annieXContext");
                    Intrinsics.checkNotNullParameter(this, "iContainer");
                    this.LIZ = c1528280plP;
                    this.LIZIZ = this;
                }

                @Override // X.InterfaceC1535210pwa
                public final void LIZLLL(String schema, Map map, ContextProviderFactory contextProviderFactory, final C1535150pwU c1535150pwU) {
                    InterfaceC1527760pkZ interfaceC1527760pkZ;
                    AnnieXLynxModel annieXLynxModelLIZIZ;
                    AnnieXLynxView annieXLynxViewLIZIZ;
                    BaseLynxGlobalConfigService baseLynxGlobalConfigService;
                    TemplateBundle templateBundleByUrl;
                    ContextProviderFactory bridgeContextProviderFactory$anniex_release;
                    AnnieXLynxView annieXLynxView;
                    String url;
                    Context context;
                    Intrinsics.checkNotNullParameter(schema, "schema");
                    Uri schema2 = Uri.parse(this.LIZ.e);
                    String sessionId = this.LIZ.b;
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    C1526280piB c1526280piB = C1526280piB.LIZ;
                    IAnnieXLifeCycle iAnnieXLifeCycle = null;
                    if (c1526280piB.LIZ(sessionId) != null && (c1526280piB.LIZ(sessionId) instanceof InterfaceC1527760pkZ)) {
                        Object objLIZ = c1526280piB.LIZ(sessionId);
                        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.bytedance.android.anniex.lite.base.IAnnieXLynxPreloadProvider");
                        interfaceC1527760pkZ = (InterfaceC1527760pkZ) objLIZ;
                    } else {
                        interfaceC1527760pkZ = null;
                    }
                    this.LJ = interfaceC1527760pkZ;
                    String str = this.LIZ.c;
                    Intrinsics.checkNotNullExpressionValue(schema2, "schema");
                    String str2 = this.LIZ.b;
                    InterfaceC1527760pkZ interfaceC1527760pkZ2 = this.LJ;
                    if (interfaceC1527760pkZ2 == null || (annieXLynxModelLIZIZ = interfaceC1527760pkZ2.LIZ(schema2, this.LJFF, str, str2)) == null) {
                        C1527670pkQ c1527670pkQ = C1527670pkQ.LIZ;
                        TemplateData templateData = this.LJFF;
                        c1527670pkQ.getClass();
                        annieXLynxModelLIZIZ = C1527670pkQ.LIZIZ(schema2, templateData, str, str2);
                    }
                    this.LIZLLL = annieXLynxModelLIZIZ;
                    if (annieXLynxModelLIZIZ != null && (context = this.LIZ.g) != null) {
                        annieXLynxViewLIZIZ = AnnieXApi.LIZIZ(AnnieXApi.INSTANCE, context, annieXLynxModelLIZIZ);
                    } else {
                        annieXLynxViewLIZIZ = null;
                    }
                    this.LIZJ = annieXLynxViewLIZIZ;
                    InterfaceC1527760pkZ interfaceC1527760pkZ3 = this.LJ;
                    if (interfaceC1527760pkZ3 != null) {
                        interfaceC1527760pkZ3.m0();
                    }
                    AnnieXLynxView annieXLynxView2 = this.LIZJ;
                    if (annieXLynxView2 != null) {
                        annieXLynxView2.setViewScene$anniex_release(this.LIZ.a);
                    }
                    MonitorManager monitorManager = MonitorManager.LIZ;
                    C1528280plP c1528280plP2 = this.LIZ;
                    String str3 = c1528280plP2.b;
                    String tag = c1528280plP2.a.getTag();
                    monitorManager.getClass();
                    MonitorManager.LJII(str3, tag);
                    IBulletService iBulletService = ServiceCenter.Companion.instance().get(this.LIZ.c, ILynxGlobalConfigService.class);
                    if (iBulletService instanceof BaseLynxGlobalConfigService) {
                        baseLynxGlobalConfigService = (BaseLynxGlobalConfigService) iBulletService;
                    } else {
                        baseLynxGlobalConfigService = null;
                    }
                    if (!IConditionCallKt.getEnableLitePageBidOpt()) {
                        baseLynxGlobalConfigService = null;
                    }
                    AnnieXLynxModel annieXLynxModel = this.LIZLLL;
                    if (this.LIZJ != null ? c1535150pwU != null : c1535150pwU != null) {
                        AnnieXLynxModel annieXLynxModel2 = this.LIZLLL;
                        if (annieXLynxModel2 == null || (url = annieXLynxModel2.getUrl()) == null) {
                            url = "";
                        }
                        c1535150pwU.LJ(url, this.LIZIZ);
                    }
                    AnnieXLynxView annieXLynxView3 = this.LIZJ;
                    if (annieXLynxView3 != null && annieXLynxView3.getIsFromEngine()) {
                        AnnieXLynxModel annieXLynxModel3 = this.LIZLLL;
                        if (annieXLynxModel3 != null) {
                            AnnieXLynxView annieXLynxView4 = this.LIZJ;
                            if (annieXLynxView4 != null) {
                                if (c1535150pwU != null) {
                                    final C1528280plP c1528280plP3 = this.LIZ;
                                    final IContainer iContainer = this.LIZIZ;
                                    iAnnieXLifeCycle = new IAnnieXLifeCycle(c1528280plP3, c1535150pwU, iContainer) { // from class: X.1FqO
                                        public final C1528280plP a;
                                        public final AbstractC1535220pwb b;
                                        public final IContainer c;

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onDataUpdated(AnnieXLynxView annieXLynxView5) {
                                            IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView5);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onPageUpdate(AnnieXLynxView annieXLynxView5) {
                                            IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView5);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                                            IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                                            IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                                            IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTimingSetup(Map<String, Object> map2) {
                                            IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map2);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final String shouldRedirectImageUrl(String str4) {
                                            return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str4);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onFirstScreen(AnnieXLynxView annieXLynxView5) {
                                            this.b.LIZLLL(this.a.e, this.c);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onRuntimeReady(AnnieXLynxView annieXLynxView5) {
                                            this.b.LJIIJ(this.a.e, this.c);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView5, JSONObject jSONObject) {
                                            IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView5, jSONObject);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onPageStart(AnnieXLynxView annieXLynxView5, String str4) {
                                            IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView5, str4);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onReceivedError(AnnieXLynxView annieXLynxView5, String str4) {
                                            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView5, str4);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTemplateReady(String str4, boolean z) {
                                            IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str4, z);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView5, JSONObject jSONObject) {
                                            IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView5, jSONObject);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onReceivedError(AnnieXLynxView annieXLynxView5, LynxError lynxError) {
                                            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView5, lynxError);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView5) {
                                            this.b.LJIIIIZZ(this.a.e, this.c);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadFail(Uri uri, Throwable e) {
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            AbstractC1535220pwb abstractC1535220pwb = this.b;
                                            String string = uri.toString();
                                            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                                            abstractC1535220pwb.LJI(string, this.c, e);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadFailed(AnnieXLynxView annieXLynxView5, String str4) {
                                            this.b.LJI(this.a.e, this.c, new Throwable(str4));
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView5) {
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            AbstractC1535220pwb abstractC1535220pwb = this.b;
                                            String string = uri.toString();
                                            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                                            abstractC1535220pwb.LJII(string, this.c);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onModuleMethodInvoked(String str4, String str5, int i) {
                                            IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str4, str5, i);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTimingUpdate(Map<String, Object> map2, Map<String, Long> map3, String str4) {
                                            IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map2, map3, str4);
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(c1528280plP3, "annieXContext");
                                            Intrinsics.checkNotNullParameter(c1535150pwU, "originLifeCycle");
                                            Intrinsics.checkNotNullParameter(iContainer, "iContainer");
                                            this.a = c1528280plP3;
                                            this.b = c1535150pwU;
                                            this.c = iContainer;
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void loadImage(Context context2, String str4, String str5, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                                            IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str4, str5, f, f2, transformer, completionHandler);
                                        }
                                    };
                                }
                                annieXLynxView4.LJIIJ(annieXLynxModel3, contextProviderFactory, iAnnieXLifeCycle);
                            }
                            if (map != null && (annieXLynxView = this.LIZJ) != null) {
                                annieXLynxView.sendEvent("annie.updateRenderData", map, true);
                            }
                        }
                    } else {
                        AnnieXLynxModel annieXLynxModel4 = this.LIZLLL;
                        if (annieXLynxModel4 != null) {
                            TemplateData globalProps = annieXLynxModel4.getGlobalProps();
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    if (globalProps != null) {
                                        globalProps.put((String) entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                            if (globalProps != null) {
                                globalProps.markConcurrent();
                            }
                            if (baseLynxGlobalConfigService != null && (templateBundleByUrl = baseLynxGlobalConfigService.getTemplateBundleByUrl(schema)) != null && contextProviderFactory != null) {
                                contextProviderFactory.registerHolder(TemplateBundle.class, templateBundleByUrl);
                            }
                            AnnieXLynxView annieXLynxView5 = this.LIZJ;
                            if (annieXLynxView5 != null) {
                                if (c1535150pwU != null) {
                                    final C1528280plP c1528280plP4 = this.LIZ;
                                    final IContainer iContainer2 = this.LIZIZ;
                                    iAnnieXLifeCycle = new IAnnieXLifeCycle(c1528280plP4, c1535150pwU, iContainer2) { // from class: X.1FqO
                                        public final C1528280plP a;
                                        public final AbstractC1535220pwb b;
                                        public final IContainer c;

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onDataUpdated(AnnieXLynxView annieXLynxView52) {
                                            IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView52);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onPageUpdate(AnnieXLynxView annieXLynxView52) {
                                            IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView52);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                                            IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                                            IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                                            IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTimingSetup(Map<String, Object> map2) {
                                            IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map2);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final String shouldRedirectImageUrl(String str4) {
                                            return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str4);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onFirstScreen(AnnieXLynxView annieXLynxView52) {
                                            this.b.LIZLLL(this.a.e, this.c);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onRuntimeReady(AnnieXLynxView annieXLynxView52) {
                                            this.b.LJIIJ(this.a.e, this.c);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView52, JSONObject jSONObject) {
                                            IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView52, jSONObject);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onPageStart(AnnieXLynxView annieXLynxView52, String str4) {
                                            IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView52, str4);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onReceivedError(AnnieXLynxView annieXLynxView52, String str4) {
                                            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView52, str4);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTemplateReady(String str4, boolean z) {
                                            IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str4, z);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView52, JSONObject jSONObject) {
                                            IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView52, jSONObject);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onReceivedError(AnnieXLynxView annieXLynxView52, LynxError lynxError) {
                                            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView52, lynxError);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView52) {
                                            this.b.LJIIIIZZ(this.a.e, this.c);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadFail(Uri uri, Throwable e) {
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            AbstractC1535220pwb abstractC1535220pwb = this.b;
                                            String string = uri.toString();
                                            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                                            abstractC1535220pwb.LJI(string, this.c, e);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadFailed(AnnieXLynxView annieXLynxView52, String str4) {
                                            this.b.LJI(this.a.e, this.c, new Throwable(str4));
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView52) {
                                            Intrinsics.checkNotNullParameter(uri, "uri");
                                            AbstractC1535220pwb abstractC1535220pwb = this.b;
                                            String string = uri.toString();
                                            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
                                            abstractC1535220pwb.LJII(string, this.c);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onModuleMethodInvoked(String str4, String str5, int i) {
                                            IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str4, str5, i);
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void onTimingUpdate(Map<String, Object> map2, Map<String, Long> map3, String str4) {
                                            IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map2, map3, str4);
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(c1528280plP4, "annieXContext");
                                            Intrinsics.checkNotNullParameter(c1535150pwU, "originLifeCycle");
                                            Intrinsics.checkNotNullParameter(iContainer2, "iContainer");
                                            this.a = c1528280plP4;
                                            this.b = c1535150pwU;
                                            this.c = iContainer2;
                                        }

                                        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                                        public final void loadImage(Context context2, String str4, String str5, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                                            IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str4, str5, f, f2, transformer, completionHandler);
                                        }
                                    };
                                }
                                annieXLynxView5.load(annieXLynxModel4, contextProviderFactory, iAnnieXLifeCycle);
                            }
                        }
                    }
                    this.LJI = new WeakReference<>(c1535150pwU);
                    AnnieXLynxView annieXLynxView6 = this.LIZJ;
                    if (annieXLynxView6 != null && (bridgeContextProviderFactory$anniex_release = annieXLynxView6.getBridgeContextProviderFactory$anniex_release()) != null) {
                        this.LIZIZ.onEngineReady(bridgeContextProviderFactory$anniex_release);
                    }
                }
            };
        }
        if (IConditionCallKt.enableAnnieXLoadEngineExpFix() && StringsKt__StringsKt.contains$default((CharSequence) c1528280plP.e, (CharSequence) "template.js", false, 2, (Object) null)) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===createEngine Web error:");
            sb.append(c1528280plP.f.LIZ.getOriginUrl());
            hybridLogger.e("AnnieXContainer", StringBuilderCache.release(sb), null, null);
        }
        return new InterfaceC1535210pwa(this, c1528280plP) { // from class: X.0pi7
            public final C1528280plP LIZ;
            public final IContainer LIZIZ;
            public AnnieXWebKit LIZJ;
            public AnnieXWebModel LIZLLL;
            public InterfaceC1526250pi8 LJ;
            public WeakReference<AbstractC1535220pwb> LJFF;

            @Override // X.InterfaceC1535210pwa
            public final void LIZ() {
            }

            @Override // X.InterfaceC1535210pwa
            public final void enterBackground() {
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit != null) {
                    annieXWebKit.onHide();
                }
            }

            @Override // X.InterfaceC1535210pwa
            public final void enterForeground() {
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit != null) {
                    annieXWebKit.onShow();
                }
            }

            @Override // X.InterfaceC1535210pwa
            public final void goBack() {
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit != null) {
                    annieXWebKit.goBack();
                }
            }

            @Override // X.InterfaceC1535210pwa
            public final View LIZIZ() {
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit != null) {
                    return annieXWebKit.getWebView();
                }
                return null;
            }

            @Override // X.InterfaceC1535210pwa
            public final boolean canGoBack() {
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit != null) {
                    return annieXWebKit.canGoBack();
                }
                return false;
            }

            @Override // X.InterfaceC1535210pwa
            public final boolean reload() {
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit == null || annieXWebKit.getCurrentUri() == null) {
                    return false;
                }
                annieXWebKit.reload();
                return true;
            }

            @Override // X.InterfaceC1535210pwa
            public final void release() {
                AbstractC1535220pwb abstractC1535220pwb;
                String string;
                Uri uri;
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit != null) {
                    annieXWebKit.destroy();
                }
                InterfaceC1526250pi8 interfaceC1526250pi8 = this.LJ;
                if (interfaceC1526250pi8 != null) {
                    interfaceC1526250pi8.onRelease();
                }
                WeakReference<AbstractC1535220pwb> weakReference = this.LJFF;
                if (weakReference != null && (abstractC1535220pwb = weakReference.get()) != null) {
                    AnnieXWebModel annieXWebModel = this.LIZLLL;
                    if (annieXWebModel == null || (uri = annieXWebModel.c) == null || (string = uri.toString()) == null) {
                        string = "";
                    }
                    abstractC1535220pwb.LJFF(string, this.LIZIZ);
                }
            }

            @Override // X.InterfaceC1535210pwa
            public final void LIZJ(TemplateData data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1535210pwa
            public final void updateData(String data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1535210pwa
            public final void updateData(Map<String, ? extends Object> data) {
                Intrinsics.checkNotNullParameter(data, "data");
            }

            @Override // X.InterfaceC1535210pwa
            public final void updateGlobalProps(Map<String, ? extends Object> globalProps) {
                Intrinsics.checkNotNullParameter(globalProps, "globalProps");
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit != null) {
                    annieXWebKit.updateGlobalProps(globalProps);
                }
            }

            @Override // X.InterfaceC1535210pwa
            public final void sendEvent(IEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                AnnieXWebKit annieXWebKit = this.LIZJ;
                if (annieXWebKit != null) {
                    annieXWebKit.sendEvent(event.getName(), event.getParams());
                }
            }

            {
                Intrinsics.checkNotNullParameter(c1528280plP, "annieXContext");
                Intrinsics.checkNotNullParameter(this, "iContainer");
                this.LIZ = c1528280plP;
                this.LIZIZ = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1535210pwa
            public final void LIZLLL(String schema, Map map, ContextProviderFactory contextProviderFactory, final C1535150pwU c1535150pwU) {
                InterfaceC1526250pi8 interfaceC1526250pi8;
                AnnieXWebKit annieXWebKitCreateWebView;
                AnnieXWebModel annieXWebModelLIZJ;
                AnnieXWebKit annieXWebKit;
                AnnieXWebKit annieXWebKit2;
                Context context;
                ContextProviderFactory contextProviderFactory2;
                String str;
                AnnieXWebModel currentModel;
                Intrinsics.checkNotNullParameter(schema, "schema");
                String sessionId = this.LIZ.b;
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                C1526280piB c1526280piB = C1526280piB.LIZ;
                IAnnieXWebLifecycle iAnnieXWebLifecycle = null;
                if (c1526280piB.LIZ(sessionId) != null && (c1526280piB.LIZ(sessionId) instanceof InterfaceC1526250pi8)) {
                    Object objLIZ = c1526280piB.LIZ(sessionId);
                    Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.bytedance.android.anniex.lite.flow.web.IAnnieXWebPreloadProvider");
                    interfaceC1526250pi8 = (InterfaceC1526250pi8) objLIZ;
                } else {
                    interfaceC1526250pi8 = null;
                }
                this.LJ = interfaceC1526250pi8;
                C1528280plP c1528280plP2 = this.LIZ;
                Context context2 = c1528280plP2.g;
                if (context2 != null) {
                    String bid = c1528280plP2.c;
                    if (interfaceC1526250pi8 != null && (annieXWebKitCreateWebView = interfaceC1526250pi8.o0()) != null) {
                        String sessionId2 = annieXWebKitCreateWebView.getSessionId();
                        if (sessionId2 != null) {
                            ContainerStandardMonitorWrapper.INSTANCE.getClass();
                            ContainerStandardMonitorWrapper.LIZ(sessionId2, "is_from_engine", "true");
                        }
                        if (IConditionCallKt.enableFlowUpdateContext() && (currentModel = annieXWebKitCreateWebView.getCurrentModel()) != null) {
                            currentModel.l.setContext(context2);
                        }
                    } else {
                        LruCache<String, AnnieXWebModel> lruCache = C1525890phY.LIZ;
                        Intrinsics.checkNotNullParameter(bid, "bid");
                        annieXWebKitCreateWebView = AnnieXWebApi.INSTANCE.createWebView(context2, bid);
                    }
                } else {
                    annieXWebKitCreateWebView = null;
                }
                this.LIZJ = annieXWebKitCreateWebView;
                InterfaceC1526250pi8 interfaceC1526250pi82 = this.LJ;
                if (interfaceC1526250pi82 != null) {
                    interfaceC1526250pi82.m0();
                }
                AnnieXWebKit annieXWebKit3 = this.LIZJ;
                if (annieXWebKit3 != null) {
                    annieXWebKit3.setViewScene$anniex_release(this.LIZ.a);
                }
                if (c1535150pwU != null) {
                    AnnieXWebModel annieXWebModel = this.LIZLLL;
                    if (annieXWebModel == null || (str = annieXWebModel.b) == null) {
                        str = "";
                    }
                    c1535150pwU.LJ(str, this.LIZIZ);
                }
                Uri schema2 = Uri.parse(this.LIZ.e);
                C1528280plP c1528280plP3 = this.LIZ;
                String str2 = c1528280plP3.c;
                String str3 = c1528280plP3.b;
                Intrinsics.checkNotNullExpressionValue(schema2, "schema");
                InterfaceC1526250pi8 interfaceC1526250pi83 = this.LJ;
                if (interfaceC1526250pi83 == null || (annieXWebModelLIZJ = interfaceC1526250pi83.n0(schema2, str2, str3)) == null) {
                    annieXWebModelLIZJ = C1525890phY.LIZJ(schema2, str2, str3);
                }
                this.LIZLLL = annieXWebModelLIZJ;
                MonitorManager monitorManager = MonitorManager.LIZ;
                C1528280plP c1528280plP4 = this.LIZ;
                String str4 = c1528280plP4.b;
                String tag = c1528280plP4.a.getTag();
                monitorManager.getClass();
                MonitorManager.LJII(str4, tag);
                if (this.LIZLLL != null) {
                    AnnieXWebModel annieXWebModel2 = this.LIZLLL;
                    if (annieXWebModel2 != null) {
                        Map<String, Object> globalProps = annieXWebModel2.getGlobalProps();
                        if (map != null) {
                            for (Map.Entry entry : map.entrySet()) {
                                if (globalProps != 0) {
                                    globalProps.put(entry.getKey(), entry.getValue());
                                }
                            }
                        }
                        Context context3 = this.LIZ.g;
                        if (context3 != null && (annieXWebKit = this.LIZJ) != null) {
                            if (annieXWebKit.isFromPreload()) {
                                SSWebView webView = annieXWebKit.getWebView();
                                if (webView != null && (context = webView.getContext()) != null && (context instanceof MutableContextWrapper)) {
                                    ((MutableContextWrapper) context).setBaseContext(context3);
                                }
                                if (IConditionCallKt.enableFlowPageCloseFix() && contextProviderFactory != null) {
                                    annieXWebKit.getContextProviderFactory().merge(contextProviderFactory);
                                }
                                if (c1535150pwU != null && (annieXWebKit.getPreloadStickLifeCycle() instanceof InterfaceC1526260pi9)) {
                                    IAnnieXWebLifecycle preloadStickLifeCycle = annieXWebKit.getPreloadStickLifeCycle();
                                    Intrinsics.checkNotNull(preloadStickLifeCycle, "null cannot be cast to non-null type com.bytedance.android.anniex.lite.container.IStickWebLifeCycle");
                                    ((InterfaceC1526260pi9) preloadStickLifeCycle).LIZ(this.LIZIZ, c1535150pwU);
                                }
                                annieXWebKit.flushStatus$anniex_release();
                                if (map != null && (annieXWebKit2 = this.LIZJ) != null) {
                                    annieXWebKit2.sendEvent("annie.updateRenderData", map);
                                }
                            } else {
                                if (c1535150pwU != null) {
                                    final C1528280plP c1528280plP5 = this.LIZ;
                                    final IContainer iContainer = this.LIZIZ;
                                    iAnnieXWebLifecycle = new IAnnieXWebLifecycle(c1528280plP5, c1535150pwU, iContainer) { // from class: X.0pwe
                                        public final C1528280plP LIZ;
                                        public final AbstractC1535220pwb LIZIZ;
                                        public final IContainer LIZJ;

                                        @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                                        public final void onLoadStart(String str5, WebView webView2) {
                                            AbstractC1535220pwb abstractC1535220pwb = this.LIZIZ;
                                            if (str5 == null) {
                                                str5 = this.LIZ.e;
                                            }
                                            abstractC1535220pwb.LJII(str5, this.LIZJ);
                                        }

                                        @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                                        public final void onLoadUriSuccess(String str5, WebView webView2) {
                                            AbstractC1535220pwb abstractC1535220pwb = this.LIZIZ;
                                            if (str5 == null) {
                                                str5 = this.LIZ.e;
                                            }
                                            abstractC1535220pwb.LJIIIIZZ(str5, this.LIZJ);
                                        }

                                        @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                                        public final void onRuntimeReady(String str5, WebView webView2) {
                                            AbstractC1535220pwb abstractC1535220pwb = this.LIZIZ;
                                            if (str5 == null) {
                                                str5 = this.LIZ.e;
                                            }
                                            abstractC1535220pwb.LJIIJ(str5, this.LIZJ);
                                        }

                                        @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                                        public final void onViewDestroy(String str5, WebView webView2, Throwable th) {
                                            AbstractC1535220pwb abstractC1535220pwb = this.LIZIZ;
                                            if (str5 == null) {
                                                str5 = this.LIZ.e;
                                            }
                                            abstractC1535220pwb.LJIIIZ(str5);
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(c1528280plP5, "annieXContext");
                                            Intrinsics.checkNotNullParameter(c1535150pwU, "originLifeCycle");
                                            Intrinsics.checkNotNullParameter(iContainer, "iContainer");
                                            this.LIZ = c1528280plP5;
                                            this.LIZIZ = c1535150pwU;
                                            this.LIZJ = iContainer;
                                        }

                                        @Override // com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle
                                        public final void onLoadFail(String str5, WebView webView2, Throwable e) {
                                            Intrinsics.checkNotNullParameter(e, "e");
                                            AbstractC1535220pwb abstractC1535220pwb = this.LIZIZ;
                                            if (str5 == null) {
                                                str5 = this.LIZ.e;
                                            }
                                            abstractC1535220pwb.LJI(str5, this.LIZJ, e);
                                        }
                                    };
                                }
                                if (contextProviderFactory == null) {
                                    contextProviderFactory = new ContextProviderFactory();
                                }
                                annieXWebKit.loadUri(context3, iAnnieXWebLifecycle, annieXWebModel2, contextProviderFactory);
                            }
                        }
                    }
                    AnnieXWebKit annieXWebKit4 = this.LIZJ;
                    if (this.LIZ.g != null || c1535150pwU != null) {
                    }
                }
                this.LJFF = new WeakReference<>(c1535150pwU);
                AnnieXWebKit annieXWebKit5 = this.LIZJ;
                if (annieXWebKit5 != null && (contextProviderFactory2 = annieXWebKit5.getContextProviderFactory()) != null) {
                    this.LIZIZ.onEngineReady(contextProviderFactory2);
                }
            }
        };
    }

    public final void changeState(int i) throws Throwable {
        FrameLayout.LayoutParams layoutParams;
        this.currentState = i;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 4) {
                        if (i == 5) {
                            this.isRuntimeReady = true;
                            if (this.isResuming) {
                                getEngine().enterForeground();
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
                addKitView();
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
                    AbstractC1535330pwm abstractC1535330pwm = this.uiComponent;
                    if (abstractC1535330pwm == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("uiComponent");
                        abstractC1535330pwm = null;
                    }
                    View viewLIZJ = abstractC1535330pwm.LIZJ();
                    this.loadingView = viewLIZJ;
                    if (viewLIZJ != null) {
                        ViewGroup.LayoutParams layoutParams2 = viewLIZJ.getLayoutParams();
                        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                            layoutParams.gravity = 17;
                        }
                        getParentViewGroup().addView(viewLIZJ);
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

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void updateScreenMetrics(int i, int i2) {
        getEngine().LIZ();
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void loadSchema(String schema, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        loadSchema(schema, map, null, this.annieLifeCycle);
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public void onVisibleChange(final boolean z, Boolean bool) {
        if (z == this.containerVisible) {
            return;
        }
        this.containerVisible = z;
        sendEvent(new IEvent() { // from class: X.0pwc
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return "pageVisibilityChange";
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() throws JSONException {
                String str;
                JSONObject jSONObject = new JSONObject();
                boolean z2 = z;
                AnnieXLiteContainer annieXLiteContainer = this;
                jSONObject.put("visible", z2);
                if (!Intrinsics.areEqual(annieXLiteContainer.getViewType(), "card")) {
                    AbstractC1535330pwm abstractC1535330pwm = annieXLiteContainer.uiComponent;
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
    }

    @Override // X.C1535130pwS, com.bytedance.android.anniex.base.container.IContainer
    public <T> void registerWeakHolder(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ContextProviderFactory contextProviderFactory = getAnnieXContext().h;
        if (contextProviderFactory != null) {
            contextProviderFactory.registerWeakHolder(clazz, t2);
        }
    }

    public final void sendKeyboardStatusChangeEvent(boolean z, int i) throws JSONException {
        final JSONObject jSONObject = new JSONObject();
        jSONObject.put("visible", z);
        jSONObject.put("height", i);
        sendEvent(new IEvent(jSONObject) { // from class: X.0pws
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
        sendEvent(new IEvent(jSONObject) { // from class: X.0pwu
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

    private final void padAdaptation(View view, Configuration configuration, boolean z) {
        Scenes scenes;
        FrameLayout.LayoutParams layoutParams;
        if (view == null) {
            return;
        }
        if (Intrinsics.areEqual(getViewType(), "page")) {
            scenes = Scenes.AbsActivity;
        } else {
            scenes = Scenes.PopupFragment;
        }
        if (C1534950pwA.LIZLLL(getAnnieXContext().f, scenes, true)) {
            if (z) {
                C1534950pwA.LJIIIZ(this.currentBid, getAnnieXContext().f, configuration, false);
            }
            Pair pairLJII = C1534950pwA.LJII(this.currentBid, this.context, getAnnieXContext().f, scenes, configuration, false);
            Integer num = (Integer) pairLJII.getFirst();
            Integer num2 = (Integer) pairLJII.getSecond();
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                if (num != null) {
                    layoutParams.width = num.intValue();
                }
                if (num2 != null) {
                    layoutParams.height = num2.intValue();
                }
                if (!C1534950pwA.LJFF(getAnnieXContext().f.LIZ, scenes) && !C1534950pwA.LJ(getAnnieXContext().f.LIZ, scenes)) {
                    layoutParams.gravity = 17;
                } else {
                    layoutParams.gravity = 1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("kitView set size : width=");
                sb.append(num);
                sb.append(",height=");
                sb.append(num2);
                hybridLogger.i("AnnieXContainer", StringBuilderCache.release(sb), null, null);
            }
            this.padAdapterWidth = C1534950pwA.LIZ;
            this.padAdapterHeight = C1534950pwA.LIZIZ;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("padAdaptation : current scenes=");
        sb2.append(getViewType());
        sb2.append(",padAdapterWidth=");
        sb2.append(this.padAdapterWidth);
        sb2.append(",padAdapterHeight=");
        sb2.append(this.padAdapterHeight);
        hybridLogger2.i("AnnieXContainer", StringBuilderCache.release(sb2), null, null);
    }

    @Override // X.C1535130pwS
    public void loadSchema(String schema, Map<String, ? extends Object> map, ContextProviderFactory contextProviderFactory, AbstractC1535220pwb abstractC1535220pwb) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        String str = getAnnieXContext().b;
        if (str != null) {
            MonitorManager.LIZ.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            MonitorManager.LJJL(str, MonitorManager.LIZIZ).LIZJ(Long.valueOf(jCurrentTimeMillis), "container_init_end");
            ContainerStandardMonitorWrapper.INSTANCE.collect(str, "container_init_end", Long.valueOf(jCurrentTimeMillis));
            SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
            SLContainerTiming sLContainerTiming = SLContainerTiming.ContainerInitEnd;
            sLMonitorCompat.getClass();
            SLMonitorCompat.LIZLLL(str, sLContainerTiming, jCurrentTimeMillis);
            String value = SLMonitorCompat.ViewType.Page.getValue();
            if (SLMonitorCompat.LIZIZ) {
                Uri schemaUri = Uri.parse(schema);
                Intrinsics.checkNotNullExpressionValue(schemaUri, "schemaUri");
                SLMonitorCompat.LJIIJ(schemaUri, str, SLMonitorCompat.LJI(schemaUri), value);
            }
        }
        getEngine().LIZLLL(schema, completeRenderData(map), mergeContext(contextProviderFactory), this.annieLifeCycle);
    }

    public static /* synthetic */ void padAdaptation$default(AnnieXLiteContainer annieXLiteContainer, View view, Configuration configuration, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = false;
            }
            annieXLiteContainer.padAdaptation(view, configuration, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: padAdaptation");
    }
}
