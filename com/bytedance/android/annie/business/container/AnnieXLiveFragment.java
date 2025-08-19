package com.bytedance.android.annie.business.container;

import X.AbstractC1432180nGP;
import X.AbstractC1535220pwb;
import X.AbstractC1535720pxP;
import X.C056G;
import X.C0HJM;
import X.C0W8E;
import X.C0XNP;
import X.C1482780oa1;
import X.C1482800oa3;
import X.C1483000oaN;
import X.C1535500px3;
import X.C1535540px7;
import X.C1538060q1B;
import X.C1538560q1z;
import X.C1538690q2C;
import X.C1538770q2K;
import X.C1538830q2Q;
import X.C1538860q2T;
import X.C1538960q2d;
import X.C1539010q2i;
import X.C1539130q2u;
import X.C1539170q2y;
import X.C1539340q3F;
import X.C1539370q3I;
import X.C1539460q3R;
import X.InterfaceC1418980mv7;
import X.InterfaceC1423080n1j;
import X.InterfaceC1482660oZp;
import X.InterfaceC1535690pxM;
import X.InterfaceC1538470q1q;
import X.InterfaceC1538840q2R;
import X.InterfaceC1539310q3C;
import X.InterfaceC646602Xl;
import X.ViewOnAttachStateChangeListenerC1539030q2k;
import X.ViewTreeObserverOnGlobalLayoutListenerC1538870q2U;
import Y.AConsumerS118S0100000_31;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.FragmentCustomMonitorKey;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.business.container.AnnieXLiveFragment;
import com.bytedance.android.annie.business.container.view.CustomViewUtils;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.android.annie.monitor.SlardarMonitorUtils;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.view.FullscreenVideoFrame;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.android.anniex.detect.AnnieXBlankDetectorManager;
import com.bytedance.android.anniex.detect.AnnieXBlankDetectorManager$lastViewHashCodes$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.juggle.log.PermissionDialogMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AnnieXLiveFragment extends HybridFragment implements WeakHandler.IHandler, InterfaceC1423080n1j, IInnerHybridFragment {
    public static final C1539370q3I Companion = new Object() { // from class: X.0q3I
    };
    public C1538560q1z _annieXLiveFragmentModel;
    public C1538770q2K annieXLiveLifeCycle;
    public C1539460q3R annieXLiveLynxViewClient;
    public C0W8E annieXLiveWebViewClient;
    public final C1538960q2d backPressedCallBack;
    public final C1538860q2T backPressedCallbackForDetect;
    public boolean isCreateBySystem;
    public AnnieXLiveContext mAnnieXLiveContext;
    public C1538690q2C mAnnieXLivePopAndPageComm;
    public FullscreenVideoFrame mCustomLayout;
    public View mCustomView;
    public WebChromeClient.CustomViewCallback mCustomViewCallback;
    public FrameLayout mFloatView;
    public int mHybridCardScrollY;
    public AbstractC1432180nGP mLoadingSubFragmentProxy;
    public boolean mModStatusBar;
    public View mNavBarShareView;
    public InterfaceC1535690pxM mPageContainer;
    public List<InterfaceC1418980mv7> mPendingJSBridgeListeners;
    public ViewTreeObserver.OnPreDrawListener mPreDrawListener;
    public View mRootView;
    public ISchemaData mSchemaData;
    public IHybridComponent.IOnScrollChangeListener mScrollListener;
    public final Handler mainHandler;
    public int preLength;
    public boolean profileShown;
    public String mCurrentUrl = "";
    public final AnnieXLiveFragment$mPageComponent$1 mPageComponent = new AbstractC1535720pxP() { // from class: com.bytedance.android.annie.business.container.AnnieXLiveFragment$mPageComponent$1
        @Override // X.AbstractC1535330pwm
        public final boolean LJ() {
            Annie.LIZ.getClass();
            return Annie.LIZIZ;
        }

        @Override // X.AbstractC1535330pwm
        public final void LIZ() {
            this.LIZ.requireActivity().finish();
        }

        @Override // X.AbstractC1535330pwm
        public final View LIZJ() {
            ViewGroup frameLayout;
            Context contextRequireContext = this.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            View view = this.LIZ.mRootView;
            if (view == null || (frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ay8)) == null) {
                frameLayout = new FrameLayout(contextRequireContext);
            }
            return CustomViewUtils.LIZIZ(contextRequireContext, this.LIZ.getBizKey(), new ALambdaS915S0100000_31(this.LIZ, 13), frameLayout);
        }

        @Override // X.AbstractC1535330pwm
        public final View LIZIZ() {
            ViewGroup frameLayout;
            StringParam stringParam;
            String value;
            Context contextRequireContext = this.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            View view = this.LIZ.mRootView;
            if (view == null || (frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ay8)) == null) {
                frameLayout = new FrameLayout(contextRequireContext);
            }
            C1538560q1z c1538560q1z = this.LIZ._annieXLiveFragmentModel;
            String str = "default";
            if (c1538560q1z != null && (stringParam = c1538560q1z.LIZIZ) != null && (value = stringParam.getValue()) != null) {
                str = value;
            }
            return CustomViewUtils.LIZ(frameLayout, contextRequireContext, this.LIZ.mPageContainer, MapsKt__MapsKt.hashMapOf(TuplesKt.to("theme", str), TuplesKt.to("is_popup", "false"), TuplesKt.to("is_bottom_popup", "false")), this.LIZ.getBizKey());
        }

        @Override // X.AbstractC1535330pwm
        public final void LIZLLL(boolean z) {
            setEnabled(z);
        }
    };
    public C1539170q2y configModel = new C1539170q2y(false, false);
    public final Lazy<ViewTreeObserverOnGlobalLayoutListenerC1538870q2U> mGlobalLayoutListener = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 8));
    public final Lazy<ViewOnAttachStateChangeListenerC1539030q2k> mOnAttachStateListener = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 9));
    public int mPullUpState = -1;
    public final Boolean disableWebViewLoad = AnnieConfigSettingKeys.DISABLE_WEB_VIEW_RETRY_RESOURCE.LIZ();
    public final CompositeDisposable visibleChangeDisposes = new CompositeDisposable();

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/annie/business/container/AnnieXLiveFragment";
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnnieXLiveFragment";
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    public void handlePullStateChange(int i) {
    }

    public boolean inIgnoreArea(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public boolean isAnnieXFragment() {
        return true;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public boolean isFullScreen() {
        return true;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public boolean isPopup() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_annie_business_container_AnnieXLiveFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC1423080n1j
    public void onRefresh() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_bytedance_android_annie_business_container_AnnieXLiveFragment_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(this, i, strArr, iArr);
    }

    public boolean pullUpAdapterStatusBar() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    @Deprecated(message = "该回调由WebComponent 触发，融合容器不需要")
    public void registerLifecycleListener(HybridFragment.ILifeCycleListener lifecycleListener) {
        Intrinsics.checkNotNullParameter(lifecycleListener, "lifecycleListener");
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    @Deprecated(message = "没有业务调用，已废弃")
    public <T> void sendJsEventWithCache(String name, T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
    }

    private final String getUrl() {
        return this.mCurrentUrl;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void close() throws JSONException {
        closeActivity();
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void closeByReplace() throws JSONException {
        closeActivity();
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public AbstractC1432180nGP getLoadingFragment() {
        return this.mLoadingSubFragmentProxy;
    }

    public final C1538560q1z getMAnnieXLiveFragmentModel() {
        return this._annieXLiveFragmentModel;
    }

    public final FrameLayout getMFloatView() {
        return this.mFloatView;
    }

    public final boolean getMModStatusBar() {
        return this.mModStatusBar;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void cancelLoading() {
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.hideLoading();
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public boolean disableDragDown() {
        if (this.mHybridCardScrollY > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q2Q] */
    public final C1538830q2Q getContainerLifecycle() {
        return new AbstractC1535220pwb() { // from class: X.0q2Q
            @Override // X.AbstractC1535220pwb
            public final void LJ(String schema, IContainer container) {
                C1538780q2L c1538780q2L;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJ(schema, container);
                C1538690q2C c1538690q2C = this.LIZ.mAnnieXLivePopAndPageComm;
                if (c1538690q2C != null && (c1538780q2L = c1538690q2C.q) != null) {
                    c1538780q2L.LJ(schema, container);
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LJII(String schema, IContainer container) {
                C1538780q2L c1538780q2L;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJII(schema, container);
                C1538690q2C c1538690q2C = this.LIZ.mAnnieXLivePopAndPageComm;
                if (c1538690q2C != null && (c1538780q2L = c1538690q2C.q) != null) {
                    c1538780q2L.LJII(schema, container);
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LIZ(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LIZ(schema, container);
                View kitView = container.getKitView();
                if (kitView != null) {
                    AnnieXLiveFragment annieXLiveFragment = this.LIZ;
                    if (kitView instanceof SSWebView) {
                        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIEX_WEBCAST_EMBED_COMPONENT.LIZ();
                        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIEX_WEBCAST_EMBED_COMPONENT.value");
                        if (boolLIZ.booleanValue()) {
                            TTWebViewExtension tTWebViewExtension = new TTWebViewExtension((WebView) kitView);
                            if (tTWebViewExtension.enableFeature("mixrender_embed_mode", true)) {
                                tTWebViewExtension.addPluginFactory(new C2338881GaB(annieXLiveFragment.getHybridComponent()));
                                tTWebViewExtension.addPluginFactory(new C2338891GaC());
                            }
                        }
                    }
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LJIIIIZZ(String schema, IContainer container) {
                ISchemaData iSchemaData;
                int iIntValue;
                C1538780q2L c1538780q2L;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJIIIIZZ(schema, container);
                C1538690q2C c1538690q2C = this.LIZ.mAnnieXLivePopAndPageComm;
                if (c1538690q2C != null && (c1538780q2L = c1538690q2C.q) != null) {
                    c1538780q2L.LJIIIIZZ(schema, container);
                }
                Boolean boolLIZ = AnnieConfigSettingKeys.ANNIEX_FIX_FRAGMENT_WEB_BG_COLOR.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIEX_FIX_FRAGMENT_WEB_BG_COLOR.value");
                if (boolLIZ.booleanValue() && (iSchemaData = this.LIZ.mSchemaData) != null) {
                    String value = new StringParam(iSchemaData, "web_bg_color", null).getValue();
                    Integer value2 = new IntegerParam(iSchemaData, "bundle_web_view_background_color", null).getValue();
                    View kitView = container.getKitView();
                    if (kitView != null) {
                        if (value2 != null) {
                            iIntValue = value2.intValue();
                        } else {
                            iIntValue = -1;
                        }
                        kitView.setBackgroundColor(C1538720q2F.LIZ(iIntValue, 0, value));
                    }
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LIZJ(String schema, AnnieXContainer container, Throwable throwable) {
                C1538780q2L c1538780q2L;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.LIZJ(schema, container, throwable);
                C1538690q2C c1538690q2C = this.LIZ.mAnnieXLivePopAndPageComm;
                if (c1538690q2C != null && (c1538780q2L = c1538690q2C.q) != null) {
                    c1538780q2L.LIZJ(schema, container, throwable);
                }
            }

            @Override // X.AbstractC1535220pwb
            public final void LJI(String schema, IContainer container, Throwable throwable) {
                C1538780q2L c1538780q2L;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                super.LJI(schema, container, throwable);
                C1538690q2C c1538690q2C = this.LIZ.mAnnieXLivePopAndPageComm;
                if (c1538690q2C != null && (c1538780q2L = c1538690q2C.q) != null) {
                    c1538780q2L.LJI(schema, container, throwable);
                }
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q3F] */
    public final C1539340q3F getLynxViewClient() {
        return new LynxViewClient() { // from class: X.0q3F
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q2i] */
    public final C1539010q2i getWebViewClient() {
        return new WebViewClient() { // from class: X.0q2i
            @Override // android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                C1538810q2O c1538810q2O;
                super.onPageFinished(webView, str);
                C1538690q2C c1538690q2C = this.LIZ.mAnnieXLivePopAndPageComm;
                if (c1538690q2C != null && (c1538810q2O = c1538690q2C.r) != null) {
                    c1538810q2O.onPageFinished(webView, str);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                C1538810q2O c1538810q2O;
                super.onPageStarted(webView, str, bitmap);
                C1538690q2C c1538690q2C = this.LIZ.mAnnieXLivePopAndPageComm;
                if (c1538690q2C != null && (c1538810q2O = c1538690q2C.r) != null) {
                    c1538810q2O.onPageStarted(webView, str, bitmap);
                }
            }
        };
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    @Deprecated(message = "不建议使用，请联系@jintai.001", replaceWith = @ReplaceWith(expression = "release()", imports = {}))
    public void handRelease() {
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.LJIIZILJ();
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void release() {
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.LJIIZILJ();
        }
    }

    private final void bindCustomEvent() {
        FullscreenVideoFrame fullscreenVideoFrame = this.mCustomLayout;
        if (fullscreenVideoFrame != null) {
            fullscreenVideoFrame.setListener(new C056G() { // from class: X.0q39
                @Override // X.C056G
                public final void onHideFullscreenVideoFrame() {
                    this.LIZ.onHideCustomView4Web();
                }
            });
        }
    }

    private final AnnieXLiveHybridComponent getAnnieXLiveComponent() {
        IHybridComponent mAnnieCard = getMAnnieCard();
        if (mAnnieCard instanceof AnnieXLiveHybridComponent) {
            return (AnnieXLiveHybridComponent) mAnnieCard;
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void back() {
        AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
        if (annieXLiveComponent != null) {
            annieXLiveComponent.goBack();
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public String getBizKey() {
        String bizKey;
        AnnieXLiveContext annieXLiveContext = this.mAnnieXLiveContext;
        if (annieXLiveContext == null || (bizKey = annieXLiveContext.getBizKey()) == null) {
            return "host";
        }
        return bizKey;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.visibleChangeDisposes.dispose();
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.LJIIJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onStart();
        }
    }

    public final boolean needAdapterStatusBarColor() {
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_PULL_UP_ADAPTER_STATUS_BAR.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_PULL_UP_ADAPTER_STATUS_BAR.value");
        if (boolLIZ.booleanValue() && pullUpAdapterStatusBar()) {
            return true;
        }
        return false;
    }

    private final void bindOnBackPressedCallback() {
        if (this.mPageContainer != null) {
            AnnieXBlankDetectorManager$lastViewHashCodes$1 annieXBlankDetectorManager$lastViewHashCodes$1 = AnnieXBlankDetectorManager.LIZ;
            if (AnnieXBlankDetectorManager.LIZ(this.mSchemaData) != null) {
                setEnabled(true);
            }
        }
        requireActivity().getOnBackPressedDispatcher().addCallback(this, this.backPressedCallbackForDetect);
        requireActivity().getOnBackPressedDispatcher().addCallback(this, this.backPressedCallBack);
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public boolean canBackPresse() {
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            AnnieXBlankDetectorManager$lastViewHashCodes$1 annieXBlankDetectorManager$lastViewHashCodes$1 = AnnieXBlankDetectorManager.LIZ;
            AnnieXBlankDetectorManager.LIZJ(interfaceC1535690pxM.getKitView(), this.mSchemaData);
        }
        InterfaceC1535690pxM interfaceC1535690pxM2 = this.mPageContainer;
        if (interfaceC1535690pxM2 != null) {
            boolean zCanBackPress = interfaceC1535690pxM2.canBackPress();
            if (!zCanBackPress) {
                setEnabled(true);
            }
            return zCanBackPress;
        }
        return true;
    }

    public final void onHideCustomView4Web() {
        HybridLogger.INSTANCE.i("AnnieXLiveFragment", "===onHideCustomView===", null, null);
        if (this.mCustomView == null) {
            this.mCustomViewCallback = null;
            return;
        }
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.LJIIJ(false);
        }
        FullscreenVideoFrame fullscreenVideoFrame = this.mCustomLayout;
        if (fullscreenVideoFrame == null) {
            return;
        }
        fullscreenVideoFrame.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(fullscreenVideoFrame, this.mCustomView);
        this.mCustomView = null;
        UIUtils.requestOrienation(getActivity(), false);
        WebChromeClient.CustomViewCallback customViewCallback = this.mCustomViewCallback;
        if (customViewCallback == null) {
            return;
        }
        customViewCallback.onCustomViewHidden();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.visibleChangeDisposes.add(Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31(this, 4), new AConsumerS118S0100000_31(this, 5)));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.annie.business.container.AnnieXLiveFragment$mPageComponent$1] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0q2d] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0q2T] */
    public AnnieXLiveFragment() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AnnieXLiveFragment_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        this.backPressedCallBack = new OnBackPressedCallback() { // from class: X.0q2d
            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                InterfaceC1535690pxM interfaceC1535690pxM = this.LIZ.mPageContainer;
                if (interfaceC1535690pxM != null) {
                    interfaceC1535690pxM.canBackPress();
                }
                HybridLogger.INSTANCE.i("AnnieXLiveFragment", "=====intercept backPress=====", null, null);
                try {
                    C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.con.AnnieXLiveFragment$backPressedCallBack$1", "com_bytedance_android_annie_business_container_AnnieXLiveFragment$backPressedCallBack$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                }
            }

            {
                super(false);
            }
        };
        this.backPressedCallbackForDetect = new OnBackPressedCallback() { // from class: X.0q2T
            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                try {
                    try {
                        AnnieXLiveFragment annieXLiveFragment = this.LIZ;
                        InterfaceC1535690pxM interfaceC1535690pxM = annieXLiveFragment.mPageContainer;
                        if (interfaceC1535690pxM != null) {
                            AnnieXBlankDetectorManager$lastViewHashCodes$1 annieXBlankDetectorManager$lastViewHashCodes$1 = AnnieXBlankDetectorManager.LIZ;
                            AnnieXBlankDetectorManager.LIZJ(interfaceC1535690pxM.getKitView(), annieXLiveFragment.mSchemaData);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.con.AnnieXLiveFragment$backPressedCallbackForDetect$1", "com_bytedance_android_annie_business_container_AnnieXLiveFragment$backPressedCallbackForDetect$1__handleOnBackPressed$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleOnBackPressed error:");
                        sb.append(e.getMessage());
                        hybridLogger.e("AnnieXLiveFragment", StringBuilderCache.release(sb), null, null);
                    }
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.ann.bu.con.AnnieXLiveFragment$backPressedCallbackForDetect$1", "com_bytedance_android_annie_business_container_AnnieXLiveFragment$backPressedCallbackForDetect$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } finally {
                    setEnabled(false);
                    this.LIZ.requireActivity().getOnBackPressedDispatcher().onBackPressed();
                }
            }

            {
                super(false);
            }
        };
    }

    private final void closeActivity() throws JSONException {
        String strLIZIZ;
        C1538560q1z c1538560q1z = this._annieXLiveFragmentModel;
        if (c1538560q1z != null && (strLIZIZ = c1538560q1z.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            if (Intrinsics.areEqual(Uri.parse(strLIZIZ).getQueryParameter("intercept_back"), ProfileManager.VERSION)) {
                AnnieXLiveHybridComponent annieXLiveComponent = getAnnieXLiveComponent();
                if (annieXLiveComponent != null) {
                    annieXLiveComponent.sendJsEvent("H5_webcastPageQuit", new JSONObject());
                    return;
                }
                return;
            }
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            activity.finish();
            return;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return;
        }
        activity2.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        View view;
        ViewTreeObserver viewTreeObserver;
        super.onDestroy();
        this.annieXLiveLifeCycle = null;
        this.annieXLiveLynxViewClient = null;
        this.annieXLiveWebViewClient = null;
        this.mPendingJSBridgeListeners = null;
        View view2 = this.mRootView;
        if (view2 != null) {
            view2.removeOnAttachStateChangeListener(this.mOnAttachStateListener.getValue());
        }
        ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.mPreDrawListener;
        if (onPreDrawListener != null && (view = this.mRootView) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, onPreDrawListener);
        }
        if (needAdapterStatusBarColor() && C1482800oa3.LJI) {
            C1482800oa3.LIZIZ().getClass();
            if (C1482780oa1.LIZ.LJIIJ && this.mModStatusBar) {
                C0HJM.LJFF(getActivity());
                this.mModStatusBar = false;
            }
        }
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onDestroy();
        }
        release();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addCardAndBindEvent() {
        /*
            r9 = this;
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r5 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "url"
            java.lang.String r0 = r9.getUrl()
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.android.annie.param.AnnieXLiveContext r0 = r9.mAnnieXLiveContext
            r4 = 0
            if (r0 == 0) goto Lbd
            com.bytedance.ies.bullet.base.utils.logger.LoggerContext r1 = r0.getLogContext()
        L19:
            java.lang.String r0 = "addCardAndBindEvent"
            java.lang.String r3 = "AnnieXLiveFragment"
            r5.i(r3, r0, r2, r1)
            android.content.Context r8 = r9.getContext()
            java.lang.String r6 = "message"
            if (r8 == 0) goto L96
            X.0pxM r7 = r9.mPageContainer
            if (r7 == 0) goto L96
            X.0q1z r2 = r9._annieXLiveFragmentModel
            if (r2 == 0) goto L7f
            com.bytedance.android.annie.param.AnnieXLiveContext r1 = r9.mAnnieXLiveContext
            if (r1 == 0) goto L7f
            com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent r0 = new com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent
            r0.<init>(r8, r7, r2, r1)
            r9.setMAnnieCard(r0)
            X.0q2C r2 = r9.mAnnieXLivePopAndPageComm
            if (r2 == 0) goto L4d
            com.bytedance.android.annie.api.card.IHybridComponent r1 = r9.getMAnnieCard()
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent r1 = (com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent) r1
            r2.n = r1
        L4d:
            com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent r1 = r9.getAnnieXLiveComponent()
            if (r1 == 0) goto L69
            r9.bindCustomEvent()
            r9.bindCallback(r1)
            java.util.List<X.0mv7> r0 = r9.mPendingJSBridgeListeners
            r1.LJ(r0)
            com.bytedance.android.annie.bridge.JSBridgeManager r1 = r1.g
            if (r1 == 0) goto L69
            X.0q2C r0 = r9.mAnnieXLivePopAndPageComm
            if (r0 == 0) goto L69
            r0.LJIILLIIL(r1, r9)
        L69:
            java.lang.String r0 = r9.containerId()
            com.bytedance.android.annie.container.fragment.AnnieFragmentManager.LIZLLL(r0, r9)
            com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent r1 = r9.getAnnieXLiveComponent()
            if (r1 == 0) goto L7f
            java.lang.String r0 = r9.mCurrentUrl
            r1.load(r0, r4)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L96
        L7f:
            java.lang.String r0 = "addCardAndBindEvent:_annieXLiveFragmentModel is null"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.android.annie.param.AnnieXLiveContext r0 = r9.mAnnieXLiveContext
            if (r0 == 0) goto Lbb
            com.bytedance.ies.bullet.base.utils.logger.LoggerContext r1 = r0.getLogContext()
        L91:
            java.lang.String r0 = "_annieXLiveFragmentModel_init_error"
            r5.e(r3, r0, r2, r1)
        L96:
            com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent r0 = r9.getAnnieXLiveComponent()
            if (r0 != 0) goto Lb3
            java.lang.String r0 = "onViewCreated: AnnieXLiveComponent create fail"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.android.annie.param.AnnieXLiveContext r0 = r9.mAnnieXLiveContext
            if (r0 == 0) goto Lae
            com.bytedance.ies.bullet.base.utils.logger.LoggerContext r4 = r0.getLogContext()
        Lae:
            java.lang.String r0 = "AnnieXLiveComponent_create_error"
            r5.e(r3, r0, r1, r4)
        Lb3:
            X.0q2C r0 = r9.mAnnieXLivePopAndPageComm
            if (r0 == 0) goto Lba
            r0.LIZJ()
        Lba:
            return
        Lbb:
            r1 = r4
            goto L91
        Lbd:
            r1 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.business.container.AnnieXLiveFragment.addCardAndBindEvent():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void parseArgs() {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.business.container.AnnieXLiveFragment.parseArgs():void");
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void closeWithFrom(boolean z) {
        close();
    }

    public final void setMFloatView(FrameLayout frameLayout) {
        this.mFloatView = frameLayout;
    }

    public final void setMModStatusBar(boolean z) {
        this.mModStatusBar = z;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, X.InterfaceC1486820ogX
    public void setRadius(float f) {
        getAnnieXLiveComponent();
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.mScrollListener = l;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void enableClose(boolean z) {
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.interceptBackPress(!z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public <T extends InterfaceC646602Xl> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) Annie.LJIIIZ(clazz, getBizKey());
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onConfigurationChanged(newConfig);
        }
    }

    @Override // X.InterfaceC1423080n1j
    public void onInjectShareInfo(ShareInfo shareInfo) {
        View view = this.mNavBarShareView;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void realVisibleChange(boolean z) {
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.onVisibleChange(z, Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public void registerOnRequestPermissionsCallBack(InterfaceC1539310q3C onRequestPermissionsCallBack) {
        Intrinsics.checkNotNullParameter(onRequestPermissionsCallBack, "onRequestPermissionsCallBack");
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.g = onRequestPermissionsCallBack;
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void reloadTemplate(Map<String, ? extends Object> map) {
        AnnieXLiveHybridComponent annieXLiveHybridComponent;
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null && (annieXLiveHybridComponent = c1538690q2C.n) != null) {
            annieXLiveHybridComponent.reloadTemplate(map);
        }
    }

    public final void setAnnieXLiveContext(AnnieXLiveContext annieXLiveContext) {
        this.mAnnieXLiveContext = annieXLiveContext;
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null && annieXLiveContext != null) {
            c1538690q2C.c = annieXLiveContext;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        if (bundle != null && bundle.getString("annie_x_inner_bundle_schema") != null) {
            super.setArguments(bundle);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setCloseByGesture(boolean z) {
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.b.interceptBackPress(!z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridNavBarColor(String navBarColor) {
        Intrinsics.checkNotNullParameter(navBarColor, "navBarColor");
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.LJIIIIZZ(navBarColor);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridStatusBarBgColor(String statusBarBgColor) {
        Intrinsics.checkNotNullParameter(statusBarBgColor, "statusBarBgColor");
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.setStatusBarBgColor(statusBarBgColor);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridStatusFontMode(String statusFontMode) {
        Intrinsics.checkNotNullParameter(statusFontMode, "statusFontMode");
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.setStatusFontMode(statusFontMode);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.setTitle(title);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridTitleColor(String titleColor) {
        Intrinsics.checkNotNullParameter(titleColor, "titleColor");
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.LJIILL(titleColor);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.setUserVisibleHint(z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.LJIJ(listener);
            return;
        }
        List<InterfaceC1418980mv7> list = this.mPendingJSBridgeListeners;
        if (list != null) {
            list.add(listener);
        } else {
            this.mPendingJSBridgeListeners = CollectionsKt__CollectionsKt.mutableListOf(listener);
        }
    }

    private final void bindCallback(AnnieXLiveHybridComponent annieXLiveHybridComponent) {
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindAnnieCardCallbackNew: ");
        sb.append(getUrl());
        C0XNP.LIZIZ(hybridLogger, "AnnieXLiveFragment", StringBuilderCache.release(sb), this.mAnnieXLiveContext);
        new IHybridComponent.IOnScrollChangeListener() { // from class: X.0q2m
            @Override // com.bytedance.android.annie.api.card.IHybridComponent.IOnScrollChangeListener
            public final void onScrollChange(IHybridComponent iHybridComponent, int i, int i2, int i3, int i4) {
                InterfaceC1535690pxM interfaceC1535690pxM;
                InterfaceC1535690pxM interfaceC1535690pxM2;
                AnnieXLiveFragment annieXLiveFragment = this.LIZ;
                annieXLiveFragment.mHybridCardScrollY = i2;
                if (i2 > 0) {
                    if ((annieXLiveFragment.mPullUpState == 3 || annieXLiveFragment.isFullScreen()) && (interfaceC1535690pxM2 = this.LIZ.mPageContainer) != null) {
                        interfaceC1535690pxM2.LJIIJ(true);
                    }
                } else if (i2 == 0 && (interfaceC1535690pxM = annieXLiveFragment.mPageContainer) != null) {
                    interfaceC1535690pxM.LJIIJ(false);
                }
                IHybridComponent.IOnScrollChangeListener iOnScrollChangeListener = this.LIZ.mScrollListener;
                if (iOnScrollChangeListener != null) {
                    iOnScrollChangeListener.onScrollChange(iHybridComponent, i, i2, i3, i4);
                }
            }
        };
        annieXLiveHybridComponent.getClass();
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIEX_WEB_SHOW_CUSTOMVIEW.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIEX_WEB_SHOW_CUSTOMVIEW.value");
        if (boolLIZ.booleanValue() && annieXLiveHybridComponent.hybridType() == IHybridComponent.HybridType.H5) {
            annieXLiveHybridComponent.registerLifecycleCallback(new C1538060q1B() { // from class: X.0q2q
                @Override // X.C1538060q1B
                public final void LJIILLIIL() {
                    this.LIZIZ.onHideCustomView4Web();
                }

                {
                    super(null);
                }

                @Override // X.C1538060q1B
                public final void LJJIFFI(WebView webView) {
                    Intrinsics.checkNotNullParameter(webView, "webView");
                    C1422730n1A.LIZ("on webview created");
                }

                @Override // X.C1538060q1B
                public final void LJJI(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                    this.LIZIZ.onShowCustomView4Web(view, customViewCallback);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onActivityCreated(bundle);
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_FIX_SCREEN_HEIGHT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_FIX_SCREEN_HEIGHT.value");
        if (boolLIZ.booleanValue() && isFullScreen()) {
            final View view = this.mRootView;
            if (view != null) {
                this.mPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0q2z
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(view.getViewTreeObserver(), this);
                        this.addCardAndBindEvent();
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                };
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view.getViewTreeObserver(), this.mPreDrawListener);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            addCardAndBindEvent();
            return;
        }
        addCardAndBindEvent();
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        LoggerContext logContext;
        InterfaceC1538840q2R commonLifecycle;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        AnnieX annieX = AnnieX.INSTANCE;
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(this, 14);
        annieX.getClass();
        C1535540px7 c1535540px7 = new C1535540px7();
        aLambdaS915S0100000_31.invoke(c1535540px7);
        C1535500px3 c1535500px3 = new C1535500px3(c1535540px7);
        C1538770q2K c1538770q2K = this.annieXLiveLifeCycle;
        if (c1538770q2K != null) {
            c1538770q2K.LIZLLL = c1535500px3;
        }
        C1539460q3R c1539460q3R = this.annieXLiveLynxViewClient;
        if (c1539460q3R != null) {
            c1539460q3R.d = c1535500px3;
        }
        C0W8E c0w8e = this.annieXLiveWebViewClient;
        if (c0w8e != null) {
            c0w8e.LIZLLL = c1535500px3;
        }
        c1535500px3.LJIILJJIL(this.mPageComponent);
        this.mPageContainer = c1535500px3;
        AnnieXLiveContext annieXLiveContext = this.mAnnieXLiveContext;
        if (annieXLiveContext != null && (commonLifecycle = annieXLiveContext.getCommonLifecycle()) != null) {
            commonLifecycle.onContainerInitEnd();
        }
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.onAttachToWindow();
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        AnnieXLiveContext annieXLiveContext2 = this.mAnnieXLiveContext;
        if (annieXLiveContext2 != null) {
            logContext = annieXLiveContext2.getLogContext();
        } else {
            logContext = null;
        }
        hybridLogger.i("AnnieXLiveFragment", "container_init_end", null, logContext);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        LoggerContext logContext;
        LoggerContext logContext2;
        String str;
        LoggerContext logContext3;
        super.onCreate(bundle);
        LoggerContext logContext4 = null;
        if (!C1482800oa3.LJI) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", "===onCreate: 未初始化直播"));
            AnnieXLiveContext annieXLiveContext = this.mAnnieXLiveContext;
            if (annieXLiveContext != null) {
                logContext4 = annieXLiveContext.getLogContext();
            }
            hybridLogger.e("AnnieXLiveFragment", "AnnieManager_init_error", mapMapOf, logContext4);
            return;
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        AnnieXLiveContext annieXLiveContext2 = this.mAnnieXLiveContext;
        if (annieXLiveContext2 != null) {
            logContext = annieXLiveContext2.getLogContext();
        } else {
            logContext = null;
        }
        hybridLogger2.i("AnnieXLiveFragment", "on_create", null, logContext);
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.onCreate(bundle);
        }
        parseArgs();
        if (this.mAnnieXLiveContext == null) {
            Map<String, ? extends Object> mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", "mAnnieXLiveContext is null"));
            AnnieXLiveContext annieXLiveContext3 = this.mAnnieXLiveContext;
            if (annieXLiveContext3 != null) {
                logContext3 = annieXLiveContext3.getLogContext();
            } else {
                logContext3 = null;
            }
            hybridLogger2.e("AnnieXLiveFragment", "mAnnieXLiveContext_init_error", mapMapOf2, logContext3);
            ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
            String strContainerId = containerId();
            containerStandardMonitorWrapper.getClass();
            ContainerStandardMonitorWrapper.LIZJ(null, strContainerId, "AnnieXLiveFragment mAnnieXLiveContext is null");
        }
        C1538560q1z c1538560q1z = this._annieXLiveFragmentModel;
        if (c1538560q1z != null) {
            String strLIZIZ = c1538560q1z.LIZIZ();
            Set<String> set = SlardarMonitorUtils.LIZ;
            if (hybridType() == IHybridComponent.HybridType.LYNX) {
                str = "lynx";
            } else {
                str = "H5";
            }
            SlardarMonitorUtils.LIZ(strLIZIZ, this, str);
        }
        C1538560q1z c1538560q1z2 = this._annieXLiveFragmentModel;
        if (c1538560q1z2 == null || c1538560q1z2.LIZIZ() == null) {
            Map<String, ? extends Object> mapMapOf3 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", "mAnnieXLiveFragmentModel.url is null"));
            AnnieXLiveContext annieXLiveContext4 = this.mAnnieXLiveContext;
            if (annieXLiveContext4 != null) {
                logContext2 = annieXLiveContext4.getLogContext();
            } else {
                logContext2 = null;
            }
            hybridLogger2.e("AnnieXLiveFragment", "mAnnieXLiveFragmentModel_url_error", mapMapOf3, logContext2);
            ContainerStandardMonitorWrapper containerStandardMonitorWrapper2 = ContainerStandardMonitorWrapper.INSTANCE;
            String strContainerId2 = containerId();
            containerStandardMonitorWrapper2.getClass();
            ContainerStandardMonitorWrapper.LIZJ(null, strContainerId2, "AnnieXLiveFragment mAnnieXLiveFragmentModel.url is null");
        }
        bindOnBackPressedCallback();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onViewCreated(view, bundle);
        }
    }

    public final <T> void registerWeakHolder(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.registerWeakHolder(clazz, t2);
        }
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public void requestPermissionsProxy(String[] permissions, int i) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        INVOKESPECIAL_com_bytedance_android_annie_business_container_AnnieXLiveFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(this, permissions, i);
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Annie.LJIIL(clazz, obj, getBizKey());
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void load(String str, Map<String, ? extends Object> map) {
        setCustomMonitorKey(FragmentCustomMonitorKey.HasReload, Integer.valueOf(isLoaded() ? 1 : 0));
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load: ");
        sb.append(getUrl());
        C0XNP.LIZIZ(hybridLogger, "AnnieXLiveFragment", StringBuilderCache.release(sb), this.mAnnieXLiveContext);
        super.load(str, map);
    }

    public final void onShowCustomView4Web(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        C1483000oaN c1483000oaN;
        HybridLogger.INSTANCE.i("AnnieXLiveFragment", "===onShowCustomView===", null, null);
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(getBizKey());
        if (annieBizConfig != null && (c1483000oaN = annieBizConfig.LIZ) != null && !c1483000oaN.LIZJ) {
            return;
        }
        if (this.mCustomView != null) {
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
                return;
            }
            return;
        }
        InterfaceC1535690pxM interfaceC1535690pxM = this.mPageContainer;
        if (interfaceC1535690pxM != null) {
            interfaceC1535690pxM.LJIIJ(false);
        }
        this.mCustomViewCallback = customViewCallback;
        FullscreenVideoFrame fullscreenVideoFrame = this.mCustomLayout;
        if (fullscreenVideoFrame != null) {
            fullscreenVideoFrame.addView(view);
        }
        this.mCustomView = view;
        UIUtils.requestOrienation(getActivity(), true);
        FullscreenVideoFrame fullscreenVideoFrame2 = this.mCustomLayout;
        if (fullscreenVideoFrame2 != null) {
            fullscreenVideoFrame2.setVisibility(0);
        }
        FullscreenVideoFrame fullscreenVideoFrame3 = this.mCustomLayout;
        if (fullscreenVideoFrame3 != null) {
            fullscreenVideoFrame3.requestFocus();
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setCustomMonitorKey(FragmentCustomMonitorKey key, Object value) {
        String monitorID;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            AnnieXLiveContext annieXLiveContext = c1538690q2C.c;
            if (annieXLiveContext != null) {
                monitorID = annieXLiveContext.getMonitorID();
            } else {
                monitorID = null;
            }
            Intrinsics.checkNotNull(monitorID);
            InterfaceC1538470q1q interfaceC1538470q1qLJJJLIIL = ((InterfaceC1482660oZp) c1538690q2C.LJ(InterfaceC1482660oZp.class)).LJJJLIIL();
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCustomMonitorKey ");
            sb.append(key);
            sb.append(", value: ");
            sb.append(value);
            sb.append(", monitorId: ");
            sb.append(monitorID);
            C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb), c1538690q2C.c);
            int i = C1539130q2u.LIZ[key.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "has_reload", value.toString());
                                AnnieXLiveContext annieXLiveContext2 = c1538690q2C.c;
                                if (annieXLiveContext2 != null && (bundle5 = annieXLiveContext2.getBundle()) != null) {
                                    bundle5.putString("has_reload", value.toString());
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "is_prerender", value.toString());
                        AnnieXLiveContext annieXLiveContext3 = c1538690q2C.c;
                        if (annieXLiveContext3 == null || (bundle4 = annieXLiveContext3.getBundle()) == null) {
                            return;
                        }
                        bundle4.putString("is_prerender", value.toString());
                        return;
                    }
                    interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "is_user_open", value.toString());
                    AnnieXLiveContext annieXLiveContext4 = c1538690q2C.c;
                    if (annieXLiveContext4 == null || (bundle3 = annieXLiveContext4.getBundle()) == null) {
                        return;
                    }
                    bundle3.putString("is_user_open", value.toString());
                    return;
                }
                interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "is_container_preload", value.toString());
                AnnieXLiveContext annieXLiveContext5 = c1538690q2C.c;
                if (annieXLiveContext5 == null || (bundle2 = annieXLiveContext5.getBundle()) == null) {
                    return;
                }
                bundle2.putString("is_container_preload", value.toString());
                return;
            }
            if (c1538690q2C.s) {
                return;
            }
            c1538690q2C.s = true;
            if (value instanceof Long) {
                Number number = (Number) value;
                interfaceC1538470q1qLJJJLIIL.LIZ(monitorID, "open_time", number.longValue());
                AnnieXLiveContext annieXLiveContext6 = c1538690q2C.c;
                if (annieXLiveContext6 == null || (bundle = annieXLiveContext6.getBundle()) == null) {
                    return;
                }
                bundle.putLong("real_open_time", number.longValue());
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setCustomMonitorKey ");
            sb2.append(key);
            sb2.append(", typeof value is not Long, do nothing");
            C0XNP.LIZIZ(hybridLogger, "AnnieXLivePopAndPageComm", StringBuilderCache.release(sb2), c1538690q2C.c);
        }
    }

    public void com_bytedance_android_annie_business_container_AnnieXLiveFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onActivityResult(i, i2, intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_annie_business_container_AnnieXLiveFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(HybridFragment hybridFragment, String[] strArr, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            hybridFragment.requestPermissions(strArr, i);
        } else {
            PermissionDialogMonitor.LIZ(strArr);
            hybridFragment.requestPermissions(strArr, i);
        }
    }

    public void com_bytedance_android_annie_business_container_AnnieXLiveFragment__onRequestPermissionsResult$___twin___(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(i, permissions, grantResults);
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.LJIILL(i, permissions, grantResults);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d025a, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(this.mOnAttachStateListener.getValue());
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.mCustomLayout = (FullscreenVideoFrame) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ay9);
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.LIZ(this.mRootView);
        }
        this.mFloatView = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i_n_res_0x7f0a3fbf);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, X.InterfaceC1486820ogX
    public void setRadius(float f, float f2, float f3, float f4) {
        getAnnieXLiveComponent();
    }

    public static void com_bytedance_android_annie_business_container_AnnieXLiveFragment_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(AnnieXLiveFragment annieXLiveFragment, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        annieXLiveFragment.com_bytedance_android_annie_business_container_AnnieXLiveFragment__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }
}
