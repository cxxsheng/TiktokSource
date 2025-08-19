package com.bytedance.android.live.browser.webview.fragment;

import X.C1455140nrR;
import X.C1460550o0A;
import X.C1481490oXw;
import X.C1481510oXy;
import X.C1481520oXz;
import X.C1481670oYE;
import X.C1481740oYL;
import X.C1482290oZE;
import X.C1486500og1;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1774606qT;
import X.C2035207rP;
import X.C2035307rQ;
import X.C2359291HGy;
import X.C442650HHg;
import X.C937270aOA;
import X.C944710aaA;
import X.InterfaceC1418980mv7;
import X.InterfaceC1421370myy;
import X.InterfaceC1426560n7L;
import X.InterfaceC918970Zue;
import X.InterfaceC945780abt;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.business.container.AnnieXLiveDialog;
import com.bytedance.android.annie.container.dialog.BaseDialogFragment;
import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.ICustomWebViewMonitor;
import com.bytedance.android.live.browser.jsbridge.newmethods.SetContainerResultModel;
import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.WebDialogFragmentForAnnie;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.WebDialogRecorder;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.config.AppConfig;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class WebDialogFragmentForAnnie extends BaseWebDialogFragment implements IVideoFloatManager.AutoFloatEnable, InterfaceC1421370myy {
    public static final C1481520oXz Companion = new Object() { // from class: X.0oXz
    };
    public ICustomWebViewMonitor customMonitor;
    public C1482290oZE h5Service;
    public InterfaceC1426560n7L jsBridgeService;
    public C1486500og1 lynxCallback;
    public BaseHybridParamVo mBaseHybridParamVo;
    public HybridDialog mBrowserFragment;
    public C1481490oXw mMonitor;
    public PopupHybridParamVo mPopupHybridParamVo;
    public String mUrlStr;
    public Function0<Unit> onDestroyCallback;

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/browser/webview/fragment/WebDialogFragmentForAnnie";
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WebDialogFragmentForAnnie";
    }

    public final C1482290oZE getH5Service() {
        return this.h5Service;
    }

    public final InterfaceC1426560n7L getJsBridgeService() {
        return this.jsBridgeService;
    }

    private final Uri createSchemaUri() {
        Object objInvoke;
        String str = this.mUrlStr;
        PopupHybridParamVo popupHybridParamVo = this.mPopupHybridParamVo;
        BaseHybridParamVo baseHybridParamVo = this.mBaseHybridParamVo;
        AnonymousClass1 anonymousClass1 = (AnonymousClass1) new Function3<String, PopupHybridParamVo, BaseHybridParamVo, Uri>() { // from class: com.bytedance.android.live.browser.webview.fragment.WebDialogFragmentForAnnie.createSchemaUri.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Uri invoke(String str2, PopupHybridParamVo popupHybridParamVo2, BaseHybridParamVo baseHybridParamVo2) {
                Uri uriCreateH5SchemeByUrl;
                String url = str2;
                PopupHybridParamVo popVo = popupHybridParamVo2;
                BaseHybridParamVo baseVo = baseHybridParamVo2;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(popVo, "popVo");
                Intrinsics.checkNotNullParameter(baseVo, "baseVo");
                if (!TextUtils.isEmpty(baseVo.H)) {
                    return Uri.parse(baseVo.H);
                }
                if (baseVo.b.ordinal() == BaseHybridParamVo.HybridType.LYNX.ordinal()) {
                    uriCreateH5SchemeByUrl = AnnieHelper.createLynxSchemeByUrl(url);
                } else {
                    uriCreateH5SchemeByUrl = AnnieHelper.createH5SchemeByUrl(url);
                }
                Uri.Builder builderBuildUpon = uriCreateH5SchemeByUrl.buildUpon();
                builderBuildUpon.appendQueryParameter("width", String.valueOf(popVo.getWidth()));
                builderBuildUpon.appendQueryParameter("height", String.valueOf(popVo.getHeight()));
                builderBuildUpon.appendQueryParameter("horizontal_width", String.valueOf(popVo.getHorizontalWidth()));
                builderBuildUpon.appendQueryParameter("horizontal_height", String.valueOf(popVo.getHorizontalHeight()));
                builderBuildUpon.appendQueryParameter("horizontal_height_percent", String.valueOf(popVo.getHorizontalHeightPercent()));
                builderBuildUpon.appendQueryParameter("horizontal_width_percent", String.valueOf(popVo.getHorizontalWidthPercent()));
                builderBuildUpon.appendQueryParameter("margin", String.valueOf(popVo.getMargin()));
                builderBuildUpon.appendQueryParameter("radius", String.valueOf(popVo.getRadius()));
                builderBuildUpon.appendQueryParameter("radius_top_left", String.valueOf(popVo.getRadiusTopLeft()));
                builderBuildUpon.appendQueryParameter("radius_top_right", String.valueOf(popVo.getRadiusTopRight()));
                builderBuildUpon.appendQueryParameter("radius_bottom_left", String.valueOf(popVo.getRadiusBottomLeft()));
                builderBuildUpon.appendQueryParameter("radius_bottom_right", String.valueOf(popVo.getRadiusBottomRight()));
                if (popVo.getGravity() == 80) {
                    builderBuildUpon.appendQueryParameter("gravity", "bottom");
                }
                builderBuildUpon.appendQueryParameter("use_bottom_close", String.valueOf(popVo.getUseBottomClose()));
                builderBuildUpon.appendQueryParameter("landscape_custom_height", String.valueOf(popVo.getLandScapeCustomHeight()));
                builderBuildUpon.appendQueryParameter("landscape_custom_width", String.valueOf(popVo.getLandScapeCustomWidth()));
                builderBuildUpon.appendQueryParameter("landscape_custom_gravity", String.valueOf(popVo.getLandScapeCustomGravity()));
                builderBuildUpon.appendQueryParameter("show_dim", String.valueOf(popVo.getShowDim()));
                builderBuildUpon.appendQueryParameter("height_percent", String.valueOf(popVo.getHeightPercent()));
                builderBuildUpon.appendQueryParameter("width_percent", String.valueOf(popVo.getWidthPercent()));
                builderBuildUpon.appendQueryParameter("rate_height", String.valueOf(popVo.getRateHeight()));
                builderBuildUpon.appendQueryParameter("up_offset_height", String.valueOf(popVo.getUpOffsetHeight()));
                builderBuildUpon.appendQueryParameter("up_status_bar_bg_color", String.valueOf(popVo.getUpStatusBarBgColor()));
                builderBuildUpon.appendQueryParameter("open_animate", String.valueOf(popVo.getNeedAnimation()));
                builderBuildUpon.appendQueryParameter("mask_alpha", String.valueOf(popVo.getMaskAlpha()));
                builderBuildUpon.appendQueryParameter("close_icon_position", String.valueOf(popVo.getUpCloseIconPosition()));
                builderBuildUpon.appendQueryParameter("type", "popup");
                return builderBuildUpon.build();
            }
        };
        if (str != null && popupHybridParamVo != null && baseHybridParamVo != null) {
            objInvoke = anonymousClass1.invoke(str, popupHybridParamVo, baseHybridParamVo);
        } else {
            objInvoke = null;
        }
        return (Uri) objInvoke;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public void finish() {
        LiveAnnieFragment liveAnnieFragment;
        HybridDialog hybridDialog = this.mBrowserFragment;
        IHybridComponent hybridComponent = null;
        if (hybridDialog != null) {
            hybridComponent = hybridDialog.getHybridComponent();
        }
        if ((hybridComponent instanceof LiveAnnieFragment) && (liveAnnieFragment = (LiveAnnieFragment) hybridComponent) != null) {
            liveAnnieFragment.finish();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public String getRequestPage() {
        LiveAnnieFragment liveAnnieFragment;
        String requestPage;
        HybridDialog hybridDialog = this.mBrowserFragment;
        IHybridComponent hybridComponent = null;
        if (hybridDialog != null) {
            hybridComponent = hybridDialog.getHybridComponent();
        }
        if (!(hybridComponent instanceof LiveAnnieFragment) || (liveAnnieFragment = (LiveAnnieFragment) hybridComponent) == null || (requestPage = liveAnnieFragment.getRequestPage()) == null) {
            return "WebDialogFragmentForAnnie";
        }
        return requestPage;
    }

    @Override // X.InterfaceC1421370myy
    public void hideLiveFloatWindow() {
        LiveAnnieFragment liveAnnieFragment;
        HybridDialog hybridDialog = this.mBrowserFragment;
        IHybridComponent hybridComponent = null;
        if (hybridDialog != null) {
            hybridComponent = hybridDialog.getHybridComponent();
        }
        if ((hybridComponent instanceof LiveAnnieFragment) && (liveAnnieFragment = (LiveAnnieFragment) hybridComponent) != null) {
            liveAnnieFragment.hideLiveFloatWindow();
        }
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public boolean isAutoFloatEnable() {
        LiveAnnieFragment liveAnnieFragment;
        HybridDialog hybridDialog = this.mBrowserFragment;
        IHybridComponent hybridComponent = null;
        if (hybridDialog != null) {
            hybridComponent = hybridDialog.getHybridComponent();
        }
        if ((hybridComponent instanceof LiveAnnieFragment) && (liveAnnieFragment = (LiveAnnieFragment) hybridComponent) != null) {
            return liveAnnieFragment.isAutoFloatEnable();
        }
        return false;
    }

    @Override // X.InterfaceC1421370myy
    public boolean isShowLiveFloatWindow() {
        LiveAnnieFragment liveAnnieFragment;
        HybridDialog hybridDialog = this.mBrowserFragment;
        IHybridComponent hybridComponent = null;
        if (hybridDialog != null) {
            hybridComponent = hybridDialog.getHybridComponent();
        }
        if ((hybridComponent instanceof LiveAnnieFragment) && (liveAnnieFragment = (LiveAnnieFragment) hybridComponent) != null) {
            return liveAnnieFragment.isShowLiveFloatWindow();
        }
        return false;
    }

    private final void getPullDownCloseFromUrlIfNeeded() {
        BaseHybridParamVo baseHybridParamVo;
        PopupHybridParamVo popupHybridParamVo = this.mPopupHybridParamVo;
        if (popupHybridParamVo != null && (popupHybridParamVo.getGravity() & 80) == 80) {
            try {
                String queryParameter = Uri.parse(this.mUrlStr).getQueryParameter("pull_down_close");
                if (queryParameter != null && (baseHybridParamVo = this.mBaseHybridParamVo) != null) {
                    baseHybridParamVo.LJ(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.we.fra.web32", "gpuldow1clofurifnee1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private final boolean isLandscape() {
        if (!OrientationUtils.LJIIIIZZ(getActivity())) {
            if (getActivity() != null) {
                if (C1621630sBy.LJJI() <= C1621630sBy.LJIL() || !LiveHybridSettingKeys.ENABLE_HYBRID_CONTAINER_ORIENTATION_BY_SIZE.getValue().booleanValue()) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    private final HybridDialog createHybridFragment() {
        AnnieXLiveDialog annieXLiveDialog;
        Uri uriCreateSchemaUri = createSchemaUri();
        if (uriCreateSchemaUri == null) {
            return null;
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        final HybridDialog hybridDialogShowHybridDialog = iBaseBrowserService.showHybridDialog(contextRequireContext, uriCreateSchemaUri, new CommonLifecycle() { // from class: X.0oXv
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) throws JSONException {
                super.onLoadSuccess(view);
                C1481490oXw c1481490oXw = this.LIZ.mMonitor;
                if (c1481490oXw != null) {
                    c1481490oXw.LIZ(1, 0, "");
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) throws JSONException {
                super.onLoadStart(view, z);
                C1481490oXw c1481490oXw = this.LIZ.mMonitor;
                if (c1481490oXw != null) {
                    c1481490oXw.LIZ(0, 0, "");
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                C1486500og1 c1486500og1 = this.LIZ.lynxCallback;
                if (c1486500og1 == null) {
                    return false;
                }
                c1486500og1.LIZ();
                return true;
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) throws JSONException {
                super.onLoadFail(view, str, str2);
                C1481490oXw c1481490oXw = this.LIZ.mMonitor;
                if (c1481490oXw != null) {
                    c1481490oXw.LIZ(2, -1, str2);
                }
            }
        }, getArguments(), null);
        if (hybridDialogShowHybridDialog != null) {
            hybridDialogShowHybridDialog.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.0mz2
                @Override // X.InterfaceC1418980mv7
                public final void onJSBridgeCreated(IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    InterfaceC1426560n7L jsBridgeService = this.a.getJsBridgeService();
                    if (jsBridgeService != null) {
                        HybridDialog hybridDialog = hybridDialogShowHybridDialog;
                        manager.registerMethod("close", jsBridgeService.LIZJ(hybridDialog));
                        manager.registerMethod("closeAndOpen", jsBridgeService.LIZLLL(hybridDialog));
                    }
                    final WebDialogFragmentForAnnie webDialogFragmentForAnnie = this.a;
                    manager.registerMethod("setHotsoon", new BaseStatelessMethod<C1481800oYR, Object>(webDialogFragmentForAnnie) { // from class: X.0oYP
                        public final BaseWebDialogFragment a;

                        {
                            this.a = webDialogFragmentForAnnie;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final Object invoke(C1481800oYR c1481800oYR, CallContext callContext) throws JsBridgeException {
                            C1481800oYR c1481800oYR2 = c1481800oYR;
                            if (TextUtils.equals("webview_popup", c1481800oYR2.LIZ)) {
                                C1481790oYQ c1481790oYQ = c1481800oYR2.LIZIZ;
                                this.a.setProp(c1481790oYQ.LIZ, c1481790oYQ.LIZIZ, c1481790oYQ.LIZJ, c1481790oYQ.LIZLLL, c1481790oYQ.LJ, BaseHybridParamVo.HybridType.H5);
                                return null;
                            }
                            if (TextUtils.equals("lynxview_popup", c1481800oYR2.LIZ)) {
                                C1481790oYQ c1481790oYQ2 = c1481800oYR2.LIZIZ;
                                this.a.setProp(c1481790oYQ2.LIZ, c1481790oYQ2.LIZIZ, c1481790oYQ2.LIZJ, c1481790oYQ2.LIZLLL, c1481790oYQ2.LJ, BaseHybridParamVo.HybridType.LYNX);
                                return null;
                            }
                            terminate();
                            return null;
                        }
                    });
                    final WebDialogFragmentForAnnie webDialogFragmentForAnnie2 = this.a;
                    manager.registerMethod("setLive", new BaseStatelessMethod<C1481800oYR, Object>(webDialogFragmentForAnnie2) { // from class: X.0oYP
                        public final BaseWebDialogFragment a;

                        {
                            this.a = webDialogFragmentForAnnie2;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final Object invoke(C1481800oYR c1481800oYR, CallContext callContext) throws JsBridgeException {
                            C1481800oYR c1481800oYR2 = c1481800oYR;
                            if (TextUtils.equals("webview_popup", c1481800oYR2.LIZ)) {
                                C1481790oYQ c1481790oYQ = c1481800oYR2.LIZIZ;
                                this.a.setProp(c1481790oYQ.LIZ, c1481790oYQ.LIZIZ, c1481790oYQ.LIZJ, c1481790oYQ.LIZLLL, c1481790oYQ.LJ, BaseHybridParamVo.HybridType.H5);
                                return null;
                            }
                            if (TextUtils.equals("lynxview_popup", c1481800oYR2.LIZ)) {
                                C1481790oYQ c1481790oYQ2 = c1481800oYR2.LIZIZ;
                                this.a.setProp(c1481790oYQ2.LIZ, c1481790oYQ2.LIZIZ, c1481790oYQ2.LIZJ, c1481790oYQ2.LIZLLL, c1481790oYQ2.LJ, BaseHybridParamVo.HybridType.LYNX);
                                return null;
                            }
                            terminate();
                            return null;
                        }
                    });
                    manager.registerMethod("open_live", new C945680abj(new WeakReference(this.a.getActivity()), this.a));
                    final WebDialogFragmentForAnnie webDialogFragmentForAnnie3 = this.a;
                    manager.registerMethod("halfFullSwitch", new BaseStatelessMethod<C1421540mzF, Object>(webDialogFragmentForAnnie3) { // from class: X.0mzE
                        public final BaseWebDialogFragment a;

                        {
                            this.a = webDialogFragmentForAnnie3;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                        public final Object invoke(C1421540mzF c1421540mzF, CallContext callContext) {
                            boolean z;
                            boolean z2;
                            C1421540mzF c1421540mzF2 = c1421540mzF;
                            BaseWebDialogFragment baseWebDialogFragment = this.a;
                            boolean z3 = false;
                            if (c1421540mzF2.LIZIZ == 1) {
                                z = true;
                            } else {
                                z = false;
                            }
                            baseWebDialogFragment.setEnableToHalf(z);
                            BaseWebDialogFragment baseWebDialogFragment2 = this.a;
                            if (c1421540mzF2.LIZ == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            baseWebDialogFragment2.setEnableToFull(z2);
                            BaseWebDialogFragment baseWebDialogFragment3 = this.a;
                            if (c1421540mzF2.LIZJ == 1) {
                                z3 = true;
                            }
                            baseWebDialogFragment3.setShowTopClose(z3);
                            return null;
                        }
                    });
                    manager.registerMethod("fullParamsSharePanel", new BaseStatefulMethod.Provider() { // from class: X.0mnh
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getShareFullParamsMethod();
                        }
                    });
                    manager.registerMethod("showLiveFloatWindow", new C1421390mz0(this.a));
                    manager.registerMethod("hideLiveFloatWindow", new C1421380myz(this.a));
                    manager.registerMethod("isLiveFloatWindowShow", new C1421360myx(this.a));
                    final WebDialogFragmentForAnnie webDialogFragmentForAnnie4 = this.a;
                    manager.registerMethod("setContainer", new BaseStatefulMethod.Provider() { // from class: X.0mj3
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                        public final BaseStatefulMethod provideMethod() {
                            return new AbstractC1411470mj0<C1411490mj2, SetContainerResultModel>(webDialogFragmentForAnnie4) { // from class: X.0mj1
                                public final BaseWebDialogFragment a;

                                {
                                    this.a = webDialogFragmentForAnnie;
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                public final void invoke(Object obj, CallContext context) {
                                    boolean zAreEqual;
                                    C1411490mj2 params = (C1411490mj2) obj;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    BaseWebDialogFragment baseWebDialogFragment = this.a;
                                    if (baseWebDialogFragment != null) {
                                        C1411510mj4 c1411510mj4LIZ = params.LIZ();
                                        if (c1411510mj4LIZ != null) {
                                            zAreEqual = Intrinsics.areEqual(c1411510mj4LIZ.LIZ(), Boolean.TRUE);
                                        } else {
                                            zAreEqual = false;
                                        }
                                        baseWebDialogFragment.setCusCancelable(!zAreEqual);
                                    }
                                    SetContainerResultModel setContainerResultModel = new SetContainerResultModel();
                                    setContainerResultModel.LIZ(SetContainerResultModel.Code.Success);
                                    finishWithResult(setContainerResultModel);
                                }
                            };
                        }
                    });
                }
            });
        }
        try {
            if ((hybridDialogShowHybridDialog instanceof AnnieXLiveDialog) && (annieXLiveDialog = (AnnieXLiveDialog) hybridDialogShowHybridDialog) != null) {
                annieXLiveDialog.registerWeakHolder(InterfaceC1421370myy.class, this);
                return hybridDialogShowHybridDialog;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.we.fra.web32", "chyfr", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        return hybridDialogShowHybridDialog;
    }

    private final void parseArguments() {
        Uri uri;
        PopupHybridParamVo popupHybridParamVo;
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        BaseHybridParamVo commonHybridParam = null;
        if (arguments.get("hybrid_pop_vo") == null) {
            C937270aOA.LIZLLL("tag_hybrid_parse", "HybridParamHelper->checkFullScreenVo: webHybridParamVo is null");
            arguments.putParcelable("hybrid_pop_vo", C1481740oYL.LJ(arguments.getString("url"), null, arguments));
        }
        this.mPopupHybridParamVo = (PopupHybridParamVo) arguments.getParcelable("hybrid_pop_vo");
        this.mUrlStr = arguments.getString("arg_url");
        PopupHybridParamVo popupHybridParamVo2 = this.mPopupHybridParamVo;
        if (popupHybridParamVo2 != null) {
            commonHybridParam = popupHybridParamVo2.getCommonHybridParam();
        }
        this.mBaseHybridParamVo = commonHybridParam;
        ALogger.i("WebDialogFragmentForAnnie", String.valueOf(this.mPopupHybridParamVo));
        if (!TextUtils.isEmpty(this.mUrlStr) && (uri = Uri.parse(this.mUrlStr)) != null) {
            try {
                String queryParameter = uri.getQueryParameter("open_animate");
                if (!TextUtils.isEmpty(queryParameter) && (popupHybridParamVo = this.mPopupHybridParamVo) != null) {
                    popupHybridParamVo.setNeedAnimation(Intrinsics.areEqual(ProfileManager.VERSION, queryParameter));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.we.fra.web32", "paarg1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Integer value;
        super.onDestroy();
        C1482290oZE c1482290oZE = this.h5Service;
        if (c1482290oZE != null && (value = C1481510oXy.LIZ.getValue()) != null && value.intValue() == 1) {
            Iterator it = ((LinkedHashMap) c1482290oZE.LIZIZ).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (Intrinsics.areEqual(entry.getValue(), this)) {
                    c1482290oZE.LIZIZ.remove(entry.getKey());
                    break;
                }
            }
        }
        C1482290oZE c1482290oZE2 = this.h5Service;
        if (c1482290oZE2 != null) {
            c1482290oZE2.LIZ.remove(this);
        }
        WebDialogRecorder value2 = WebDialogRecorder.LIZJ.getValue();
        if (!value2.LIZ.isEmpty()) {
            value2.LIZ.pop();
        }
        Function0<Unit> function0 = this.onDestroyCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setCustomWebViewMonitor(ICustomWebViewMonitor iCustomWebViewMonitor) {
        this.customMonitor = iCustomWebViewMonitor;
    }

    public final void setH5Service(C1482290oZE c1482290oZE) {
        this.h5Service = c1482290oZE;
    }

    public final void setJsBridgeService(InterfaceC1426560n7L interfaceC1426560n7L) {
        this.jsBridgeService = interfaceC1426560n7L;
    }

    public final void onEvent(C1460550o0A c1460550o0A) {
        HybridDialog hybridDialog = this.mBrowserFragment;
        if (hybridDialog != null) {
            hybridDialog.dismissAllowingStateLoss();
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setLynxCallback(C1486500og1 lynxCallback) {
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        this.lynxCallback = lynxCallback;
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setOnDestroyCallback(Function0<Unit> onDestroy) {
        Intrinsics.checkNotNullParameter(onDestroy, "onDestroy");
        this.onDestroyCallback = onDestroy;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C1774606qT.LIZIZ().LIZLLL();
    }

    public final void onEvent(C2035307rQ c2035307rQ) {
        BaseHybridParamVo baseHybridParamVo = this.mBaseHybridParamVo;
        if (baseHybridParamVo != null) {
            baseHybridParamVo.LJFF(c2035307rQ.LIZ);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setCusCancelable(boolean z) {
        HybridDialog hybridDialog = this.mBrowserFragment;
        if ((hybridDialog instanceof BaseDialogFragment) && hybridDialog != null) {
            hybridDialog.setCusCancelable(z);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setEnableToFull(boolean z) {
        HybridDialog hybridDialog = this.mBrowserFragment;
        if ((hybridDialog instanceof BaseDialogFragment) && hybridDialog != null) {
            hybridDialog.setEnableToFull(z);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setEnableToHalf(boolean z) {
        HybridDialog hybridDialog = this.mBrowserFragment;
        if ((hybridDialog instanceof BaseDialogFragment) && hybridDialog != null) {
            hybridDialog.setEnableToHalf(z);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setShowTopClose(boolean z) {
        HybridDialog hybridDialog = this.mBrowserFragment;
        if ((hybridDialog instanceof BaseDialogFragment) && hybridDialog != null) {
            hybridDialog.setShowTopClose(z);
        }
    }

    private final List<String> getShareCookieHostList(String str) {
        Application applicationLIZ = C442650HHg.LIZ();
        if (applicationLIZ != null) {
            return AppConfig.getInstance(applicationLIZ).LIZJ(str);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (dialogOnCreateDialog != null && (window = dialogOnCreateDialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 6);
            window.setDimAmount(0.0f);
        }
        return dialogOnCreateDialog;
    }

    public final void onEvent(C2035207rP c2035207rP) {
        BaseHybridParamVo baseHybridParamVo = this.mBaseHybridParamVo;
        if (baseHybridParamVo != null) {
            boolean z = true;
            if (c2035207rP.LIZ != 1) {
                z = false;
            }
            baseHybridParamVo.LJ(z);
        }
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setJsBridgeCallback(final Function1<? super InterfaceC945780abt, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HybridDialog hybridDialog = this.mBrowserFragment;
        if (hybridDialog != null) {
            hybridDialog.setJSBridgeListener(new InterfaceC1418980mv7(callback, this) { // from class: X.0mv1
                public final /* synthetic */ Function1<InterfaceC945780abt, Unit> a;

                @Override // X.InterfaceC1418980mv7
                public final void onJSBridgeCreated(final IJSBridgeManager manager) {
                    Intrinsics.checkNotNullParameter(manager, "manager");
                    this.a.invoke(new InterfaceC945780abt() { // from class: X.0mv0
                        @Override // X.InterfaceC945780abt
                        public final InterfaceC1413200mln getContainer() {
                            return null;
                        }

                        @Override // X.InterfaceC945780abt
                        public final JsBridge2 LIZ() {
                            return manager.getJSBridge2();
                        }

                        @Override // X.InterfaceC945780abt
                        public final Activity getActivity() {
                            return manager.getActivity();
                        }

                        @Override // X.InterfaceC945780abt
                        public final List<String> LIZIZ() {
                            IJSBridgeManager iJSBridgeManager = manager;
                            if (iJSBridgeManager instanceof JSBridgeManager) {
                                return CollectionsKt___CollectionsKt.toMutableList((Collection) ((JSBridgeManager) iJSBridgeManager).LJ);
                            }
                            return new ArrayList();
                        }

                        {
                            new LinkedHashMap();
                        }

                        @Override // X.InterfaceC945780abt
                        public final <T> void sendJsEvent(String name, T data) {
                            Intrinsics.checkNotNullParameter(name, "name");
                            Intrinsics.checkNotNullParameter(data, "data");
                            manager.sendJSEvent(name, data);
                        }
                    });
                }
            });
        }
    }

    @Override // X.InterfaceC1421370myy
    public void showLiveFloatWindow(JSONObject jSONObject) {
        LiveAnnieFragment liveAnnieFragment;
        HybridDialog hybridDialog = this.mBrowserFragment;
        IHybridComponent hybridComponent = null;
        if (hybridDialog != null) {
            hybridComponent = hybridDialog.getHybridComponent();
        }
        if ((hybridComponent instanceof LiveAnnieFragment) && (liveAnnieFragment = (LiveAnnieFragment) hybridComponent) != null) {
            liveAnnieFragment.showLiveFloatWindow(jSONObject);
        }
    }

    private final boolean isHttpCookieWhiteList(String str) {
        List<String> value = LiveHybridSettingKeys.SHARE_COOKIE_URL_TO_HTTPS_LIST.getValue();
        Intrinsics.checkNotNull(value);
        for (String str2 : value) {
            Intrinsics.checkNotNull(str2);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    private final String fixHttpCookie(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Intrinsics.checkNotNull(str);
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || !LiveHybridSettingKeys.ENABLE_SHARE_COOKIE_URL_TO_HTTPS.getValue().booleanValue() || isHttpCookieWhiteList(str)) {
            return str;
        }
        List<String> shareCookieHostList = getShareCookieHostList(str);
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null) || shareCookieHostList == null || !(!shareCookieHostList.isEmpty())) {
            return str;
        }
        HashMap map = new HashMap();
        map.put("url", str);
        C2359291HGy.LIZLLL().sendLog("live_sdk_webview_http_cookie", map, new Object[0]);
        return StringsKt__StringsJVMKt.replaceFirst$default(str, "http://", "https://", false, 4, (Object) null);
    }

    private final boolean isInWhiteList(String str) {
        List<? extends String> value = new SSettingKey<List<? extends String>>() { // from class: X.04W9
            {
                new ArrayList();
            }
        }.getValue();
        if (value == null || !(!value.isEmpty())) {
            return false;
        }
        for (String strRelease : value) {
            if (!StringsKt__StringsJVMKt.startsWith$default(strRelease, "http", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("http://");
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            Uri uri = Uri.parse(strRelease);
            if (uri != null && uri.getPath() != null && uri.getHost() != null) {
                String str2 = "";
                if (!TextUtils.isEmpty(uri.getPath())) {
                    String path = uri.getPath();
                    if (path == null) {
                        path = "";
                    }
                    if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) path, false, 2, (Object) null)) {
                        continue;
                    }
                }
                if (!TextUtils.isEmpty(uri.getHost())) {
                    String host = uri.getHost();
                    if (host != null) {
                        str2 = host;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C2035307rQ.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 785), 350));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C2035207rP.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 786), 350));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1460550o0A.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 787), 350));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        String str;
        Integer value;
        BaseWebDialogFragment baseWebDialogFragmentPut;
        String showAnimationType;
        super.onCreate(bundle);
        if (TTLiveService.getLiveService() == null) {
            ALogger.e("WebDialogFragmentForAnnie", "livesdk not init!");
            dismissAllowingStateLoss();
            return;
        }
        BrowserServiceImpl.Companion.getClass();
        C1455140nrR c1455140nrR = (C1455140nrR) BrowserServiceImpl.diComponent;
        c1455140nrR.getClass();
        C1455140nrR c1455140nrR2 = c1455140nrR.LIZ;
        setH5Service(c1455140nrR2.LIZLLL.get());
        setJsBridgeService(c1455140nrR2.LIZJ.get());
        parseArguments();
        if (isLandscape()) {
            setVertical(false);
        }
        if (isVertical()) {
            setStyle(1, R.style.__res_0x7f120b93);
        } else {
            setStyle(1, R.style.__res_0x7f120b92);
        }
        String str2 = this.mUrlStr;
        String strLIZ = null;
        if (str2 != null) {
            if (isInWhiteList(str2)) {
                BaseHybridParamVo baseHybridParamVo = this.mBaseHybridParamVo;
                if (baseHybridParamVo != null) {
                    baseHybridParamVo.LJ(true);
                }
                setShouldUseNewPanel(true);
                PopupHybridParamVo popupHybridParamVo = this.mPopupHybridParamVo;
                if (popupHybridParamVo != null) {
                    showAnimationType = popupHybridParamVo.getShowAnimationType();
                } else {
                    showAnimationType = null;
                }
                setAnimationType(showAnimationType);
            }
            WebDialogRecorder value2 = WebDialogRecorder.LIZJ.getValue();
            value2.getClass();
            value2.LIZ.push(str2);
            getPullDownCloseFromUrlIfNeeded();
            C1482290oZE c1482290oZE = this.h5Service;
            if (c1482290oZE != null && (value = C1481510oXy.LIZ.getValue()) != null && value.intValue() == 1 && (baseWebDialogFragmentPut = c1482290oZE.LIZIZ.put(str2, this)) != null) {
                baseWebDialogFragmentPut.dismissAllowingStateLoss();
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebDialogFragmentForAnnie-> onCreate berfor ");
        PopupHybridParamVo popupHybridParamVo2 = this.mPopupHybridParamVo;
        if (popupHybridParamVo2 != null) {
            string = popupHybridParamVo2.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALogger.i("WebDialogFragmentForAnnie", StringBuilderCache.release(sb));
        C1482290oZE c1482290oZE2 = this.h5Service;
        if (c1482290oZE2 != null) {
            c1482290oZE2.LIZ.add(this);
        }
        BaseHybridParamVo baseHybridParamVo2 = this.mBaseHybridParamVo;
        if (baseHybridParamVo2 != null) {
            str = baseHybridParamVo2.d;
            strLIZ = baseHybridParamVo2.LIZ();
        } else {
            str = null;
        }
        this.mMonitor = new C1481490oXw(str, fixHttpCookie(strLIZ), this.customMonitor);
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public <T> void sendJsEvent(String name, T t2) {
        Intrinsics.checkNotNullParameter(name, "name");
        HybridDialog hybridDialog = this.mBrowserFragment;
        if (hybridDialog != null) {
            Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type kotlin.Any");
            hybridDialog.sendJsEvent(name, t2);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String str) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        C1774606qT.LIZIZ().LIZ();
        RxBus.LIZJ().LIZ(new C944710aaA(this.mUrlStr));
        return super.show(transaction, str);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        C1774606qT.LIZIZ().LIZ();
        RxBus.LIZJ().LIZ(new C944710aaA(this.mUrlStr));
        super.showNow(manager, str);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        super.show(manager, str);
        C1774606qT.LIZIZ().LIZ();
        RxBus.LIZJ().LIZ(new C944710aaA(this.mUrlStr));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        HybridDialog hybridDialogCreateHybridFragment = createHybridFragment();
        this.mBrowserFragment = hybridDialogCreateHybridFragment;
        if (hybridDialogCreateHybridFragment != null) {
            hybridDialogCreateHybridFragment.registerActionListener(new HybridDialog.IDialogActionListener() { // from class: X.0oXx
                @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
                public final void onScroll(int i) {
                }

                @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
                public final void onShow() {
                }

                @Override // com.bytedance.android.annie.api.container.HybridDialog.IDialogActionListener
                public final void onDismiss() {
                    Dialog dialog = this.LIZ.getDialog();
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }
            });
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    @Override // com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment
    public void setProp(String str, int i, int i2, int i3, int i4, BaseHybridParamVo.HybridType type) {
        BaseHybridParamVoNew.HybridType hybridType;
        BaseDialogFragment baseDialogFragment;
        Intrinsics.checkNotNullParameter(type, "type");
        int i5 = C1481670oYE.LIZ[type.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                if (i5 == 3 || i5 == 4) {
                    hybridType = BaseHybridParamVoNew.HybridType.HOST_H5;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                hybridType = BaseHybridParamVoNew.HybridType.H5;
            }
        } else {
            hybridType = BaseHybridParamVoNew.HybridType.LYNX;
        }
        HybridDialog hybridDialog = this.mBrowserFragment;
        if ((hybridDialog instanceof BaseDialogFragment) && (baseDialogFragment = (BaseDialogFragment) hybridDialog) != null) {
            baseDialogFragment.setPropNew(str, i, i2, i3, i4, hybridType);
        }
    }
}
