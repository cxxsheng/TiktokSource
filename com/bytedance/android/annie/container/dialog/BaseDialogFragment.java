package com.bytedance.android.annie.container.dialog;

import X.AnonymousClass1847;
import X.AnonymousClass1849;
import X.C1423360n2B;
import X.C1482800oa3;
import X.C1484260ocP;
import X.C1538550q1y;
import X.C1538610q24;
import X.C1538640q27;
import X.C1538680q2B;
import X.C1539540q3Z;
import X.C1539780q3x;
import X.C184F;
import X.C18N3;
import X.C18N5;
import X.C18N8;
import X.DialogInterfaceOnShowListenerC824600WGh;
import X.InterfaceC1418980mv7;
import X.InterfaceC212646183l;
import X.InterfaceC646602Xl;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.container.dialog.BaseDialogFragment;
import com.bytedance.android.annie.container.fragment.AnnieFragment;
import com.bytedance.android.annie.dialog.NoMarginSheetBaseDialog;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.view.PullDownCloseIndicatorContainer;
import com.bytedance.android.livesdk.pannel.CloseType;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseDialogFragment extends HybridDialog implements DialogInterface.OnShowListener, SceneInterface {
    public static final C1538680q2B Companion = new Object() { // from class: X.0q2B
    };
    public Boolean entranceFlag;
    public HybridFragment mAnnieFragment;
    public PopupHybridParamVoNew mPopHybridParamVoNew;
    public View mRootView;
    public int mUpFullStatusBarBgColor;
    public C1538610q24 screenInfo;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int mDefaultStatusBarColor = ViewCompat.MEASURED_STATE_MASK;
    public boolean mEnableToHalf = true;
    public boolean mEnableToFull = true;
    public boolean mIsCardScrollReachTop = true;
    public List<HybridDialog.IDialogActionListener> mActionListeners = new ArrayList();
    public final Lazy changeConfigDialogTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(26));
    public boolean showSuccess = true;

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void addOnPreDrawListener() {
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    public abstract void checkIsValidDialog();

    public abstract HybridFragment getAnnieFragmentNew(PopupHybridParamVoNew popupHybridParamVoNew);

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ String getBizKey();

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/annie/container/dialog/BaseDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseDialogFragment";
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean isPopup() {
        return false;
    }

    public abstract void logI(String str, String str2);

    public abstract void parseBusinessArguments(Bundle bundle);

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ void reloadTemplate(Map<String, ? extends Object> map);

    public void reportCustom(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i, String str3) {
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog, com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ void setJSBridgeListener(InterfaceC1418980mv7 interfaceC1418980mv7);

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

    public abstract void updateVoParamsByCustom();

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public IHybridComponent getHybridComponent() {
        return this.mAnnieFragment;
    }

    public final HybridFragment getMAnnieFragment() {
        return this.mAnnieFragment;
    }

    public final int getMDefaultStatusBarColor() {
        return this.mDefaultStatusBarColor;
    }

    public final PopupHybridParamVoNew getMPopHybridParamVoNew() {
        return this.mPopHybridParamVoNew;
    }

    public final int getMUpFullStatusBarBgColor() {
        return this.mUpFullStatusBarBgColor;
    }

    public final boolean getShowSuccess() {
        return this.showSuccess;
    }

    private final void configViewAndWindow() {
        configViewByPopHybridParams();
        addAnnieFragmentNew();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1423360n2B.LIZIZ(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        Application application = C1482800oa3.LIZ;
    }

    private final void bindEvent() throws JSONException {
        bindCloseEvent();
        bindContainerClickEvent();
        bindPullUpProcessor();
        bindSlideProcessor();
    }

    private final Boolean getChangeConfigDialogTime() {
        return (Boolean) this.changeConfigDialogTime$delegate.getValue();
    }

    private final void parseArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            parseSpecificArguments(arguments);
            parseBusinessArguments(arguments);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        if (getFragmentManager() != null) {
            super.dismiss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        if (getFragmentManager() != null) {
            super.dismissAllowingStateLoss();
        }
    }

    public final int getRealNavigationBarHeight() {
        C1538610q24 c1538610q24 = this.screenInfo;
        if (c1538610q24 != null) {
            return c1538610q24.LIZLLL;
        }
        return C1539780q3x.LIZJ(getActivity());
    }

    private final void bindCloseEvent() {
        SheetBaseDialog sheetBaseDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof SheetBaseDialog) && (sheetBaseDialog = (SheetBaseDialog) dialog) != null) {
            sheetBaseDialog.setLiveBottomSheetOutsideListener(new InterfaceC212646183l() { // from class: X.0WFI
                @Override // X.InterfaceC212646183l
                public final void LIZ(boolean z) {
                }

                @Override // X.InterfaceC212646183l
                public final void LIZIZ(boolean z, CloseType closeType) {
                    Intrinsics.checkNotNullParameter(closeType, "closeType");
                    if (!z) {
                        this.LIZ.sendJsEvent("H5_tapWebMaskView", new JSONObject());
                        this.LIZ.sendCloseEvent(closeType);
                    }
                }
            });
        }
    }

    private final void bindContainerClickEvent() {
        View view_$_findCachedViewByID = _$_findCachedViewByID(R.id.kwp);
        if (view_$_findCachedViewByID != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewByID, new ACListenerS57S0100000_20(this, 7));
        }
    }

    private final void bindSlideProcessor() {
        final SheetBaseDialog sheetBaseDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof SheetBaseDialog) && (sheetBaseDialog = (SheetBaseDialog) dialog) != null) {
            sheetBaseDialog.setSheetSlideProcessor(new AnonymousClass1849() { // from class: X.0q26
                @Override // X.AnonymousClass1849
                public final boolean LIZIZ() {
                    PopupHybridParamVoNew mPopHybridParamVoNew;
                    PopupHybridParamVoNew mPopHybridParamVoNew2 = this.LIZ.getMPopHybridParamVoNew();
                    if ((mPopHybridParamVoNew2 == null || mPopHybridParamVoNew2.LJIIJJI() || ((mPopHybridParamVoNew = this.LIZ.getMPopHybridParamVoNew()) != null && mPopHybridParamVoNew.LLLFZ() > 0)) && !C1538640q27.LIZ(this.LIZ.getActivity())) {
                        HybridFragment mAnnieFragment = this.LIZ.getMAnnieFragment();
                        if (!(mAnnieFragment instanceof AnnieFragment) || mAnnieFragment == null || !mAnnieFragment.disableDragDown()) {
                            return false;
                        }
                    }
                    return true;
                }

                @Override // X.AnonymousClass1849
                public final boolean LIZ(int i) {
                    Object objCreateFailure;
                    int iDip2Px;
                    boolean z;
                    BaseDialogFragment baseDialogFragment = this.LIZ;
                    SheetBaseDialog sheetBaseDialog2 = sheetBaseDialog;
                    try {
                        PopupHybridParamVoNew mPopHybridParamVoNew = baseDialogFragment.getMPopHybridParamVoNew();
                        Intrinsics.checkNotNull(mPopHybridParamVoNew);
                        if (mPopHybridParamVoNew.LLLFZ() == 0) {
                            iDip2Px = ((FrameLayout) sheetBaseDialog2.findViewById(R.id.vg8)).getHeight();
                        } else {
                            Context context = sheetBaseDialog2.getContext();
                            Intrinsics.checkNotNull(baseDialogFragment.getMPopHybridParamVoNew());
                            iDip2Px = (int) UIUtils.dip2Px(context, r0.LLLFZ());
                        }
                        if (i > C1539540q3Z.LJFF() - iDip2Px) {
                            z = true;
                        } else {
                            z = false;
                        }
                        objCreateFailure = Boolean.valueOf(z);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann.con.di.BaseDialogFragment$bindSlideProcessor$1$1", "shouldInterceptSlide", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        return ((Boolean) objCreateFailure).booleanValue();
                    }
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    return true;
                }

                @Override // X.AnonymousClass1849
                public final boolean LIZJ(MotionEvent motionEvent) {
                    PullDownCloseIndicatorContainer pullDownCloseIndicatorContainer;
                    if (!AnnieConfigSettingKeys.ANNIE_ALLOW_NEW_INDICATOR_PULL_DOWN.LIZ().booleanValue() || motionEvent == null) {
                        return false;
                    }
                    try {
                        View view = this.LIZ.mRootView;
                        if (view != null) {
                            pullDownCloseIndicatorContainer = (PullDownCloseIndicatorContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u7s);
                        } else {
                            pullDownCloseIndicatorContainer = null;
                        }
                        Rect rect = new Rect();
                        if (pullDownCloseIndicatorContainer != null) {
                            pullDownCloseIndicatorContainer.getGlobalVisibleRect(rect);
                        }
                        if (motionEvent.getRawX() < rect.left || motionEvent.getRawX() > rect.right || motionEvent.getRawY() < rect.top) {
                            return false;
                        }
                        if (motionEvent.getRawY() > rect.bottom) {
                            return false;
                        }
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann.con.di.BaseDialogFragment$bindSlideProcessor$1$1", "inIndicatorArea", "java/lang/Exception", ProfileManager.VERSION);
                        return false;
                    }
                }
            });
        }
    }

    private final void configPullUp() {
        SheetBaseDialog sheetBaseDialog;
        PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
        if (popupHybridParamVoNew != null) {
            Dialog dialog = getDialog();
            if ((dialog instanceof SheetBaseDialog) && (sheetBaseDialog = (SheetBaseDialog) dialog) != null) {
                sheetBaseDialog.setEnablePullUp(popupHybridParamVoNew.LLJJJIL(), popupHybridParamVoNew.getHeight(), popupHybridParamVoNew.LLLILZLLLI());
            }
        }
    }

    private final String getCurUrl() {
        View hybridView;
        WebView webView;
        HybridFragment hybridFragment = this.mAnnieFragment;
        if (hybridFragment != null) {
            hybridView = hybridFragment.getHybridView();
        } else {
            hybridView = null;
        }
        if (!(hybridView instanceof WebView) || (webView = (WebView) hybridView) == null) {
            return null;
        }
        return webView.getUrl();
    }

    public final int getConfigOrientation() {
        C1538610q24 c1538610q24 = this.screenInfo;
        if (c1538610q24 != null) {
            return c1538610q24.LJ;
        }
        return C1539540q3Z.LJ().getConfiguration().orientation;
    }

    public final DisplayMetrics getRealDisplayMetrics() {
        C1538610q24 c1538610q24 = this.screenInfo;
        if (c1538610q24 != null) {
            DisplayMetrics displayMetrics = c1538610q24.LIZJ;
            if (displayMetrics == null) {
                Intrinsics.throwUninitializedPropertyAccessException("realDisplayMetrics");
            } else {
                return displayMetrics;
            }
        }
        return C1539540q3Z.LIZLLL(getActivity());
    }

    public final int getScreenHeight() {
        C1538610q24 c1538610q24 = this.screenInfo;
        if (c1538610q24 != null) {
            return c1538610q24.LIZ.heightPixels;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return UIUtils.getScreenHeight(activity);
        }
        return C1539540q3Z.LJFF();
    }

    public final int getScreenWidth() {
        C1538610q24 c1538610q24 = this.screenInfo;
        if (c1538610q24 != null) {
            return c1538610q24.LIZ.widthPixels;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            return UIUtils.getScreenWidth(activity);
        }
        return C1539540q3Z.LJI();
    }

    public final boolean isLandscape() {
        C1538610q24 c1538610q24 = this.screenInfo;
        if (c1538610q24 != null) {
            int i = c1538610q24.LIZIZ;
            if (i != 0 && i != 8 && i != 6) {
                return false;
            }
            return true;
        }
        return C1538640q27.LIZ(getActivity());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (!C1482800oa3.LJI) {
            return;
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_FIX_TRANSITION_ANIM.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_FIX_TRANSITION_ANIM.value");
        if (boolLIZ.booleanValue()) {
            tryResetTransitionAnim();
        }
    }

    public final boolean shouldLoadBackground() {
        PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
        if (popupHybridParamVoNew == null) {
            return true;
        }
        if (popupHybridParamVoNew.getWidth() == 0 && popupHybridParamVoNew.getHeight() == 0) {
            return true;
        }
        return false;
    }

    private final void addAnnieFragmentNew() {
        PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
        Intrinsics.checkNotNull(popupHybridParamVoNew);
        HybridFragment annieFragmentNew = getAnnieFragmentNew(popupHybridParamVoNew);
        logI("BaseDialogFragment", "create annie fragment succeed and add it");
        this.mAnnieFragment = annieFragmentNew;
        annieFragmentNew.setOnScrollChangeListener(new IHybridComponent.IOnScrollChangeListener() { // from class: X.0q28
            @Override // com.bytedance.android.annie.api.card.IHybridComponent.IOnScrollChangeListener
            public final void onScrollChange(IHybridComponent iHybridComponent, int i, int i2, int i3, int i4) {
                BaseDialogFragment baseDialogFragment = this.LIZ;
                boolean z = false;
                if (i3 <= i2 && i2 < 1) {
                    z = true;
                }
                baseDialogFragment.mIsCardScrollReachTop = z;
                Iterator<T> it = baseDialogFragment.mActionListeners.iterator();
                while (it.hasNext()) {
                    ((HybridDialog.IDialogActionListener) it.next()).onScroll(i2 - i4);
                }
            }
        });
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.vg8, annieFragmentNew);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void bindPullUpProcessor() throws JSONException {
        SheetBaseDialog sheetBaseDialog;
        Dialog dialog = getDialog();
        if ((dialog instanceof SheetBaseDialog) && (sheetBaseDialog = (SheetBaseDialog) dialog) != null) {
            sheetBaseDialog.setBottomSheetPullUpProcessor(new C184F() { // from class: X.0q25
                @Override // X.C184F
                public final boolean LIZJ() {
                    return this.LIZ.mEnableToFull;
                }

                @Override // X.C184F
                public final boolean LIZLLL() {
                    return this.LIZ.mEnableToHalf;
                }

                @Override // X.C184F
                public final boolean LIZ() {
                    PopupHybridParamVoNew mPopHybridParamVoNew;
                    if (C1482800oa3.LIZIZ().LIZIZ.LIZJ || (mPopHybridParamVoNew = this.LIZ.getMPopHybridParamVoNew()) == null || !mPopHybridParamVoNew.LLJJJIL()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C184F
                public final boolean LIZIZ() {
                    PopupHybridParamVoNew mPopHybridParamVoNew = this.LIZ.getMPopHybridParamVoNew();
                    if (mPopHybridParamVoNew == null || !mPopHybridParamVoNew.LLJJJ()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C184F
                public final boolean LJ() {
                    AnnieFragment annieFragment;
                    PopupHybridParamVoNew mPopHybridParamVoNew = this.LIZ.getMPopHybridParamVoNew();
                    if (mPopHybridParamVoNew != null && mPopHybridParamVoNew.LIZJ()) {
                        BaseDialogFragment baseDialogFragment = this.LIZ;
                        if (baseDialogFragment.mIsCardScrollReachTop) {
                            HybridFragment mAnnieFragment = baseDialogFragment.getMAnnieFragment();
                            if ((mAnnieFragment instanceof AnnieFragment) && (annieFragment = (AnnieFragment) mAnnieFragment) != null && annieFragment.isEngineViewReachTop$annie_release()) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return this.LIZ.mIsCardScrollReachTop;
                }

                @Override // X.C184F
                public final boolean inIgnoreArea(MotionEvent event) {
                    AnnieFragment annieFragment;
                    Intrinsics.checkNotNullParameter(event, "event");
                    HybridFragment mAnnieFragment = this.LIZ.getMAnnieFragment();
                    if ((mAnnieFragment instanceof AnnieFragment) && (annieFragment = (AnnieFragment) mAnnieFragment) != null) {
                        return annieFragment.inIgnoreArea(event);
                    }
                    return false;
                }
            });
        }
        PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
        if (popupHybridParamVoNew != null && popupHybridParamVoNew.LLJJJIL()) {
            sendHalfFullStatusJSB(1);
        }
    }

    private final void configViewByPopHybridParams() {
        PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
        if (popupHybridParamVoNew != null && popupHybridParamVoNew.LLLJIL()) {
            ImageView imageView = (ImageView) _$_findCachedViewByID(R.id.mgp);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            View view_$_findCachedViewByID = _$_findCachedViewByID(R.id.mgp);
            if (view_$_findCachedViewByID != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewByID, new ACListenerS40S0100000_2(this, 36));
            }
        }
    }

    private final boolean shouldHideDim() {
        boolean z;
        PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
        if (popupHybridParamVoNew == null) {
            return true;
        }
        if ((popupHybridParamVoNew.LLJJJJ() & 80) == 80) {
            z = true;
        } else {
            z = false;
        }
        if (!popupHybridParamVoNew.LLLIILIL() || (z && !popupHybridParamVoNew.LLLIL())) {
            return true;
        }
        return false;
    }

    private final boolean transStatusBar() {
        if (getContext() != null) {
            boolean zIsLandscape = isLandscape();
            if (isFullScreen() && !zIsLandscape && !C1482800oa3.LIZIZ().LIZIZ.LIZJ) {
                return true;
            }
            Boolean boolLIZ = AnnieConfigSettingKeys.HYBRID_LANDSCAPE_IS_FULLSCREEN.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "HYBRID_LANDSCAPE_IS_FULLSCREEN.value");
            if (boolLIZ.booleanValue() && zIsLandscape) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void setWindowAttr() {
        Window window;
        Window window2;
        Window window3;
        Window window4;
        Dialog dialog = getDialog();
        if (dialog != null && (window4 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window3, 67108864);
        }
        Dialog dialog3 = getDialog();
        Window window5 = null;
        if (dialog3 != null) {
            window5 = dialog3.getWindow();
        }
        if (window5 != null) {
            window5.setStatusBarColor(0);
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_ANNIE_DIALOG_NAVIGATION_BAR_COLOR_SET.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_ANNIE_DIALOG_NAVIGATION_BAR_COLOR_SET.value");
        if (boolLIZ.booleanValue()) {
            Dialog dialog4 = getDialog();
            if (dialog4 != null && (window2 = dialog4.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 134217728);
            }
            Dialog dialog5 = getDialog();
            if (dialog5 != null && (window = dialog5.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, 0);
            }
        }
    }

    public final boolean isFullScreen() {
        int iLLJJJJJIL;
        if (C1482800oa3.LJI && (C1482800oa3.LIZIZ().LIZIZ.LIZJ || C1482800oa3.LIZIZ().LIZIZ.LIZLLL)) {
            return false;
        }
        PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
        if (popupHybridParamVoNew != null && popupHybridParamVoNew.LLJJJIL()) {
            PopupHybridParamVoNew popupHybridParamVoNew2 = this.mPopHybridParamVoNew;
            if (popupHybridParamVoNew2 == null || !popupHybridParamVoNew2.LLLJ()) {
                return false;
            }
        } else {
            PopupHybridParamVoNew popupHybridParamVoNew3 = this.mPopHybridParamVoNew;
            if (popupHybridParamVoNew3 != null) {
                iLLJJJJJIL = popupHybridParamVoNew3.LLJJJJJIL();
            } else {
                iLLJJJJJIL = 0;
            }
            if (RangesKt___RangesKt.coerceAtMost(iLLJJJJJIL / 100.0f, 1.0f) < 1.0f) {
                return false;
            }
        }
        return true;
    }

    private final void tryResetTransitionAnim() {
        Window window;
        Object objCreateFailure;
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        if (Intrinsics.areEqual(this.entranceFlag, Boolean.TRUE) && window != null) {
            this.entranceFlag = Boolean.FALSE;
            PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
            if (popupHybridParamVoNew != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (popupHybridParamVoNew.LLL()) {
                    if (C1539540q3Z.LJ().getConfiguration().orientation == 2) {
                        attributes.windowAnimations = R.style.__res_0x7f1205f3;
                    } else {
                        PopupHybridParamVoNew popupHybridParamVoNew2 = this.mPopHybridParamVoNew;
                        Intrinsics.checkNotNull(popupHybridParamVoNew2);
                        if (TextUtils.equals(popupHybridParamVoNew2.LLLFFI(), "right")) {
                            attributes.windowAnimations = R.style.__res_0x7f1205f3;
                        } else {
                            attributes.windowAnimations = R.style.__res_0x7f1205f4;
                        }
                    }
                }
                try {
                    window.setAttributes(attributes);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.con.di.bas113", "tryResetTransitionAnim", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    List<C18N8> list = C18N3.LIZ;
                    C18N3.LIZ(new C18N5("BaseDialogFragment", LogLevel.ERROR, thM1869exceptionOrNullimpl, null, 8), true);
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        if (this.entranceFlag == null) {
            this.entranceFlag = Boolean.TRUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void configDialogWindowParams() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.dialog.BaseDialogFragment.configDialogWindowParams():void");
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setEnableToFull(boolean z) {
        this.mEnableToFull = z;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setEnableToHalf(boolean z) {
        this.mEnableToHalf = z;
    }

    public final void setMAnnieFragment(HybridFragment hybridFragment) {
        this.mAnnieFragment = hybridFragment;
    }

    public final void setMDefaultStatusBarColor(int i) {
        this.mDefaultStatusBarColor = i;
    }

    public final void setMPopHybridParamVoNew(PopupHybridParamVoNew popupHybridParamVoNew) {
        this.mPopHybridParamVoNew = popupHybridParamVoNew;
    }

    public final void setMUpFullStatusBarBgColor(int i) {
        this.mUpFullStatusBarBgColor = i;
    }

    public final void setShowSuccess(boolean z) {
        this.showSuccess = z;
    }

    private final boolean isVerticalBottom(int i) {
        if ((i & 80) == 80 && !isLandscape()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public <T extends InterfaceC646602Xl> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) Annie.LJIIIZ(clazz, getBizKey());
    }

    public final float px2Dp(int i) {
        C1538610q24 c1538610q24 = this.screenInfo;
        if (c1538610q24 != null) {
            return i / c1538610q24.LIZ.density;
        }
        return C1539540q3Z.LJIIIZ(i);
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void registerActionListener(HybridDialog.IDialogActionListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mActionListeners.add(listener);
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setCusCancelable(boolean z) {
        setCancelable(z);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(z);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setPullDownClose(boolean z) {
        C1538550q1y.LIZLLL(this.mPopHybridParamVoNew, Boolean.valueOf(z), "pull_down_close");
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setPullDownHeight(int i) {
        C1538550q1y.LIZLLL(this.mPopHybridParamVoNew, Integer.valueOf(i), "pull_down_height");
    }

    public final void updateWindowRadius(int i) {
        HybridFragment hybridFragment = this.mAnnieFragment;
        if (hybridFragment != null) {
            hybridFragment.setRadius(dp2Px(i));
        }
    }

    private final void parseSpecificArguments(Bundle bundle) {
        PopupHybridParamVoNew popupHybridParamVoNew;
        Parcelable parcelable = bundle.getParcelable("hybrid_pop_vo_new");
        if (parcelable instanceof PopupHybridParamVoNew) {
            popupHybridParamVoNew = (PopupHybridParamVoNew) parcelable;
        } else {
            popupHybridParamVoNew = null;
        }
        this.mPopHybridParamVoNew = popupHybridParamVoNew;
    }

    private final void setCloseAlpha(Dialog dialog) {
        SheetBaseDialog sheetBaseDialog;
        AnonymousClass1847 anonymousClass1847 = new AnonymousClass1847() { // from class: X.0q23
            @Override // X.AnonymousClass1847
            public final void LIZ(View bottomSheet, float f) {
                AnnieFragment annieFragment;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                HybridFragment mAnnieFragment = this.LIZ.getMAnnieFragment();
                if ((mAnnieFragment instanceof AnnieFragment) && (annieFragment = (AnnieFragment) mAnnieFragment) != null) {
                    annieFragment.onDialogSlide(bottomSheet, f);
                }
            }

            @Override // X.AnonymousClass1847
            public final void onStateChanged(View bottomSheet, int i) throws JSONException {
                AnnieFragment annieFragment;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (this.LIZ.getActivity() == null) {
                    return;
                }
                FragmentActivity activity = this.LIZ.getActivity();
                Intrinsics.checkNotNull(activity);
                Window window = activity.getWindow();
                if (window != null) {
                    HybridFragment mAnnieFragment = this.LIZ.getMAnnieFragment();
                    if ((mAnnieFragment instanceof AnnieFragment) && (annieFragment = (AnnieFragment) mAnnieFragment) != null) {
                        annieFragment.onDialogPullUpStateChange(i);
                    }
                    if (i != 1) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    this.LIZ.sendHalfFullStatusJSB(3);
                                    return;
                                }
                                return;
                            }
                            this.LIZ.sendHalfFullStatusJSB(1);
                            return;
                        }
                        this.LIZ.sendHalfFullStatusJSB(2);
                        PopupHybridParamVoNew mPopHybridParamVoNew = this.LIZ.getMPopHybridParamVoNew();
                        if (mPopHybridParamVoNew == null || mPopHybridParamVoNew.LLLJ()) {
                            return;
                        }
                        window.setStatusBarColor(this.LIZ.getMUpFullStatusBarBgColor());
                        return;
                    }
                    if (window.getStatusBarColor() == this.LIZ.getMDefaultStatusBarColor()) {
                        return;
                    }
                    window.setStatusBarColor(this.LIZ.getMDefaultStatusBarColor());
                }
            }
        };
        if ((dialog instanceof SheetBaseDialog) && (sheetBaseDialog = (SheetBaseDialog) dialog) != null) {
            sheetBaseDialog.setStateCallback(anonymousClass1847);
        }
    }

    public final int dp2Px(float f) {
        C1538610q24 c1538610q24 = this.screenInfo;
        if (c1538610q24 != null) {
            return (int) ((f * c1538610q24.LIZ.density) + 0.5f);
        }
        return C1539540q3Z.LIZ(f);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Iterator<T> it = this.mActionListeners.iterator();
        while (it.hasNext()) {
            ((HybridDialog.IDialogActionListener) it.next()).onDismiss();
        }
    }

    public void onShow(DialogInterface dialogInterface) {
        Iterator<T> it = this.mActionListeners.iterator();
        while (it.hasNext()) {
            ((HybridDialog.IDialogActionListener) it.next()).onShow();
        }
    }

    public final void sendCloseEvent(CloseType closeType) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", closeType.getTag());
        sendJsEvent("containerShouldClose", jSONObject);
    }

    public final void sendHalfFullStatusJSB(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
            sendJsEvent("H5_halfFullStatusChange", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.con.di.bas113", "sendHalfFullStatusJSB", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public void setShowTopClose(boolean z) {
        AnnieFragment annieFragment;
        PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
        if (popupHybridParamVoNew != null && popupHybridParamVoNew.LLJJJIL()) {
            HybridFragment hybridFragment = this.mAnnieFragment;
            if ((hybridFragment instanceof AnnieFragment) && (annieFragment = (AnnieFragment) hybridFragment) != null) {
                annieFragment.setShowTopClose(z);
            }
        }
    }

    public View _$_findCachedViewByID(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (!C1482800oa3.LJI) {
            return;
        }
        if (!getChangeConfigDialogTime().booleanValue()) {
            setWindowAttr();
        }
        configDialogWindowParams();
        if (getShowsDialog()) {
            Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_WEAK_DIALOG_LISTENER.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_WEAK_DIALOG_LISTENER.value");
            if (boolLIZ.booleanValue()) {
                Dialog dialog = getDialog();
                if (dialog != null) {
                    dialog.setOnShowListener(new DialogInterfaceOnShowListenerC824600WGh(this));
                }
            } else {
                Dialog dialog2 = getDialog();
                if (dialog2 != null) {
                    dialog2.setOnShowListener(this);
                }
            }
        }
        this.screenInfo = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r3) {
        /*
            r2 = this;
            java.lang.String r1 = "android:support:fragments"
            if (r3 == 0) goto L17
            r3.remove(r1)
            java.lang.String r0 = "android:fragments"
            r3.remove(r0)
            java.lang.String r0 = "androidx.lifecycle.BundlableSavedStateRegistry.key"
            android.os.Bundle r0 = r3.getBundle(r0)
            if (r0 == 0) goto L17
            r0.remove(r1)
        L17:
            super.onCreate(r3)
            X.0qFp<java.lang.Boolean> r0 = com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys.ENABLE_REUSE_SCREEN_SIZE_PARAMS
            java.lang.Object r1 = r0.LIZ()
            java.lang.String r0 = "ENABLE_REUSE_SCREEN_SIZE_PARAMS.value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L38
            X.0q24 r1 = new X.0q24
            androidx.fragment.app.FragmentActivity r0 = r2.getActivity()
            r1.<init>(r0)
            r2.screenInfo = r1
        L38:
            boolean r0 = X.C1482800oa3.LJI
            if (r0 != 0) goto L40
            r2.dismissAllowingStateLoss()
            return
        L40:
            r2.parseArguments()
            com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew r1 = r2.mPopHybridParamVoNew
            if (r1 == 0) goto L5a
            java.lang.String r0 = r1.LJIIJ()
            if (r0 != 0) goto L53
            java.lang.String r0 = r1.getUrl()
            if (r0 == 0) goto L5a
        L53:
            X.C1423360n2B.LIZ(r0, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L5d
        L5a:
            r2.dismissAllowingStateLoss()
        L5d:
            boolean r0 = r2.isLandscape()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto L6d
            r0 = 2131887596(0x7f1205ec, float:1.9409804E38)
            r2.setStyle(r1, r0)
            return
        L6d:
            r0 = 2131887595(0x7f1205eb, float:1.9409802E38)
            r2.setStyle(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.dialog.BaseDialogFragment.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog noMarginSheetBaseDialog;
        if (!C1482800oa3.LJI) {
            Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
            Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "super.onCreateDialog(savedInstanceState)");
            return dialogOnCreateDialog;
        }
        Context context = getContext();
        boolean zLLJJIJIIJIL = true;
        if (context != null) {
            PopupHybridParamVoNew popupHybridParamVoNew = this.mPopHybridParamVoNew;
            if (popupHybridParamVoNew != null && popupHybridParamVoNew.LLJJIII() && !C1482800oa3.LIZIZ().LIZIZ.LIZJ && !C1482800oa3.LIZIZ().LIZIZ.LIZLLL) {
                noMarginSheetBaseDialog = super.onCreateDialog(bundle);
                Window window = noMarginSheetBaseDialog.getWindow();
                if (window != null) {
                    window.setBackgroundDrawable(new ColorDrawable(0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 65792);
                }
            } else {
                noMarginSheetBaseDialog = new NoMarginSheetBaseDialog(context, C1538640q27.LIZ((Activity) context), C1482800oa3.LIZIZ().LIZIZ.LIZJ, transStatusBar());
            }
            PopupHybridParamVoNew popupHybridParamVoNew2 = this.mPopHybridParamVoNew;
            if (popupHybridParamVoNew2 != null) {
                zLLJJIJIIJIL = popupHybridParamVoNew2.LLJJIJIIJIL();
            }
            setCusCancelable(noMarginSheetBaseDialog, zLLJJIJIIJIL);
            return noMarginSheetBaseDialog;
        }
        Dialog dialogOnCreateDialog2 = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog2, "super.onCreateDialog(savedInstanceState)");
        return dialogOnCreateDialog2;
    }

    private final void setCusCancelable(Dialog dialog, boolean z) {
        setCancelable(z);
        dialog.setCanceledOnTouchOutside(z);
    }

    @Override // com.bytedance.android.annie.api.container.HybridDialog
    public <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Annie.LJIIL(clazz, obj, getBizKey());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws JSONException {
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C1482800oa3.LJI) {
            return;
        }
        if (!getChangeConfigDialogTime().booleanValue()) {
            updateVoParamsByCustom();
            configPullUp();
        }
        bindEvent();
        configViewAndWindow();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.con.di.bas113", "s", "java/lang/Throwable", ProfileManager.VERSION);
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===show():");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            sb.append("===");
            C1484260ocP.LIZIZ("BaseDialogFragment", StringBuilderCache.release(sb), false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (!C1482800oa3.LJI) {
            return null;
        }
        checkIsValidDialog();
        Boolean changeConfigDialogTime = getChangeConfigDialogTime();
        Intrinsics.checkNotNullExpressionValue(changeConfigDialogTime, "changeConfigDialogTime");
        if (changeConfigDialogTime.booleanValue()) {
            updateVoParamsByCustom();
            configPullUp();
            setWindowAttr();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0245, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateWindowAttr(android.app.Dialog r13, int r14, int r15) {
        /*
            r12 = this;
            if (r13 == 0) goto Ld5
            android.view.Window r3 = r13.getWindow()
            if (r3 == 0) goto Ld5
            com.bytedance.android.annie.ng.AnnieGlobalConfig r0 = X.C1482800oa3.LIZIZ()
            X.0oaq r0 = r0.LIZIZ
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto L1f
            com.bytedance.android.annie.ng.AnnieGlobalConfig r0 = X.C1482800oa3.LIZIZ()
            r0.getClass()
            X.0obZ r0 = X.C1482780oa1.LIZ
            boolean r0 = r0.LJIIIZ
            if (r0 == 0) goto Ld5
        L1f:
            com.bytedance.android.annie.ng.AnnieGlobalConfig r0 = X.C1482800oa3.LIZIZ()
            X.0oaq r0 = r0.LIZIZ
            boolean r0 = r0.LIZLLL
            if (r0 != 0) goto Ld5
            com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew r0 = r12.mPopHybridParamVoNew
            if (r0 == 0) goto Ld5
            android.view.WindowManager$LayoutParams r2 = r3.getAttributes()
            r2.gravity = r15
            boolean r0 = r12.isVerticalBottom(r15)
            r5 = 1
            if (r0 == 0) goto La0
            X.0qFp<java.lang.Boolean> r0 = com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys.ANNIE_DELETE_DIALOG_VERTIAL_BOTTOM_USE
            java.lang.Object r1 = r0.LIZ()
            java.lang.String r0 = "ANNIE_DELETE_DIALOG_VERTIAL_BOTTOM_USE.value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 != 0) goto La0
            r0 = 0
        L4e:
            if (r14 <= 0) goto L59
            if (r0 == 0) goto L59
            float r0 = (float) r14
            int r0 = X.C1539540q3Z.LIZ(r0)
            r2.width = r0
        L59:
            com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew r4 = r12.mPopHybridParamVoNew
            if (r4 == 0) goto La2
            int r0 = r4.LLLLIIL()
            if (r0 <= 0) goto L69
            int r0 = r4.LLLLIIL()
            r2.x = r0
        L69:
            int r0 = r4.LLLLIILL()
            if (r0 <= 0) goto L75
            int r0 = r4.LLLLIILL()
            r2.y = r0
        L75:
            int r0 = r4.LLLLII()
            if (r0 <= 0) goto La2
            android.content.Context r0 = r12.getContext()
            if (r0 == 0) goto La2
            android.content.res.Resources r0 = X.C1539540q3Z.LJ()
            android.content.res.Configuration r0 = r0.getConfiguration()
            int r1 = r0.orientation
            r0 = 2
            if (r1 == r0) goto La2
            int r0 = r4.LLLLII()
            float r1 = (float) r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 / r0
            int r0 = r12.getScreenWidth()
            float r0 = (float) r0
            float r0 = r0 * r1
            int r0 = (int) r0
            r2.width = r0
            goto La2
        La0:
            r0 = 1
            goto L4e
        La2:
            r3.setAttributes(r2)     // Catch: java.lang.Throwable -> Lab
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lab
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lab
            goto Lbe
        Lab:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ann.con.di.bas113"
            java.lang.String r2 = "uwiatt3"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lbe:
            java.lang.Throwable r9 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r9 == 0) goto Ld5
            java.util.List<X.18N8> r0 = X.C18N3.LIZ
            X.18N5 r6 = new X.18N5
            java.lang.String r7 = "BaseDialogFragment"
            com.bytedance.android.annie.log.LogLevel r8 = com.bytedance.android.annie.log.LogLevel.ERROR
            r10 = 0
            r11 = 8
            r6.<init>(r7, r8, r9, r10, r11)
            X.C18N3.LIZ(r6, r5)
        Ld5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.dialog.BaseDialogFragment.updateWindowAttr(android.app.Dialog, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateWebContainerSize(int r9, int r10, int r11) {
        /*
            Method dump skipped, instructions count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.dialog.BaseDialogFragment.updateWebContainerSize(int, int, int):void");
    }

    public final void updateWindowRadius(int i, int i2, int i3, int i4) {
        HybridFragment hybridFragment = this.mAnnieFragment;
        if (hybridFragment != null) {
            hybridFragment.setRadius(dp2Px(i), dp2Px(i2), dp2Px(i3), dp2Px(i4));
        }
    }

    public final void updateWindowSize(Dialog dialog, int i, int i2, int i3) {
        updateWindowAttr(dialog, i, i3);
        updateWebContainerSize(i, i2, i3);
        C1538550q1y.LIZLLL(this.mPopHybridParamVoNew, Integer.valueOf(C1539540q3Z.LIZ(i)), "preset_width_px");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPropNew(java.lang.String r5, int r6, int r7, int r8, int r9, com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew.HybridType r10) {
        /*
            r4 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "update dialog prop, url:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", width: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", height: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", radius: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BaseDialogFragment"
            r4.logI(r0, r1)
            android.app.Dialog r0 = r4.getDialog()
            if (r0 == 0) goto Ld2
            android.app.Dialog r0 = r4.getDialog()
            if (r0 == 0) goto Ld2
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto Ld2
            android.app.Dialog r0 = r4.getDialog()
            if (r0 == 0) goto L4d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r0)
        L4d:
            android.app.Dialog r0 = r4.getDialog()
            if (r0 == 0) goto L6c
            android.view.Window r1 = r0.getWindow()
            if (r1 == 0) goto L6c
            r0 = 32
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(r1, r0)
            boolean r0 = r4.shouldHideDim()
            if (r0 == 0) goto L73
            r0 = 6
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(r1, r0)
            r0 = 0
            r1.setDimAmount(r0)
        L6c:
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            if (r0 != 0) goto L7d
            return
        L73:
            android.view.WindowManager$LayoutParams r1 = r1.getAttributes()
            r0 = 1058642330(0x3f19999a, float:0.6)
            r1.dimAmount = r0
            goto L6c
        L7d:
            com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew r3 = r4.mPopHybridParamVoNew
            if (r3 == 0) goto Ld2
            com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew$HybridType r0 = com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew.HybridType.LYNX
            r1 = 0
            r2 = 1
            if (r10 == r0) goto L99
            if (r5 == 0) goto Ld2
            boolean r0 = kotlin.text.StringsKt.isBlank(r5)
            if (r0 != 0) goto Ld2
            java.lang.String r0 = r4.getCurUrl()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Ld2
        L99:
            boolean r0 = r3.LLLJIL()
            if (r0 == 0) goto La1
            int r7 = r7 + 48
        La1:
            r4.updateWindowRadius(r8)
            androidx.fragment.app.FragmentActivity r0 = r4.getActivity()
            boolean r0 = X.C1538640q27.LIZ(r0)
            if (r0 != 0) goto Lb5
            int r0 = r3.LLJJJJ()
            r4.updateWebContainerSize(r6, r7, r0)
        Lb5:
            if (r9 == r2) goto Lce
            com.bytedance.android.annie.ng.AnnieGlobalConfig r0 = X.C1482800oa3.LIZIZ()
            X.0oaq r0 = r0.LIZIZ
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto Lcf
            com.bytedance.android.annie.ng.AnnieGlobalConfig r0 = X.C1482800oa3.LIZIZ()
            r0.getClass()
            X.0obZ r0 = X.C1482780oa1.LIZ
            boolean r0 = r0.LJIIIZ
            if (r0 != 0) goto Lcf
        Lce:
            r1 = 1
        Lcf:
            r4.setCusCancelable(r1)
        Ld2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.dialog.BaseDialogFragment.setPropNew(java.lang.String, int, int, int, int, com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew$HybridType):void");
    }
}
