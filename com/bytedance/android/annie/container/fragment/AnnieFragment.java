package com.bytedance.android.annie.container.fragment;

import X.AbstractC1432180nGP;
import X.AbstractC1438710nQw;
import X.C02H6;
import X.C056G;
import X.C0HJM;
import X.C1421210myi;
import X.C1482780oa1;
import X.C1482800oa3;
import X.C1484260ocP;
import X.C1508540pFZ;
import X.C1538060q1B;
import X.C1538380q1h;
import X.C1538420q1l;
import X.C1538640q27;
import X.C1538720q2F;
import X.C1538730q2G;
import X.C1538790q2M;
import X.C1538880q2V;
import X.C1539140q2v;
import X.C1539170q2y;
import X.C1539380q3J;
import X.C1539540q3Z;
import X.C1539780q3x;
import X.C18N3;
import X.C18N5;
import X.C18N8;
import X.C5789027k;
import X.InterfaceC1418980mv7;
import X.InterfaceC1423080n1j;
import X.InterfaceC1426770n7g;
import X.InterfaceC1458630nx4;
import X.InterfaceC1482660oZp;
import X.InterfaceC1524250peu;
import X.InterfaceC1538090q1E;
import X.InterfaceC1538250q1U;
import X.InterfaceC1538470q1q;
import X.InterfaceC1538840q2R;
import X.InterfaceC1539260q37;
import X.InterfaceC1539310q3C;
import X.InterfaceC1539430q3O;
import X.InterfaceC646602Xl;
import X.ViewOnAttachStateChangeListenerC1539040q2l;
import X.ViewTreeObserverOnGlobalLayoutListenerC1449590niU;
import Y.ACListenerS30S0300000_30;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS118S0100000_31;
import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.FragmentCustomMonitorKey;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.bridge.method.LoadingMethods$HideLoadingMethod;
import com.bytedance.android.annie.bridge.method.LoadingMethods$ShowLoadingMethod;
import com.bytedance.android.annie.bridge.method.permission.RequestPermissionMethod;
import com.bytedance.android.annie.card.AnnieCard;
import com.bytedance.android.annie.card.web.WebComponent;
import com.bytedance.android.annie.card.web.secLink.LiveSecLinkManager;
import com.bytedance.android.annie.container.dialog.BaseDialogFragment;
import com.bytedance.android.annie.container.fragment.AnnieFragment;
import com.bytedance.android.annie.container.fragment.AnnieFragmentManager;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.android.annie.monitor.SlardarMonitorUtils;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.android.annie.ng.config.PrerenderConfig;
import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.HybridKitType;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.prerender.PrerenderMaxSizeLruCache;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.util.RomUtils;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.annie.view.ForceInterceptConstraintLayout;
import com.bytedance.android.annie.view.FullscreenVideoFrame;
import com.bytedance.android.annie.view.WebRiskHintView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.juggle.log.PermissionDialogMonitor;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes26.dex */
public class AnnieFragment extends HybridFragment implements WeakHandler.IHandler, InterfaceC1423080n1j, IInnerHybridFragment {
    public static final C1539380q3J Companion = new Object() { // from class: X.0q3J
    };
    public boolean hasSetCustomRealOpenTime;
    public boolean isCreateBySystem;
    public WeakReference<View> lynxScrollViewRef;
    public HybridFragment.IActionListener mActionListener;
    public C1538380q1h mAnnieContext;
    public View mBaseBarBackView;
    public View mBaseBarCloseView;
    public View mBaseBarShareView;
    public InterfaceC1539260q37 mCalendarMethodProvider;
    public FullscreenVideoFrame mCustomLayout;
    public View mCustomView;
    public WebChromeClient.CustomViewCallback mCustomViewCallback;
    public int mExtraHeight;
    public FrameLayout mFloatView;
    public FragmentParamVoNew mFragmentParamsNew;
    public int mGradientBgColorPosition;
    public WeakHandler mHandler;
    public int mHybridCardBgColor;
    public int[] mHybridCardGradientBgColor;
    public int mHybridCardScrollY;
    public View mIndicatorView;
    public boolean mIsError;
    public InterfaceC1418980mv7 mJSBridgeListener;
    public ShareInfo mJsbShareInfo;
    public boolean mKeyboardShown;
    public int mLastPaddingTop;
    public View mLoadingLayout;
    public AbstractC1432180nGP mLoadingSubFragmentProxy;
    public boolean mModStatusBar;
    public View mNavBar;
    public View mNavBarBackView;
    public View mNavBarCloseView;
    public AbstractC1438710nQw mNavBarFragmentProxy;
    public View mNavBarShareView;
    public TextView mNavBarTitleView;
    public ViewTreeObserver.OnGlobalLayoutListener mOnLayoutChangeListener;
    public InterfaceC1539310q3C mOnRequestPermissionsCallBack;
    public View mParentView;
    public ViewTreeObserver.OnPreDrawListener mPreDrawListener;
    public View mRootView;
    public InterfaceC1539430q3O mScreenShotProvider;
    public IHybridComponent.IOnScrollChangeListener mScrollListenerI;
    public View mTitleBarContainer;
    public WebRiskHintView mWebRiskHintView;
    public int preLength;
    public boolean profileShown;
    public Disposable subscribe;
    public boolean visibleChangeByApp;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public C1539170q2y configModel = new C1539170q2y(false, false);
    public int mDialogWidth = -1;
    public int mOrientation = -1;
    public boolean mClearHistory = true;
    public final Lazy enablePendingLoad$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(28));
    public final Lazy enableParentViewCheck$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(27));
    public final List<Pair<String, Object>> jsEventCacheList = new ArrayList();
    public final Lazy mShareInfo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(30));
    public List<HybridFragment.ILifeCycleListener> mLifecycleListeners = new ArrayList();
    public final Lazy mSoftKeyboardFixHeight$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(31));
    public final Lazy<ViewTreeObserverOnGlobalLayoutListenerC1449590niU> mGlobalLayoutListener = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 2));
    public final Lazy<ViewOnAttachStateChangeListenerC1539040q2l> mOnAttachStateListener = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 19));
    public int mPreviousHeight = -1;
    public int mPullUpState = -1;
    public final Lazy mNavBarHeight$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(29));
    public final Boolean disableWebViewLoad = AnnieConfigSettingKeys.DISABLE_WEB_VIEW_RETRY_RESOURCE.LIZ();
    public volatile boolean containerVisible = true;
    public final CompositeDisposable visibleChangeDisposes = new CompositeDisposable();

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void addOnPreDrawListener() {
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/annie/container/fragment/AnnieFragment";
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AnnieFragment";
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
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
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_bytedance_android_annie_container_fragment_AnnieFragment_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC1423080n1j
    public void onRefresh() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        com_bytedance_android_annie_container_fragment_AnnieFragment_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(this, i, strArr, iArr);
    }

    public boolean pullUpAdapterStatusBar() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void reloadTemplate(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public AbstractC1432180nGP getLoadingFragment() {
        return this.mLoadingSubFragmentProxy;
    }

    public final FrameLayout getMFloatView() {
        return this.mFloatView;
    }

    public final FragmentParamVoNew getMFragmentParamsNew() {
        return this.mFragmentParamsNew;
    }

    public final boolean getMModStatusBar() {
        return this.mModStatusBar;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void cancelLoading() {
        AbstractC1432180nGP abstractC1432180nGP = this.mLoadingSubFragmentProxy;
        if (abstractC1432180nGP != null) {
            abstractC1432180nGP.LIZJ();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final void bindCustomLayoutEvent() {
        FullscreenVideoFrame fullscreenVideoFrame = this.mCustomLayout;
        if (fullscreenVideoFrame != null) {
            fullscreenVideoFrame.setListener(new C056G() { // from class: X.0q3A
                @Override // X.C056G
                public final void onHideFullscreenVideoFrame() {
                    this.LIZ.onHideCustomView();
                }
            });
        }
    }

    private final String getUrl() {
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null) {
            return fragmentParamVoNew.getUrl();
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void back() {
        IHybridComponent mAnnieCard = getMAnnieCard();
        if (mAnnieCard != null) {
            mAnnieCard.goBack();
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void close() {
        if (isFullScreen()) {
            closeActivity();
        } else {
            closeDialogFragment();
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public String getBizKey() {
        String bizKey;
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h == null || (bizKey = c1538380q1h.getBizKey()) == null) {
            return "host";
        }
        return bizKey;
    }

    public final int getMNavBarHeight() {
        return ((Number) this.mNavBarHeight$delegate.getValue()).intValue();
    }

    public final ShareInfo getMShareInfo() {
        return (ShareInfo) this.mShareInfo$delegate.getValue();
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public boolean isFullScreen() {
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew == null || !fragmentParamVoNew.isFullScreen()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public boolean isPopup() {
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew == null || !fragmentParamVoNew.LLFFF()) {
            return false;
        }
        return true;
    }

    private final void bindKeyboardEvent() {
        ViewTreeObserver viewTreeObserver;
        this.mParentView = getParentView();
        this.mOnLayoutChangeListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0q2J
            public boolean a;
            public final int b = 148;
            public final Rect c = new Rect();

            /* JADX WARN: Removed duplicated region for block: B:105:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00b6 A[Catch: all -> 0x0168, TryCatch #0 {all -> 0x0168, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000c, B:9:0x0017, B:10:0x001c, B:13:0x0028, B:15:0x002f, B:19:0x003f, B:24:0x004a, B:26:0x0050, B:28:0x0056, B:29:0x005f, B:60:0x00de, B:76:0x0136, B:64:0x00f2, B:65:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:73:0x011f, B:74:0x0128, B:75:0x012c, B:30:0x0064, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x007d, B:46:0x009e, B:50:0x00a3, B:52:0x00b6, B:54:0x00bc, B:56:0x00d0, B:57:0x00d8, B:39:0x0086, B:41:0x008c, B:43:0x0090, B:45:0x0096, B:77:0x013e, B:80:0x0143, B:86:0x0153, B:88:0x0157, B:89:0x0161, B:83:0x0148, B:85:0x014c, B:90:0x0163), top: B:102:0x0002 }] */
            /* JADX WARN: Removed duplicated region for block: B:75:0x012c A[Catch: all -> 0x0168, TryCatch #0 {all -> 0x0168, blocks: (B:3:0x0002, B:5:0x0006, B:7:0x000c, B:9:0x0017, B:10:0x001c, B:13:0x0028, B:15:0x002f, B:19:0x003f, B:24:0x004a, B:26:0x0050, B:28:0x0056, B:29:0x005f, B:60:0x00de, B:76:0x0136, B:64:0x00f2, B:65:0x00f6, B:66:0x0100, B:68:0x0106, B:70:0x010c, B:73:0x011f, B:74:0x0128, B:75:0x012c, B:30:0x0064, B:32:0x006a, B:34:0x0070, B:36:0x0074, B:38:0x007d, B:46:0x009e, B:50:0x00a3, B:52:0x00b6, B:54:0x00bc, B:56:0x00d0, B:57:0x00d8, B:39:0x0086, B:41:0x008c, B:43:0x0090, B:45:0x0096, B:77:0x013e, B:80:0x0143, B:86:0x0153, B:88:0x0157, B:89:0x0161, B:83:0x0148, B:85:0x014c, B:90:0x0163), top: B:102:0x0002 }] */
            /* JADX WARN: Removed duplicated region for block: B:96:0x0183  */
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onGlobalLayout() {
                /*
                    Method dump skipped, instructions count: 399
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC1538760q2J.onGlobalLayout():void");
            }
        };
        View view = this.mParentView;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.mOnLayoutChangeListener);
        }
    }

    private final void bindTitleEvent() {
        registerBackEvent(this.mBaseBarBackView);
        registerBackEvent(this.mNavBarBackView);
        registerShareEvent(this.mBaseBarShareView);
        registerCloseEvent(this.mBaseBarCloseView);
        registerCloseEvent(this.mNavBarCloseView);
    }

    private final void closeDialogFragment() {
        if (getParentFragment() != null && (getParentFragment() instanceof BaseDialogFragment)) {
            Fragment parentFragment = getParentFragment();
            Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
            ((DialogFragment) parentFragment).dismissAllowingStateLoss();
        }
    }

    private final boolean getEnablePendingLoad() {
        Object value = this.enablePendingLoad$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-enablePendingLoad>(...)");
        return ((Boolean) value).booleanValue();
    }

    private final int getSoftInputMode() {
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        int i = -1;
        if (fragmentParamVoNew == null) {
            return -1;
        }
        if (fragmentParamVoNew.LJL()) {
            i = 48;
        }
        if (fragmentParamVoNew.LJJLJLI() >= 0) {
            return fragmentParamVoNew.LJJLJLI();
        }
        return i;
    }

    private final boolean isUgPadSceneNew() {
        FragmentParamVoNew fragmentParamVoNew;
        if (!isFullScreen() || !C1482800oa3.LIZIZ().LIZIZ.LIZJ || (fragmentParamVoNew = this.mFragmentParamsNew) == null || !fragmentParamVoNew.LJLIIIL()) {
            return false;
        }
        return true;
    }

    private final void removeKeyboardListener() {
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
        View view = this.mParentView;
        if (view != null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver, "it.viewTreeObserver");
            if (viewTreeObserver.isAlive() && (onGlobalLayoutListener = this.mOnLayoutChangeListener) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
            }
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void closeByReplace() {
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null && fragmentParamVoNew.LLIFFJFJJ()) {
            closeActivity();
        } else {
            closeDialogFragment();
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public boolean disableDragDown() {
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null && fragmentParamVoNew.LIZJ()) {
            if (this.mHybridCardScrollY > 0 || !isEngineViewReachTop$annie_release()) {
                return true;
            }
            return false;
        }
        if (this.mHybridCardScrollY > 0) {
            return true;
        }
        return false;
    }

    public final boolean getEnableParentViewCheck() {
        Object value = this.enableParentViewCheck$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-enableParentViewCheck>(...)");
        return ((Boolean) value).booleanValue();
    }

    public final boolean getMSoftKeyboardFixHeight() {
        Object value = this.mSoftKeyboardFixHeight$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mSoftKeyboardFixHeight>(...)");
        return ((Boolean) value).booleanValue();
    }

    public final boolean isEngineViewReachTop$annie_release() {
        View view;
        WeakReference<View> weakReference = this.lynxScrollViewRef;
        boolean z = false;
        if (weakReference != null && (view = weakReference.get()) != null && view.canScrollVertically(-1)) {
            z = true;
        }
        return !z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        Disposable disposable = this.subscribe;
        if (disposable != null) {
            disposable.dispose();
        }
        this.visibleChangeDisposes.dispose();
        InterfaceC1539430q3O interfaceC1539430q3O = this.mScreenShotProvider;
        if (interfaceC1539430q3O != null) {
            interfaceC1539430q3O.LIZ(false);
        }
    }

    private final void delaySafeRegisterScreenCaptureListener() {
        this.mScreenShotProvider = ((InterfaceC1426770n7g) getService(InterfaceC1426770n7g.class)).LLIIJLIL(getActivity(), this);
        this.subscribe = Observable.timer(1500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31(this, 8), new AConsumerS118S0100000_31(this, 9));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    private final View getParentView() {
        ViewGroup viewGroup;
        Window window = getWindow();
        if (window != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.content);
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                ?? IsFullScreen = isFullScreen();
                if (IsFullScreen < viewGroup.getChildCount()) {
                    viewGroup.getChildAt(IsFullScreen == true ? 1 : 0);
                }
                return viewGroup;
            }
        }
        return null;
    }

    private final Window getWindow() {
        Dialog dialog;
        if (isFullScreen()) {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return null;
            }
            return activity.getWindow();
        }
        DialogFragment dialogFragment = (DialogFragment) getParentFragment();
        if (dialogFragment == null || (dialog = dialogFragment.getDialog()) == null) {
            return null;
        }
        return dialog.getWindow();
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    @Deprecated(message = "不建议使用，请联系@jintai.001", replaceWith = @ReplaceWith(expression = "release()", imports = {}))
    public void handRelease() {
        C1538420q1l c1538420q1l;
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===handRelease: ");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
        }
        this.mLifecycleListeners.clear();
        super.release();
    }

    public final boolean needAdapterStatusBarColor() {
        FragmentParamVoNew fragmentParamVoNew;
        FragmentParamVoNew fragmentParamVoNew2;
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_PULL_UP_ADAPTER_STATUS_BAR.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_PULL_UP_ADAPTER_STATUS_BAR.value");
        if (!boolLIZ.booleanValue() || !pullUpAdapterStatusBar() || (fragmentParamVoNew = this.mFragmentParamsNew) == null || !fragmentParamVoNew.LLI() || (fragmentParamVoNew2 = this.mFragmentParamsNew) == null || !fragmentParamVoNew2.LJJLL()) {
            return false;
        }
        return true;
    }

    public final void onHideCustomView() {
        if (this.mCustomView == null) {
            this.mCustomViewCallback = null;
            return;
        }
        TextView textView = this.mNavBarTitleView;
        if (textView != null) {
            textView.setVisibility(0);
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
    public void onPause() throws NoSuchMethodException, SecurityException {
        HybridCard hybridCard;
        super.onPause();
        IHybridComponent mAnnieCard = getMAnnieCard();
        if ((mAnnieCard instanceof AnnieCard) && (hybridCard = (HybridCard) mAnnieCard) != null) {
            hybridCard.onPause();
        }
        sendVisibleChangeEvent(false);
        FragmentActivity activity = getActivity();
        if (activity != null && activity.isFinishing()) {
            AnnieFragmentManager.LJ(null, containerId(), true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.visibleChangeDisposes.add(Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 8), new AConsumerS118S0100000_31(this, 10)));
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void release() {
        C1538420q1l c1538420q1l;
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===release: ");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
        }
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null && !fragmentParamVoNew.LJLI()) {
            super.release();
        }
        this.mLifecycleListeners.clear();
    }

    private final void bindEvent() {
        FragmentParamVoNew fragmentParamVoNew;
        C1538420q1l c1538420q1l;
        bindTitleEvent();
        bindCustomLayoutEvent();
        FragmentParamVoNew fragmentParamVoNew2 = this.mFragmentParamsNew;
        if ((fragmentParamVoNew2 != null && fragmentParamVoNew2.LLFFF()) || ((fragmentParamVoNew = this.mFragmentParamsNew) != null && fragmentParamVoNew.LLIFFJFJJ())) {
            bindKeyboardEvent();
        }
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===bindEvent: ");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
        }
    }

    private final void closeActivity() {
        String url;
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null && (url = fragmentParamVoNew.getUrl()) != null && !StringsKt__StringsKt.isBlank(url)) {
            if (Intrinsics.areEqual(Uri.parse(url).getQueryParameter("intercept_back"), ProfileManager.VERSION)) {
                IHybridComponent mAnnieCard = getMAnnieCard();
                if (mAnnieCard != null) {
                    mAnnieCard.sendJsEvent("H5_webcastPageQuit", new JSONObject());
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

    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v4 */
    private final boolean reuseAnnieCard() {
        ?? r2;
        ViewGroup viewGroup;
        final FrameLayout frameLayout = (FrameLayout) _$_findCachedViewByID(com.ss.android.ugc.aweme.R.id.kww);
        if (frameLayout != null && frameLayout.getChildCount() == 0) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
            if (fragmentParamVoNew != null && fragmentParamVoNew.LJLI()) {
                Object objLIZIZ = C1508540pFZ.LIZIZ((String) fragmentParamVoNew.y1.getValue());
                ViewParent parent = null;
                if (objLIZIZ instanceof AnnieCard) {
                    r2 = (View) objLIZIZ;
                } else {
                    r2 = 0;
                }
                objectRef.element = r2;
                if (r2 != 0) {
                    parent = r2.getParent();
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
            }
            if (objectRef.element != 0) {
                TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0q2c
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1538420q1l c1538420q1l;
                        if (this.a.getEnableParentViewCheck()) {
                            AnnieCard annieCard = objectRef.element;
                            ViewParent parent2 = null;
                            if (annieCard != null && annieCard.getParent() != null) {
                                C1538380q1h c1538380q1h = this.a.mAnnieContext;
                                if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("annie card already has a parent. card status: parent=");
                                    AnnieCard annieCard2 = objectRef.element;
                                    if (annieCard2 != null) {
                                        parent2 = annieCard2.getParent();
                                    }
                                    sb.append(parent2);
                                    sb.append(", others=");
                                    sb.append(objectRef.element);
                                    c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
                                    return;
                                }
                                return;
                            }
                            frameLayout.addView(objectRef.element);
                            return;
                        }
                        frameLayout.addView(objectRef.element);
                    }
                });
                return true;
            }
            return false;
        }
        return false;
    }

    public final void addCardAndBindEvent() {
        String uuid;
        C1538420q1l c1538420q1l;
        if (getContext() == null) {
            return;
        }
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===addCardAndBindEvent：");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
        }
        C1538380q1h c1538380q1h2 = this.mAnnieContext;
        if (c1538380q1h2 == null || (uuid = c1538380q1h2.getUuid()) == null) {
            uuid = "";
        }
        AnnieFragmentManager.LIZLLL(uuid, this);
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null) {
            setMAnnieCard(addHybridCardNew(fragmentParamVoNew));
            initRiskBannerNew(fragmentParamVoNew);
            setCloseByGesture(!fragmentParamVoNew.LJLIL());
        }
        delaySafeRegisterScreenCaptureListener();
    }

    public final FrameLayout.LayoutParams getUgPadSceneLayoutParams() {
        float fLJLLI;
        int i;
        int iLIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        getActivity();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        fragmentActivityRequireActivity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        int i2 = displayMetrics.heightPixels;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity()");
        int iLIZLLL = C1539780q3x.LIZLLL(fragmentActivityRequireActivity2);
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        int iLJII = 0;
        if (fragmentParamVoNew != null) {
            fLJLLI = fragmentParamVoNew.LJLLI();
            if (!fragmentParamVoNew.LJLJJI()) {
                iLIZ = C1539540q3Z.LIZ(44.0f);
            } else {
                iLIZ = 0;
            }
            if (!fragmentParamVoNew.LJII() && !fragmentParamVoNew.LJIIL()) {
                iLJII = C1539540q3Z.LJII();
            }
            i = iLJII;
            iLJII = iLIZ;
        } else {
            fLJLLI = 1.0f;
            i = 0;
        }
        int iLIZJ = ((i2 - iLJII) - i) - C1539780q3x.LIZJ(getActivity());
        if (iLIZLLL / i2 > fLJLLI) {
            layoutParams.width = (int) (iLIZJ * fLJLLI);
            layoutParams.height = iLIZJ;
            layoutParams.gravity = 17;
            return layoutParams;
        }
        layoutParams.width = iLIZLLL;
        layoutParams.height = iLIZJ;
        return layoutParams;
    }

    public final boolean needAdapterKeyboard() {
        if (C1482800oa3.LJI && C1482800oa3.LIZIZ().LIZIZ.LIZJ) {
            return false;
        }
        if (!getMSoftKeyboardFixHeight()) {
            FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
            if (fragmentParamVoNew == null || fragmentParamVoNew.LJJLJLI() != -1) {
                return false;
            }
            if (fragmentParamVoNew.isFullScreen()) {
                if (!fragmentParamVoNew.LJII() && !fragmentParamVoNew.LJIIL()) {
                    return false;
                }
                return true;
            }
            if (!fragmentParamVoNew.LLFFF()) {
                return false;
            }
            return true;
        }
        FragmentParamVoNew fragmentParamVoNew2 = this.mFragmentParamsNew;
        if (fragmentParamVoNew2 == null || fragmentParamVoNew2.LJJLJLI() > -1) {
            return false;
        }
        if (fragmentParamVoNew2.isFullScreen()) {
            if ((!fragmentParamVoNew2.LJII() && !fragmentParamVoNew2.LJIIL()) || fragmentParamVoNew2.LJJLJLI() != -2) {
                return false;
            }
            return true;
        }
        if (!fragmentParamVoNew2.LLFFF() || fragmentParamVoNew2.LJJLJLI() != -1) {
            return false;
        }
        return true;
    }

    public final void sendCacheJsEvent() {
        C1538420q1l c1538420q1l;
        C1538420q1l c1538420q1l2;
        if (!ThreadUtils.LIZIZ()) {
            C1538380q1h c1538380q1h = this.mAnnieContext;
            if (c1538380q1h != null && (c1538420q1l2 = c1538380q1h.LIZLLL) != null) {
                c1538420q1l2.LIZ("AnnieFragment", "send cache jsEvent not in main thread");
                return;
            }
            return;
        }
        if (getMAnnieCard() instanceof AnnieCard) {
            IHybridComponent mAnnieCard = getMAnnieCard();
            Intrinsics.checkNotNull(mAnnieCard, "null cannot be cast to non-null type com.bytedance.android.annie.card.AnnieCard");
            if (((HybridCard) mAnnieCard).getLoadSuccess()) {
                Iterator<T> it = this.jsEventCacheList.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    IHybridComponent mAnnieCard2 = getMAnnieCard();
                    if (mAnnieCard2 != null) {
                        mAnnieCard2.sendJsEvent((String) pair.getFirst(), pair.getSecond());
                    }
                }
                this.jsEventCacheList.clear();
                return;
            }
        }
        C1538380q1h c1538380q1h2 = this.mAnnieContext;
        if (c1538380q1h2 != null && (c1538420q1l = c1538380q1h2.LIZLLL) != null) {
            c1538420q1l.LIZ("AnnieFragment", "send cache jsEvent before load success");
        }
    }

    public final void setBackViewVisibility() {
        int i;
        View view;
        View view2;
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null && getMAnnieCard() != null) {
            IHybridComponent mAnnieCard = getMAnnieCard();
            boolean z = true;
            int i2 = 0;
            if ((mAnnieCard != null && mAnnieCard.canGoBack()) || fragmentParamVoNew.isFullScreen()) {
                i = 0;
            } else {
                z = false;
                i = 8;
            }
            if ((!fragmentParamVoNew.LLI() || fragmentParamVoNew.LJLLLL()) && ((!fragmentParamVoNew.LJJZZI() || !fragmentParamVoNew.LJLLLLLL()) && z)) {
                i2 = 8;
            }
            if (fragmentParamVoNew.LJLLLLLL() && (view2 = this.mBaseBarCloseView) != null) {
                view2.setVisibility(i2);
            }
            if (fragmentParamVoNew.LJLLLL() && (view = this.mBaseBarBackView) != null) {
                view.setVisibility(i);
            }
            if (fragmentParamVoNew.LJJLL()) {
                View view3 = this.mNavBarBackView;
                if (view3 != null) {
                    view3.setVisibility(i);
                }
                View view4 = this.mNavBarCloseView;
                if (view4 != null) {
                    view4.setVisibility(i2);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        View view;
        ViewTreeObserver viewTreeObserver;
        C1538420q1l c1538420q1l;
        super.onDestroy();
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onDestroy: ");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJFF("AnnieFragment", "on_destroy", StringBuilderCache.release(sb));
        }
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
        AnnieFragmentManager.LJ(null, containerId(), true);
        removeKeyboardListener();
        release();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initStatusBar() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.fragment.AnnieFragment.initStatusBar():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0089  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onResume() throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.fragment.AnnieFragment.onResume():void");
    }

    private final void parseArgs() {
        FragmentParamVoNew fragmentParamVoNew;
        HybridKitType hybridKitType;
        boolean z;
        C1538420q1l c1538420q1l;
        String url;
        String strLJIIJ;
        BaseHybridParamVoNew.HybridType hybridTypeLJLJJL;
        InterfaceC1538840q2R commonLifecycle;
        C1538420q1l c1538420q1l2;
        List listSplit$default;
        int size;
        Bundle arguments = getArguments();
        Object objCreateFailure = null;
        if (arguments != null) {
            fragmentParamVoNew = (FragmentParamVoNew) arguments.getParcelable("hybrid_common_vo_new");
        } else {
            fragmentParamVoNew = null;
        }
        if (!(fragmentParamVoNew instanceof FragmentParamVoNew)) {
            fragmentParamVoNew = null;
        }
        this.mFragmentParamsNew = fragmentParamVoNew;
        if (fragmentParamVoNew != null) {
            hybridKitType = fragmentParamVoNew.a;
        } else {
            hybridKitType = null;
        }
        if (hybridKitType == HybridKitType.LYNX) {
            z = true;
        } else {
            z = false;
        }
        this.configModel = new C1539170q2y(z, C1482800oa3.LIZIZ().LIZJ.LIZ);
        FragmentParamVoNew fragmentParamVoNew2 = this.mFragmentParamsNew;
        if (fragmentParamVoNew2 != null) {
            String str = "#00000000";
            this.mHybridCardBgColor = C1538720q2F.LIZ(fragmentParamVoNew2.LJJZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), fragmentParamVoNew2.LJIILIIL());
            String strLJFF = fragmentParamVoNew2.LJFF();
            if (strLJFF != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLJFF, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && !listSplit$default.isEmpty() && 2 <= (size = listSplit$default.size()) && size < 4) {
                this.mHybridCardGradientBgColor = new int[listSplit$default.size()];
                Iterator it = listSplit$default.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    int iLIZ = C1538720q2F.LIZ(fragmentParamVoNew2.LJJZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), (String) it.next());
                    int[] iArr = this.mHybridCardGradientBgColor;
                    if (iArr != null) {
                        iArr[i] = iLIZ;
                    }
                    i = i2;
                }
            }
            this.mGradientBgColorPosition = fragmentParamVoNew2.LJI();
            if (fragmentParamVoNew2.LLIFFJFJJ()) {
                String pageTag = fragmentParamVoNew2.LJLLILLLL();
                String launchMode = fragmentParamVoNew2.LJLJLJ();
                FragmentActivity activity = getActivity();
                Intrinsics.checkNotNullParameter(pageTag, "pageTag");
                Intrinsics.checkNotNullParameter(launchMode, "launchMode");
                if (!AnnieConfigSettingKeys.HYBRID_ENABLE_REMOVE_SAME_PAGE.LIZ().booleanValue()) {
                    C1484260ocP.LIZLLL("FullScreenPageRecord", "disable remove same page by setting", true);
                } else {
                    StringsKt__StringsKt.isBlank(pageTag);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start register pageTag ");
                    sb.append(pageTag);
                    sb.append(" launchMode ");
                    sb.append(launchMode);
                    sb.append(" activity ");
                    sb.append(activity);
                    C1484260ocP.LIZLLL("FullScreenPageRecord", StringBuilderCache.release(sb), true);
                    if (Intrinsics.areEqual(launchMode, "remove_same_page")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("start close activity pageTag: ");
                        sb2.append(pageTag);
                        C1484260ocP.LIZLLL("FullScreenPageRecord", StringBuilderCache.release(sb2), true);
                        List<WeakReference<Activity>> list = C02H6.LIZ.get(pageTag);
                        if (list != null) {
                            Iterator<T> it2 = list.iterator();
                            while (it2.hasNext()) {
                                Activity activity2 = (Activity) ((Reference) it2.next()).get();
                                if (activity2 != null) {
                                    activity2.finish();
                                }
                            }
                        }
                        List<WeakReference<Activity>> list2 = C02H6.LIZ.get(pageTag);
                        if (list2 != null) {
                            list2.clear();
                        }
                    }
                    if (activity != null) {
                        StringsKt__StringsKt.isBlank(pageTag);
                        HashMap<String, List<WeakReference<Activity>>> map = C02H6.LIZ;
                        List<WeakReference<Activity>> list3 = map.get(pageTag);
                        if (list3 != null) {
                            list3.add(new WeakReference<>(activity));
                        } else {
                            map.put(pageTag, CollectionsKt__CollectionsKt.mutableListOf(new WeakReference(activity)));
                        }
                    }
                }
            }
            if (fragmentParamVoNew2.LL()) {
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = this.mHybridCardBgColor;
                C1482800oa3.LIZIZ().getClass();
                boolean z2 = C1482780oa1.LIZ.LJIIJ;
                if (iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff") || iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor == -1) {
                    if (z2) {
                        str = "white";
                    }
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
                }
                this.mHybridCardBgColor = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            }
        }
        try {
            FragmentParamVoNew fragmentParamVoNew3 = this.mFragmentParamsNew;
            if (fragmentParamVoNew3 != null && (url = fragmentParamVoNew3.getUrl()) != null) {
                FragmentParamVoNew fragmentParamVoNew4 = this.mFragmentParamsNew;
                if (fragmentParamVoNew4 != null) {
                    strLJIIJ = fragmentParamVoNew4.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                FragmentParamVoNew fragmentParamVoNew5 = this.mFragmentParamsNew;
                if (fragmentParamVoNew5 != null) {
                    hybridTypeLJLJJL = fragmentParamVoNew5.LJLJJL();
                } else {
                    hybridTypeLJLJJL = null;
                }
                if (hybridTypeLJLJJL != BaseHybridParamVoNew.HybridType.LYNX && LiveSecLinkManager.LIZIZ(url, strLJIIJ, getBizKey())) {
                    C1538380q1h c1538380q1h = this.mAnnieContext;
                    if (c1538380q1h != null && (c1538420q1l2 = c1538380q1h.LIZLLL) != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("invalid scheme ");
                        sb3.append(strLJIIJ);
                        c1538420q1l2.LIZ("AnnieFragment", StringBuilderCache.release(sb3));
                    }
                    C1538380q1h c1538380q1h2 = this.mAnnieContext;
                    if (c1538380q1h2 != null && (commonLifecycle = c1538380q1h2.getCommonLifecycle()) != null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("invalid scheme ");
                        sb4.append(strLJIIJ);
                        commonLifecycle.onContainerError(null, LivePhotoEditExperiments.DEFAULT, StringBuilderCache.release(sb4));
                    }
                    close();
                }
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.con.fra.ann8", "paarg", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1484260ocP.LIZJ("AnnieFragment", thM1869exceptionOrNullimpl, false);
        }
        C1538380q1h c1538380q1h3 = this.mAnnieContext;
        if (c1538380q1h3 != null && (c1538420q1l = c1538380q1h3.LIZLLL) != null) {
            StringBuilder sb5 = new StringBuilder("===parseArgs: ");
            String url2 = getUrl();
            if (url2 == null) {
                url2 = "empty";
            }
            sb5.append(url2);
            sb5.append("===");
            c1538420q1l.LJFF("AnnieFragment", "parse_args", sb5.toString());
        }
    }

    public final void setAnnieContext(C1538380q1h c1538380q1h) {
        this.mAnnieContext = c1538380q1h;
    }

    public final void setDialogWidth(int i) {
        this.mDialogWidth = i;
    }

    public final void setMFloatView(FrameLayout frameLayout) {
        this.mFloatView = frameLayout;
    }

    public final void setMFragmentParamsNew(FragmentParamVoNew fragmentParamVoNew) {
        this.mFragmentParamsNew = fragmentParamVoNew;
    }

    public final void setMModStatusBar(boolean z) {
        this.mModStatusBar = z;
    }

    private final InterfaceC1538840q2R createFragmentProxyCommonLifecycle(final InterfaceC1538840q2R interfaceC1538840q2R) {
        return new InterfaceC1538840q2R(this) { // from class: X.0q2D
            public final /* synthetic */ InterfaceC1538840q2R LIZ;
            public final /* synthetic */ AnnieFragment LIZJ;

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
            public final void onLoadFail(View view, String str, String str2) {
                this.LIZ.onLoadFail(view, str, str2);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) {
                this.LIZ.onLoadStart(view, z);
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

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareComponentEnd() {
                this.LIZIZ.onPrepareComponentEnd();
                AnnieFragmentManager.LIZLLL(this.LIZJ.containerId(), this.LIZJ);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onPrepareComponentStart() {
                this.LIZIZ.onPrepareComponentStart();
                AnnieFragmentManager.LJ(null, this.LIZJ.containerId(), true);
            }

            @Override // X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                this.LIZIZ.onLoadSuccess(view);
                this.LIZJ.sendCacheJsEvent();
            }

            {
                this.LIZJ = this;
                this.LIZ = this.LIZIZ;
            }

            @Override // X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                C1538420q1l c1538420q1l;
                View view;
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                boolean zOnFallback = this.LIZIZ.onFallback(i, errorMessage);
                if (!zOnFallback) {
                    if (!AnnieConfigSettingKeys.TRY_FIX_BG_COLOR_ON_RELOAD.LIZ().booleanValue() && (view = this.LIZJ.mRootView) != null) {
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("white"));
                    }
                    AbstractC1432180nGP abstractC1432180nGP = this.LIZJ.mLoadingSubFragmentProxy;
                    if (abstractC1432180nGP != null) {
                        abstractC1432180nGP.LIZJ();
                    }
                    View view_$_findCachedViewByID = this.LIZJ._$_findCachedViewByID(com.ss.android.ugc.aweme.R.id.kww);
                    if (view_$_findCachedViewByID != null) {
                        view_$_findCachedViewByID.setVisibility(8);
                    }
                }
                C1538380q1h c1538380q1h = this.LIZJ.mAnnieContext;
                if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFallback: errorCode=");
                    sb.append(i);
                    sb.append(", errorMessage=");
                    sb.append(errorMessage);
                    sb.append(", isFallback=");
                    sb.append(zOnFallback);
                    c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
                }
                return zOnFallback;
            }

            @Override // X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                if (i == 500) {
                    this.LIZJ.close();
                }
                this.LIZIZ.onContainerError(view, i, errorMessage);
            }
        };
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public void registerOnRequestPermissionsCallBack(InterfaceC1539310q3C onRequestPermissionsCallBack) {
        Intrinsics.checkNotNullParameter(onRequestPermissionsCallBack, "onRequestPermissionsCallBack");
        this.mOnRequestPermissionsCallBack = onRequestPermissionsCallBack;
    }

    public final void setActionListener(HybridFragment.IActionListener actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.mActionListener = actionListener;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.mScrollListenerI = l;
    }

    private final void bindCommonLifecycle(C1538380q1h c1538380q1h) {
        InterfaceC1538840q2R commonLifecycle = c1538380q1h.getCommonLifecycle();
        if (commonLifecycle != null) {
            c1538380q1h.setCommonLifecycle(createFragmentProxyCommonLifecycle(commonLifecycle));
        }
    }

    private final void initCustomLayout(View view) {
        this.mCustomLayout = (FullscreenVideoFrame) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.fkc);
    }

    private final void registerBackEvent(View view) {
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 9));
        }
    }

    private final void registerCloseEvent(View view) {
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 10));
        }
    }

    private final void registerNavBarShareEvent(View view) {
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 11));
        }
    }

    private final void registerShareEvent(View view) {
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS57S0100000_20(this, 8));
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public <T extends InterfaceC646602Xl> T getService(Class<? extends T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return (T) Annie.LJIIIZ(clazz, getBizKey());
    }

    @Override // X.InterfaceC1423080n1j
    public void onInjectShareInfo(ShareInfo shareInfo) {
        View view = this.mNavBarShareView;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void registerLifecycleListener(HybridFragment.ILifeCycleListener lifecycleListener) {
        Intrinsics.checkNotNullParameter(lifecycleListener, "lifecycleListener");
        this.mLifecycleListeners.add(lifecycleListener);
    }

    public final void sendVisibleChangeEvent(boolean z) {
        C1538720q2F.LJFF(getMAnnieCard(), z);
        InterfaceC1539430q3O interfaceC1539430q3O = this.mScreenShotProvider;
        if (interfaceC1539430q3O != null) {
            interfaceC1539430q3O.LIZ(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        if (bundle != null && bundle.getParcelable("hybrid_common_vo_new") != null) {
            super.setArguments(bundle);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setCloseByGesture(boolean z) {
        setCloseByGesture(z, "on_key_back", new JSONObject());
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridStatusBarBgColor(String statusBarBgColor) {
        Intrinsics.checkNotNullParameter(statusBarBgColor, "statusBarBgColor");
        C1538720q2F.LJI(getActivity(), statusBarBgColor);
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        TextView textView = this.mNavBarTitleView;
        if (textView != null) {
            textView.setText(title);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, X.InterfaceC1486820ogX
    public void setRadius(float f) {
        IHybridComponent mAnnieCard = getMAnnieCard();
        if (mAnnieCard != null) {
            mAnnieCard.setRadius(f);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z && this.containerVisible) {
            this.containerVisible = false;
        }
        realVisibleChange(z);
    }

    private final String getVisibleChangeReason(boolean z) {
        if (z) {
            if (this.visibleChangeByApp) {
                return "app";
            }
            return "page";
        }
        if (!z) {
            Annie.LIZ.getClass();
            if (Annie.LIZIZ) {
                return "app";
            }
            return "page";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void closeWithFrom(boolean z) {
        DialogFragment dialogFragment;
        if (z) {
            Fragment parentFragment = getParentFragment();
            if ((parentFragment instanceof BaseDialogFragment) && (dialogFragment = (DialogFragment) parentFragment) != null) {
                dialogFragment.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        close();
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void realVisibleChange(boolean z) {
        HybridCard hybridCard;
        if (z == this.containerVisible) {
            return;
        }
        this.containerVisible = z;
        IHybridComponent mAnnieCard = getMAnnieCard();
        if ((mAnnieCard instanceof AnnieCard) && (hybridCard = (HybridCard) mAnnieCard) != null) {
            hybridCard.visibleChange(z, getVisibleChangeReason(z));
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mJSBridgeListener = listener;
        IHybridComponent mAnnieCard = getMAnnieCard();
        if (mAnnieCard != null) {
            mAnnieCard.setJSBridgeListener(listener);
        }
    }

    private final void updateTitleBarContainerUi(float f) {
        int i = this.mExtraHeight;
        if (i > 0) {
            int iLIZ = ((int) (i * f)) + C1539540q3Z.LIZ(9.0f);
            if (Math.abs(iLIZ - this.mLastPaddingTop) > 1) {
                this.mLastPaddingTop = iLIZ;
                View view = this.mTitleBarContainer;
                if (view != null) {
                    view.setPadding(0, iLIZ, 0, 0);
                }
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

    public final AbstractC1432180nGP createLoadingView(View view) {
        Context context = getContext();
        AbstractC1432180nGP abstractC1432180nGPLIZIZ = null;
        if (context != null && view != null) {
            abstractC1432180nGPLIZIZ = C1538880q2V.LIZIZ(this.configModel, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.mtc), context, getBizKey());
        }
        this.mLoadingSubFragmentProxy = abstractC1432180nGPLIZIZ;
        if (abstractC1432180nGPLIZIZ != null) {
            this.mLoadingLayout = abstractC1432180nGPLIZIZ.LIZ();
        }
        return this.mLoadingSubFragmentProxy;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void enableClose(boolean z) throws JSONException {
        HybridDialog hybridDialog;
        if (isFullScreen()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "systemBack");
            setCloseByGesture(z, "containerShouldClose", jSONObject);
        } else {
            Fragment parentFragment = getParentFragment();
            if ((parentFragment instanceof BaseDialogFragment) && (hybridDialog = (HybridDialog) parentFragment) != null) {
                hybridDialog.setCusCancelable(z);
            }
        }
    }

    public final void handleNestedScrollWithVp(View view) {
        final View viewFindViewRecursive = findViewRecursive(view, AFLambdaS358S0000000_6.get$arr$(3));
        if (viewFindViewRecursive instanceof ViewPager) {
            final ArrayList arrayList = new ArrayList();
            ViewPager viewPager = (ViewPager) viewFindViewRecursive;
            if (viewPager != null) {
                viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.bytedance.android.annie.container.fragment.AnnieFragment.handleNestedScrollWithVp.1
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        boolean z;
                        if (arrayList.size() != ((ViewGroup) viewFindViewRecursive).getChildCount()) {
                            arrayList.clear();
                            int childCount = ((ViewGroup) viewFindViewRecursive).getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                List<RecyclerView> list = arrayList;
                                AnnieFragment annieFragment = this;
                                View childAt = ((ViewGroup) viewFindViewRecursive).getChildAt(i2);
                                Intrinsics.checkNotNullExpressionValue(childAt, "vp.getChildAt(i)");
                                View viewFindViewRecursive2 = annieFragment.findViewRecursive(childAt, AFLambdaS358S0000000_6.get$arr$(2));
                                if (!(viewFindViewRecursive2 instanceof RecyclerView)) {
                                    viewFindViewRecursive2 = null;
                                }
                                list.add(viewFindViewRecursive2);
                            }
                        }
                        int i3 = 0;
                        for (Object obj : arrayList) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            RecyclerView recyclerView = (RecyclerView) obj;
                            if (recyclerView != null) {
                                if (i3 == i) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                recyclerView.setNestedScrollingEnabled(z);
                            }
                            i3 = i4;
                        }
                    }
                });
            }
        }
    }

    public final void loadShareInfo(WebView webView) {
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null && fragmentParamVoNew.LJLIIL()) {
            ShareInfo mShareInfo = getMShareInfo();
            String url = webView.getUrl();
            if (url == null) {
                url = "";
            }
            mShareInfo.setUrl(url);
            webView.evaluateJavascript("document.title", new ValueCallback() { // from class: X.0q2r
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    this.LIZ.getMShareInfo().setTitle(C1538720q2F.LJ((String) obj));
                }
            });
            webView.evaluateJavascript("document.getElementsByName('description')[0].content", new ValueCallback() { // from class: X.0q2s
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    this.LIZ.getMShareInfo().setDescription(C1538720q2F.LJ((String) obj));
                }
            });
            webView.evaluateJavascript("document.getElementsByTagName('link')[0].href", new ValueCallback() { // from class: X.0q2t
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    this.LIZ.getMShareInfo().setImage(C1538720q2F.LJ((String) obj));
                }
            });
        }
    }

    public final void loadShareInfoSafely(final WebView webView) {
        View view;
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            loadShareInfo(webView);
            return;
        }
        Object mAnnieCard = getMAnnieCard();
        if (!(mAnnieCard instanceof FrameLayout) || (view = (View) mAnnieCard) == null) {
            return;
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0q36
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.loadShareInfo(webView);
            }
        });
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridNavBarColor(String navBarColor) {
        C1538420q1l c1538420q1l;
        Intrinsics.checkNotNullParameter(navBarColor, "navBarColor");
        try {
            View view = this.mNavBar;
            if (view != null) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(navBarColor));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.con.fra.ann8", "sehynav1barcol", "java/lang/Exception", ProfileManager.VERSION);
            C1538380q1h c1538380q1h = this.mAnnieContext;
            if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                C1538420q1l.LIZJ(c1538420q1l, e);
            }
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridStatusFontMode(String statusFontMode) {
        Intrinsics.checkNotNullParameter(statusFontMode, "statusFontMode");
        if (Intrinsics.areEqual(statusFontMode, "light")) {
            C0HJM.LJFF(getActivity());
        } else {
            if (!Intrinsics.areEqual(statusFontMode, "dark")) {
                return;
            }
            C0HJM.LJI(getActivity(), Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setHybridTitleColor(String titleColor) {
        C1538420q1l c1538420q1l;
        Intrinsics.checkNotNullParameter(titleColor, "titleColor");
        try {
            TextView textView = this.mNavBarTitleView;
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(titleColor));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.con.fra.ann8", "sehytitcol", "java/lang/Exception", ProfileManager.VERSION);
            C1538380q1h c1538380q1h = this.mAnnieContext;
            if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
                C1538420q1l.LIZJ(c1538420q1l, e);
            }
        }
    }

    public final void setShowTopClose(boolean z) {
        FragmentParamVoNew fragmentParamVoNew;
        IHybridComponent mAnnieCard = getMAnnieCard();
        int i = 0;
        if (mAnnieCard != null && mAnnieCard.canGoBack() && (fragmentParamVoNew = this.mFragmentParamsNew) != null && fragmentParamVoNew.LJLLLL()) {
            View view = this.mBaseBarBackView;
            if (view != null) {
                if (!z) {
                    i = 8;
                }
                view.setVisibility(i);
                return;
            }
            return;
        }
        View view2 = this.mBaseBarCloseView;
        if (view2 == null) {
            return;
        }
        if (!z) {
            i = 8;
        }
        view2.setVisibility(i);
    }

    private final void initRiskBannerNew(BaseHybridParamVoNew baseHybridParamVoNew) {
        View hybridView;
        Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_ENABLE_HYBRID_SEC_BANNER.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "LIVE_ENABLE_HYBRID_SEC_BANNER.value");
        if (boolLIZ.booleanValue() && baseHybridParamVoNew != null && Intrinsics.areEqual(baseHybridParamVoNew.LJIILLIIL(), Boolean.TRUE)) {
            IHybridComponent mAnnieCard = getMAnnieCard();
            Object hybridView2 = null;
            if (mAnnieCard != null) {
                hybridView = mAnnieCard.getHybridView();
            } else {
                hybridView = null;
            }
            if (hybridView instanceof InterfaceC1538250q1U) {
                IHybridComponent mAnnieCard2 = getMAnnieCard();
                if (mAnnieCard2 != null) {
                    hybridView2 = mAnnieCard2.getHybridView();
                }
                Intrinsics.checkNotNull(hybridView2, "null cannot be cast to non-null type com.bytedance.android.annie.card.web.base.ISecLinkHandler");
                ((InterfaceC1538250q1U) hybridView2).setCallback(new InterfaceC1524250peu() { // from class: X.043m
                    @Override // X.InterfaceC1524250peu
                    public final void LIZ(WebView webView, final C1557280qWB c1557280qWB) {
                        final AnnieFragment annieFragment = this.LIZ;
                        WeakHandler weakHandler = annieFragment.mHandler;
                        if (weakHandler != null) {
                            weakHandler.post(new Runnable() { // from class: X.043k
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1557280qWB c1557280qWB2 = c1557280qWB;
                                    if (c1557280qWB2 != null && c1557280qWB2.LJFF && !TextUtils.isEmpty(c1557280qWB2.LJI)) {
                                        WebRiskHintView webRiskHintView = annieFragment.mWebRiskHintView;
                                        if (webRiskHintView != null) {
                                            webRiskHintView.setVisibility(0);
                                        }
                                        final WebRiskHintView webRiskHintView2 = annieFragment.mWebRiskHintView;
                                        if (webRiskHintView2 != null) {
                                            final String str = c1557280qWB.LJI;
                                            Intrinsics.checkNotNullExpressionValue(str, "response.bannerText");
                                            ViewGroup viewGroup = webRiskHintView2.c;
                                            if (viewGroup != null) {
                                                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.043j
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        TextView textView = webRiskHintView2.a;
                                                        if (textView != null) {
                                                            textView.setText(str);
                                                        }
                                                    }
                                                });
                                                return;
                                            } else {
                                                TimonTransmit.android_view_View_post(webRiskHintView2, new Runnable() { // from class: X.043i
                                                    public CallbackRunnable _d_p;

                                                    @Override // java.lang.Runnable
                                                    public final void run() {
                                                        TextView textView;
                                                        WebRiskHintView webRiskHintView3 = webRiskHintView2;
                                                        webRiskHintView3.c = (ViewGroup) LayoutInflater.from(webRiskHintView3.getContext()).inflate(com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0253, webRiskHintView2);
                                                        WebRiskHintView webRiskHintView4 = webRiskHintView2;
                                                        ViewGroup viewGroup2 = webRiskHintView4.c;
                                                        ImageView imageView = null;
                                                        if (viewGroup2 != null) {
                                                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, com.ss.android.ugc.aweme.R.id.ayu);
                                                        } else {
                                                            textView = null;
                                                        }
                                                        webRiskHintView4.a = textView;
                                                        WebRiskHintView webRiskHintView5 = webRiskHintView2;
                                                        ViewGroup viewGroup3 = webRiskHintView5.c;
                                                        if (viewGroup3 != null) {
                                                            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, com.ss.android.ugc.aweme.R.id.ays);
                                                        }
                                                        webRiskHintView5.b = imageView;
                                                        WebRiskHintView webRiskHintView6 = webRiskHintView2;
                                                        ImageView imageView2 = webRiskHintView6.b;
                                                        if (imageView2 != null) {
                                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(webRiskHintView6, 4583));
                                                        }
                                                        TextView textView2 = webRiskHintView2.a;
                                                        if (textView2 != null) {
                                                            textView2.setText(str);
                                                        }
                                                    }
                                                });
                                                return;
                                            }
                                        }
                                        return;
                                    }
                                    final AnnieFragment annieFragment2 = annieFragment;
                                    WebRiskHintView webRiskHintView3 = annieFragment2.mWebRiskHintView;
                                    if (webRiskHintView3 == null) {
                                        return;
                                    }
                                    TimonTransmit.android_view_View_post(webRiskHintView3, new Runnable() { // from class: X.043l
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            WebRiskHintView webRiskHintView4 = annieFragment2.mWebRiskHintView;
                                            if (webRiskHintView4 != null) {
                                                webRiskHintView4.setVisibility(8);
                                            }
                                        }
                                    });
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    private final void initUi(View view) {
        C1538420q1l c1538420q1l;
        C1538420q1l c1538420q1l2;
        C1538380q1h c1538380q1h = this.mAnnieContext;
        String str = "empty";
        if (c1538380q1h != null && (c1538420q1l2 = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===initUi start：");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l2.LJFF("AnnieFragment", "init_ui", StringBuilderCache.release(sb));
        }
        FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
        if (fragmentParamVoNew != null) {
            initTitleBarNew(view, fragmentParamVoNew);
            initIndicatorNew(view, fragmentParamVoNew);
            initLoadingViewNew(view, fragmentParamVoNew);
            initCustomLayout(view);
            C1538380q1h c1538380q1h2 = this.mAnnieContext;
            if (c1538380q1h2 != null && (c1538420q1l = c1538380q1h2.LIZLLL) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("===initUi end: ");
                String url2 = getUrl();
                if (url2 != null) {
                    str = url2;
                }
                sb2.append(str);
                sb2.append("===");
                c1538420q1l.LJFF("AnnieFragment", "init_ui", StringBuilderCache.release(sb2));
            }
        }
        bindEvent();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        C1538420q1l c1538420q1l;
        super.onActivityCreated(bundle);
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onActivityCreated: bundle=");
            sb.append(bundle);
            sb.append("===");
            c1538420q1l.LJFF("AnnieFragment", "create_activity", StringBuilderCache.release(sb));
        }
        int softInputMode = getSoftInputMode();
        if (softInputMode >= 0 && (window = getWindow()) != null) {
            window.setSoftInputMode(softInputMode);
        }
        Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_FIX_SCREEN_HEIGHT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_FIX_SCREEN_HEIGHT.value");
        if (boolLIZ.booleanValue() && isFullScreen()) {
            final View view = this.mRootView;
            if (view != null) {
                this.mPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0q30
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

    public final void onDialogPullUpStateChange(int i) {
        this.mPullUpState = i;
        if (i != 3) {
            if (i == 4) {
                View view = this.mIndicatorView;
                if (view != null) {
                    view.setVisibility(0);
                }
                if (needAdapterStatusBarColor()) {
                    C1482800oa3.LIZIZ().getClass();
                    if (C1482780oa1.LIZ.LJIIJ && this.mModStatusBar) {
                        C0HJM.LJFF(getActivity());
                        this.mModStatusBar = false;
                    }
                }
            }
        } else {
            View view2 = this.mIndicatorView;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (needAdapterStatusBarColor()) {
                C1482800oa3.LIZIZ().getClass();
                if (C1482780oa1.LIZ.LJIIJ) {
                    C0HJM.LJI(getActivity(), Boolean.FALSE);
                    this.mModStatusBar = true;
                }
            }
        }
        handlePullStateChange(i);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        HybridCard hybridCard;
        HybridCard hybridCard2;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!reuseAnnieCard()) {
            if (isUgPadSceneNew()) {
                IHybridComponent mAnnieCard = getMAnnieCard();
                if ((mAnnieCard instanceof AnnieCard) && (hybridCard2 = (HybridCard) mAnnieCard) != null) {
                    FrameLayout.LayoutParams ugPadSceneLayoutParams = getUgPadSceneLayoutParams();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard2, ugPadSceneLayoutParams);
                    hybridCard2.updateScreenMetrics(ugPadSceneLayoutParams.width, ugPadSceneLayoutParams.height);
                    return;
                }
                return;
            }
            FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
            if (fragmentParamVoNew == null || !fragmentParamVoNew.LLIFFJFJJ() || !C1482800oa3.LIZIZ().LIZIZ.LIZJ) {
                return;
            }
            IHybridComponent mAnnieCard2 = getMAnnieCard();
            if (!(mAnnieCard2 instanceof AnnieCard) || (hybridCard = (HybridCard) mAnnieCard2) == null) {
                return;
            }
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity()");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            fragmentActivityRequireActivity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity()");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1539780q3x.LIZLLL(fragmentActivityRequireActivity2), i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard, layoutParams);
            hybridCard.updateScreenMetrics(layoutParams.width, layoutParams.height);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String url;
        String str;
        String url2;
        String monitorString;
        String strLJIIJ;
        String str2;
        BaseHybridParamVoNew.HybridType hybridTypeLJLJJL;
        C1538420q1l c1538420q1l;
        super.onCreate(bundle);
        if (!C1482800oa3.LJI) {
            return;
        }
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onCreate:");
            String url3 = getUrl();
            if (url3 == null) {
                url3 = "empty";
            }
            sb.append(url3);
            sb.append("===");
            c1538420q1l.LJFF("AnnieFragment", "create", StringBuilderCache.release(sb));
        }
        parseArgs();
        HybridKitType hybridKitType = null;
        if (this.mAnnieContext == null) {
            this.isCreateBySystem = true;
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("container_has_recreated", true);
            C1538380q1h c1538380q1h2 = new C1538380q1h(null, bundle2, null, 27);
            FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
            if (fragmentParamVoNew != null) {
                url2 = fragmentParamVoNew.getUrl();
            } else {
                url2 = null;
            }
            c1538380q1h2.setUrl(url2);
            FragmentParamVoNew fragmentParamVoNew2 = this.mFragmentParamsNew;
            if (fragmentParamVoNew2 != null && (hybridTypeLJLJJL = fragmentParamVoNew2.LJLJJL()) != null) {
                monitorString = hybridTypeLJLJJL.toMonitorString();
            } else {
                monitorString = null;
            }
            c1538380q1h2.setType(monitorString);
            C1538790q2M c1538790q2M = new C1538790q2M(null);
            c1538790q2M.onInit(c1538380q1h2);
            c1538790q2M.onBeforeOpenContainer();
            FragmentParamVoNew fragmentParamVoNew3 = this.mFragmentParamsNew;
            String str3 = "";
            if (fragmentParamVoNew3 == null || (strLJIIJ = fragmentParamVoNew3.LJIIJ()) == null) {
                strLJIIJ = "";
            }
            FragmentParamVoNew fragmentParamVoNew4 = this.mFragmentParamsNew;
            if (fragmentParamVoNew4 != null && (str2 = fragmentParamVoNew4.c) != null) {
                str3 = str2;
            }
            c1538790q2M.onPrepareInitDataStart(strLJIIJ, str3, false);
            c1538380q1h2.setCommonLifecycle(c1538790q2M);
            this.mAnnieContext = c1538380q1h2;
        }
        C1538380q1h c1538380q1h3 = this.mAnnieContext;
        if (c1538380q1h3 != null && c1538380q1h3.LIZIZ == null) {
            c1538380q1h3.LIZIZ = new ALambdaS862S0100000_31(this, 20);
        }
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "AnnieFragment_onCreate_mHandler");
        this.mHandler = weakHandler;
        initStatusBar();
        FragmentParamVoNew fragmentParamVoNew5 = this.mFragmentParamsNew;
        if (fragmentParamVoNew5 != null && (url = fragmentParamVoNew5.getUrl()) != null) {
            Set<String> set = SlardarMonitorUtils.LIZ;
            FragmentParamVoNew fragmentParamVoNew6 = this.mFragmentParamsNew;
            if (fragmentParamVoNew6 != null) {
                hybridKitType = fragmentParamVoNew6.a;
            }
            if (hybridKitType == HybridKitType.LYNX) {
                str = "lynx";
            } else {
                str = "H5";
            }
            SlardarMonitorUtils.LIZ(url, this, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.android.annie.card.AnnieCard addHybridCardNew(com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew r11) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.container.fragment.AnnieFragment.addHybridCardNew(com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew):com.bytedance.android.annie.card.AnnieCard");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void registerBridge(IJSBridgeManager iJSBridgeManager) {
        BaseStatefulMethod.Provider providerLJIJ;
        C1538420q1l c1538420q1l;
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===registerBridge: ");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
        }
        Iterator<T> it = ((InterfaceC1426770n7g) getService(InterfaceC1426770n7g.class)).provideStateFulFragmentMethods(this).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            this.mLifecycleListeners.add(entry.getValue());
            iJSBridgeManager.registerMethod((String) entry.getKey(), (BaseStatefulMethod.Provider) entry.getValue());
        }
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("setTitle", new BaseStatefulMethod.Provider() { // from class: X.0myf
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421170mye(this);
            }
        }), TuplesKt.to("cancelLoading", new BaseStatefulMethod.Provider() { // from class: X.0myh
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1421190myg(this);
            }
        }), TuplesKt.to("setContainer", new BaseStatefulMethod.Provider() { // from class: X.0oWr
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new C1480760oWl(this);
            }
        }));
        Map mapMapOf2 = MapsKt__MapsKt.mapOf(TuplesKt.to("requestPermission", new BaseStatefulMethod.Provider() { // from class: X.0n0p
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                ActivityResultCaller activityResultCaller = this;
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.annie.container.fragment.IInnerHybridFragment");
                return new RequestPermissionMethod((IInnerHybridFragment) activityResultCaller);
            }
        }), TuplesKt.to("createCalendarEvent", new BaseStatefulMethod.Provider() { // from class: X.0n0q
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                ActivityResultCaller activityResultCaller = this;
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.annie.container.fragment.IInnerHybridFragment");
                return new C21305618Jf((IInnerHybridFragment) activityResultCaller);
            }
        }), TuplesKt.to("deleteCalendarEvent", new BaseStatefulMethod.Provider() { // from class: X.0n0r
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                ActivityResultCaller activityResultCaller = this;
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.annie.container.fragment.IInnerHybridFragment");
                return new C21306118Jk((IInnerHybridFragment) activityResultCaller);
            }
        }), TuplesKt.to("readCalendarEvent", new BaseStatefulMethod.Provider() { // from class: X.0n0o
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                ActivityResultCaller activityResultCaller = this;
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.annie.container.fragment.IInnerHybridFragment");
                return new C21305718Jg((IInnerHybridFragment) activityResultCaller);
            }
        }), TuplesKt.to("showLoading", new BaseStatefulMethod.Provider() { // from class: X.0n0s
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                ActivityResultCaller activityResultCaller = this;
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.annie.container.fragment.IInnerHybridFragment");
                return new LoadingMethods$ShowLoadingMethod((IInnerHybridFragment) activityResultCaller);
            }
        }), TuplesKt.to("hideLoading", new BaseStatefulMethod.Provider() { // from class: X.0n0n
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                ActivityResultCaller activityResultCaller = this;
                Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.bytedance.android.annie.container.fragment.IInnerHybridFragment");
                return new LoadingMethods$HideLoadingMethod((IInnerHybridFragment) activityResultCaller);
            }
        }));
        if (!Intrinsics.areEqual(getBizKey(), "webcast")) {
            mapMapOf = MapsKt__MapsKt.plus(mapMapOf, mapMapOf2);
        }
        for (Map.Entry entry2 : mapMapOf.entrySet()) {
            iJSBridgeManager.registerMethod((String) entry2.getKey(), (BaseStatefulMethod.Provider) entry2.getValue());
        }
        for (Map.Entry entry3 : MapsKt__MapsJVMKt.mapOf(TuplesKt.to("setSideslip", new C1421210myi(this))).entrySet()) {
            iJSBridgeManager.registerMethod((String) entry3.getKey(), (BaseStatelessMethod) entry3.getValue());
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            JSBridgeService.INSTANCE.getClass();
            Iterator it2 = ((CopyOnWriteArraySet) JSBridgeService.LIZIZ).iterator();
            while (it2.hasNext()) {
                BaseJSBridgeMethodFactory baseJSBridgeMethodFactory = (BaseJSBridgeMethodFactory) it2.next();
                Iterator<T> it3 = baseJSBridgeMethodFactory.provideFragmentLegacyMethods(activity, this).entrySet().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry4 = (Map.Entry) it3.next();
                    iJSBridgeManager.registerMethod((String) entry4.getKey(), (IJavaMethod) entry4.getValue());
                }
                Iterator<T> it4 = baseJSBridgeMethodFactory.provideStateFulFragmentMethods(this).entrySet().iterator();
                while (it4.hasNext()) {
                    Map.Entry entry5 = (Map.Entry) it4.next();
                    iJSBridgeManager.registerMethod((String) entry5.getKey(), (BaseStatefulMethod.Provider) entry5.getValue());
                }
                Iterator<T> it5 = baseJSBridgeMethodFactory.provideProxyStateFulFragmentMethods((Context) activity, (HybridFragment) this).entrySet().iterator();
                while (it5.hasNext()) {
                    Map.Entry entry6 = (Map.Entry) it5.next();
                    this.mLifecycleListeners.add(entry6.getValue());
                    iJSBridgeManager.registerMethod((String) entry6.getKey(), (BaseStatefulMethod.Provider) entry6.getValue());
                }
                Iterator<T> it6 = baseJSBridgeMethodFactory.provideStateLessFragmentMethods(this).entrySet().iterator();
                while (it6.hasNext()) {
                    Map.Entry entry7 = (Map.Entry) it6.next();
                    iJSBridgeManager.registerMethod((String) entry7.getKey(), (BaseStatelessMethod) entry7.getValue());
                }
            }
            InterfaceC1539260q37 interfaceC1539260q37LJJIJ = ((InterfaceC1426770n7g) getService(InterfaceC1426770n7g.class)).LJJIJ(activity, this);
            this.mCalendarMethodProvider = interfaceC1539260q37LJJIJ;
            if (interfaceC1539260q37LJJIJ != null) {
                iJSBridgeManager.registerMethod("calendar", interfaceC1539260q37LJJIJ.provide());
            }
        }
        if (_$_findCachedViewByID(com.ss.android.ugc.aweme.R.id.kww) != null && (providerLJIJ = ((InterfaceC1426770n7g) getService(InterfaceC1426770n7g.class)).LJIJ(_$_findCachedViewByID(com.ss.android.ugc.aweme.R.id.kww))) != null) {
            iJSBridgeManager.registerMethod("clipScreen", providerLJIJ);
        }
    }

    public final void onDialogSlide(View bottomSheet, float f) {
        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        View view = this.mBaseBarCloseView;
        if (view != null) {
            view.setAlpha(f);
        }
        updateTitleBarContainerUi(f);
    }

    @Override // com.bytedance.android.annie.container.fragment.IInnerHybridFragment
    public void requestPermissionsProxy(String[] permissions, int i) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        INVOKESPECIAL_com_bytedance_android_annie_container_fragment_AnnieFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(this, permissions, i);
    }

    private final AnnieCard createCardNew(Context context, FragmentParamVoNew fragmentParamVoNew) {
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null) {
            bindCommonLifecycle(c1538380q1h);
            AnnieCard annieCard = new AnnieCard(context, fragmentParamVoNew, c1538380q1h);
            bindAnnieCardCallbackNew(annieCard, fragmentParamVoNew);
            return annieCard;
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> clazz, T obj) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Annie.LJIIL(clazz, obj, getBizKey());
    }

    private final void initLoadingViewNew(View view, FragmentParamVoNew fragmentParamVoNew) {
        AbstractC1432180nGP abstractC1432180nGPLIZIZ;
        if (!fragmentParamVoNew.LJLILLLLZI() && !C1482800oa3.LIZIZ().LIZJ.LIZIZ) {
            Context context = getContext();
            if (context != null) {
                abstractC1432180nGPLIZIZ = C1538880q2V.LIZIZ(this.configModel, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.mtc), context, getBizKey());
            } else {
                abstractC1432180nGPLIZIZ = null;
            }
            this.mLoadingSubFragmentProxy = abstractC1432180nGPLIZIZ;
            if (abstractC1432180nGPLIZIZ != null) {
                this.mLoadingLayout = abstractC1432180nGPLIZIZ.LIZ();
            }
            AbstractC1432180nGP abstractC1432180nGP = this.mLoadingSubFragmentProxy;
            if (abstractC1432180nGP != null) {
                abstractC1432180nGP.LIZLLL();
            }
        }
    }

    private final void initTitleBarNew(View view, FragmentParamVoNew fragmentParamVoNew) {
        if (fragmentParamVoNew.LJII() || fragmentParamVoNew.LJIIL()) {
            this.mExtraHeight = C1539780q3x.LJFF();
        }
        if (!fragmentParamVoNew.LJLJJI() || fragmentParamVoNew.LJJLL()) {
            initNavBarNew(view, fragmentParamVoNew);
        }
        initBaseTitleBarNew(view, fragmentParamVoNew);
    }

    private final void setViewDrawable(View view, int i) {
        if (view instanceof TextView) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
            ((TextView) view).setCompoundDrawables(C1539540q3Z.LIZJ(i, contextRequireContext), null, null, null);
        } else {
            if (view instanceof ImageView) {
                ImageView imageView = (ImageView) view;
                if (imageView == null) {
                    return;
                }
                Context contextRequireContext2 = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
                imageView.setImageDrawable(C1539540q3Z.LIZJ(i, contextRequireContext2));
                return;
            }
            if (view == null) {
                return;
            }
            view.setBackgroundResource(i);
        }
    }

    public final View findViewRecursive(View v, Function1<? super View, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (predicate.invoke(v).booleanValue()) {
            return v;
        }
        if (!(v instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) v;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "v.getChildAt(i)");
            View viewFindViewRecursive = findViewRecursive(childAt, predicate);
            if (viewFindViewRecursive != null) {
                return viewFindViewRecursive;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public void load(String str, Map<String, ? extends Object> map) {
        C1538420q1l c1538420q1l;
        setCustomMonitorKey(FragmentCustomMonitorKey.HasReload, Integer.valueOf(isLoaded() ? 1 : 0));
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===load: ");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
        }
        super.load(str, map);
    }

    public final void sendKeyboardJsEvent(boolean z, int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", z);
            jSONObject.put("height", i);
            sendJsEvent("H5_keyboardStatusChange", jSONObject);
            sendJsEvent("keyboardStatusChange", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.con.fra.ann8", "senkeyjse", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    private final void bindAnnieCardCallbackNew(final AnnieCard annieCard, final FragmentParamVoNew fragmentParamVoNew) {
        C1538420q1l c1538420q1l;
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===bindAnnieCardCallbackNew: ");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb));
        }
        annieCard.setJSBridgeListener(new InterfaceC1418980mv7() { // from class: X.0n4r
            @Override // X.InterfaceC1418980mv7
            public final void onJSBridgeCreated(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                InterfaceC1418980mv7 interfaceC1418980mv7 = this.mJSBridgeListener;
                if (interfaceC1418980mv7 != null) {
                    interfaceC1418980mv7.onJSBridgeCreated(manager);
                }
                this.registerBridge(manager);
                if (manager instanceof JSBridgeManager) {
                    ((JSBridgeManager) manager).LJIJI.LIZ(this);
                    AnnieFragment annieFragment = this;
                    View view = annieFragment.mNavBarShareView;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS30S0300000_30(manager, annieFragment, annieCard, 0));
                    }
                }
            }
        });
        annieCard.registerLynxLifecycleCallback(new InterfaceC1538090q1E() { // from class: X.0q2P
            @Override // X.InterfaceC1538090q1E
            public final void LIZIZ(View view, String str, String str2) {
            }

            @Override // X.InterfaceC1538090q1E
            public final void LIZLLL(Js2JavaCall call) {
                Intrinsics.checkNotNullParameter(call, "call");
            }

            @Override // X.InterfaceC1538090q1E
            public final void LJ(View view, String str, Bitmap bitmap, boolean z) {
            }

            @Override // X.InterfaceC1538090q1E
            public final void LJFF(String url2, AnnieResType resType, IHybridComponent.HybridType type, Map performInfo) {
                Intrinsics.checkNotNullParameter(url2, "url");
                Intrinsics.checkNotNullParameter(resType, "resType");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(performInfo, "performInfo");
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void LJI(boolean z) {
            }

            @Override // X.InterfaceC1538090q1E
            public final void LJII(View view, C1532030prS resourceInfo) {
                Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
            }

            @Override // X.InterfaceC1538090q1E
            public final void LJIIIZ(JSONObject data, Js2JavaCall call) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(call, "call");
            }

            @Override // X.InterfaceC1538090q1E
            public final void onBeforeCreateRenderData(View hybridView) {
                Intrinsics.checkNotNullParameter(hybridView, "hybridView");
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onBeforeGlobalPropsInitialize() {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onBeforeInitialPropsInitialize() {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onBeforeJsbRegister() {
            }

            @Override // X.InterfaceC1538090q1E
            public final void onBeforeLoadRequest(String url2, AnnieResType resType, IHybridComponent.HybridType type, Map map) {
                Intrinsics.checkNotNullParameter(url2, "url");
                Intrinsics.checkNotNullParameter(resType, "resType");
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onBeforeLynxEnvInitialize(boolean z) {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onCardLoadStart() {
            }

            @Override // X.InterfaceC1538090q1E
            public final void onCreateRenderData(View hybridView, Set stateKeys) {
                Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onEngineLoadEnd() {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onEngineLoadStart() {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onGlobalPropsInitialized() {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onInitialPropsInitialized() {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onJsbRegistered() {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onLynxEnvInitialized() {
            }

            @Override // X.InterfaceC1538090q1E
            public final void onRelease() {
            }

            @Override // X.InterfaceC1538090q1E
            public final /* synthetic */ void onTemplateLoaded(View view, boolean z) {
            }

            @Override // X.InterfaceC1538090q1E
            public final void LJIIIIZZ(LynxView lynxView) {
                View viewFindViewRecursive;
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                FragmentParamVoNew mFragmentParamsNew = this.LIZ.getMFragmentParamsNew();
                if (mFragmentParamsNew != null && mFragmentParamsNew.LJIIJJI()) {
                    this.LIZ.handleNestedScrollWithVp(lynxView);
                }
                FragmentParamVoNew mFragmentParamsNew2 = this.LIZ.getMFragmentParamsNew();
                if (mFragmentParamsNew2 != null && mFragmentParamsNew2.LIZJ() && (viewFindViewRecursive = this.LIZ.findViewRecursive(lynxView, AFLambdaS358S0000000_6.get$arr$(1))) != null) {
                    this.LIZ.lynxScrollViewRef = new WeakReference<>(viewFindViewRecursive);
                }
            }

            @Override // X.InterfaceC1538090q1E
            public final void onPageFinished(View view, String str) {
                FragmentParamVoNew fragmentParamVoNew2;
                AbstractC1432180nGP abstractC1432180nGP = this.LIZ.mLoadingSubFragmentProxy;
                if (abstractC1432180nGP != null) {
                    abstractC1432180nGP.LIZJ();
                }
                this.LIZ.sendVisibleChangeEvent(true);
                Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_LYNX_REUSE_CARD.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_LYNX_REUSE_CARD.value");
                if (boolLIZ.booleanValue() && (fragmentParamVoNew2 = fragmentParamVoNew) != null) {
                    AnnieCard annieCard2 = annieCard;
                    if (fragmentParamVoNew2.LJLI()) {
                        C1508540pFZ.LIZJ((String) fragmentParamVoNew2.y1.getValue(), annieCard2);
                    }
                }
            }

            @Override // X.InterfaceC1538090q1E
            public final void LIZ(LynxView lynxView, String str, String str2) {
                View view_$_findCachedViewByID = this.LIZ._$_findCachedViewByID(com.ss.android.ugc.aweme.R.id.kww);
                if (view_$_findCachedViewByID != null) {
                    view_$_findCachedViewByID.setVisibility(0);
                }
            }
        });
        annieCard.registerWebLifecycleCallback(new C1538060q1B() { // from class: X.0q2E
            @Override // X.C1538060q1B
            public final void LJIILLIIL() {
                this.LIZIZ.onHideCustomView();
            }

            @Override // X.C1538060q1B
            public final void LJIJJLI() {
                this.LIZIZ.setBackViewVisibility();
            }

            public final void LJJIIJ() {
                View view = this.LIZIZ.mRootView;
                if (view != null) {
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("white"));
                }
                View view_$_findCachedViewByID = this.LIZIZ._$_findCachedViewByID(com.ss.android.ugc.aweme.R.id.kww);
                if (view_$_findCachedViewByID != null) {
                    view_$_findCachedViewByID.setVisibility(8);
                }
            }

            @Override // X.C1538060q1B
            public final void LJIL(String str) {
                TextView textView;
                FragmentParamVoNew mFragmentParamsNew = this.LIZIZ.getMFragmentParamsNew();
                if (mFragmentParamsNew != null && mFragmentParamsNew.LLFF() && this.LIZIZ.getActivity() != null && str != null && str.length() != 0 && !Intrinsics.areEqual(str, "about:blank") && (textView = this.LIZIZ.mNavBarTitleView) != null) {
                    textView.setText(str);
                }
            }

            @Override // X.C1538060q1B
            public final void LJJI(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                C1483000oaN c1483000oaN;
                AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(annieCard.getBizKey());
                if (annieBizConfig != null && (c1483000oaN = annieBizConfig.LIZ) != null && !c1483000oaN.LIZJ) {
                    return;
                }
                AnnieFragment annieFragment = this.LIZIZ;
                if (annieFragment.mCustomView != null) {
                    Intrinsics.checkNotNull(customViewCallback);
                    customViewCallback.onCustomViewHidden();
                    return;
                }
                TextView textView = annieFragment.mNavBarTitleView;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                AnnieFragment annieFragment2 = this.LIZIZ;
                annieFragment2.mCustomViewCallback = customViewCallback;
                FullscreenVideoFrame fullscreenVideoFrame = annieFragment2.mCustomLayout;
                if (fullscreenVideoFrame != null) {
                    fullscreenVideoFrame.addView(view);
                }
                AnnieFragment annieFragment3 = this.LIZIZ;
                annieFragment3.mCustomView = view;
                UIUtils.requestOrienation(annieFragment3.getActivity(), true);
                FullscreenVideoFrame fullscreenVideoFrame2 = this.LIZIZ.mCustomLayout;
                if (fullscreenVideoFrame2 != null) {
                    fullscreenVideoFrame2.setVisibility(0);
                }
                FullscreenVideoFrame fullscreenVideoFrame3 = this.LIZIZ.mCustomLayout;
                if (fullscreenVideoFrame3 != null) {
                    fullscreenVideoFrame3.requestFocus();
                }
            }

            @Override // X.C1538060q1B, X.InterfaceC1538090q1E
            public final void onPageFinished(View view, String str) {
                FragmentParamVoNew fragmentParamVoNew2;
                WebView webView;
                String strLLD;
                TextView textView;
                WebView webView2;
                String title;
                TextView textView2;
                AbstractC1432180nGP abstractC1432180nGP = this.LIZIZ.mLoadingSubFragmentProxy;
                if (abstractC1432180nGP != null) {
                    abstractC1432180nGP.LIZJ();
                }
                AnnieFragment annieFragment = this.LIZIZ;
                if (annieFragment.mIsError && !annieFragment.disableWebViewLoad.booleanValue()) {
                    LJJIIJ();
                }
                this.LIZIZ.setBackViewVisibility();
                C1538720q2F.LJFF(annieCard, true);
                boolean z = view instanceof WebView;
                if (z && (webView2 = (WebView) view) != null && (title = webView2.getTitle()) != null && (textView2 = this.LIZIZ.mNavBarTitleView) != null) {
                    textView2.setText(title);
                }
                FragmentParamVoNew mFragmentParamsNew = this.LIZIZ.getMFragmentParamsNew();
                if (mFragmentParamsNew != null && (strLLD = mFragmentParamsNew.LLD()) != null) {
                    AnnieFragment annieFragment2 = this.LIZIZ;
                    if ((true ^ StringsKt__StringsKt.isBlank(strLLD)) && (textView = annieFragment2.mNavBarTitleView) != null) {
                        textView.setText(strLLD);
                    }
                }
                if (this.LIZIZ.mClearHistory) {
                    if (z && (webView = (WebView) view) != null) {
                        webView.clearHistory();
                    }
                    this.LIZIZ.mClearHistory = false;
                }
                AnnieFragment annieFragment3 = this.LIZIZ;
                if (annieFragment3.mBaseBarShareView != null && z) {
                    annieFragment3.loadShareInfoSafely((WebView) view);
                }
                Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_WEB_REUSE_CARD.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_WEB_REUSE_CARD.value");
                if (boolLIZ.booleanValue() && (fragmentParamVoNew2 = fragmentParamVoNew) != null) {
                    AnnieCard annieCard2 = annieCard;
                    if (fragmentParamVoNew2.LJLI()) {
                        C1508540pFZ.LIZJ((String) fragmentParamVoNew2.y1.getValue(), annieCard2);
                    }
                }
            }

            @Override // X.C1538060q1B, X.InterfaceC1538090q1E
            public final void LIZIZ(View view, String str, String str2) {
                C1538420q1l c1538420q1l2;
                this.LIZIZ.mIsError = true;
                C1538380q1h mAnnieContext = annieCard.getMAnnieContext();
                if (mAnnieContext != null && (c1538420q1l2 = mAnnieContext.LIZLLL) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" - ");
                    sb2.append(str2);
                    c1538420q1l2.LIZ("AnnieFragment", StringBuilderCache.release(sb2));
                }
                Boolean disableWebViewLoad = this.LIZIZ.disableWebViewLoad;
                Intrinsics.checkNotNullExpressionValue(disableWebViewLoad, "disableWebViewLoad");
                if (disableWebViewLoad.booleanValue()) {
                    LJJIIJ();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }

            @Override // X.C1538060q1B, X.InterfaceC1538090q1E
            public final void LJ(View view, String str, Bitmap bitmap, boolean z) {
                if (!this.LIZIZ.mIsError && !Intrinsics.areEqual(str, "about:blank")) {
                    View view_$_findCachedViewByID = this.LIZIZ._$_findCachedViewByID(com.ss.android.ugc.aweme.R.id.kww);
                    if (view_$_findCachedViewByID != null) {
                        view_$_findCachedViewByID.setVisibility(0);
                    }
                    View view2 = this.LIZIZ.mRootView;
                    if (view2 != null) {
                        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
                    }
                }
            }
        });
        annieCard.setOnScrollChangeListener(new IHybridComponent.IOnScrollChangeListener() { // from class: X.0q2a
            @Override // com.bytedance.android.annie.api.card.IHybridComponent.IOnScrollChangeListener
            public final void onScrollChange(IHybridComponent iHybridComponent, int i, int i2, int i3, int i4) {
                FragmentParamVoNew mFragmentParamsNew;
                AbstractC1438710nQw abstractC1438710nQw;
                FragmentParamVoNew mFragmentParamsNew2;
                AnnieFragment annieFragment = this.LIZ;
                annieFragment.mHybridCardScrollY = i2;
                if (i2 > 0) {
                    FragmentParamVoNew mFragmentParamsNew3 = annieFragment.getMFragmentParamsNew();
                    if (mFragmentParamsNew3 != null && mFragmentParamsNew3.LJJLL() && (((mFragmentParamsNew2 = this.LIZ.getMFragmentParamsNew()) != null && mFragmentParamsNew2.LLI() && this.LIZ.mPullUpState == 3) || this.LIZ.isFullScreen())) {
                        AbstractC1438710nQw abstractC1438710nQw2 = this.LIZ.mNavBarFragmentProxy;
                        if (abstractC1438710nQw2 != null) {
                            abstractC1438710nQw2.LIZLLL();
                        }
                        View view = this.LIZ.mNavBar;
                        if (view != null) {
                            view.setAlpha(RangesKt___RangesKt.coerceAtMost(Math.abs(i2 / (r0.getMNavBarHeight() + this.LIZ.mExtraHeight)), 1.0f));
                        }
                    }
                } else if (i2 == 0 && (mFragmentParamsNew = this.LIZ.getMFragmentParamsNew()) != null && mFragmentParamsNew.LJJLL() && (abstractC1438710nQw = this.LIZ.mNavBarFragmentProxy) != null) {
                    abstractC1438710nQw.LIZJ();
                }
                IHybridComponent.IOnScrollChangeListener iOnScrollChangeListener = this.LIZ.mScrollListenerI;
                if (iOnScrollChangeListener != null) {
                    iOnScrollChangeListener.onScrollChange(iHybridComponent, i, i2, i3, i4);
                }
            }
        });
        if (!AnnieConfigSettingKeys.TRY_FIX_REUSE_CARD_ON_SUCCESS.LIZ().booleanValue() && fragmentParamVoNew != null && fragmentParamVoNew.LJLI()) {
            C1508540pFZ.LIZJ((String) fragmentParamVoNew.y1.getValue(), annieCard);
        }
    }

    private final void initIndicatorNew(View view, FragmentParamVoNew fragmentParamVoNew) {
        String strLJLJL;
        if (fragmentParamVoNew.LLFFF()) {
            if ((fragmentParamVoNew.LJIIJJI() || fragmentParamVoNew.LLI()) && !fragmentParamVoNew.LJLLL() && !C1538640q27.LIZ(getActivity())) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.u7s);
                FragmentParamVoNew fragmentParamVoNew2 = this.mFragmentParamsNew;
                if (fragmentParamVoNew2 != null) {
                    strLJLJL = fragmentParamVoNew2.LJLJL();
                } else {
                    strLJLJL = null;
                }
                this.mIndicatorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.u7r);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                }
                if (Intrinsics.areEqual("white", strLJLJL)) {
                    View view2 = this.mIndicatorView;
                    if (view2 != null) {
                        view2.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08045c);
                        return;
                    }
                    return;
                }
                if (Intrinsics.areEqual("dark", strLJLJL)) {
                    View view3 = this.mIndicatorView;
                    if (view3 == null) {
                        return;
                    }
                    view3.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08045b);
                    return;
                }
                View view4 = this.mIndicatorView;
                if (view4 == null) {
                    return;
                }
                view4.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f08045c);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, android.view.View] */
    /* JADX WARN: Type inference failed for: r2v6 */
    private final AnnieCard getOrCreateCardNew(Context context, FragmentParamVoNew fragmentParamVoNew) throws JSONException {
        C1538420q1l c1538420q1l;
        boolean z;
        ?? r2;
        InterfaceC1538840q2R commonLifecycle;
        FragmentParamVoNew fragmentParamVoNew2;
        ViewGroup viewGroup;
        Activity activity;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (fragmentParamVoNew != null) {
            if (fragmentParamVoNew.LJLLJ().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            ViewParent parent = null;
            AnnieCard annieCard = null;
            if (z && fragmentParamVoNew.LJIIJ() != null) {
                if (!(context instanceof Activity)) {
                    activity = null;
                } else {
                    activity = (Activity) context;
                }
                AnnieCard prerenderCard = getPrerenderCard(activity, fragmentParamVoNew);
                if (prerenderCard != null) {
                    bindAnnieCardCallbackNew(prerenderCard, this.mFragmentParamsNew);
                    annieCard = prerenderCard;
                }
                if (annieCard == null) {
                    return createCardNew(context, fragmentParamVoNew);
                }
                return annieCard;
            }
            if (fragmentParamVoNew.LJLI()) {
                Object objLIZIZ = C1508540pFZ.LIZIZ((String) fragmentParamVoNew.y1.getValue());
                if (objLIZIZ instanceof AnnieCard) {
                    r2 = (View) objLIZIZ;
                } else {
                    r2 = 0;
                }
                objectRef.element = r2;
                if (r2 != 0) {
                    parent = r2.getParent();
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                HybridCard hybridCard = (HybridCard) objectRef.element;
                if (hybridCard != null) {
                    hybridCard.addOnPreDrawListener();
                }
                AnnieCard annieCard2 = (AnnieCard) objectRef.element;
                if (annieCard2 != null && (fragmentParamVoNew2 = this.mFragmentParamsNew) != null) {
                    bindAnnieCardCallbackNew(annieCard2, fragmentParamVoNew2);
                }
                C1538380q1h c1538380q1h = this.mAnnieContext;
                if (c1538380q1h != null) {
                    bindCommonLifecycle(c1538380q1h);
                    HybridCard hybridCard2 = (HybridCard) objectRef.element;
                    if (hybridCard2 != null && hybridCard2.getLoadSuccess() && (commonLifecycle = c1538380q1h.getCommonLifecycle()) != null) {
                        commonLifecycle.onLoadSuccess((View) objectRef.element);
                    }
                }
            }
        }
        C1538380q1h c1538380q1h2 = this.mAnnieContext;
        if (c1538380q1h2 != null && (c1538420q1l = c1538380q1h2.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===getOrCreateCardNew：");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJFF("AnnieFragment", "add_hybrid_card", StringBuilderCache.release(sb));
        }
        AnnieCard annieCard3 = (AnnieCard) objectRef.element;
        if (annieCard3 == null) {
            return createCardNew(context, fragmentParamVoNew);
        }
        return annieCard3;
    }

    private final void initBaseTitleBarNew(View view, FragmentParamVoNew fragmentParamVoNew) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        View view3;
        View view4;
        View view5;
        this.mTitleBarContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ayp);
        this.mBaseBarBackView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.aye);
        if (fragmentParamVoNew.LJJZZI()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ayf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ayg);
        }
        this.mBaseBarCloseView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewCompat.setAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new AccessibilityDelegateCompat() { // from class: X.0q3y
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) throws Resources.NotFoundException {
                    String string;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    if (((Boolean) RomUtils.LIZ.getValue()).booleanValue()) {
                        string = C1539540q3Z.LJ().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1105f6);
                    } else {
                        string = C1539540q3Z.LJ().getString(com.ss.android.ugc.aweme.R.string.__res_0x7f1105f7);
                    }
                    info.setContentDescription(string);
                    info.setClassName(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getClass().getName());
                }
            });
        }
        if (fragmentParamVoNew.LJLJJLL() == 1) {
            setViewDrawable(this.mBaseBarCloseView, com.ss.android.ugc.aweme.R.drawable.__res_0x7f080469);
        }
        if (fragmentParamVoNew.LLI() && (view5 = this.mBaseBarCloseView) != null) {
            view5.setAlpha(0.0f);
        }
        this.mBaseBarShareView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.ayh);
        this.mWebRiskHintView = (WebRiskHintView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.annie_web_risk_banner);
        if (fragmentParamVoNew.LJLLLL() && fragmentParamVoNew.isFullScreen() && (view4 = this.mBaseBarBackView) != null) {
            view4.setVisibility(0);
        }
        if (fragmentParamVoNew.LJLLLLLL() && fragmentParamVoNew.isFullScreen() && (view3 = this.mBaseBarCloseView) != null) {
            view3.setVisibility(0);
        }
        if (fragmentParamVoNew.LJLIIL() && (view2 = this.mBaseBarShareView) != null) {
            view2.setVisibility(0);
        }
        if (fragmentParamVoNew.isFullScreen()) {
            updateTitleBarContainerUi(1.0f);
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    @Deprecated(message = "没有业务调用，已废弃")
    public <T> void sendJsEventWithCache(String name, T data) {
        C1538420q1l c1538420q1l;
        InterfaceC1538840q2R commonLifecycle;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!ThreadUtils.LIZIZ()) {
            C1538380q1h c1538380q1h = this.mAnnieContext;
            if (c1538380q1h != null && (commonLifecycle = c1538380q1h.getCommonLifecycle()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("should send js event in mainThread, event name:");
                sb.append(name);
                commonLifecycle.onContainerError(null, 400, StringBuilderCache.release(sb));
            }
            C1538380q1h c1538380q1h2 = this.mAnnieContext;
            if (c1538380q1h2 != null && (c1538420q1l = c1538380q1h2.LIZLLL) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("should send js event in mainThread, event name:");
                sb2.append(name);
                sb2.append(" ,data: ");
                sb2.append(data);
                c1538420q1l.LIZ("AnnieFragment", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (getMAnnieCard() instanceof AnnieCard) {
            IHybridComponent mAnnieCard = getMAnnieCard();
            Intrinsics.checkNotNull(mAnnieCard, "null cannot be cast to non-null type com.bytedance.android.annie.card.AnnieCard");
            if (((HybridCard) mAnnieCard).getLoadSuccess()) {
                IHybridComponent mAnnieCard2 = getMAnnieCard();
                if (mAnnieCard2 != null) {
                    mAnnieCard2.sendJsEvent(name, data);
                    return;
                }
                return;
            }
        }
        this.jsEventCacheList.add(new Pair<>(name, data));
    }

    private final void initNavBarNew(View view, FragmentParamVoNew fragmentParamVoNew) {
        AbstractC1438710nQw abstractC1438710nQw;
        View viewLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        TextView textView2;
        View view2;
        int i;
        final Context context = getContext();
        ViewGroup.LayoutParams layoutParams = null;
        if (context != null) {
            C1539170q2y configModel = this.configModel;
            if (fragmentParamVoNew.LJJLL()) {
                i = com.ss.android.ugc.aweme.R.id.aym;
            } else {
                i = com.ss.android.ugc.aweme.R.id.ayl;
            }
            final ViewGroup parent = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
            Intrinsics.checkNotNullParameter(configModel, "configModel");
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (configModel.LIZIZ) {
                abstractC1438710nQw = new AbstractC1438710nQw(context, parent) { // from class: X.0nQu
                    @Override // X.AbstractC1438710nQw
                    public final View LIZIZ() throws Throwable {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d024b, this.LIZIZ, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(context).inflate(R.…bar_aweme, parent, false)");
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, parent);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                    }
                };
            } else {
                abstractC1438710nQw = new AbstractC1438710nQw(context, parent) { // from class: X.0nQt
                    @Override // X.AbstractC1438710nQw
                    public final View LIZIZ() throws Throwable {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), com.ss.android.ugc.aweme.R.layout.__res_0x7f0d024a, this.LIZIZ, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(context).inflate(R.…title_bar, parent, false)");
                        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, parent);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                    }
                };
            }
        } else {
            abstractC1438710nQw = null;
        }
        this.mNavBarFragmentProxy = abstractC1438710nQw;
        if (abstractC1438710nQw != null) {
            viewLIZ = abstractC1438710nQw.LIZ();
        } else {
            viewLIZ = null;
        }
        this.mNavBar = viewLIZ;
        if (viewLIZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, com.ss.android.ugc.aweme.R.id.anp);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.mNavBarBackView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view3 = this.mNavBar;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, com.ss.android.ugc.aweme.R.id.title);
        } else {
            textView = null;
        }
        this.mNavBarTitleView = textView;
        View view4 = this.mNavBar;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, com.ss.android.ugc.aweme.R.id.blb);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.mNavBarShareView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view5 = this.mNavBar;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, com.ss.android.ugc.aweme.R.id.close);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        this.mNavBarCloseView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (fragmentParamVoNew.LJJLL()) {
            View view6 = this.mNavBar;
            if (view6 != null && (layoutParams = view6.getLayoutParams()) != null) {
                layoutParams.height = this.mExtraHeight + C1539540q3Z.LIZ(53.0f);
            }
            View view7 = this.mNavBar;
            if (view7 != null) {
                view7.setPadding(0, this.mExtraHeight + C1539540q3Z.LIZ(9.0f), 0, 0);
            }
            View view8 = this.mNavBar;
            if (view8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, layoutParams);
            }
            if (fragmentParamVoNew.LJLIIL() && (view2 = this.mNavBarShareView) != null) {
                view2.setVisibility(0);
            }
        } else {
            AbstractC1438710nQw abstractC1438710nQw2 = this.mNavBarFragmentProxy;
            if (abstractC1438710nQw2 != null) {
                abstractC1438710nQw2.LIZLLL();
            }
            View view9 = this.mNavBarBackView;
            if (view9 != null) {
                view9.setVisibility(0);
            }
        }
        if (fragmentParamVoNew.LLD() != null && (!StringsKt__StringsKt.isBlank(r0))) {
            String strLLD = fragmentParamVoNew.LLD();
            Intrinsics.checkNotNull(strLLD);
            setHybridTitle(strLLD);
        }
        if (fragmentParamVoNew.LLF() != null && (!StringsKt__StringsKt.isBlank(r0))) {
            String strLLF = fragmentParamVoNew.LLF();
            Intrinsics.checkNotNull(strLLF);
            setHybridTitleColor(strLLF);
        }
        if (fragmentParamVoNew.LJLL() != null && (!StringsKt__StringsKt.isBlank(r0))) {
            String strLJLL = fragmentParamVoNew.LJLL();
            Intrinsics.checkNotNull(strLJLL);
            setHybridNavBarColor(strLJLL);
        }
        if (fragmentParamVoNew.LLD() != null && (!StringsKt__StringsKt.isBlank(r0)) && (textView2 = this.mNavBarTitleView) != null) {
            textView2.setText(fragmentParamVoNew.LLD());
        }
        C1482800oa3.LIZIZ().getClass();
        if (C1482780oa1.LIZ.LJIIJ) {
            String url = fragmentParamVoNew.getUrl();
            if (url == null) {
                url = "";
            }
            if (C1538720q2F.LIZLLL(Boolean.valueOf(fragmentParamVoNew.LL()), url) || fragmentParamVoNew.LJJLL()) {
                View view10 = this.mNavBar;
                if (view10 != null) {
                    view10.setBackgroundResource(com.ss.android.ugc.aweme.R.drawable.__res_0x7f080463);
                }
                TextView textView3 = this.mNavBarTitleView;
                if (textView3 != null) {
                    textView3.setTextColor(ViewCompat.MEASURED_STATE_MASK);
                }
                setViewDrawable(this.mNavBarBackView, com.ss.android.ugc.aweme.R.drawable.__res_0x7f08045a);
                setViewDrawable(this.mNavBarCloseView, com.ss.android.ugc.aweme.R.drawable.__res_0x7f080464);
                setViewDrawable(this.mNavBarShareView, com.ss.android.ugc.aweme.R.drawable.__res_0x7f080470);
            }
        }
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment
    public void setCustomMonitorKey(FragmentCustomMonitorKey key, Object value) {
        String monitorID;
        C1538420q1l c1538420q1l;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5;
        C1538420q1l c1538420q1l2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null) {
            monitorID = c1538380q1h.getMonitorID();
        } else {
            monitorID = null;
        }
        Intrinsics.checkNotNull(monitorID);
        InterfaceC1538470q1q interfaceC1538470q1qLJJJLIIL = ((InterfaceC1482660oZp) getService(InterfaceC1482660oZp.class)).LJJJLIIL();
        C1538380q1h c1538380q1h2 = this.mAnnieContext;
        if (c1538380q1h2 != null && (c1538420q1l2 = c1538380q1h2.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCustomMonitorKey ");
            sb.append(key);
            sb.append(", value: ");
            sb.append(value);
            sb.append(", monitorId: ");
            sb.append(monitorID);
            c1538420q1l2.LJ("AnnieFragment", StringBuilderCache.release(sb));
        }
        int i = C1539140q2v.LIZ[key.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "has_reload", value.toString());
                            C1538380q1h c1538380q1h3 = this.mAnnieContext;
                            if (c1538380q1h3 != null && (bundle5 = c1538380q1h3.getBundle()) != null) {
                                bundle5.putString("has_reload", value.toString());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "is_prerender", value.toString());
                    C1538380q1h c1538380q1h4 = this.mAnnieContext;
                    if (c1538380q1h4 == null || (bundle4 = c1538380q1h4.getBundle()) == null) {
                        return;
                    }
                    bundle4.putString("is_prerender", value.toString());
                    return;
                }
                interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "is_user_open", value.toString());
                C1538380q1h c1538380q1h5 = this.mAnnieContext;
                if (c1538380q1h5 == null || (bundle3 = c1538380q1h5.getBundle()) == null) {
                    return;
                }
                bundle3.putString("is_user_open", value.toString());
                return;
            }
            interfaceC1538470q1qLJJJLIIL.LIZIZ(monitorID, "is_container_preload", value.toString());
            C1538380q1h c1538380q1h6 = this.mAnnieContext;
            if (c1538380q1h6 == null || (bundle2 = c1538380q1h6.getBundle()) == null) {
                return;
            }
            bundle2.putString("is_container_preload", value.toString());
            return;
        }
        if (this.hasSetCustomRealOpenTime) {
            return;
        }
        this.hasSetCustomRealOpenTime = true;
        if (value instanceof Long) {
            Number number = (Number) value;
            interfaceC1538470q1qLJJJLIIL.LIZ(monitorID, "open_time", number.longValue());
            C1538380q1h c1538380q1h7 = this.mAnnieContext;
            if (c1538380q1h7 == null || (bundle = c1538380q1h7.getBundle()) == null) {
                return;
            }
            bundle.putLong("real_open_time", number.longValue());
            return;
        }
        C1538380q1h c1538380q1h8 = this.mAnnieContext;
        if (c1538380q1h8 == null || (c1538420q1l = c1538380q1h8.LIZLLL) == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setCustomMonitorKey ");
        sb2.append(key);
        sb2.append(", typeof value is not Long, do nothing");
        c1538420q1l.LJ("AnnieFragment", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v9, types: [com.bytedance.android.annie.api.card.HybridCard] */
    private final AnnieCard getPrerenderCard(Activity activity, CardParamVoNew cardParamVoNew) throws JSONException {
        Uri uri;
        String queryParameter;
        AnnieCard annieCard;
        int i;
        AnnieCard annieCard2;
        AnnieCard annieCard3;
        InterfaceC1538840q2R commonLifecycle;
        ViewGroup viewGroup;
        AnnieCard annieCard4;
        C1538380q1h mAnnieContext;
        String monitorID;
        PrerenderMaxSizeLruCache<WeakReference<HybridCard>> prerenderMaxSizeLruCache;
        Reference reference;
        PrerenderConfig mPrerenderConfig;
        String strLJIIJ = cardParamVoNew.LJIIJ();
        Object objValueOf = "";
        if (strLJIIJ == null) {
            strLJIIJ = "";
        }
        String bizKey = getBizKey();
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(bizKey);
        if ((annieBizConfig != null && (mPrerenderConfig = annieBizConfig.getMPrerenderConfig()) != null && !mPrerenderConfig.LIZIZ) || (queryParameter = (uri = Uri.parse(strLJIIJ)).getQueryParameter("url")) == null) {
            annieCard2 = null;
            annieCard3 = null;
        } else {
            String queryParameter2 = uri.getQueryParameter("prerender_cache_key");
            try {
                Uri uri2 = Uri.parse(queryParameter);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri2.getScheme());
                sb.append(':');
                if (uri2.getPort() != -1) {
                    objValueOf = Integer.valueOf(uri2.getPort());
                }
                sb.append(objValueOf);
                sb.append("//");
                sb.append(uri2.getHost());
                sb.append(uri2.getPath());
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append('_');
                sb2.append(queryParameter2);
                String strRelease2 = StringBuilderCache.release(sb2);
                ConcurrentHashMap<String, PrerenderMaxSizeLruCache<WeakReference<HybridCard>>> concurrentHashMap = C1538730q2G.LIZJ;
                if (concurrentHashMap.get(bizKey) != null && (prerenderMaxSizeLruCache = concurrentHashMap.get(bizKey)) != null && (reference = (Reference) prerenderMaxSizeLruCache.get((Object) strRelease2)) != null) {
                    annieCard = (HybridCard) reference.get();
                } else {
                    annieCard = null;
                }
                if (annieCard != null && (activity == null || Intrinsics.areEqual(annieCard.getContext(), activity))) {
                    InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("biz", bizKey);
                    jSONObject.put("cache_key", strRelease2);
                    jSONObject.put("url", queryParameter);
                    jSONObject.put("status", "success");
                    jSONObject.put("message", "success");
                    i = 1;
                    interfaceC1458630nx4LJZ.LIZIZ(annieCard, "annie_container_prerender_fetch", queryParameter, jSONObject, null, null, null, 1, null);
                    C1538730q2G.LJFF(strRelease2, bizKey, false);
                    InterfaceC1458630nx4 interfaceC1458630nx4LJZ2 = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("biz", bizKey);
                    jSONObject2.put("cache_key", strRelease2);
                    jSONObject2.put("url", queryParameter);
                    jSONObject2.put("type", 0);
                    jSONObject2.put("message", "use clean");
                    interfaceC1458630nx4LJZ2.LIZIZ(annieCard, "annie_container_prerender_clear", queryParameter, jSONObject2, null, null, null, 1, null);
                    annieCard2 = annieCard;
                } else {
                    InterfaceC1458630nx4 interfaceC1458630nx4LJZ3 = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("biz", bizKey);
                    jSONObject3.put("cache_key", strRelease2);
                    jSONObject3.put("url", queryParameter);
                    jSONObject3.put("status", "fail");
                    jSONObject3.put("message", "no match");
                    i = 1;
                    interfaceC1458630nx4LJZ3.LIZIZ(null, "annie_container_prerender_fetch", queryParameter, jSONObject3, null, null, null, 1, null);
                    annieCard2 = null;
                }
                if ((annieCard2 instanceof AnnieCard) && (annieCard4 = annieCard2) != null && (mAnnieContext = annieCard4.getMAnnieContext()) != null && (monitorID = mAnnieContext.getMonitorID()) != null) {
                    ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJJJLIIL().LIZJ(monitorID, "is_prerender_hit", i);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.se.pre7.ann14", "fetwsc", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("解析schema种的url失败:");
                sb3.append(strLJIIJ);
                C1484260ocP.LIZIZ("Annie", StringBuilderCache.release(sb3), false);
            }
            if (annieCard2 == null || !(annieCard2 instanceof AnnieCard)) {
                annieCard3 = null;
            } else {
                annieCard2.setPreRender(true);
                Map<String, ? extends Object> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("queryItems", C5789027k.LIZ(strLJIIJ)));
                AnnieCard annieCard5 = annieCard2;
                IHybridComponent mCurrentHybridComponent = annieCard5.getMCurrentHybridComponent();
                if (mCurrentHybridComponent != null) {
                    if (mCurrentHybridComponent.hybridType() == IHybridComponent.HybridType.H5) {
                        WebComponent webComponent = (WebComponent) mCurrentHybridComponent;
                        C1538420q1l c1538420q1l = webComponent.e.LIZLLL;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("===forceUpdateGlobalProps: ");
                        String strLJIIJ2 = cardParamVoNew.LJIIJ();
                        if (strLJIIJ2 == null) {
                            strLJIIJ2 = "empty";
                        }
                        sb4.append(strLJIIJ2);
                        sb4.append("===");
                        c1538420q1l.LJ("WebComponent", StringBuilderCache.release(sb4));
                        annieCard3 = null;
                        webComponent.f.evaluateJavascript(webComponent.LJI(mapMapOf, true, cardParamVoNew), null);
                    } else {
                        annieCard3 = null;
                        mCurrentHybridComponent.updateGlobalProps(mapMapOf);
                    }
                } else {
                    annieCard3 = null;
                }
                annieCard2.sendJsEvent("prerenderPageWillOpen", new JSONObject());
                ViewParent parent = annieCard5.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                annieCard2.addOnPreDrawListener();
                FragmentParamVoNew fragmentParamVoNew = this.mFragmentParamsNew;
                if (fragmentParamVoNew != null) {
                    bindAnnieCardCallbackNew(annieCard5, fragmentParamVoNew);
                }
                C1538380q1h c1538380q1h = this.mAnnieContext;
                if (c1538380q1h != null) {
                    bindCommonLifecycle(c1538380q1h);
                    if (annieCard2.getLoadSuccess() && (commonLifecycle = c1538380q1h.getCommonLifecycle()) != null) {
                        commonLifecycle.onLoadSuccess(annieCard2);
                    }
                }
                if (activity != null) {
                    annieCard2.updateActivity(activity);
                }
            }
        }
        if (annieCard2 instanceof AnnieCard) {
            return annieCard2;
        }
        return annieCard3;
    }

    public static void INVOKESPECIAL_com_bytedance_android_annie_container_fragment_AnnieFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_fragmentRequestPermissions(HybridFragment hybridFragment, String[] strArr, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            hybridFragment.requestPermissions(strArr, i);
        } else {
            PermissionDialogMonitor.LIZ(strArr);
            hybridFragment.requestPermissions(strArr, i);
        }
    }

    public void com_bytedance_android_annie_container_fragment_AnnieFragment_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Iterator<T> it = this.mLifecycleListeners.iterator();
        while (it.hasNext()) {
            ((HybridFragment.ILifeCycleListener) it.next()).onActivityResult(i, i2, intent);
        }
    }

    public void com_bytedance_android_annie_container_fragment_AnnieFragment__onRequestPermissionsResult$___twin___(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        InterfaceC1539260q37 interfaceC1539260q37 = this.mCalendarMethodProvider;
        if (interfaceC1539260q37 != null) {
            interfaceC1539260q37.onRequestPermissionsResult(i, permissions, grantResults);
        }
        try {
            InterfaceC1539310q3C interfaceC1539310q3C = this.mOnRequestPermissionsCallBack;
            if (interfaceC1539310q3C != null) {
                interfaceC1539310q3C.onRequestPermissionsResult(i, permissions, grantResults);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.con.fra.ann8", "com_bytedance_android_annie_container_fragment_AnnieFragment__onRequestPermissionsResult$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            List<C18N8> list = C18N3.LIZ;
            C18N3.LIZ(new C18N5("AnnieFragment", LogLevel.ERROR, e, null, 8), true);
        }
    }

    private final void setCloseByGesture(final boolean z, final String str, final JSONObject jSONObject) {
        ForceInterceptConstraintLayout forceInterceptConstraintLayout;
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_TRY_FIX_FORBID_RIGHT_BACK.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_TRY_FIX_FORBID_RIGHT_BACK.value");
        if (boolLIZ.booleanValue() && hybridType() == IHybridComponent.HybridType.H5) {
            View view = getView();
            if ((view instanceof ForceInterceptConstraintLayout) && (forceInterceptConstraintLayout = (ForceInterceptConstraintLayout) view) != null) {
                forceInterceptConstraintLayout.setFocusableInTouchMode(true);
                forceInterceptConstraintLayout.requestFocus();
                forceInterceptConstraintLayout.setOnDispatchKeyEvent(new Function1<KeyEvent, Boolean>() { // from class: com.bytedance.android.annie.container.fragment.AnnieFragment$setCloseByGesture$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                        IHybridComponent mAnnieCard;
                        KeyEvent keyEvent2 = keyEvent;
                        if (keyEvent2.getKeyCode() == 4) {
                            Boolean boolLIZ2 = AnnieConfigSettingKeys.ANNIE_FIX_CONTAINER_SHOULD_CLOSE_TRIGGER_TWICE.LIZ();
                            Intrinsics.checkNotNullExpressionValue(boolLIZ2, "ANNIE_FIX_CONTAINER_SHOU…CLOSE_TRIGGER_TWICE.value");
                            if (boolLIZ2.booleanValue()) {
                                if (keyEvent2.getAction() == 1 && (mAnnieCard = this.this$0.getMAnnieCard()) != null) {
                                    mAnnieCard.sendJsEvent(str, jSONObject);
                                }
                            } else {
                                IHybridComponent mAnnieCard2 = this.this$0.getMAnnieCard();
                                if (mAnnieCard2 != null) {
                                    mAnnieCard2.sendJsEvent(str, jSONObject);
                                }
                            }
                            return Boolean.valueOf(!z);
                        }
                        return Boolean.FALSE;
                    }
                });
                return;
            }
            return;
        }
        View view2 = getView();
        if (view2 == null) {
            return;
        }
        view2.setFocusableInTouchMode(true);
        view2.requestFocus();
        view2.setOnKeyListener(new View.OnKeyListener() { // from class: X.0q2x
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view3, int i, KeyEvent keyEvent) {
                Intrinsics.checkNotNullParameter(keyEvent, "keyEvent");
                if (i == 4 && keyEvent.getAction() == 1) {
                    IHybridComponent mAnnieCard = this.a.getMAnnieCard();
                    if (mAnnieCard != null) {
                        mAnnieCard.sendJsEvent(str, jSONObject);
                    }
                    return !z;
                }
                return false;
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        C1538420q1l c1538420q1l;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d0246, viewGroup, false);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnAttachStateChangeListener(this.mOnAttachStateListener.getValue());
        if (AnnieConfigSettingKeys.FIX_SCREEN_LAYOUT_ORIENTATION_DEVICE_TYPE.LIZ().contains(Build.MODEL)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0q2X
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    int i9;
                    HybridCard hybridCard;
                    C1538420q1l c1538420q1l2;
                    Configuration configuration = C1539540q3Z.LJ().getConfiguration();
                    if (configuration != null) {
                        i9 = configuration.orientation;
                    } else {
                        i9 = -1;
                    }
                    AnnieFragment annieFragment = this.a;
                    int i10 = annieFragment.mOrientation;
                    if (i10 == -1) {
                        annieFragment.mOrientation = i9;
                        return;
                    }
                    if (i9 == i10) {
                        return;
                    }
                    annieFragment.mOrientation = i9;
                    C1538380q1h c1538380q1h = annieFragment.mAnnieContext;
                    if (c1538380q1h != null && (c1538420q1l2 = c1538380q1h.LIZLLL) != null) {
                        c1538420q1l2.LJ("AnnieFragment", "AnnieFragment mRootView addOnLayoutChangeListener updateScreenMetrics");
                    }
                    IHybridComponent mAnnieCard = this.a.getMAnnieCard();
                    if (!(mAnnieCard instanceof AnnieCard) || (hybridCard = (HybridCard) mAnnieCard) == null) {
                        return;
                    }
                    FrameLayout.LayoutParams ugPadSceneLayoutParams = this.a.getUgPadSceneLayoutParams();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard, ugPadSceneLayoutParams);
                    hybridCard.updateScreenMetrics(ugPadSceneLayoutParams.width, ugPadSceneLayoutParams.height);
                }
            });
        }
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1538380q1h c1538380q1h = this.mAnnieContext;
        if (c1538380q1h != null && (c1538420q1l = c1538380q1h.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("===onCreateView：");
            String url = getUrl();
            if (url == null) {
                url = "empty";
            }
            sb.append(url);
            sb.append("===");
            c1538420q1l.LJFF("AnnieFragment", "create_container_view", StringBuilderCache.release(sb));
        }
        initUi(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.mFloatView = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, com.ss.android.ugc.aweme.R.id.i_n_res_0x7f0a3fbf);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void com_bytedance_android_annie_container_fragment_AnnieFragment_com_ss_android_ugc_aweme_lancet_LocationStateLancet_onRequestPermissionsResultForFragment(AnnieFragment annieFragment, int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-fragment");
        }
        annieFragment.com_bytedance_android_annie_container_fragment_AnnieFragment__onRequestPermissionsResult$___twin___(i, strArr, iArr);
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, X.InterfaceC1486820ogX
    public void setRadius(float f, float f2, float f3, float f4) {
        IHybridComponent mAnnieCard = getMAnnieCard();
        if (mAnnieCard != null) {
            mAnnieCard.setRadius(f, f2, f3, f4);
        }
    }

    public static /* synthetic */ void sendKeyboardJsEvent$default(AnnieFragment annieFragment, boolean z, int i, int i2, Object obj) throws JSONException {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 0;
            }
            annieFragment.sendKeyboardJsEvent(z, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendKeyboardJsEvent");
    }
}
