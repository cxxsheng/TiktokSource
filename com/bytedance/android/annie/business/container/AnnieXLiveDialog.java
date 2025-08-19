package com.bytedance.android.annie.business.container;

import X.AbstractC1432180nGP;
import X.AbstractC1510410pIa;
import X.AbstractC1535220pwb;
import X.AbstractC1539970q4G;
import X.C0HJM;
import X.C0W8E;
import X.C1423360n2B;
import X.C1482780oa1;
import X.C1482800oa3;
import X.C1535480px1;
import X.C1538590q22;
import X.C1538690q2C;
import X.C1538770q2K;
import X.C1538850q2S;
import X.C1539000q2h;
import X.C1539330q3E;
import X.C1539360q3H;
import X.C1539460q3R;
import X.C1539930q4C;
import X.DialogInterfaceOnShowListenerC824600WGh;
import X.InterfaceC1418980mv7;
import X.InterfaceC1480810oWq;
import X.InterfaceC1538840q2R;
import X.InterfaceC1539310q3C;
import X.InterfaceC646602Xl;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.business.container.AnnieXLiveDialog;
import com.bytedance.android.annie.business.container.view.CustomViewUtils;
import com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.android.annie.param.AnnieXLiveContext;
import com.bytedance.android.annie.service.dialog.IAnnieDialogService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.android.anniex.container.AnnieXContainer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.juggle.log.PermissionDialogMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS915S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXLiveDialog extends HybridDialog implements DialogInterface.OnShowListener, IInnerHybridFragment, InterfaceC1480810oWq {
    public static final C1539360q3H Companion = new Object() { // from class: X.0q3H
    };
    public C1538770q2K annieXLiveLifeCycle;
    public C1539460q3R annieXLiveLynxViewClient;
    public C0W8E annieXLiveWebViewClient;
    public AnnieXLiveContext mAnnieXLiveContext;
    public C1538590q22 mAnnieXLiveDialogModel;
    public C1538690q2C mAnnieXLivePopAndPageComm;
    public IHybridComponent mHybridComponent;
    public AbstractC1432180nGP mLoadingSubFragmentProxy;
    public Function0<Unit> mOnDestroyCallback;
    public List<InterfaceC1418980mv7> mPendingJSBridgeListeners;
    public IPopupContainer mPopupContainer;
    public View mRootView;
    public ISchemaData mSchemaData;
    public String mCurrentUrl = "";
    public ILiveAnnieXDialog absLiveAnnieXDialog = ((IAnnieDialogService) Annie.LJIIIZ(IAnnieDialogService.class, "webcast")).getIAnnieXLiveDialog();
    public final AnnieXLiveDialog$popupComponent$1 popupComponent = new AbstractC1539970q4G() { // from class: com.bytedance.android.annie.business.container.AnnieXLiveDialog$popupComponent$1
        @Override // X.AbstractC1535330pwm
        public final boolean LJ() {
            Annie.LIZ.getClass();
            return Annie.LIZIZ;
        }

        @Override // X.AbstractC1535330pwm
        public final void LIZ() {
            Dialog dialog;
            FragmentActivity activity = this.LIZ.getActivity();
            if (activity != null) {
                AnnieXLiveDialog annieXLiveDialog = this.LIZ;
                if (!activity.isDestroyed() && (dialog = annieXLiveDialog.getDialog()) != null) {
                    if (dialog.isShowing()) {
                        annieXLiveDialog.dismiss();
                    } else {
                        annieXLiveDialog.dismissAllowingStateLoss();
                    }
                }
            }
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
            return CustomViewUtils.LIZIZ(contextRequireContext, this.LIZ.getBizKey(), new ALambdaS915S0100000_31(this.LIZ, 12), frameLayout);
        }

        @Override // X.AbstractC1539970q4G
        public final void LJII() {
            if (this.LIZ.absLiveAnnieXDialog.needAdapterStatusBarColor()) {
                C1482800oa3.LIZIZ().getClass();
                if (C1482780oa1.LIZ.LJIIJ && this.LIZ.absLiveAnnieXDialog.getModStatusBar()) {
                    C0HJM.LJFF(this.LIZ.getActivity());
                    this.LIZ.absLiveAnnieXDialog.setModStatusBar(false);
                }
            }
        }

        @Override // X.AbstractC1539970q4G
        public final void LJIIIIZZ() {
            if (this.LIZ.absLiveAnnieXDialog.needAdapterStatusBarColor()) {
                C1482800oa3.LIZIZ().getClass();
                if (C1482780oa1.LIZ.LJIIJ) {
                    C0HJM.LJI(this.LIZ.getActivity(), Boolean.FALSE);
                    this.LIZ.absLiveAnnieXDialog.setModStatusBar(true);
                }
            }
        }

        @Override // X.AbstractC1535330pwm
        public final View LIZIZ() {
            ViewGroup frameLayout;
            int i;
            String strValueOf;
            Window window;
            WindowManager.LayoutParams attributes;
            StringParam stringParam;
            String value;
            Context contextRequireContext = this.LIZ.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            View view = this.LIZ.mRootView;
            if (view == null || (frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ay8)) == null) {
                frameLayout = new FrameLayout(contextRequireContext);
            }
            C1538590q22 c1538590q22 = this.LIZ.mAnnieXLiveDialogModel;
            String str = "default";
            if (c1538590q22 != null && (stringParam = c1538590q22.LIZIZ) != null && (value = stringParam.getValue()) != null) {
                str = value;
            }
            Dialog dialog = this.LIZ.getDialog();
            if (dialog != null && (window = dialog.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                i = attributes.width;
            } else {
                i = -1;
            }
            ISchemaData iSchemaData = this.LIZ.mSchemaData;
            if (iSchemaData != null) {
                strValueOf = String.valueOf(Intrinsics.areEqual(new StringParam(iSchemaData, "gravity", "center").getValue(), "bottom"));
            } else {
                strValueOf = "false";
            }
            return CustomViewUtils.LIZ(frameLayout, contextRequireContext, this.LIZ.mPopupContainer, MapsKt__MapsKt.hashMapOf(TuplesKt.to("theme", str), TuplesKt.to("is_popup", "true"), TuplesKt.to("is_bottom_popup", strValueOf), TuplesKt.to("popup_width", String.valueOf(i))), this.LIZ.getBizKey());
        }

        @Override // X.AbstractC1539970q4G
        public final Dialog LJI(Bundle bundle) {
            return this.LIZ.onSuperCreateDialog(bundle);
        }

        @Override // X.AbstractC1539970q4G
        public final void LJIIIZ(int i) {
            this.LIZ.absLiveAnnieXDialog.handlePullStateChange(i);
        }

        @Override // X.AbstractC1535330pwm
        public final void LIZLLL(boolean z) {
            if (IConditionCallKt.enableAnnieXLiveDialogClickMaskCloseFix()) {
                this.LIZ.setCusCancelable(!z);
            }
        }

        @Override // X.AbstractC1539970q4G
        public final Integer LJFF(Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            return ((IAnnieDialogService) this.LIZ.getService(IAnnieDialogService.class)).LJJLIIIIJ(map);
        }

        @Override // X.AbstractC1539970q4G
        public final void LJIIJ(float f) {
            AbstractC1510410pIa abstractC1510410pIa = (AbstractC1510410pIa) ServiceCenter.Companion.instance().get("caijing", AbstractC1510410pIa.class);
            if (abstractC1510410pIa != null) {
                abstractC1510410pIa.LJJLL(this.LIZ.mPopupContainer, f);
            }
        }
    };
    public List<HybridDialog.IDialogActionListener> mActionListeners = new ArrayList();
    public boolean showSuccess = true;

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void addOnPreDrawListener() {
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public boolean isAnnieXDialog() {
        return true;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public boolean isPopup() {
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_annie_business_container_AnnieXLiveDialog_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_bytedance_android_annie_business_container_AnnieXLiveDialog_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(this, i, strArr, iArr);
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f) {
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f, float f2, float f3, float f4) {
    }

    private final String getUrl() {
        return this.mCurrentUrl;
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public AbstractC1432180nGP getLoadingFragment() {
        return this.mLoadingSubFragmentProxy;
    }

    public final boolean getShowSuccess() {
        return this.showSuccess;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q2S] */
    public final C1538850q2S getContainerLifecycle() {
        return new AbstractC1535220pwb() { // from class: X.0q2S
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
            public final void LJIIIIZZ(String schema, IContainer container) {
                C1538780q2L c1538780q2L;
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LJIIIIZZ(schema, container);
                C1538690q2C c1538690q2C = this.LIZ.mAnnieXLivePopAndPageComm;
                if (c1538690q2C != null && (c1538780q2L = c1538690q2C.q) != null) {
                    c1538780q2L.LJIIIIZZ(schema, container);
                }
                this.LIZ.dealOtherDialogVisibleChangeEventOnSameActivity();
            }

            @Override // X.AbstractC1535220pwb
            public final void LIZ(String schema, IContainer container) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                Intrinsics.checkNotNullParameter(container, "container");
                super.LIZ(schema, container);
                View kitView = container.getKitView();
                if (kitView != null) {
                    AnnieXLiveDialog annieXLiveDialog = this.LIZ;
                    if (kitView instanceof SSWebView) {
                        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIEX_WEBCAST_EMBED_COMPONENT.LIZ();
                        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIEX_WEBCAST_EMBED_COMPONENT.value");
                        if (boolLIZ.booleanValue()) {
                            TTWebViewExtension tTWebViewExtension = new TTWebViewExtension((WebView) kitView);
                            if (tTWebViewExtension.enableFeature("mixrender_embed_mode", true)) {
                                tTWebViewExtension.addPluginFactory(new C2338881GaB(annieXLiveDialog.mHybridComponent));
                                tTWebViewExtension.addPluginFactory(new C2338891GaC());
                            }
                        }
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

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public IHybridComponent getHybridComponent() {
        return getAnnieXLiveComponent();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q3E] */
    public final C1539330q3E getLynxViewClient() {
        return new LynxViewClient() { // from class: X.0q3E
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0q2h] */
    public final C1539000q2h getWebViewClient() {
        return new WebViewClient() { // from class: X.0q2h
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

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public void release() {
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.LJIIZILJ();
        }
    }

    private final void bindOnBackPressedCallback() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0py4
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    IPopupContainer iPopupContainer;
                    Intrinsics.checkNotNullParameter(dialogInterface, "<anonymous parameter 0>");
                    Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
                    if (i != 4 || keyEvent.getAction() != 1 || (iPopupContainer = this.a.mPopupContainer) == null || iPopupContainer.canBackPress()) {
                        return false;
                    }
                    HybridLogger.INSTANCE.i("AnnieXLiveDialog", "====intercept backPress=====", null, null);
                    return true;
                }
            });
        }
    }

    private final AnnieXLiveHybridComponent getAnnieXLiveComponent() {
        IHybridComponent iHybridComponent = this.mHybridComponent;
        if (iHybridComponent instanceof AnnieXLiveHybridComponent) {
            return (AnnieXLiveHybridComponent) iHybridComponent;
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public String getBizKey() {
        String bizKey;
        AnnieXLiveContext annieXLiveContext = this.mAnnieXLiveContext;
        if (annieXLiveContext == null || (bizKey = annieXLiveContext.getBizKey()) == null) {
            return "host";
        }
        return bizKey;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.absLiveAnnieXDialog.onDestroyViewProxy();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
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

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onStart();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onStop();
        }
    }

    public final void dealOtherDialogVisibleChangeEventOnSameActivity() {
        String viewType;
        AnnieX.INSTANCE.getClass();
        Iterator it = AnnieX.LJ().entrySet().iterator();
        while (it.hasNext()) {
            IContainer iContainer = (IContainer) ((Reference) ((Map.Entry) it.next()).getValue()).get();
            if (iContainer != null) {
                viewType = iContainer.getViewType();
            } else {
                viewType = null;
            }
            if (Intrinsics.areEqual(viewType, "popup") && !Intrinsics.areEqual(iContainer, this.mPopupContainer)) {
                iContainer.onVisibleChange(false, Boolean.FALSE);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.absLiveAnnieXDialog.onDestroyProxy();
        if (this.absLiveAnnieXDialog.needAdapterStatusBarColor() && C1482800oa3.LJI) {
            C1482800oa3.LIZIZ().getClass();
            if (C1482780oa1.LIZ.LJIIJ && this.absLiveAnnieXDialog.getModStatusBar()) {
                C0HJM.LJFF(getActivity());
                this.absLiveAnnieXDialog.setModStatusBar(false);
            }
        }
        this.annieXLiveLifeCycle = null;
        this.annieXLiveLynxViewClient = null;
        this.annieXLiveWebViewClient = null;
        C1423360n2B.LIZIZ(this);
        Function0<Unit> function0 = this.mOnDestroyCallback;
        if (function0 != null) {
            function0.invoke();
        }
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onDestroy();
        }
        this.mPendingJSBridgeListeners = null;
        release();
    }

    public final void setShowSuccess(boolean z) {
        this.showSuccess = z;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setEnableToFull(boolean z) {
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.LJIIIZ(z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setEnableToHalf(boolean z) {
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.LJII(z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setOnDestroyCallback(Function0<Unit> onDestroy) {
        Intrinsics.checkNotNullParameter(onDestroy, "onDestroy");
        this.mOnDestroyCallback = onDestroy;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setPullDownClose(boolean z) {
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.setPullDownClose(z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setPullDownHeight(int i) {
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.setPullDownHeight(i);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setShowTopClose(boolean z) {
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.LJFF(z);
        }
    }

    @Override // X.InterfaceC1480810oWq
    public void enableClose(boolean z) {
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.interceptBackPress(!z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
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

    public final Dialog onSuperCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void registerActionListener(HybridDialog.IDialogActionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mActionListeners.add(listener);
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public void registerOnRequestPermissionsCallBack(InterfaceC1539310q3C onRequestPermissionsCallBack) {
        Intrinsics.checkNotNullParameter(onRequestPermissionsCallBack, "onRequestPermissionsCallBack");
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.g = onRequestPermissionsCallBack;
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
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

    @Override // X.InterfaceC1480810oWq
    public void setCloseByGesture(boolean z) {
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.b.interceptBackPress(!z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setCusCancelable(boolean z) {
        setCancelable(z);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(z);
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

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogLIZIZ;
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer == null || (dialogLIZIZ = iPopupContainer.LIZIZ(bundle)) == null) {
            Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
            Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(\n  …edInstanceState\n        )");
            return dialogOnCreateDialog;
        }
        return dialogLIZIZ;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog;
        super.onActivityCreated(bundle);
        this.absLiveAnnieXDialog.onActivityCreatedProxy(bundle);
        if (!C1482800oa3.LJI) {
            return;
        }
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onActivityCreated(bundle);
        }
        if (getShowsDialog() && (dialog = getDialog()) != null) {
            dialog.setOnShowListener(new DialogInterfaceOnShowListenerC824600WGh(this));
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        LoggerContext logContext;
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", this.mCurrentUrl));
        AnnieXLiveContext annieXLiveContext = this.mAnnieXLiveContext;
        if (annieXLiveContext != null) {
            logContext = annieXLiveContext.getLogContext();
        } else {
            logContext = null;
        }
        hybridLogger.i("AnnieXLiveDialog", "onShow", mapMapOf, logContext);
        Iterator<T> it = this.mActionListeners.iterator();
        while (it.hasNext()) {
            ((HybridDialog.IDialogActionListener) it.next()).onShow();
        }
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onShow(dialogInterface);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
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

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        LoggerContext logContext;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("url", this.mCurrentUrl));
        AnnieXLiveContext annieXLiveContext = this.mAnnieXLiveContext;
        if (annieXLiveContext != null) {
            logContext = annieXLiveContext.getLogContext();
        } else {
            logContext = null;
        }
        hybridLogger.i("AnnieXLiveDialog", "onDismiss", mapMapOf, logContext);
        Iterator<T> it = this.mActionListeners.iterator();
        while (it.hasNext()) {
            ((HybridDialog.IDialogActionListener) it.next()).onDismiss();
        }
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onDismiss(dialog);
        }
        ServiceCenter.Companion.instance().get("caijing", AbstractC1510410pIa.class);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        LoggerContext logContext;
        InterfaceC1538840q2R commonLifecycle;
        LoggerContext logContext2;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!C1482800oa3.LJI) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", "===onAttach: 未初始化直播"));
            AnnieXLiveContext annieXLiveContext = this.mAnnieXLiveContext;
            if (annieXLiveContext != null) {
                logContext2 = annieXLiveContext.getLogContext();
            } else {
                logContext2 = null;
            }
            hybridLogger.e("AnnieXLiveDialog", "AnnieManager_init_error", mapMapOf, logContext2);
        }
        AnnieX annieX = AnnieX.INSTANCE;
        ALambdaS915S0100000_31 aLambdaS915S0100000_31 = new ALambdaS915S0100000_31(this, 11);
        annieX.getClass();
        C1535480px1 c1535480px1 = new C1535480px1();
        aLambdaS915S0100000_31.invoke(c1535480px1);
        C1539930q4C c1539930q4C = new C1539930q4C(c1535480px1);
        C1538770q2K c1538770q2K = this.annieXLiveLifeCycle;
        if (c1538770q2K != null) {
            c1538770q2K.LIZLLL = c1539930q4C;
        }
        C1539460q3R c1539460q3R = this.annieXLiveLynxViewClient;
        if (c1539460q3R != null) {
            c1539460q3R.d = c1539930q4C;
        }
        C0W8E c0w8e = this.annieXLiveWebViewClient;
        if (c0w8e != null) {
            c0w8e.LIZLLL = c1539930q4C;
        }
        c1539930q4C.LJIIL(this.popupComponent);
        c1539930q4C.e = this;
        this.mPopupContainer = c1539930q4C;
        AnnieXLiveContext annieXLiveContext2 = this.mAnnieXLiveContext;
        if (annieXLiveContext2 != null && (commonLifecycle = annieXLiveContext2.getCommonLifecycle()) != null) {
            commonLifecycle.onContainerInitEnd();
        }
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.onAttachToWindow();
        }
        HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
        AnnieXLiveContext annieXLiveContext3 = this.mAnnieXLiveContext;
        if (annieXLiveContext3 != null) {
            logContext = annieXLiveContext3.getLogContext();
        } else {
            logContext = null;
        }
        hybridLogger2.i("AnnieXLiveDialog", "container_init_end", null, logContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x015b  */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.business.container.AnnieXLiveDialog.onCreate(android.os.Bundle):void");
    }

    public final <T> void registerWeakHolder(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null) {
            iPopupContainer.registerWeakHolder(clazz, t2);
        }
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public void requestPermissionsProxy(String[] permissions, int i) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        INVOKESPECIAL_com_bytedance_android_annie_business_container_AnnieXLiveDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(this, permissions, i);
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Annie.LJIIL(clazz, obj, getBizKey());
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r10, android.os.Bundle r11) {
        /*
            r9 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = X.C1482800oa3.LJI
            if (r0 != 0) goto La
            return
        La:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r5 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r1 = "url"
            java.lang.String r0 = r9.mCurrentUrl
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.android.annie.param.AnnieXLiveContext r0 = r9.mAnnieXLiveContext
            r4 = 0
            if (r0 == 0) goto Lb6
            com.bytedance.ies.bullet.base.utils.logger.LoggerContext r1 = r0.getLogContext()
        L21:
            java.lang.String r0 = "on_view_created"
            java.lang.String r3 = "AnnieXLiveDialog"
            r5.i(r3, r0, r2, r1)
            java.lang.String r0 = r9.getUrl()
            X.C0M1V.LIZ(r10, r0)
            android.content.Context r8 = r9.getContext()
            java.lang.String r6 = "message"
            if (r8 == 0) goto L70
            com.bytedance.android.anniex.base.container.IPopupContainer r7 = r9.mPopupContainer
            if (r7 == 0) goto L70
            X.0q22 r1 = r9.mAnnieXLiveDialogModel
            if (r1 == 0) goto L9c
            com.bytedance.android.annie.param.AnnieXLiveContext r0 = r9.mAnnieXLiveContext
            if (r0 == 0) goto L9c
            com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent r2 = new com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent
            r2.<init>(r8, r7, r1, r0)
            r9.mHybridComponent = r2
            X.0q2C r1 = r9.mAnnieXLivePopAndPageComm
            if (r1 == 0) goto L55
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            r1.n = r2
        L55:
            com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent r2 = r9.getAnnieXLiveComponent()
            if (r2 == 0) goto L9c
            java.util.List<X.0mv7> r0 = r9.mPendingJSBridgeListeners
            r2.LJ(r0)
            com.bytedance.android.annie.bridge.JSBridgeManager r1 = r2.g
            if (r1 == 0) goto L6b
            X.0q2C r0 = r9.mAnnieXLivePopAndPageComm
            if (r0 == 0) goto L6b
            r0.LJIILLIIL(r1, r9)
        L6b:
            java.lang.String r0 = r9.mCurrentUrl
            r2.load(r0, r4)
        L70:
            com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent r0 = r9.getAnnieXLiveComponent()
            if (r0 != 0) goto L8d
            java.lang.String r0 = "onViewCreated: mHybridComponent create fail"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.android.annie.param.AnnieXLiveContext r0 = r9.mAnnieXLiveContext
            if (r0 == 0) goto L88
            com.bytedance.ies.bullet.base.utils.logger.LoggerContext r4 = r0.getLogContext()
        L88:
            java.lang.String r0 = "mHybridComponent_create_error"
            r5.e(r3, r0, r1, r4)
        L8d:
            X.0q2C r0 = r9.mAnnieXLivePopAndPageComm
            if (r0 == 0) goto L94
            r0.onViewCreated(r10, r11)
        L94:
            X.0q2C r0 = r9.mAnnieXLivePopAndPageComm
            if (r0 == 0) goto L9b
            r0.LIZJ()
        L9b:
            return
        L9c:
            java.lang.String r0 = "onViewCreated:mAnnieXLiveDialogModel is null"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r6, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.mapOf(r0)
            com.bytedance.android.annie.param.AnnieXLiveContext r0 = r9.mAnnieXLiveContext
            if (r0 == 0) goto Lb4
            com.bytedance.ies.bullet.base.utils.logger.LoggerContext r1 = r0.getLogContext()
        Lae:
            java.lang.String r0 = "mAnnieXLiveDialogModel_init_error"
            r5.e(r3, r0, r2, r1)
            goto L70
        Lb4:
            r1 = r4
            goto Lae
        Lb6:
            r1 = r4
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.business.container.AnnieXLiveDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        LoggerContext logContext;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(manager, "manager");
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        AnnieXLiveContext annieXLiveContext = this.mAnnieXLiveContext;
        LoggerContext logContext2 = null;
        if (annieXLiveContext != null) {
            logContext = annieXLiveContext.getLogContext();
        } else {
            logContext = null;
        }
        hybridLogger.i("AnnieXLiveDialog", "show", null, logContext);
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.con.ann35", "s", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (manager.isDestroyed()) {
            this.showSuccess = false;
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commit();
        super.show(manager, str);
        this.showSuccess = true;
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            this.showSuccess = false;
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===show error:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            sb.append("===");
            Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("message", StringBuilderCache.release(sb)));
            AnnieXLiveContext annieXLiveContext2 = this.mAnnieXLiveContext;
            if (annieXLiveContext2 != null) {
                logContext2 = annieXLiveContext2.getLogContext();
            }
            hybridLogger2.e("AnnieXLiveDialog", "show_error", mapMapOf, logContext2);
        }
    }

    public void com_bytedance_android_annie_business_container_AnnieXLiveDialog_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.onActivityResult(i, i2, intent);
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_annie_business_container_AnnieXLiveDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(HybridDialog hybridDialog, String[] strArr, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            hybridDialog.requestPermissions(strArr, i);
        } else {
            PermissionDialogMonitor.LIZ(strArr);
            hybridDialog.requestPermissions(strArr, i);
        }
    }

    public void com_bytedance_android_annie_business_container_AnnieXLiveDialog__onRequestPermissionsResult$___twin___(int i, String[] permissions, int[] grantResults) {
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
        C1538590q22 c1538590q22;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!C1482800oa3.LJI) {
            return null;
        }
        super.onCreateView(inflater, viewGroup, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0255, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1538690q2C c1538690q2C = this.mAnnieXLivePopAndPageComm;
        if (c1538690q2C != null) {
            c1538690q2C.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        IPopupContainer iPopupContainer = this.mPopupContainer;
        if (iPopupContainer != null && (c1538590q22 = this.mAnnieXLiveDialogModel) != null) {
            ILiveAnnieXDialog iLiveAnnieXDialog = this.absLiveAnnieXDialog;
            View view = this.mRootView;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i_n_res_0x7f0a3fbf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "mRootView as ViewGroup).…R.id.float_window_layout)");
            Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_PULL_UP_ADAPTER_STATUS_BAR.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_PULL_UP_ADAPTER_STATUS_BAR.value");
            iLiveAnnieXDialog.attach((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iPopupContainer, c1538590q22, boolLIZ.booleanValue());
        }
        bindOnBackPressedCallback();
        return this.mRootView;
    }

    public static void com_bytedance_android_annie_business_container_AnnieXLiveDialog_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(AnnieXLiveDialog annieXLiveDialog, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        annieXLiveDialog.com_bytedance_android_annie_business_container_AnnieXLiveDialog__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }
}
