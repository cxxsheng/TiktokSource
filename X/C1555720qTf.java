package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS57S0100000_20;
import Y.ATListenerS637S0100000_31;
import Y.AUListenerS191S0100000_3;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.GeckoConfig;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.scroll.AndroidScrollView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.model.AdExtraParamsBundle;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.bullet.business.AdLynxStatBusiness;
import com.ss.android.ugc.aweme.bullet.business.AdWebStatBusiness;
import com.ss.android.ugc.aweme.bullet.business.BulletDownloadBusinessNew;
import com.ss.android.ugc.aweme.bullet.business.PlayableBusiness;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.module.ad.AdBulletRootContainer;
import com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebView;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.model.NativeSiteConfig;
import com.ss.android.ugc.aweme.commercialize.uikit.RoundedFrameLayout;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService;
import com.ss.android.ugc.aweme.commercialize.views.AdPopUpWebBottomSheetBehavior;
import com.ss.android.ugc.aweme.commercialize.views.popupwebpage.AdPopUpWebBottomSheetContainer;
import com.ss.android.ugc.aweme.commercialize.views.popupwebpage.AdPopUpWebTitleBar;
import com.ss.android.ugc.aweme.commercialize.widget.AdPopUpWebPageCore;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0qTf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555720qTf extends FrameLayout implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public Map<Integer, View> a;
    public InterfaceC1555710qTe b;
    public boolean c;
    public boolean d;
    public C1555810qTo e;
    public InterfaceC1555870qTu f;
    public InterfaceC1555700qTd g;
    public InterfaceC1555880qTv h;
    public String i;
    public C1555760qTj j;
    public Function0<? extends Object> k;
    public List<? extends BaseProfilePageDelegate> l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3426m;
    public final C1555650qTY n;
    public final C1555740qTh o;
    public final ATListenerS637S0100000_31 p;
    public final C1555750qTi q;
    public final C1555730qTg r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f3427t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public final InterfaceC1555880qTv getKeyDownCallBack() {
        return this.h;
    }

    public final InterfaceC1555700qTd getMBehaviorCallback() {
        return this.g;
    }

    public final C1555760qTj getOpenParams() {
        return this.j;
    }

    public final C1555810qTo getParams() {
        return this.e;
    }

    public final String getRenderType() {
        return this.i;
    }

    public final InterfaceC1555870qTu getTitleBarCallback() {
        return this.f;
    }

    private final Method getFindViewByNameMethod() {
        return (Method) this.v.getValue();
    }

    public final C1555780qTl getActionMode() {
        return ((AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7)).getActionMode();
    }

    public final Class<?> getAndroidScrollViewClazz() {
        return (Class) this.f3427t.getValue();
    }

    public final C1555660qTZ getBulletLoadListener() {
        return (C1555660qTZ) this.f3426m.getValue();
    }

    public final Class<?> getLynxClazz() {
        return (Class) this.s.getValue();
    }

    public final Class<?> getOnScrollListenerClazz() {
        return (Class) this.u.getValue();
    }

    public final Method getSetOnScrollListenerMethod() {
        return (Method) this.w.getValue();
    }

    public final AdPopUpWebTitleBar getTitleBar() {
        C1555760qTj c1555760qTj = this.j;
        if (c1555760qTj != null && c1555760qTj.LJIIIIZZ) {
            return (AdPopUpWebTitleBar) LIZ(R.id.i_w_res_0x7f0a3fa0);
        }
        return (AdPopUpWebTitleBar) LIZ(R.id.ubf);
    }

    public final boolean isShowing() {
        AdPopUpWebBottomSheetContainer adPopUpWebBottomSheetContainer = (AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7);
        if (adPopUpWebBottomSheetContainer == null) {
            return false;
        }
        int i = adPopUpWebBottomSheetContainer.a.i;
        if (i != 3 && i != 4) {
            return false;
        }
        return true;
    }

    public final void LIZIZ() {
        AdPopUpWebBottomSheetBehavior<AdPopUpWebBottomSheetContainer> adPopUpWebBottomSheetBehavior = ((AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7)).a;
        int i = adPopUpWebBottomSheetBehavior.i;
        if (i == 3 || i == 4) {
            adPopUpWebBottomSheetBehavior.setState(5);
        }
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            ((BaseProfilePageDelegate) it.next()).LJ();
        }
    }

    public final void LJII() {
        getTitleBar().setVisibility(0);
        ViewGroup.LayoutParams layoutParams = LIZ(R.id.ua__res_0x7f0a858f).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.ua__res_0x7f0a858f), layoutParams);
        ((ImageView) LIZ(R.id.iv_close)).setVisibility(8);
    }

    public final void LJIIIIZZ() {
        if (getActionMode().LIZJ == 1) {
            setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
            setStatusBar(false);
            ((RoundedFrameLayout) LIZ(R.id.ubc)).setRadius((int) UIUtils.dip2Px(getContext(), 8.0f));
            LIZ(R.id.ubc).invalidate();
            C1555760qTj c1555760qTj = this.j;
            if (c1555760qTj != null && c1555760qTj.LJIIIIZZ) {
                LIZLLL();
            }
        }
    }

    public final void LJIIIZ() {
        if (getActionMode().LIZJ == 1) {
            setStatusBarColor(-1);
            setStatusBar(true);
            ((RoundedFrameLayout) LIZ(R.id.ubc)).setRadius(0);
            LIZ(R.id.ubc).invalidate();
            C1555760qTj c1555760qTj = this.j;
            if (c1555760qTj != null && c1555760qTj.LJIIIIZZ) {
                LJII();
            }
        }
    }

    public final void LIZLLL() {
        LIZ(R.id.ubf).setVisibility(8);
        getTitleBar().setVisibility(4);
        ViewGroup.LayoutParams layoutParams = LIZ(R.id.ua__res_0x7f0a858f).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZ(R.id.ua__res_0x7f0a858f), marginLayoutParams);
        C1555760qTj c1555760qTj = this.j;
        if (c1555760qTj != null && c1555760qTj.LJIIIIZZ) {
            ((ImageView) LIZ(R.id.iv_close)).setVisibility(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        SSWebView webView;
        C1549300qJJ rootContainer;
        IBulletBusiness iBulletBusiness;
        BulletDownloadBusinessNew bulletDownloadBusinessNew;
        EventBusWrapper.unregister(this);
        CommonBizWebView commonBizWebView = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
        if (commonBizWebView != null && (rootContainer = commonBizWebView.getRootContainer()) != null && (iBulletBusiness = rootContainer.b) != null && (bulletDownloadBusinessNew = (BulletDownloadBusinessNew) iBulletBusiness.get(BulletDownloadBusinessNew.class)) != null) {
            bulletDownloadBusinessNew.LIZIZ();
        }
        BulletCardView bulletCardView = (BulletCardView) LIZ(R.id.ua__res_0x7f0a858f);
        if (bulletCardView != null) {
            bulletCardView.release();
        }
        CommonBizWebView commonBizWebView2 = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
        if (commonBizWebView2 != null) {
            webView = commonBizWebView2.getWebView();
        } else {
            webView = null;
        }
        C1545000qCN.LIZ(webView);
        super.onDetachedFromWindow();
        InterfaceC1555710qTe interfaceC1555710qTe = this.b;
        if (interfaceC1555710qTe != null) {
            interfaceC1555710qTe.enable(false);
        }
        this.b = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Bundle bundle;
        int i;
        Activity activity;
        LifecycleOwner lifecycleOwner;
        C1549300qJJ rootContainer;
        IBulletBusiness iBulletBusiness;
        BulletDownloadBusinessNew bulletDownloadBusinessNew;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        C1555810qTo c1555810qTo = this.e;
        if (c1555810qTo != null && (bundle = c1555810qTo.LIZLLL) != null) {
            View.inflate(getContext(), R.layout.__res_0x7f0d1d97, this);
            View viewLIZ = LIZ(R.id.syh);
            ViewGroup.LayoutParams layoutParams = viewLIZ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            C1555810qTo c1555810qTo2 = this.e;
            if (c1555810qTo2 != null) {
                i = c1555810qTo2.LIZJ;
            } else {
                i = 0;
            }
            marginLayoutParams.topMargin = i;
            viewLIZ.requestLayout();
            C1555890qTw.LIZLLL = (ScreenUtils.getScreenHeight(getContext()) - ScreenUtils.getStatusBarHeight()) / ScreenUtils.getScreenWidth(getContext());
            AdPopUpWebBottomSheetContainer adPopUpWebBottomSheetContainer = (AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7);
            View view = LIZ(R.id.ubc);
            adPopUpWebBottomSheetContainer.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            ((CoordinatorLayout.LayoutParams) layoutParams2).setBehavior(adPopUpWebBottomSheetContainer.a);
            String string = bundle.getString(MiPushMessage.KEY_TITLE);
            if (TextUtils.isEmpty(string)) {
                string = bundle.getString("bundle_web_title");
            }
            String str = null;
            if (TextUtils.isEmpty(string)) {
                C1555810qTo c1555810qTo3 = this.e;
                if (c1555810qTo3 != null) {
                    str = c1555810qTo3.LIZ;
                }
                string = Uri.parse(str).getQueryParameter(MiPushMessage.KEY_TITLE);
            }
            AdPopUpWebTitleBar adPopUpWebTitleBar = (AdPopUpWebTitleBar) LIZ(R.id.ubf);
            adPopUpWebTitleBar.getClass();
            if (TextUtils.isEmpty(string)) {
                string = adPopUpWebTitleBar.getContext().getString(R.string.__res_0x7f118579);
            }
            adPopUpWebTitleBar.c = string;
            ((TextView) adPopUpWebTitleBar.LIZ(R.id.ube)).setText(adPopUpWebTitleBar.c);
            C1362860lSb.LIZJ(adPopUpWebTitleBar.LIZ(R.id.ua8));
            C1362860lSb.LIZJ(adPopUpWebTitleBar.LIZ(R.id.ua9));
            C1362860lSb.LIZJ(adPopUpWebTitleBar.LIZ(R.id.ua__res_0x7f0a8590));
            C1362860lSb.LIZJ(adPopUpWebTitleBar.LIZ(R.id.ubd));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adPopUpWebTitleBar.LIZ(R.id.ua9), new ACListenerS42S0100000_4(adPopUpWebTitleBar, 203));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adPopUpWebTitleBar.LIZ(R.id.ua__res_0x7f0a8590), new ACListenerS42S0100000_4(adPopUpWebTitleBar, 204));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adPopUpWebTitleBar.LIZ(R.id.uba), new ACListenerS42S0100000_4(adPopUpWebTitleBar, 205));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adPopUpWebTitleBar.LIZ(R.id.ua8), new ACListenerS42S0100000_4(adPopUpWebTitleBar, 206));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adPopUpWebTitleBar.LIZ(R.id.ubd), new ACListenerS42S0100000_4(adPopUpWebTitleBar, 207));
            CommonBizWebView commonBizWebView = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
            if (commonBizWebView != null) {
                commonBizWebView.setWebOverScrollByListener(new SSWebView.WebOverScrollByListener() { // from class: X.0qTt
                    @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebOverScrollByListener
                    public final void overScrollBy(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
                        boolean z2;
                        boolean z3 = true;
                        if (i7 > 0) {
                            boolean z4 = AdPopUpWebBottomSheetContainer.e;
                            if (i3 > 0 || i5 > 0) {
                                z3 = false;
                            }
                            AdPopUpWebBottomSheetContainer.e = z3;
                            return;
                        }
                        if (i7 != 0 || i5 != 0) {
                            return;
                        }
                        C1555720qTf c1555720qTf = this.LIZ;
                        if (!c1555720qTf.d) {
                            return;
                        }
                        if (i3 < 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        c1555720qTf.d = z2;
                        if (!z2) {
                            return;
                        }
                        boolean z5 = AdPopUpWebBottomSheetContainer.e;
                        if (i3 >= 0) {
                            z3 = false;
                        }
                        AdPopUpWebBottomSheetContainer.e = z3;
                    }
                });
            }
            CommonBizWebView commonBizWebView2 = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
            if (commonBizWebView2 != null) {
                commonBizWebView2.setScrollListener(new InterfaceC1549490qJc() { // from class: X.0qTa
                    @Override // X.InterfaceC1549490qJc
                    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
                        Iterator<T> it = this.LIZ.l.iterator();
                        while (it.hasNext()) {
                            ((BaseProfilePageDelegate) it.next()).LJIIL(i3, i5);
                        }
                    }
                });
            }
            C1362860lSb.LIZJ(LIZ(R.id.ubb));
            View viewLIZ2 = LIZ(R.id.fsn);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(8);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.iv_close), new ACListenerS40S0100000_2(this, 1698));
            }
            Context context = getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                this.b = C196Y.LIZIZ.LJIILLIIL(activity, new InterfaceC714370RtQ() { // from class: X.0qTm
                    @Override // X.InterfaceC714370RtQ
                    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
                        boolean z;
                        String string2;
                        if (i2 == 4 && (this.a.isShowing() || this.a.c)) {
                            InterfaceC1555880qTv keyDownCallBack = this.a.getKeyDownCallBack();
                            if (keyDownCallBack != null) {
                                keyDownCallBack.onBackPress();
                            }
                            this.a.LIZIZ();
                            z = true;
                        } else {
                            z = false;
                        }
                        Boolean boolValueOf = Boolean.valueOf(z);
                        Intrinsics.checkNotNull(boolValueOf, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        if (zBooleanValue) {
                            C0XNK c0xnk = C0XNK.LJII;
                            String[] strArr = new String[2];
                            strArr[0] = String.valueOf(i2);
                            if (keyEvent != null) {
                                string2 = keyEvent.toString();
                            } else {
                                string2 = null;
                            }
                            strArr[1] = string2;
                            c0xnk.LJIILIIL("onKeyDown", false, strArr);
                        }
                        return zBooleanValue;
                    }
                });
                C1555810qTo c1555810qTo4 = this.e;
                if (c1555810qTo4 != null && (lifecycleOwner = c1555810qTo4.LIZIZ) != null) {
                    CommonBizWebView commonBizWebView3 = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
                    if (commonBizWebView3 != null) {
                        commonBizWebView3.LJIJJ(BulletService.createIBulletServicebyMonsterPlugin(false).getBulletBid(), getBulletLoadListener(), new C1541590q6s(activity), lifecycleOwner);
                    }
                    CommonBizWebView commonBizWebView4 = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
                    if (commonBizWebView4 != null && (rootContainer = commonBizWebView4.getRootContainer()) != null && (iBulletBusiness = rootContainer.b) != null && (bulletDownloadBusinessNew = (BulletDownloadBusinessNew) iBulletBusiness.get(BulletDownloadBusinessNew.class)) != null) {
                        bulletDownloadBusinessNew.LIZIZ = R.id._18_res_0x7f0a04bb;
                        bulletDownloadBusinessNew.LIZJ = R.id._17_res_0x7f0a04ba;
                    }
                }
                ((AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7)).setCallback(this.n);
                ((AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7)).getBehavior().v = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.ubb), new ACListenerS57S0100000_20(this, 75));
                getTitleBar().setTitleBarListener(this.q);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getTitleBar(), new View.OnTouchListener() { // from class: X.0qTs
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 0) {
                            boolean z = AdPopUpWebBottomSheetContainer.e;
                            AdPopUpWebBottomSheetContainer.e = true;
                        }
                        return true;
                    }
                });
            }
            Function0<? extends Object> function0 = this.k;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void setKeyDownCallBack(InterfaceC1555880qTv interfaceC1555880qTv) {
        this.h = interfaceC1555880qTv;
    }

    public final void setMBehaviorCallback(InterfaceC1555700qTd interfaceC1555700qTd) {
        this.g = interfaceC1555700qTd;
    }

    public final void setOpenParams(C1555760qTj c1555760qTj) {
        this.j = c1555760qTj;
    }

    public final void setParams(C1555810qTo c1555810qTo) {
        this.e = c1555810qTo;
    }

    public final void setTitleBarCallback(InterfaceC1555870qTu interfaceC1555870qTu) {
        this.f = interfaceC1555870qTu;
    }

    public final void setRenderType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.i = str;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Iterator<T> it = this.l.iterator();
        while (it.hasNext()) {
            ((BaseProfilePageDelegate) it.next()).LJIIJJI();
        }
    }

    private final void setStatusBar(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), 9216);
            return;
        }
        Window window = activity.getWindow();
        if (window == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final View LIZJ(View view) {
        Object objCreateFailure;
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getFindViewByNameMethod(), view, new Object[]{"lynx-landing-page-scroll-view-container"});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type android.view.View");
            objCreateFailure = (View) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.vie3.pop30.adp14", "finvbna", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = null;
        }
        return (View) objCreateFailure;
    }

    public final boolean LJFF(C1555760qTj c1555760qTj) {
        AwemeRawAd awemeRawAd;
        C1555810qTo c1555810qTo;
        int i;
        AwemeRawAd awemeRawAd2;
        C1554470qRe c1554470qRe = C1554470qRe.LIZ;
        C1555810qTo c1555810qTo2 = this.e;
        if (c1555810qTo2 != null) {
            awemeRawAd = c1555810qTo2.LJ;
        } else {
            awemeRawAd = null;
        }
        if (!c1554470qRe.LIZIZ(awemeRawAd) || (((c1555810qTo = this.e) != null && (awemeRawAd2 = c1555810qTo.LJ) != null && awemeRawAd2.getProfileWithWebview() == 0) || ((i = c1555760qTj.LIZLLL) != 7 && i != 8 && i != 55))) {
            return false;
        }
        return true;
    }

    @Subscribe
    public final void onEvent(C813820VpR c813820VpR) {
        CommonBizWebView commonBizWebView;
        SSWebView webView;
        if (c813820VpR != null && c813820VpR.LIZ != 0 && (commonBizWebView = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f)) != null && (webView = commonBizWebView.getWebView()) != null && webView.hashCode() == c813820VpR.LIZ) {
            LIZIZ();
            InterfaceC1555870qTu interfaceC1555870qTu = this.f;
            if (interfaceC1555870qTu != null) {
                interfaceC1555870qTu.LIZIZ();
            }
        }
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.pop30.adp14", "com_ss_android_ugc_aweme_commercialize_views_popupwebpage_AdPopUpWebPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setStatusBarColor(int i) {
        Integer numValueOf;
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        Activity activity = (Activity) context;
        Window window = activity.getWindow();
        if (window != null) {
            numValueOf = Integer.valueOf(window.getStatusBarColor());
        } else {
            numValueOf = null;
        }
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), numValueOf, Integer.valueOf(i));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS191S0100000_3(activity, 41));
        valueAnimatorOfObject.setDuration(100L).setStartDelay(0L);
        valueAnimatorOfObject.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0qTi] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0qTg] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0qTY] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0qTh] */
    public C1555720qTf(final FragmentActivity context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.d = true;
        this.i = "";
        this.l = CollectionsKt__CollectionsKt.emptyList();
        this.f3426m = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 368));
        this.n = new InterfaceC1556390qUk() { // from class: X.0qTY
            public int LIZ;

            @Override // X.InterfaceC1556390qUk
            public final void LIZIZ() {
                if (this.LIZ == 4) {
                    return;
                }
                LIZLLL(4);
                this.LIZIZ.LJIIIIZZ();
                InterfaceC1555700qTd mBehaviorCallback = this.LIZIZ.getMBehaviorCallback();
                if (mBehaviorCallback != null) {
                    mBehaviorCallback.LIZIZ();
                }
            }

            @Override // X.InterfaceC1556390qUk
            public final void LIZJ() {
                if (this.LIZ == 3) {
                    return;
                }
                LIZLLL(3);
                InterfaceC1555700qTd mBehaviorCallback = this.LIZIZ.getMBehaviorCallback();
                if (mBehaviorCallback != null) {
                    mBehaviorCallback.LIZJ();
                }
                this.LIZIZ.LIZ(R.id.ua__res_0x7f0a858d).setVisibility(0);
                this.LIZIZ.LJIIIZ();
            }

            @Override // X.InterfaceC1556390qUk
            public final void LJ() {
                Activity activity;
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                if (AdPopUpWebBottomSheetContainer.e) {
                    Context context2 = context;
                    View viewFindFocus = null;
                    if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                        viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
                    }
                    C1321650kO8.LIZ(context2, viewFindFocus);
                }
            }

            @Override // X.InterfaceC1556390qUk
            public final void onHidden() throws JSONException {
                Activity activity;
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                AdBulletRootContainer adBulletRootContainer;
                InterfaceC1555690qTc interfaceC1555690qTc;
                if (this.LIZ == 5) {
                    return;
                }
                Iterator<T> it = this.LIZIZ.l.iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJ();
                }
                LIZLLL(5);
                C1555660qTZ bulletLoadListener = this.LIZIZ.getBulletLoadListener();
                bulletLoadListener.d = true;
                if (!bulletLoadListener.b && (interfaceC1555690qTc = bulletLoadListener.e) != null) {
                    System.currentTimeMillis();
                    interfaceC1555690qTc.LIZ();
                }
                InterfaceC1555710qTe interfaceC1555710qTe = this.LIZIZ.b;
                if (interfaceC1555710qTe != null) {
                    interfaceC1555710qTe.enable(false);
                }
                this.LIZIZ.LIZ(R.id.ua__res_0x7f0a858d).setVisibility(8);
                C1549300qJJ rootContainer = null;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ.LIZ(R.id.ua__res_0x7f0a858d), null);
                this.LIZIZ.LIZ(R.id.ua__res_0x7f0a858d).setClickable(false);
                CommonBizWebView commonBizWebView = (CommonBizWebView) this.LIZIZ.LIZ(R.id.ua__res_0x7f0a858f);
                if (commonBizWebView != null) {
                    rootContainer = commonBizWebView.getRootContainer();
                }
                if ((rootContainer instanceof AdBulletRootContainer) && (adBulletRootContainer = (AdBulletRootContainer) rootContainer) != null) {
                    adBulletRootContainer.LJIJ("frag_hide");
                    AdWebStatBusiness adWebStatBusiness = (AdWebStatBusiness) adBulletRootContainer.b.get(AdWebStatBusiness.class);
                    if (adWebStatBusiness != null) {
                        adWebStatBusiness.LJIJI(true);
                    }
                    AdLynxStatBusiness adLynxStatBusiness = (AdLynxStatBusiness) adBulletRootContainer.b.get(AdLynxStatBusiness.class);
                    if (adLynxStatBusiness != null) {
                        adLynxStatBusiness.LJIILJJIL(true);
                    }
                    PlayableBusiness playableBusiness = (PlayableBusiness) adBulletRootContainer.b.get(PlayableBusiness.class);
                    if (playableBusiness != null) {
                        playableBusiness.LIZIZ = true;
                        playableBusiness.LJIIIZ(true, false);
                    }
                    Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
                    PreRenderWebViewBusiness preRenderWebViewBusinessLIZ = C1549140qJ3.LIZ(adBulletRootContainer.b);
                    if (preRenderWebViewBusinessLIZ != null) {
                        preRenderWebViewBusinessLIZ.LJIIIZ();
                    }
                    WebView webView = adBulletRootContainer.b.getWebView();
                    if (webView != null) {
                        webView.onPause();
                    }
                    C0W9Z c0w9z = adBulletRootContainer.f8779Y;
                    if (c0w9z != null) {
                        c0w9z.LIZ();
                    }
                    InterfaceC1550590qLO interfaceC1550590qLO = adBulletRootContainer.L0;
                    if (interfaceC1550590qLO != null) {
                        interfaceC1550590qLO.reset();
                    }
                }
                InterfaceC1555700qTd mBehaviorCallback = this.LIZIZ.getMBehaviorCallback();
                if (mBehaviorCallback != null) {
                    mBehaviorCallback.onHidden();
                }
                C1555720qTf c1555720qTf = this.LIZIZ;
                c1555720qTf.c = false;
                c1555720qTf.getBulletLoadListener().f = true;
                Context context2 = context;
                View viewFindFocus = null;
                if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                    viewFindFocus = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus();
                }
                C1321650kO8.LIZ(context2, viewFindFocus);
                this.LIZIZ.LJIIIIZZ();
            }

            public final void LIZLLL(int i) {
                AdBulletRootContainer adBulletRootContainer;
                this.LIZ = i;
                CommonBizWebView commonBizWebView = (CommonBizWebView) this.LIZIZ.LIZ(R.id.ua__res_0x7f0a858f);
                C1549300qJJ rootContainer = null;
                if (commonBizWebView != null) {
                    rootContainer = commonBizWebView.getRootContainer();
                }
                if ((rootContainer instanceof AdBulletRootContainer) && (adBulletRootContainer = (AdBulletRootContainer) rootContainer) != null) {
                    adBulletRootContainer.f8778X = i;
                }
            }

            @Override // X.InterfaceC1556390qUk
            public final void LIZ(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                if (Float.isNaN(f)) {
                    this.LIZIZ.LIZ(R.id.ua__res_0x7f0a858d).setAlpha(1.0f);
                } else if (f < 0.0f) {
                    this.LIZIZ.LIZ(R.id.ua__res_0x7f0a858d).setAlpha(1.0f - Math.abs(f));
                }
                this.LIZIZ.LIZ(R.id.ua7).setBackgroundColor(0);
            }
        };
        this.o = new InterfaceC1555690qTc() { // from class: X.0qTh
            @Override // X.InterfaceC1555690qTc
            public final void LIZ() {
            }

            @Override // X.InterfaceC1555690qTc
            public final void onLoadStart() {
                this.LIZ.LIZ(R.id.ua_).setVisibility(8);
            }

            @Override // X.InterfaceC1555690qTc
            public final void onLoadFail() {
                AwemeRawAd awemeRawAd;
                this.LIZ.LIZ(R.id.ua_).setVisibility(0);
                C1555810qTo params = this.LIZ.getParams();
                if (params != null && (awemeRawAd = params.LJ) != null) {
                    AdPopUpWebPageCore.Companion.LIZLLL(awemeRawAd, "othershow_fail");
                }
                Iterator<T> it = this.LIZ.l.iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJFF();
                }
            }

            @Override // X.InterfaceC1555690qTc
            public final void onLoadFinish() {
                Activity activity;
                SSWebView webView;
                Context context2 = context;
                if (context2 instanceof Activity) {
                    activity = (Activity) context2;
                } else {
                    activity = null;
                }
                if (activity != null && activity.isFinishing()) {
                    return;
                }
                this.LIZ.getClass();
                CommonBizWebView commonBizWebView = (CommonBizWebView) this.LIZ.LIZ(R.id.ua__res_0x7f0a858f);
                if (commonBizWebView != null && (webView = commonBizWebView.getWebView()) != null) {
                    C1555720qTf c1555720qTf = this.LIZ;
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView)) {
                        ((ImageView) c1555720qTf.getTitleBar().LIZ(R.id.ua9)).setVisibility(0);
                        C1555890qTw.LIZ = true;
                    } else {
                        c1555720qTf.getTitleBar().LIZIZ();
                    }
                }
            }

            @Override // X.InterfaceC1555690qTc
            public final void onLoadSuccess() {
                SSWebView webView;
                CommonBizWebView commonBizWebView = (CommonBizWebView) this.LIZ.LIZ(R.id.ua__res_0x7f0a858f);
                if (commonBizWebView != null) {
                    commonBizWebView.setOutTouchDelegate(this.LIZ.p);
                }
                CommonBizWebView commonBizWebView2 = (CommonBizWebView) this.LIZ.LIZ(R.id.ua__res_0x7f0a858f);
                if (commonBizWebView2 != null && (webView = commonBizWebView2.getWebView()) != null) {
                    ((AdPopUpWebBottomSheetContainer) this.LIZ.LIZ(R.id.ua7)).setWebViewForDragBehavior(webView);
                }
                Iterator<T> it = this.LIZ.l.iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJII();
                }
            }
        };
        this.p = new ATListenerS637S0100000_31(this, 3);
        this.q = new C08NV() { // from class: X.0qTi
            @Override // X.C08NV
            public final void LIZJ() {
            }

            @Override // X.C08NV
            public final void LIZ() {
                C1549300qJJ rootContainer;
                CommonBizWebView commonBizWebView = (CommonBizWebView) this.LIZ.LIZ(R.id.ua__res_0x7f0a858f);
                if (commonBizWebView != null && (rootContainer = commonBizWebView.getRootContainer()) != null && rootContainer.LJIILL()) {
                    return;
                }
                this.LIZ.getClass();
                this.LIZ.LIZIZ();
                InterfaceC1555870qTu titleBarCallback = this.LIZ.getTitleBarCallback();
                if (titleBarCallback != null) {
                    titleBarCallback.LIZIZ();
                }
            }

            @Override // X.C08NV
            public final void LIZIZ() {
                SSWebView webView;
                CommonBizWebView commonBizWebView = (CommonBizWebView) this.LIZ.LIZ(R.id.ua__res_0x7f0a858f);
                if (commonBizWebView != null && (webView = commonBizWebView.getWebView()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(webView)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(webView);
                }
                InterfaceC1555870qTu titleBarCallback = this.LIZ.getTitleBarCallback();
                if (titleBarCallback != null) {
                    titleBarCallback.LIZ();
                }
            }

            @Override // X.C08NV
            public final void LIZLLL() {
                Activity activity;
                CommonBizWebView commonBizWebView;
                C1549300qJJ rootContainer;
                IBulletBusiness iBulletBusiness;
                AdExtraParamsBundle extraParams;
                String str;
                Context context2 = context;
                AwemeRawAd awemeRawAd = null;
                if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (commonBizWebView = (CommonBizWebView) this.LIZ.LIZ(R.id.ua__res_0x7f0a858f)) != null && (rootContainer = commonBizWebView.getRootContainer()) != null && (iBulletBusiness = rootContainer.b) != null && (extraParams = iBulletBusiness.getExtraParams()) != null) {
                    String strLIZJ = extraParams.LIZJ();
                    CommonBizWebView commonBizWebView2 = (CommonBizWebView) this.LIZ.LIZ(R.id.ua__res_0x7f0a858f);
                    if (commonBizWebView2 != null && commonBizWebView2.getRootContainer() != null) {
                        C1555720qTf c1555720qTf = this.LIZ;
                        C1555780qTl actionMode = c1555720qTf.getActionMode();
                        C1555810qTo params = c1555720qTf.getParams();
                        if (params != null) {
                            awemeRawAd = params.LJ;
                        }
                        if (actionMode.LIZIZ(awemeRawAd)) {
                            str = "homepage_landing_ad";
                        } else {
                            str = "";
                        }
                        C1033090csi.LIZ.LIZ().LJIILLIIL(activity, strLIZJ, str);
                    }
                    InterfaceC1555870qTu titleBarCallback = this.LIZ.getTitleBarCallback();
                    if (titleBarCallback != null) {
                        titleBarCallback.onReport();
                    }
                }
            }
        };
        this.r = new IBulletLifeCycle.Base() { // from class: X.0qTg
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                Iterator<T> it = this.a.l.iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJFF();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                View viewRealView;
                LynxView lynxView;
                AwemeRawAd awemeRawAd;
                Intrinsics.checkNotNullParameter(uri, "uri");
                AwemeRawAd awemeRawAd2 = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                } else {
                    viewRealView = null;
                }
                if ((viewRealView instanceof LynxView) && (lynxView = (LynxView) viewRealView) != null) {
                    C1555720qTf c1555720qTf = this.a;
                    lynxView.updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("seven_split", 1)));
                    C1555810qTo params = c1555720qTf.getParams();
                    if (params != null && (awemeRawAd = params.LJ) != null && awemeRawAd.getNeedPreinit()) {
                        C1555810qTo params2 = c1555720qTf.getParams();
                        if (params2 != null) {
                            awemeRawAd2 = params2.LJ;
                        }
                        lynxView.updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("preinitData", AnonymousClass1996.LIZ(awemeRawAd2))));
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                View viewRealView;
                Intrinsics.checkNotNullParameter(uri, "uri");
                if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null && viewRealView.getClass().isAssignableFrom(this.a.getLynxClazz())) {
                    final View viewRealView2 = iKitViewService.realView();
                    Intrinsics.checkNotNull(viewRealView2, "null cannot be cast to non-null type android.view.View");
                    final View viewLIZJ = this.a.LIZJ(viewRealView2);
                    if (viewLIZJ != null && viewLIZJ.getClass().isAssignableFrom(this.a.getAndroidScrollViewClazz())) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.a.getSetOnScrollListenerMethod(), viewLIZJ, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(viewRealView2.getClass().getClassLoader(), new Class[]{this.a.getOnScrollListenerClazz()}, new InvocationHandler(viewLIZJ) { // from class: X.0qTn
                            public final View a;

                            {
                                Intrinsics.checkNotNullParameter(viewLIZJ, "view");
                                this.a = viewLIZJ;
                            }

                            @Override // java.lang.reflect.InvocationHandler
                            public final Object invoke(Object obj, Method method, Object[] objArr) {
                                String name;
                                if (method != null) {
                                    name = method.getName();
                                } else {
                                    name = null;
                                }
                                boolean z = false;
                                if (StringsKt__StringsJVMKt.equals$default(name, "onScrollChanged", false, 2, null)) {
                                    boolean z2 = AdPopUpWebBottomSheetContainer.e;
                                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this.a) <= 0) {
                                        z = true;
                                    }
                                    AdPopUpWebBottomSheetContainer.e = z;
                                }
                                return null;
                            }
                        })});
                        Intrinsics.checkNotNull(viewLIZJ, "null cannot be cast to non-null type android.widget.ScrollView");
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLIZJ, new ATListenerS637S0100000_31(this.a, 2));
                        final C1555720qTf c1555720qTf = this.a;
                        ((AndroidScrollView) viewLIZJ).setOnScrollListener(new AndroidScrollView.OnScrollListener() { // from class: X.0qTb
                            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                            public final void onFling(int i) {
                            }

                            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                            public final void onScrollStart() {
                            }

                            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                            public final void onScrollStateChanged(int i) {
                            }

                            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                            public final void onScrollStop() {
                            }

                            @Override // com.lynx.tasm.behavior.ui.scroll.AndroidScrollView.OnScrollListener
                            public final void onScrollChanged(int i, int i2, int i3, int i4) {
                                List<? extends BaseProfilePageDelegate> list = c1555720qTf.l;
                                View view = viewRealView2;
                                for (BaseProfilePageDelegate baseProfilePageDelegate : list) {
                                    view.getScaleX();
                                    view.getScaleY();
                                    baseProfilePageDelegate.LJIIL(i2, i4);
                                }
                            }
                        });
                    }
                }
                Iterator<T> it = this.a.l.iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJII();
                }
            }
        };
        this.s = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(302));
        this.f3427t = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(301));
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(303));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 369));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 371));
    }

    public final void LJ(String str) {
        Bundle bundle;
        AwemeRawAd awemeRawAd;
        AdWebStatBusiness adWebStatBusiness;
        C1549300qJJ rootContainer;
        IBulletBusiness iBulletBusiness;
        BulletDownloadBusinessNew bulletDownloadBusinessNew;
        CommonBizWebView commonBizWebView;
        SSWebView webView;
        C1555810qTo c1555810qTo;
        C1549300qJJ rootContainer2 = null;
        if (str == null && ((c1555810qTo = this.e) == null || (str = c1555810qTo.LIZ) == null)) {
            return;
        }
        getTitleBar().LIZIZ();
        C1555810qTo c1555810qTo2 = this.e;
        if (c1555810qTo2 != null && (bundle = c1555810qTo2.LIZLLL) != null) {
            Aweme aweme = new Aweme();
            C1555810qTo c1555810qTo3 = this.e;
            if (c1555810qTo3 != null) {
                awemeRawAd = c1555810qTo3.LJ;
            } else {
                awemeRawAd = null;
            }
            AwemeRawAdExtensions.LJIJI(aweme, awemeRawAd);
            C1034100cuL.LIZ = aweme;
            int i = getActionMode().LJIIIIZZ;
            if (i == 7 || i == 8 || i == 55) {
                bundle.putString("enter_from", "profile_page");
            }
            C1552850qP2 c1552850qP2 = new C1552850qP2(str, bundle, FeedAdLynxOptScene.AD_POPUP_WEB_PAGE);
            c1552850qP2.LIZ();
            Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
            BulletCardView bulletCardView = (BulletCardView) LIZ(R.id.ua__res_0x7f0a858f);
            if (bulletCardView != null) {
                IBulletContainer.DefaultImpls.loadUri$default(bulletCardView, BulletUriBuilder.LIZIZ(str, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), bundleLIZIZ, null, 4, null);
            }
            CommonBizWebView commonBizWebView2 = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
            if (commonBizWebView2 != null && (rootContainer = commonBizWebView2.getRootContainer()) != null && (iBulletBusiness = rootContainer.b) != null && (bulletDownloadBusinessNew = (BulletDownloadBusinessNew) iBulletBusiness.get(BulletDownloadBusinessNew.class)) != null && (commonBizWebView = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f)) != null && commonBizWebView.getWebView() != null) {
                CommonBizWebView commonBizWebView3 = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
                if (commonBizWebView3 != null) {
                    webView = commonBizWebView3.getWebView();
                } else {
                    webView = null;
                }
                bulletDownloadBusinessNew.LJ(webView);
            }
            CommonBizWebView commonBizWebView4 = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
            if (commonBizWebView4 != null) {
                rootContainer2 = commonBizWebView4.getRootContainer();
            }
            if ((rootContainer2 instanceof AdBulletRootContainer) && rootContainer2 != null && (adWebStatBusiness = (AdWebStatBusiness) rootContainer2.b.get(AdWebStatBusiness.class)) != null) {
                adWebStatBusiness.LJIIJ();
            }
            InterfaceC1555700qTd interfaceC1555700qTd = this.g;
            if (interfaceC1555700qTd != null) {
                interfaceC1555700qTd.LIZ("h5");
            }
        }
    }

    public final void LJI(C1555760qTj openParams) {
        String str;
        Bundle bundle;
        Bundle bundle2;
        AwemeRawAd awemeRawAd;
        NativeSiteConfig nativeSiteConfig;
        String lynxScheme;
        C1549300qJJ rootContainer;
        IBulletBusiness iBulletBusiness;
        BulletDownloadBusinessNew bulletDownloadBusinessNew;
        SSWebView webView;
        String strLJIILJJIL;
        Activity activity;
        C1555810qTo c1555810qTo;
        Bundle bundle3;
        Intrinsics.checkNotNullParameter(openParams, "openParams");
        String str2 = openParams.LJ;
        AwemeRawAd awemeRawAd2 = null;
        if (str2 == null) {
            C1555810qTo c1555810qTo2 = this.e;
            if (c1555810qTo2 != null) {
                str2 = c1555810qTo2.LIZ;
            } else {
                return;
            }
        }
        if (str2 != null && str2.length() != 0) {
            this.j = openParams;
            AdPopUpWebBottomSheetContainer adPopUpWebBottomSheetContainer = (AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7);
            adPopUpWebBottomSheetContainer.getActionMode().LIZ(openParams.LIZJ);
            adPopUpWebBottomSheetContainer.a.setPeekHeight(adPopUpWebBottomSheetContainer.getActionMode().LIZLLL);
            int i = openParams.LIZJ;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    } else {
                        ((AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7)).LIZ();
                    }
                } else {
                    ((AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7)).a.setState(3);
                }
            } else {
                ((AdPopUpWebBottomSheetContainer) LIZ(R.id.ua7)).LIZ();
            }
            LIZ(R.id.ua__res_0x7f0a858d).setVisibility(0);
            InterfaceC1555710qTe interfaceC1555710qTe = this.b;
            if (interfaceC1555710qTe != null) {
                interfaceC1555710qTe.enable(true);
            }
            AdPopUpWebTitleBar titleBar = getTitleBar();
            String string = openParams.LJFF;
            TextView textView = (TextView) titleBar.LIZ(R.id.ube);
            if (string == null && (string = titleBar.c) == null) {
                string = titleBar.getContext().getString(R.string.__res_0x7f118579);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            textView.setText(string);
            getTitleBar().setIsFloatTitleBar(openParams.LJIIIIZZ);
            if (openParams.LJIIIIZZ) {
                LIZLLL();
            } else {
                LJII();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.ua__res_0x7f0a858d), new ACListenerS40S0100000_2(this, 1697));
            C1555890qTw.LIZIZ = openParams.LJI;
            this.c = true;
            String str3 = "";
            if (LJFF(openParams)) {
                str = "lynx";
            } else {
                str = "";
            }
            this.i = str;
            InterfaceC1555700qTd interfaceC1555700qTd = this.g;
            if (interfaceC1555700qTd != null) {
                interfaceC1555700qTd.onShow();
            }
            Context context = getContext();
            if ((context instanceof Activity) && (activity = (Activity) context) != null && (c1555810qTo = this.e) != null && (bundle3 = c1555810qTo.LIZLLL) != null) {
                List<BaseProfilePageDelegate> listLIZJ = AdContainerServiceProvider.LIZ().LJIJ().LIZJ(new C1569680qqB(activity, bundle3, new ALambdaS862S0100000_31(this, 370), null, null, null, true, null, null, null, 952));
                this.l = listLIZJ;
                for (BaseProfilePageDelegate baseProfilePageDelegate : listLIZJ) {
                    baseProfilePageDelegate.LJIILL((View) baseProfilePageDelegate.LIZIZ.getValue());
                    baseProfilePageDelegate.LJIILIIL();
                    baseProfilePageDelegate.LJIIIZ();
                }
            }
            if (LJFF(openParams)) {
                getTitleBar().LIZIZ();
                C1555810qTo c1555810qTo3 = this.e;
                if (c1555810qTo3 != null && (bundle = c1555810qTo3.LIZLLL) != null) {
                    Object objClone = bundle.clone();
                    if ((objClone instanceof Bundle) && (bundle2 = (Bundle) objClone) != null) {
                        IAdDataUtilsService iAdDataUtilsServiceLJJ = AdDataUtilsServiceImpl.LJJ();
                        C1555810qTo c1555810qTo4 = this.e;
                        if (c1555810qTo4 != null) {
                            awemeRawAd = c1555810qTo4.LJ;
                        } else {
                            awemeRawAd = null;
                        }
                        iAdDataUtilsServiceLJJ.LJII(getContext(), bundle2, awemeRawAd);
                        C1555810qTo c1555810qTo5 = this.e;
                        if (c1555810qTo5 != null) {
                            awemeRawAd2 = c1555810qTo5.LJ;
                        }
                        C1554470qRe c1554470qRe = C1554470qRe.LIZ;
                        if (c1554470qRe.LIZIZ(awemeRawAd2) && awemeRawAd2 != null && (nativeSiteConfig = awemeRawAd2.getNativeSiteConfig()) != null && (lynxScheme = nativeSiteConfig.getLynxScheme()) != null) {
                            Uri.Builder builderBuildUpon = Uri.parse(lynxScheme).buildUpon();
                            JsonObject jsonObjectLIZ = c1554470qRe.LIZ(awemeRawAd2);
                            jsonObjectLIZ.addProperty("hideNavBar", (Number) 1);
                            jsonObjectLIZ.addProperty("enableNestedScroll", (Number) 1);
                            String string2 = jsonObjectLIZ.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "let(...)");
                            Intrinsics.checkNotNull(builderBuildUpon);
                            C1554120qR5 c1554120qR5 = new C1554120qR5();
                            c1554120qR5.LIZIZ(awemeRawAd2, string2);
                            c1554470qRe.LIZLLL(builderBuildUpon, c1554120qR5);
                            builderBuildUpon.appendQueryParameter("ui_running_mode", "0");
                            String string3 = builderBuildUpon.toString();
                            if (string3 != null) {
                                C1552850qP2 c1552850qP2 = new C1552850qP2(string3, bundle2, FeedAdLynxOptScene.AD_POPUP_WEB_PAGE);
                                c1552850qP2.LIZ();
                                Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
                                BulletCardView bulletCardView = (BulletCardView) LIZ(R.id.ua__res_0x7f0a858f);
                                if (bundleLIZIZ.getBoolean("is_lynx_landing_page", false)) {
                                    ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
                                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                                    if (iAdLandPagePreloadServiceLJIILL != null && (strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("lynx_feed")) != null) {
                                        str3 = strLJIILJJIL;
                                    }
                                    GeckoConfig geckoConfig = resourceLoaderServiceWith.getResourceConfig().getGeckoConfig(str3);
                                    GeckoConfig geckoConfig2 = new GeckoConfig(str3, geckoConfig.getOfflineDir(), geckoConfig.getLoaderDepender(), true, false);
                                    geckoConfig2.setAccessKey(str3);
                                    geckoConfig2.setOfflineDir(geckoConfig.getOfflineDir());
                                    geckoConfig2.setLoaderDepender(geckoConfig.getLoaderDepender());
                                    geckoConfig2.setUseGeckoXV4(geckoConfig.getUseGeckoXV4());
                                    geckoConfig2.setServerMonitor(geckoConfig.getServerMonitor());
                                    geckoConfig2.setUpdateWhenInit(geckoConfig.getUpdateWhenInit());
                                    geckoConfig2.setAppLogMonitor(geckoConfig.getAppLogMonitor());
                                    geckoConfig2.setLocalInfo(geckoConfig.getLocalInfo());
                                    resourceLoaderServiceWith.registerGeckoConfig(str3, geckoConfig2);
                                    ContextProviderFactory providerFactory = bulletCardView.getProviderFactory();
                                    CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
                                    customLoaderConfig.setPriorityHigh(CollectionsKt__CollectionsKt.mutableListOf(C1529990poA.class));
                                    providerFactory.registerHolder(CustomLoaderConfig.class, customLoaderConfig);
                                }
                                BulletCardView bulletCardView2 = (BulletCardView) LIZ(R.id.ua__res_0x7f0a858f);
                                if (bulletCardView2 != null) {
                                    bulletCardView2.loadUri(BulletUriBuilder.LIZIZ(string3, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), bundleLIZIZ, this.r);
                                }
                                CommonBizWebView commonBizWebView = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
                                if (commonBizWebView != null && (rootContainer = commonBizWebView.getRootContainer()) != null && (iBulletBusiness = rootContainer.b) != null && (bulletDownloadBusinessNew = (BulletDownloadBusinessNew) iBulletBusiness.get(BulletDownloadBusinessNew.class)) != null) {
                                    CommonBizWebView commonBizWebView2 = (CommonBizWebView) LIZ(R.id.ua__res_0x7f0a858f);
                                    if (commonBizWebView2 != null) {
                                        webView = commonBizWebView2.getWebView();
                                    } else {
                                        webView = null;
                                    }
                                    bulletDownloadBusinessNew.LJ(webView);
                                }
                                InterfaceC1555700qTd interfaceC1555700qTd2 = this.g;
                                if (interfaceC1555700qTd2 != null) {
                                    interfaceC1555700qTd2.LIZ("lynx");
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            }
            LJ(openParams.LJ);
        }
    }
}
