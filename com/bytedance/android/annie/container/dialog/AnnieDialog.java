package com.bytedance.android.annie.container.dialog;

import X.C0M1V;
import X.C1421160myd;
import X.C1421560mzH;
import X.C1426600n7P;
import X.C1426740n7d;
import X.C1482220oZ7;
import X.C1482780oa1;
import X.C1482800oa3;
import X.C1538380q1h;
import X.C1538420q1l;
import X.C1538550q1y;
import X.C1538640q27;
import X.C1538790q2M;
import X.C1539540q3Z;
import X.C1539780q3x;
import X.C1547140qFp;
import X.InterfaceC1418980mv7;
import X.InterfaceC1482660oZp;
import X.InterfaceC1538370q1g;
import X.InterfaceC1538670q2A;
import X.InterfaceC1538840q2R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.container.dialog.AnnieDialog;
import com.bytedance.android.annie.container.fragment.AnnieFragment;
import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.dialog.IAnnieDialogService;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public final class AnnieDialog extends BaseDialogFragment implements InterfaceC1418980mv7 {
    public C1538380q1h mAnnieContext;
    public InterfaceC1538840q2R mCommonLifecycle;
    public InterfaceC1418980mv7 mJSBridgeListener;
    public Function0<Unit> mOnDestroyCallback;
    public String mOriginalScheme;
    public String mUrl;
    public int adjustBeforeHeight = 400;
    public int navigationBarHeight = -1;

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void addOnPreDrawListener() {
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public boolean isAnnieXDialog() {
        return false;
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public boolean isPopup() {
        return true;
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public void reloadTemplate(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f) {
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, X.InterfaceC1486820ogX
    public /* bridge */ /* synthetic */ void setRadius(float f, float f2, float f3, float f4) {
    }

    private final int getOrientation() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
        }
        return 1;
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public String getBizKey() {
        String bizKey;
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h == null || (bizKey = c1538380q1h.getBizKey()) == null) {
            return "host";
        }
        return bizKey;
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Function0<Unit> function0 = this.mOnDestroyCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment
    public void updateVoParamsByCustom() throws NumberFormatException {
        PopupHybridParamVoNew mPopHybridParamVoNew = getMPopHybridParamVoNew();
        if (mPopHybridParamVoNew != null) {
            this.adjustBeforeHeight = mPopHybridParamVoNew.getHeight();
        }
        updateVoSizeParam(null);
        updateVoSizeParamOnPad();
        updateVoSizeParamOnFoldScreen();
    }

    private final void updateDialogWidthInErrorPage() {
        Window window;
        AnnieFragment annieFragment;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            HybridFragment mAnnieFragment = getMAnnieFragment();
            if ((mAnnieFragment instanceof AnnieFragment) && (annieFragment = (AnnieFragment) mAnnieFragment) != null) {
                annieFragment.setDialogWidth(window.getAttributes().width);
            }
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment
    public void checkIsValidDialog() {
        PopupHybridParamVoNew mPopHybridParamVoNew;
        if (!shouldLoadBackground() && (mPopHybridParamVoNew = getMPopHybridParamVoNew()) != null && mPopHybridParamVoNew.LLJJIJIIJIL()) {
            setCusCancelable(true);
            return;
        }
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        dialog.hide();
    }

    private final void updateVoSizeParamOnPad() {
        PopupHybridParamVoNew mPopHybridParamVoNew;
        int i;
        if (C1482800oa3.LIZIZ().LIZIZ.LIZJ) {
            C1482800oa3.LIZIZ().getClass();
            if (!C1482780oa1.LIZ.LJIIIZ && (mPopHybridParamVoNew = getMPopHybridParamVoNew()) != null && !mPopHybridParamVoNew.LLLF()) {
                double height = mPopHybridParamVoNew.getHeight() * (375.0d / mPopHybridParamVoNew.getWidth());
                C1538550q1y.LIZLLL(mPopHybridParamVoNew, 375, "width");
                if (mPopHybridParamVoNew.LLLFF() == 1) {
                    if (C1538640q27.LIZJ()) {
                        C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf((int) px2Dp((int) ((C1539540q3Z.LJFF() * 2) / 3.0f))), "height");
                    } else {
                        Integer numLJJLIIIIJ = ((IAnnieDialogService) getService(IAnnieDialogService.class)).LJJLIIIIJ(MapsKt__MapsKt.mapOf(TuplesKt.to("pad_use_player_bottom_height", String.valueOf(mPopHybridParamVoNew.LLLFF())), TuplesKt.to("margin_bottom", Integer.valueOf(mPopHybridParamVoNew.getMarginBottom()))));
                        if (numLJJLIIIIJ != null) {
                            numLJJLIIIIJ.intValue();
                            C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf((int) (C1539540q3Z.LJIIIZ(numLJJLIIIIJ.intValue()) + 0.5d)), "height");
                            C1538550q1y.LIZLLL(mPopHybridParamVoNew, 0, "radius_top_left");
                            C1538550q1y.LIZLLL(mPopHybridParamVoNew, 0, "radius_top_right");
                        }
                    }
                } else if (!mPopHybridParamVoNew.LLJLL()) {
                    if (0.0d < height && height < 480.0d) {
                        i = (int) height;
                    } else if (C1538640q27.LIZJ()) {
                        i = -1;
                    } else {
                        i = 700;
                    }
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf(i), "height");
                }
                C1538550q1y.LIZLLL(mPopHybridParamVoNew, 0, "width_percent");
                C1538550q1y.LIZLLL(mPopHybridParamVoNew, 0, "height_percent");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateVoSizeParamOnFoldScreen() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.dialog.AnnieDialog.updateVoSizeParamOnFoldScreen():void");
    }

    private final InterfaceC1538840q2R createCommonLifecycleProxy(final InterfaceC1538840q2R interfaceC1538840q2R) {
        return new InterfaceC1538840q2R(this) { // from class: X.0q2I
            public final /* synthetic */ InterfaceC1538840q2R LIZ;
            public final /* synthetic */ AnnieDialog LIZJ;

            @Override // X.InterfaceC1538840q2R
            public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(hybridType, "hybridType");
                this.LIZ.onAttachView(view, hybridType, str);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onAttachedToWindow(String str) {
                this.LIZ.onAttachedToWindow(str);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onBeforeCreateRenderData(View hybridView) {
                Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                this.LIZ.onBeforeCreateRenderData(hybridView);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onBeforeGlobalPropsInitialize() {
                this.LIZ.onBeforeGlobalPropsInitialize();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onBeforeInitialPropsInitialize() {
                this.LIZ.onBeforeInitialPropsInitialize();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onBeforeJsbRegister() {
                this.LIZ.onBeforeJsbRegister();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onBeforeLoadRequest(String url, AnnieResType resType, IHybridComponent.HybridType type, Map<String, Object> map) {
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(resType, "resType");
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.onBeforeLoadRequest(url, resType, type, map);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onBeforeLynxEnvInitialize(boolean z) {
                this.LIZ.onBeforeLynxEnvInitialize(z);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onBeforeOpenContainer() {
                this.LIZ.onBeforeOpenContainer();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onCardLoadStart() {
                this.LIZ.onCardLoadStart();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.LIZ.onContainerError(view, i, errorMessage);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onContainerInitEnd() {
                this.LIZ.onContainerInitEnd();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onContainerInitStart() {
                this.LIZ.onContainerInitStart();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onCreateRenderData(View hybridView, Set<String> stateKeys) {
                Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
                this.LIZ.onCreateRenderData(hybridView, stateKeys);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onEngineLoadEnd() {
                this.LIZ.onEngineLoadEnd();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onEngineLoadStart() {
                this.LIZ.onEngineLoadStart();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onGlobalPropsInitialized() {
                this.LIZ.onGlobalPropsInitialized();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onInit(C1538300q1Z annieContext) {
                Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                this.LIZ.onInit(annieContext);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onInitialPropsInitialized() {
                this.LIZ.onInitialPropsInitialized();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onInnerFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                this.LIZ.onInnerFallback(i, errorMessage);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onJsbRegistered() {
                this.LIZ.onJsbRegistered();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                this.LIZ.onLoadSuccess(view);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onLynxEnvInitialized() {
                this.LIZ.onLynxEnvInitialized();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onLynxFirstScreen() {
                this.LIZ.onLynxFirstScreen();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareComponentEnd() {
                this.LIZ.onPrepareComponentEnd();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareComponentStart() {
                this.LIZ.onPrepareComponentStart();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareInitDataEnd() {
                this.LIZ.onPrepareInitDataEnd();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                Intrinsics.checkNotNullParameter(scheme, "scheme");
                Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                this.LIZ.onPrepareInitDataStart(scheme, fallbackUrl, z);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z) {
                this.LIZ.onPrepareTemplateEnd(z);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z, String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                this.LIZ.onPrepareTemplateEnd(z, resFrom);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareTemplateStart() {
                this.LIZ.onPrepareTemplateStart();
            }

            @Override // X.InterfaceC1538840q2R
            public final void onRelease() {
                this.LIZ.onRelease();
            }

            {
                this.LIZJ = this;
                this.LIZ = this.LIZIZ;
            }

            @Override // X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) {
                boolean zLLJJIJIIJIL;
                this.LIZIZ.onLoadStart(view, z);
                if (this.LIZJ.getDialog() != null) {
                    AnnieDialog annieDialog = this.LIZJ;
                    PopupHybridParamVoNew mPopHybridParamVoNew = annieDialog.getMPopHybridParamVoNew();
                    if (mPopHybridParamVoNew != null) {
                        zLLJJIJIIJIL = mPopHybridParamVoNew.LLJJIJIIJIL();
                    } else {
                        zLLJJIJIIJIL = true;
                    }
                    annieDialog.setCusCancelable(zLLJJIJIIJIL);
                }
            }

            @Override // X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                boolean zOnFallback = this.LIZIZ.onFallback(i, errorMessage);
                if (zOnFallback) {
                    this.LIZJ.dismissAllowingStateLoss();
                }
                if (this.LIZJ.getDialog() != null) {
                    this.LIZJ.setCusCancelable(true);
                }
                return zOnFallback;
            }

            @Override // X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                boolean zLLJJIJIIJIL;
                this.LIZIZ.onLoadFail(view, str, str2);
                if (this.LIZJ.getDialog() != null) {
                    AnnieDialog annieDialog = this.LIZJ;
                    PopupHybridParamVoNew mPopHybridParamVoNew = annieDialog.getMPopHybridParamVoNew();
                    if (mPopHybridParamVoNew != null) {
                        zLLJJIJIIJIL = mPopHybridParamVoNew.LLJJIJIIJIL();
                    } else {
                        zLLJJIJIIJIL = true;
                    }
                    annieDialog.setCusCancelable(zLLJJIJIIJIL);
                }
            }
        };
    }

    public final void setAnnieContext(C1538380q1h annieContext) {
        Intrinsics.checkNotNullParameter(annieContext, "annieContext");
        this.mAnnieContext = annieContext;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setOnDestroyCallback(Function0<Unit> onDestroy) {
        Intrinsics.checkNotNullParameter(onDestroy, "onDestroy");
        this.mOnDestroyCallback = onDestroy;
    }

    private final void hideNavigation(Window window) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 5894);
    }

    private final void landscapeNavigationSetting(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
            hideNavigation(window);
            window.setType(1000);
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && getContext() != null && isLandscape()) {
            landscapeNavigationSetting(dialog);
        }
        updateDialogWidthInErrorPage();
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment
    public void parseBusinessArguments(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.mUrl = bundle.getString("url");
        this.mOriginalScheme = bundle.getString("original_scheme");
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mJSBridgeListener = listener;
        HybridFragment mAnnieFragment = getMAnnieFragment();
        if (mAnnieFragment != null) {
            mAnnieFragment.setJSBridgeListener(listener);
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, android.content.DialogInterface.OnShowListener
    public void onShow(DialogInterface dialogInterface) {
        Dialog dialog;
        Window window;
        super.onShow(dialogInterface);
        if (getContext() != null && isLandscape() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
            hideNavigation(window);
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment
    public HybridFragment getAnnieFragmentNew(PopupHybridParamVoNew popupHybridParamVoNew) {
        InterfaceC1538840q2R commonLifecycle;
        C1538380q1h c1538380q1h;
        Intrinsics.checkNotNullParameter(popupHybridParamVoNew, "popupHybridParamVoNew");
        String bizKey = getBizKey();
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        AnnieFragment annieFragmentLJIJJLI = ((InterfaceC1538370q1g) Annie.LJIIIZ(InterfaceC1538370q1g.class, bizKey)).LJIJJLI();
        if (annieFragmentLJIJJLI == null) {
            annieFragmentLJIJJLI = new AnnieFragment();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("hybrid_common_vo_new", getMPopHybridParamVoNew());
        annieFragmentLJIJJLI.setArguments(bundle);
        annieFragmentLJIJJLI.setJSBridgeListener(this);
        C1538380q1h c1538380q1h2 = this.mAnnieContext;
        if (c1538380q1h2 != null && (commonLifecycle = c1538380q1h2.getCommonLifecycle()) != null && (c1538380q1h = this.mAnnieContext) != null) {
            c1538380q1h.setCommonLifecycle(createCommonLifecycleProxy(commonLifecycle));
        }
        annieFragmentLJIJJLI.setAnnieContext(this.mAnnieContext);
        return annieFragmentLJIJJLI;
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C1547140qFp<Boolean> c1547140qFp = AnnieConfigSettingKeys.ENABLE_MONITOR_DIALOG_EVENT;
        Boolean boolLIZ = c1547140qFp.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_MONITOR_DIALOG_EVENT.value");
        if (boolLIZ.booleanValue()) {
            ((IAnnieDialogService) AnnieEnv.LIZIZ(IAnnieDialogService.class)).onDismissDialogEvent();
        }
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("annieDialog onDismiss. enable: ");
        sb.append(c1547140qFp.LIZ());
        hybridLogger.i("BaseDialogFragment", StringBuilderCache.release(sb), null, null);
        super.onDismiss(dialog);
    }

    private final void adjustLandscapeParam(int i) {
        PopupHybridParamVoNew mPopHybridParamVoNew = getMPopHybridParamVoNew();
        if (mPopHybridParamVoNew != null) {
            if (C1538640q27.LIZIZ(getOrientation())) {
                if (!mPopHybridParamVoNew.LLJLL()) {
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, 8, "radius");
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf((int) C1539540q3Z.LJIIIZ(i - (mPopHybridParamVoNew.LLJLLL() * 2))), "height");
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, 300, "width");
                }
                if (!mPopHybridParamVoNew.LLJLILLLLZIIL()) {
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, 8388613, "gravity");
                } else if (mPopHybridParamVoNew.LLJJJJ() == 80) {
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, 8388693, "gravity");
                }
                if (mPopHybridParamVoNew.LLJL() > 0) {
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf(mPopHybridParamVoNew.LLJL()), "width");
                }
                if (mPopHybridParamVoNew.LLJJJJLIIL() > 0) {
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf(mPopHybridParamVoNew.LLJJJJLIIL()), "height");
                }
                if (mPopHybridParamVoNew.LLJJL() > 0) {
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf((int) C1539540q3Z.LJIIIZ((C1539540q3Z.LIZLLL(getActivity()).heightPixels * mPopHybridParamVoNew.LLJJL()) / 100)), "height");
                }
                C1538550q1y.LIZLLL(mPopHybridParamVoNew, Boolean.FALSE, "up_full_screen");
                Context context = getContext();
                if (context != null && C1539780q3x.LIZ(context)) {
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf(C1539780q3x.LIZJ(context)), "x_offset");
                    return;
                }
                return;
            }
            Context context2 = getContext();
            if (context2 == null || !C1539780q3x.LIZ(context2)) {
                return;
            }
            C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf(C1539780q3x.LIZJ(context2)), "y_offset");
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String url;
        String monitorString;
        String strLJIIJ;
        String str;
        BaseHybridParamVoNew.HybridType hybridTypeLJLJJL;
        if (this.mAnnieContext == null && C1482800oa3.LJI) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("container_has_recreated", true);
            C1538380q1h c1538380q1h = new C1538380q1h(null, bundle2, null, 27);
            PopupHybridParamVoNew mPopHybridParamVoNew = getMPopHybridParamVoNew();
            if (mPopHybridParamVoNew != null) {
                url = mPopHybridParamVoNew.getUrl();
            } else {
                url = null;
            }
            c1538380q1h.setUrl(url);
            PopupHybridParamVoNew mPopHybridParamVoNew2 = getMPopHybridParamVoNew();
            if (mPopHybridParamVoNew2 != null && (hybridTypeLJLJJL = mPopHybridParamVoNew2.LJLJJL()) != null) {
                monitorString = hybridTypeLJLJJL.toMonitorString();
            } else {
                monitorString = null;
            }
            c1538380q1h.setType(monitorString);
            C1538790q2M c1538790q2M = new C1538790q2M(null);
            c1538790q2M.onInit(c1538380q1h);
            c1538790q2M.onBeforeOpenContainer();
            PopupHybridParamVoNew mPopHybridParamVoNew3 = getMPopHybridParamVoNew();
            String str2 = "";
            if (mPopHybridParamVoNew3 == null || (strLJIIJ = mPopHybridParamVoNew3.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            PopupHybridParamVoNew mPopHybridParamVoNew4 = getMPopHybridParamVoNew();
            if (mPopHybridParamVoNew4 != null && (str = mPopHybridParamVoNew4.c) != null) {
                str2 = str;
            }
            c1538790q2M.onPrepareInitDataStart(strLJIIJ, str2, false);
            c1538380q1h.setCommonLifecycle(c1538790q2M);
            this.mAnnieContext = c1538380q1h;
        }
        C1538380q1h c1538380q1h2 = this.mAnnieContext;
        if (c1538380q1h2 != null && c1538380q1h2.LIZIZ == null) {
            c1538380q1h2.LIZIZ = new ALambdaS862S0100000_31(this, 18);
        }
        super.onCreate(bundle);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateVoSizeParam(android.content.res.Configuration r8) {
        /*
            r7 = this;
            android.content.Context r4 = r7.getContext()
            if (r4 == 0) goto Lda
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "BaseDialogFragment"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "widthPixels: "
            r1.append(r0)
            android.content.res.Resources r0 = r4.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            r1.append(r0)
            java.lang.String r0 = "; getScreenWidth(): "
            r1.append(r0)
            int r0 = r7.getScreenWidth()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r3.e(r2, r1, r0, r0)
            if (r8 == 0) goto Lb5
            int r0 = r8.screenWidthDp
            float r0 = (float) r0
            int r4 = X.C1539540q3Z.LIZ(r0)
        L3d:
            android.util.DisplayMetrics r0 = r7.getRealDisplayMetrics()
            int r5 = r0.heightPixels
            com.bytedance.android.annie.ng.AnnieGlobalConfig r0 = X.C1482800oa3.LIZIZ()
            X.0oaq r0 = r0.LIZIZ
            boolean r0 = r0.LIZLLL
            if (r0 == 0) goto Lb0
            int r1 = r7.navigationBarHeight
            r0 = -1
            if (r1 != r0) goto L58
            int r0 = r7.getRealNavigationBarHeight()
            r7.navigationBarHeight = r0
        L58:
            int r0 = r7.navigationBarHeight
        L5a:
            int r3 = r5 - r0
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r6 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "BaseDialogFragment"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getRealNavigationBarHeight: "
            r1.append(r0)
            int r0 = r7.getRealNavigationBarHeight()
            r1.append(r0)
            java.lang.String r0 = "; fullHeight: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = "; width:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r6.e(r2, r1, r0, r0)
            com.bytedance.android.annie.ng.AnnieGlobalConfig r0 = X.C1482800oa3.LIZIZ()
            X.0oaq r0 = r0.LIZIZ
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto Le4
            com.bytedance.android.annie.ng.AnnieGlobalConfig r0 = X.C1482800oa3.LIZIZ()
            r0.getClass()
            X.0obZ r0 = X.C1482780oa1.LIZ
            boolean r0 = r0.LJIIIZ
            if (r0 != 0) goto Le4
            int r0 = r7.getOrientation()
            boolean r1 = X.C1538640q27.LIZIZ(r0)
            r0 = 0
            if (r1 == 0) goto Le0
            if (r4 >= r3) goto Le0
            r7.updateVoSizeParam(r0, r3, r4)
            return
        Lb0:
            int r0 = r7.getRealNavigationBarHeight()
            goto L5a
        Lb5:
            X.0qFp<java.lang.Boolean> r0 = com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys.ENABLE_FIX_SCREEN_WIDTH
            java.lang.Object r1 = r0.LIZ()
            java.lang.String r0 = "ENABLE_FIX_SCREEN_WIDTH.value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto Ld4
            android.content.res.Resources r0 = r4.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r4 = r0.widthPixels
            goto L3d
        Ld4:
            int r4 = r7.getScreenWidth()
            goto L3d
        Lda:
            int r4 = r7.getScreenWidth()
            goto L3d
        Le0:
            r7.updateVoSizeParam(r0, r4, r3)
            return
        Le4:
            boolean r2 = r7.isLandscape()
            if (r2 == 0) goto L101
            X.0qFp<java.lang.Boolean> r0 = com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys.HYBRID_FIX_HORI_SCREEN_HEIGHT
            java.lang.Object r1 = r0.LIZ()
            java.lang.String r0 = "HYBRID_FIX_HORI_SCREEN_HEIGHT.value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L101
        Lfd:
            r7.updateVoSizeParam(r2, r4, r5)
            return
        L101:
            r5 = r3
            goto Lfd
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.dialog.AnnieDialog.updateVoSizeParam(android.content.res.Configuration):void");
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) throws NumberFormatException {
        IHybridComponent hybridComponent;
        C1538380q1h c1538380q1h;
        InterfaceC1538670q2A interfaceC1538670q2A;
        InterfaceC1538670q2A interfaceC1538670q2A2;
        C1538420q1l c1538420q1l;
        int i;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        updateVoSizeParamOnPad();
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenWidthDp: ");
        sb.append(newConfig.screenWidthDp);
        sb.append(";  ");
        sb.append(C1539540q3Z.LIZ(newConfig.screenWidthDp));
        hybridLogger.e("BaseDialogFragment", StringBuilderCache.release(sb), null, null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("screenHeightDp: ");
        sb2.append(newConfig.screenHeightDp);
        sb2.append(";  ");
        sb2.append(C1539540q3Z.LIZ(newConfig.screenHeightDp));
        hybridLogger.e("BaseDialogFragment", StringBuilderCache.release(sb2), null, null);
        if (C1482800oa3.LIZIZ().LIZIZ.LIZLLL) {
            PopupHybridParamVoNew mPopHybridParamVoNew = getMPopHybridParamVoNew();
            if (mPopHybridParamVoNew != null) {
                if (mPopHybridParamVoNew.LLLLIILLL() == 0) {
                    C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf(newConfig.screenWidthDp), "width");
                } else {
                    String strLJIIJ = mPopHybridParamVoNew.LJIIJ();
                    if (strLJIIJ != null && strLJIIJ.length() != 0) {
                        String queryParameter = Uri.parse(mPopHybridParamVoNew.LJIIJ()).getQueryParameter("width");
                        if (queryParameter != null) {
                            i = Integer.parseInt(queryParameter);
                        } else {
                            i = 300;
                        }
                        C1538550q1y.LIZLLL(mPopHybridParamVoNew, Integer.valueOf(i), "width");
                    }
                }
                C1538550q1y.LIZLLL(this, Integer.valueOf(this.adjustBeforeHeight), "height");
                hybridLogger.i("BaseDialogFragment", "adjustBeforeHeight: " + this.adjustBeforeHeight + "; height: " + mPopHybridParamVoNew.getHeight() + "; width: " + mPopHybridParamVoNew.getWidth(), null, null);
            }
            updateVoSizeParam(newConfig);
            updateVoSizeParamOnFoldScreen();
        }
        PopupHybridParamVoNew mPopHybridParamVoNew2 = getMPopHybridParamVoNew();
        if (mPopHybridParamVoNew2 != null && getDialog() != null) {
            C1538380q1h c1538380q1h2 = this.mAnnieContext;
            if (c1538380q1h2 != null && (c1538420q1l = c1538380q1h2.LIZLLL) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onConfigurationChanged, widthDp:");
                sb3.append(Integer.valueOf(newConfig.screenWidthDp));
                sb3.append(", heightDp: ");
                sb3.append(Integer.valueOf(newConfig.screenHeightDp));
                c1538420q1l.LJ("BaseDialogFragment", StringBuilderCache.release(sb3));
            }
            C1538380q1h c1538380q1h3 = this.mAnnieContext;
            if (c1538380q1h3 != null && (interfaceC1538670q2A2 = c1538380q1h3.LJ) != null) {
                interfaceC1538670q2A2.LIZ(newConfig, mPopHybridParamVoNew2);
            }
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
            updateWindowSize(dialog, mPopHybridParamVoNew2.getWidth(), mPopHybridParamVoNew2.getHeight(), mPopHybridParamVoNew2.LLJJJJ());
            HybridFragment mAnnieFragment = getMAnnieFragment();
            if (mAnnieFragment != null && (hybridComponent = mAnnieFragment.getHybridComponent()) != null && (hybridComponent instanceof AnnieCard) && (c1538380q1h = this.mAnnieContext) != null && (interfaceC1538670q2A = c1538380q1h.LJ) != null) {
                interfaceC1538670q2A.LIZJ(newConfig, (AnnieCard) hybridComponent);
            }
        }
        updateDialogWidthInErrorPage();
    }

    @Override // X.InterfaceC1418980mv7
    public void onJSBridgeCreated(IJSBridgeManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(this, "dialogFragment");
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(TuplesKt.to("closeAndOpen", new C1421160myd(this)), TuplesKt.to("halfFullSwitch", new C1421560mzH(this)), TuplesKt.to("setLive", new C1482220oZ7(this)), TuplesKt.to("dialogPullDownClose", new C1426600n7P(this)), TuplesKt.to("pull_down_height", new C1426740n7d(this))).entrySet()) {
            manager.registerMethod((String) entry.getKey(), (BaseStatelessMethod) entry.getValue());
        }
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("close", new BaseStatefulMethod.Provider() { // from class: X.0myZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421110myY(this);
            }
        }));
        Map mapMapOf2 = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("login", new BaseStatefulMethod.Provider() { // from class: X.0mzi
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421840mzj(new WeakReference(this.getActivity()), this);
            }
        }));
        if (!Intrinsics.areEqual(getBizKey(), "webcast")) {
            mapMapOf = MapsKt__MapsKt.plus(mapMapOf, mapMapOf2);
        }
        for (Map.Entry entry2 : mapMapOf.entrySet()) {
            manager.registerMethod((String) entry2.getKey(), (BaseStatefulMethod.Provider) entry2.getValue());
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            JSBridgeService.INSTANCE.getClass();
            for (BaseJSBridgeMethodFactory baseJSBridgeMethodFactory : JSBridgeService.LIZIZ) {
                Iterator<T> it = baseJSBridgeMethodFactory.provideDialogFragmentLegacyMethods(activity, this).entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry3 = (Map.Entry) it.next();
                    manager.registerMethod((String) entry3.getKey(), (IJavaMethod) entry3.getValue());
                }
                Iterator<T> it2 = baseJSBridgeMethodFactory.provideDialogFragmentStatusLessMethods(activity, this).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it2.next();
                    manager.registerMethod((String) entry4.getKey(), (BaseStatelessMethod) entry4.getValue());
                }
                Iterator<T> it3 = baseJSBridgeMethodFactory.provideDialogFragmentStatefulMethods(activity, this).entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it3.next();
                    manager.registerMethod((String) entry5.getKey(), (BaseStatefulMethod.Provider) entry5.getValue());
                }
            }
        }
        InterfaceC1418980mv7 interfaceC1418980mv7 = this.mJSBridgeListener;
        if (interfaceC1418980mv7 != null) {
            interfaceC1418980mv7.onJSBridgeCreated(manager);
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment
    public void logI(String tag, String msg) {
        C1538420q1l c1538420q1l;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            c1538420q1l.LJ(tag, msg);
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) throws JSONException {
        Object obj;
        PopupHybridParamVoNew popupHybridParamVoNew;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_MONITOR_DIALOG_EVENT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_MONITOR_DIALOG_EVENT.value");
        if (boolLIZ.booleanValue()) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0q29
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    int dimensionPixelSize;
                    if (view != null && this.getActivity() != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vg8)) != null) {
                        View view2 = view;
                        AnnieDialog annieDialog = this;
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBottom() == view2.getBottom()) {
                            int iLJFF = C1539540q3Z.LIZLLL(annieDialog.requireActivity()).heightPixels - C1539780q3x.LJFF();
                            Resources resourcesLJ = C1539540q3Z.LJ();
                            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesLJ, "navigation_bar_height", "dimen", "android");
                            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
                                dimensionPixelSize = resourcesLJ.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                            } else {
                                dimensionPixelSize = 0;
                            }
                            int i = iLJFF - dimensionPixelSize;
                            float fMin = Math.min(1.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() / Math.max(1.0f, i * 1.0f));
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("annieDialog show event. screenHeight:");
                            sb.append(i);
                            sb.append(" dialogHeight:");
                            sb.append(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight());
                            sb.append(" percent:");
                            sb.append(fMin);
                            hybridLogger.i("BaseDialogFragment", StringBuilderCache.release(sb), null, null);
                            ((IAnnieDialogService) AnnieEnv.LIZIZ(IAnnieDialogService.class)).onShowDialogEvent(fMin);
                        }
                    }
                }
            });
        }
        Bundle arguments = getArguments();
        PopupHybridParamVoNew popupHybridParamVoNew2 = null;
        if (arguments == null) {
            obj = null;
        } else {
            try {
                obj = arguments.get("hybrid_pop_vo_new");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.ann39", "chandtrgra2di", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if ((obj instanceof PopupHybridParamVoNew) && (popupHybridParamVoNew = (PopupHybridParamVoNew) obj) != null) {
            String strLJIIJ = popupHybridParamVoNew.LJIIJ();
            if (strLJIIJ != null) {
                C0M1V.LIZ(view, strLJIIJ);
            }
            popupHybridParamVoNew2 = popupHybridParamVoNew;
        }
        Result.m1866constructorimpl(popupHybridParamVoNew2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateVoSizeParam(boolean r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 952
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.dialog.AnnieDialog.updateVoSizeParam(boolean, int, int):void");
    }

    @Override // com.bytedance.android.annie.container.dialog.BaseDialogFragment
    public void reportCustom(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i, String str3) {
        super.reportCustom(view, str, str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, i, str3);
        ((InterfaceC1482660oZp) getService(InterfaceC1482660oZp.class)).LJZ().LIZIZ(view, str, str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, i, str3);
    }
}
