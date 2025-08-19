package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS68S0100000_31;
import Y.ATListenerS637S0100000_31;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletRLContext;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.uitools.AdVisibleAreaChangeMonitor;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebView;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.service.AdViewPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdDataUtilsServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.commercialize.utils.IAdDataUtilsService;
import com.ss.android.ugc.aweme.commercialize.views.AdBottomSheetContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qU7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1556000qU7 extends FrameLayout implements InterfaceC1570390qrK {
    public static String x = "";
    public static final Map<String, WeakReference<Runnable>> y = new HashMap();
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public Bundle g;
    public final Lazy h;
    public boolean i;
    public BottomSheetBehavior<FrameLayout> j;
    public InterfaceC1556140qUL k;
    public C1556240qUV l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1556050qUC f3430m;
    public boolean n;
    public boolean o;
    public final C1555980qU5 p;
    public AdVisibleAreaChangeMonitor q;
    public InterfaceC1555710qTe r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3431t;
    public final C1552970qPE u;
    public final C1556060qUD v;
    public String w;

    @Override // X.InterfaceC1570390qrK
    public View getView() {
        return this;
    }

    public final boolean getAcceptChangeHeightJSB() {
        return this.n;
    }

    public final InterfaceC1556050qUC getCallback() {
        return this.f3430m;
    }

    public final boolean getLoadOnce() {
        return this.s;
    }

    public final InterfaceC1556140qUL getMVisibleChangeListener() {
        return this.k;
    }

    public final boolean getNeedToPauseVideo() {
        return this.o;
    }

    public final C1556240qUV getParams() {
        return this.l;
    }

    private final FrameLayout getMFlTitleBar() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    private final FrameLayout getMLightWebPage() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    private final DmtTextView getMRetryView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final boolean LIZJ() {
        return getMBottomSheet().isShowing();
    }

    @Override // X.InterfaceC1570390qrK
    public int getContainerHeight() {
        return getMBulletWebView().getHeight();
    }

    public final AdBottomSheetContainer getMBottomSheet() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AdBottomSheetContainer) value;
    }

    public final CommonBizWebView getMBulletWebView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommonBizWebView) value;
    }

    public final FrameLayout getMErrorView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    private final boolean getNeedPreload() {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        C1556240qUV c1556240qUV = this.l;
        if (c1556240qUV == null || (aweme = c1556240qUV.LIZJ) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isPreloadExtraWeb()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1570390qrK
    public String getResFrom() {
        BulletRLContext resourceContext;
        BulletContext bulletContext = getMBulletWebView().getBulletContext();
        if (bulletContext != null && (resourceContext = bulletContext.getResourceContext()) != null) {
            return resourceContext.LIZ;
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this.u);
        EventBusWrapper.unregister(this.v);
        AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = this.q;
        if (adVisibleAreaChangeMonitor != null) {
            adVisibleAreaChangeMonitor.LIZ();
        }
        this.q = null;
        InterfaceC1555710qTe interfaceC1555710qTe = this.r;
        if (interfaceC1555710qTe != null) {
            interfaceC1555710qTe.enable(false);
        }
        this.r = null;
        this.p.LIZJ(true);
        getMBulletWebView().release();
        C1545000qCN.LIZ(getMBulletWebView().getWebView());
    }

    public final void LIZIZ() {
        View webView;
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (this.f3431t) {
            this.f3431t = false;
            Context context = getContext();
            if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || (webView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus()) == null) {
                webView = getMBulletWebView().getWebView();
            }
            C1321650kO8.LIZ(getContext(), webView);
            return;
        }
        Drawable background = getMBottomSheet().getBackground();
        if (background != null) {
            background.setAlpha(0);
        }
        AdBottomSheetContainer mBottomSheet = getMBottomSheet();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = mBottomSheet.b;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setHideable(true);
        }
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior2 = mBottomSheet.b;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.setState(5);
        }
    }

    public final void LIZLLL() {
        String str;
        String str2;
        C1556240qUV c1556240qUV;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load url=");
        C1556240qUV c1556240qUV2 = this.l;
        String str3 = null;
        if (c1556240qUV2 != null) {
            str = c1556240qUV2.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        C1556240qUV c1556240qUV3 = this.l;
        if (c1556240qUV3 != null && (str2 = c1556240qUV3.LIZ) != null && str2.length() > 0) {
            if ((getContext() instanceof Activity) && (c1556240qUV = this.l) != null && c1556240qUV.LIZIZ != null) {
                CommonBizWebView mBulletWebView = getMBulletWebView();
                String bulletBid = BulletService.createIBulletServicebyMonsterPlugin(false).getBulletBid();
                C1555980qU5 c1555980qU5 = this.p;
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
                C1556240qUV c1556240qUV4 = this.l;
                Intrinsics.checkNotNull(c1556240qUV4);
                LifecycleOwner lifecycleOwner = c1556240qUV4.LIZIZ;
                Intrinsics.checkNotNull(lifecycleOwner);
                mBulletWebView.LJIJJ(bulletBid, c1555980qU5, c1541590q6s, lifecycleOwner);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("source", "light_landing_page");
            linkedHashMap2.put("preload", Integer.valueOf(getNeedPreload() ? 1 : 0));
            linkedHashMap.put("X-Extra-Data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap2)));
            C1556240qUV c1556240qUV5 = this.l;
            if (c1556240qUV5 != null) {
                str3 = c1556240qUV5.LIZ;
            }
            C1552850qP2 c1552850qP2 = new C1552850qP2(str3, this.g, FeedAdLynxOptScene.AD_ANCHOR);
            c1552850qP2.LIZ();
            Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
            CommonBizWebView mBulletWebView2 = getMBulletWebView();
            C1556240qUV c1556240qUV6 = this.l;
            Intrinsics.checkNotNull(c1556240qUV6);
            mBulletWebView2.LJIIL(BulletUriBuilder.LIZIZ(c1556240qUV6.LIZ, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), linkedHashMap, bundleLIZIZ, new C1313500kAz() { // from class: X.0qUS
                @Override // X.C1313500kAz, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                    View viewRealView;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onKitViewCreate(uri, iKitViewService);
                    if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
                        final C1556000qU7 c1556000qU7 = this.a;
                        viewRealView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0qUR
                            @Override // android.view.View.OnScrollChangeListener
                            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                                boolean z;
                                C1556000qU7 c1556000qU72 = c1556000qU7;
                                if (i2 <= 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1556000qU72.i = z;
                                c1556000qU72.getMBottomSheet().setHideable(c1556000qU7.i);
                            }
                        });
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        String str;
        Map<String, String> mapEmptyMap;
        String str2;
        C1556240qUV c1556240qUV;
        Aweme aweme;
        Activity activity;
        Map<String, String> map;
        super.onAttachedToWindow();
        EventBusWrapper.register(this.u);
        EventBusWrapper.register(this.v);
        C1556240qUV c1556240qUV2 = this.l;
        String str3 = null;
        if (c1556240qUV2 != null && (map = c1556240qUV2.LIZLLL) != null) {
            str = map.get("background_video_playing");
        } else {
            str = null;
        }
        this.o = Intrinsics.areEqual(str, "0");
        AdBottomSheetContainer mBottomSheet = getMBottomSheet();
        FrameLayout mLightWebPage = getMLightWebPage();
        C1556240qUV c1556240qUV3 = this.l;
        if (c1556240qUV3 == null || (mapEmptyMap = c1556240qUV3.LIZLLL) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        this.j = mBottomSheet.LIZ(mLightWebPage, mapEmptyMap);
        getMBottomSheet().setCallback(new InterfaceC1556380qUj() { // from class: X.0qU8
            public boolean LIZ;

            @Override // X.InterfaceC1556380qUj
            public final void LIZIZ() throws JSONException {
                LIZ();
                InterfaceC1556050qUC callback = this.LIZIZ.getCallback();
                if (callback != null) {
                    callback.LIZIZ();
                }
            }

            @Override // X.InterfaceC1556380qUj
            public final void LIZJ() throws JSONException {
                LIZ();
                InterfaceC1556050qUC callback = this.LIZIZ.getCallback();
                if (callback != null) {
                    callback.LIZJ();
                }
            }

            @Override // X.InterfaceC1556380qUj
            public final void LJ() {
                View webView;
                Activity activity2;
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                if (this.LIZIZ.getMBottomSheet().getHideable()) {
                    C1556000qU7 c1556000qU7 = this.LIZIZ;
                    if (c1556000qU7.f3431t) {
                        c1556000qU7.f3431t = false;
                        Context context = c1556000qU7.getContext();
                        if (!(context instanceof Activity) || (activity2 = (Activity) context) == null || (window = activity2.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || (webView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus()) == null) {
                            webView = this.LIZIZ.getMBulletWebView().getWebView();
                        }
                        C1321650kO8.LIZ(this.LIZIZ.getContext(), webView);
                    }
                }
                this.LIZIZ.setAcceptChangeHeightJSB(false);
                this.LIZIZ.getMBottomSheet().getBackground().setAlpha(0);
            }

            @Override // X.InterfaceC1556380qUj
            public final void onHidden() {
                IBulletBusiness iBulletBusiness;
                InterfaceC1556050qUC callback;
                if (!this.LIZ) {
                    return;
                }
                if (this.LIZIZ.getNeedToPauseVideo() && (callback = this.LIZIZ.getCallback()) != null) {
                    callback.LJ();
                }
                this.LIZIZ.getMBottomSheet().setClickable(false);
                this.LIZIZ.setAcceptChangeHeightJSB(true);
                this.LIZ = false;
                Drawable background = this.LIZIZ.getMBottomSheet().getBackground();
                if (background != null) {
                    background.setAlpha(0);
                }
                this.LIZIZ.getContext();
                AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = this.LIZIZ.q;
                if (adVisibleAreaChangeMonitor != null) {
                    adVisibleAreaChangeMonitor.LIZ();
                }
                C1549300qJJ rootContainer = this.LIZIZ.getMBulletWebView().getRootContainer();
                if (rootContainer != null && (iBulletBusiness = rootContainer.b) != null) {
                    Map<Integer, String> map2 = PreRenderWebViewBusiness.LIZLLL;
                    PreRenderWebViewBusiness preRenderWebViewBusinessLIZ = C1549140qJ3.LIZ(iBulletBusiness);
                    if (preRenderWebViewBusinessLIZ != null) {
                        preRenderWebViewBusinessLIZ.LJIIIZ();
                    }
                }
                this.LIZIZ.getClass();
                InterfaceC1556050qUC callback2 = this.LIZIZ.getCallback();
                if (callback2 != null) {
                    callback2.onHidden();
                }
                InterfaceC1555710qTe interfaceC1555710qTe = this.LIZIZ.r;
                if (interfaceC1555710qTe != null) {
                    interfaceC1555710qTe.enable(false);
                }
            }

            public final void LIZ() throws JSONException {
                IBulletBusiness iBulletBusiness;
                InterfaceC1556050qUC callback;
                this.LIZIZ.getMBottomSheet().setHideable(this.LIZIZ.i);
                if (this.LIZ) {
                    return;
                }
                if (this.LIZIZ.getNeedToPauseVideo() && (callback = this.LIZIZ.getCallback()) != null) {
                    callback.LIZLLL();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZIZ.getMBottomSheet(), new ACListenerS40S0100000_2(this.LIZIZ, 1700));
                this.LIZIZ.setAcceptChangeHeightJSB(true);
                this.LIZ = true;
                C1556000qU7 c1556000qU7 = this.LIZIZ;
                System.currentTimeMillis();
                c1556000qU7.getClass();
                this.LIZIZ.getContext();
                AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = this.LIZIZ.q;
                if (adVisibleAreaChangeMonitor != null) {
                    adVisibleAreaChangeMonitor.LIZIZ();
                }
                SSWebView webView = this.LIZIZ.getMBulletWebView().getWebView();
                if (webView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, "javascript:window.dialogPopUp()");
                }
                C1549300qJJ rootContainer = this.LIZIZ.getMBulletWebView().getRootContainer();
                if (rootContainer != null && (iBulletBusiness = rootContainer.b) != null) {
                    C1556000qU7 c1556000qU72 = this.LIZIZ;
                    Map<Integer, String> map2 = PreRenderWebViewBusiness.LIZLLL;
                    PreRenderWebViewBusiness preRenderWebViewBusinessLIZ = C1549140qJ3.LIZ(iBulletBusiness);
                    if (preRenderWebViewBusinessLIZ != null) {
                        preRenderWebViewBusinessLIZ.LJIIJ(c1556000qU72.w);
                    }
                }
                InterfaceC1555710qTe interfaceC1555710qTe = this.LIZIZ.r;
                if (interfaceC1555710qTe != null) {
                    interfaceC1555710qTe.enable(true);
                }
            }

            @Override // X.InterfaceC1556380qUj
            public final void LIZLLL(float f) {
                this.LIZIZ.setAcceptChangeHeightJSB(false);
                InterfaceC1556140qUL mVisibleChangeListener = this.LIZIZ.getMVisibleChangeListener();
                if (mVisibleChangeListener != null) {
                    mVisibleChangeListener.LIZ(this.LIZIZ.getContainerHeight() * f);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMLightWebPage(), new ACListenerS40S0100000_2(this, 1701));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMFlTitleBar(), new ACListenerS40S0100000_2(this, 1702));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getMFlTitleBar(), new ATListenerS637S0100000_31(this, 4));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMRetryView(), new ACListenerS68S0100000_31(this, 13));
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = new AdVisibleAreaChangeMonitor(activity);
            adVisibleAreaChangeMonitor.LJFF = new InterfaceC1556570qV2() { // from class: X.0qPH
                @Override // X.InterfaceC1556570qV2
                public final void LIZ(int i, int i2, int i3) {
                    boolean z;
                    final String str4;
                    C1556000qU7 c1556000qU7 = this.LIZ;
                    if (i2 < i) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1556000qU7.f3431t = z;
                    if (z) {
                        str4 = "keyboardDidShow";
                    } else {
                        str4 = "keyboardDidHide";
                    }
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("height", Integer.valueOf(UnitUtils.px2dp(i3 - i2)));
                    this.LIZ.getMBulletWebView().onEvent(new IEvent() { // from class: X.01eF
                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return str4;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            Map<String, Integer> map2 = linkedHashMap;
                            Intrinsics.checkNotNull(map2, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                            return new JSONObject(map2);
                        }
                    });
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send event ");
                    sb.append(str4);
                    sb.append(' ');
                    sb.append(linkedHashMap);
                    StringBuilderCache.release(sb);
                }
            };
            this.q = adVisibleAreaChangeMonitor;
            this.r = C196Y.LIZIZ.LJIILLIIL(activity, new InterfaceC714370RtQ() { // from class: X.0kse
                @Override // X.InterfaceC714370RtQ
                public final boolean onKeyDown(int i, KeyEvent keyEvent) {
                    boolean z;
                    String string;
                    if (i == 4 && this.a.LIZJ()) {
                        this.a.getClass();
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
                        strArr[0] = String.valueOf(i);
                        if (keyEvent != null) {
                            string = keyEvent.toString();
                        } else {
                            string = null;
                        }
                        strArr[1] = string;
                        c0xnk.LJIILIIL("onKeyDown", false, strArr);
                    }
                    return zBooleanValue;
                }
            });
        }
        C1556240qUV c1556240qUV4 = this.l;
        if (c1556240qUV4 != null && (str2 = c1556240qUV4.LIZ) != null && str2.length() > 0 && (getContext() instanceof Activity) && (c1556240qUV = this.l) != null && c1556240qUV.LIZIZ != null) {
            IAdDataUtilsService iAdDataUtilsServiceLJJ = AdDataUtilsServiceImpl.LJJ();
            C1556190qUQ c1556190qUQ = new C1556190qUQ();
            C1556240qUV c1556240qUV5 = this.l;
            if (c1556240qUV5 != null) {
                aweme = c1556240qUV5.LIZJ;
            } else {
                aweme = null;
            }
            c1556190qUQ.LIZIZ(aweme);
            Bundle bundleLJIJ = iAdDataUtilsServiceLJJ.LJIJ((C1556550qV0) c1556190qUQ.LIZ);
            if (bundleLJIJ != null) {
                C1556240qUV c1556240qUV6 = this.l;
                if (c1556240qUV6 != null) {
                    str3 = c1556240qUV6.LIZ;
                }
                bundleLJIJ.putString("url", str3);
                bundleLJIJ.putInt("preload_web_status", 7);
            }
            this.g = bundleLJIJ;
        }
        if (getNeedPreload() && !this.s) {
            LIZLLL();
            this.s = true;
        }
    }

    public final void setAcceptChangeHeightJSB(boolean z) {
        this.n = z;
    }

    public final void setCallback(InterfaceC1556050qUC interfaceC1556050qUC) {
        this.f3430m = interfaceC1556050qUC;
    }

    public final void setLoadOnce(boolean z) {
        this.s = z;
    }

    public final void setMVisibleChangeListener(InterfaceC1556140qUL interfaceC1556140qUL) {
        this.k = interfaceC1556140qUL;
    }

    public final void setNeedToPauseVideo(boolean z) {
        this.o = z;
    }

    public final void setParams(C1556240qUV c1556240qUV) {
        this.l = c1556240qUV;
    }

    public final void LIZ(IBulletLifeCycle iBulletLifeCycle) {
        getMBulletWebView().addLifeCycleListener(iBulletLifeCycle);
    }

    @Override // X.InterfaceC1570390qrK
    public void setSheetBackgrundColor(int i) {
        getMBottomSheet().setBackgroundColor(i);
    }

    @Override // X.InterfaceC1570390qrK
    public void setVisibleChangeListener(InterfaceC1556140qUL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k = listener;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AnchorLightWebPageView", "com_ss_android_ugc_aweme_commercialize_views_AnchorLightWebPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJ(String str) {
        boolean z;
        InterfaceC1556050qUC interfaceC1556050qUC;
        if (getMBottomSheet().c != 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            getMBottomSheet().LIZIZ();
        } else {
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = getMBottomSheet().b;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setState(3);
            }
            getMBottomSheet().setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060599));
        }
        if (!getNeedPreload() && !this.s) {
            LIZLLL();
            this.s = true;
        }
        this.w = str;
        Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
        if (Intrinsics.areEqual(C1549140qJ3.LIZIZ(3), str) && (interfaceC1556050qUC = this.f3430m) != null) {
            interfaceC1556050qUC.LIZ();
        }
        getMBulletWebView().setWebOverScrollByListener(new SSWebView.WebOverScrollByListener() { // from class: X.0qUE
            @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebOverScrollByListener
            public final void overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z2) {
                boolean z3 = true;
                if (i6 > 0) {
                    AdBottomSheetContainer mBottomSheet = this.LIZ.getMBottomSheet();
                    if (i2 > 0 || i4 > 0) {
                        z3 = false;
                    }
                    mBottomSheet.setTouchable(z3);
                    return;
                }
                if (i6 != 0 || i4 != 0) {
                    return;
                }
                AdBottomSheetContainer mBottomSheet2 = this.LIZ.getMBottomSheet();
                if (i2 >= 0) {
                    z3 = false;
                }
                mBottomSheet2.setTouchable(z3);
            }
        });
        getMBulletWebView().setOutTouchDelegate(new ATListenerS637S0100000_31(this, 0));
    }

    @Override // X.InterfaceC1570390qrK
    public void setTitleBarVisible(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        if (z) {
            UIUtils.setViewVisibility(getMFlTitleBar(), 0);
            CommonBizWebView mBulletWebView = getMBulletWebView();
            mBulletWebView.getView();
            ViewGroup.LayoutParams layoutParams = mBulletWebView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = UnitUtils.dp2px(28.0d);
                return;
            }
            return;
        }
        UIUtils.setViewVisibility(getMFlTitleBar(), 8);
        CommonBizWebView mBulletWebView2 = getMBulletWebView();
        mBulletWebView2.getView();
        ViewGroup.LayoutParams layoutParams2 = mBulletWebView2.getLayoutParams();
        if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
            return;
        }
        marginLayoutParams.topMargin = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0qPE] */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0qUD] */
    public C1556000qU7(Context context) {
        View viewInflate;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            viewInflate = AdViewPreloadServiceImpl.LJ().LIZLLL((Activity) context, R.layout.__res_0x7f0d1d96, "FeedAd_AnchorLightWebPageView", this, true, 0);
        } else {
            viewInflate = View.inflate(context, R.layout.__res_0x7f0d1d96, this);
        }
        if (viewInflate == null) {
            viewInflate = View.inflate(context, R.layout.__res_0x7f0d1d96, this);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        }
        this.a = viewInflate;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 362));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 366));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 363));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 364));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 367));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 365));
        this.i = true;
        this.n = true;
        C1555980qU5 c1555980qU5 = new C1555980qU5();
        c1555980qU5.f = new InterfaceC1556120qUJ() { // from class: X.0qU6
            @Override // X.InterfaceC1556120qUJ
            public final void onLoadFail() {
                this.LIZ.getMErrorView().setVisibility(0);
                LIZJ(null, "preload_fail");
            }

            @Override // X.InterfaceC1556120qUJ
            public final void onLoadStart() {
                this.LIZ.getMErrorView().setVisibility(8);
                LIZJ(null, "preload_start");
            }

            @Override // X.InterfaceC1556120qUJ
            public final void LIZ(long j) {
                LIZJ(Long.valueOf(j), "preload_success");
            }

            @Override // X.InterfaceC1556120qUJ
            public final void LIZIZ(long j) {
                LIZJ(Long.valueOf(j), "preload_break");
            }

            public final void LIZJ(Long l, String str) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("light_page", 1);
                if (l != null) {
                    linkedHashMap.put("duration", l);
                }
            }
        };
        this.p = c1555980qU5;
        this.u = new Object() { // from class: X.0qPE
            @Subscribe
            public final void onEvent(C1504660p9J c1504660p9J) throws JSONException {
                C1549300qJJ rootContainer;
                IBulletBusiness iBulletBusiness;
                if (c1504660p9J != null && (rootContainer = this.LIZ.getMBulletWebView().getRootContainer()) != null && (iBulletBusiness = rootContainer.b) != null) {
                    Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
                    PreRenderWebViewBusiness preRenderWebViewBusinessLIZ = C1549140qJ3.LIZ(iBulletBusiness);
                    if (preRenderWebViewBusinessLIZ != null) {
                        preRenderWebViewBusinessLIZ.LJIIJJI(c1504660p9J);
                    }
                }
            }
        };
        this.v = new Object() { // from class: X.0qUD
            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEvent(C1556180qUP c1556180qUP) {
                if (c1556180qUP != null && this.LIZ.LIZJ()) {
                    this.LIZ.LIZIZ();
                }
            }
        };
    }
}
