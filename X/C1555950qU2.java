package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.container.IBulletActivityWrapper;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.AbsBulletContainerActivity;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.uitools.AdVisibleAreaChangeMonitor;
import com.ss.android.ugc.aweme.bullet.business.PreRenderWebViewBusiness;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.bullet.module.base.CommonBizWebView;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.commercialize.views.AdBottomSheetContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qU2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555950qU2 extends FrameLayout implements InterfaceC1556470qUs {
    public static boolean C;
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public Bundle g;
    public final Lazy h;
    public final Lazy i;
    public final WeakReference<BaseBulletActivityDelegate> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1556020qU9 f3428m;
    public InterfaceC1556170qUO n;
    public int o;
    public Function1<? super Float, Unit> p;
    public boolean q;
    public final C1555980qU5 r;
    public AdVisibleAreaChangeMonitor s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1555710qTe f3429t;
    public String u;
    public boolean v;
    public boolean w;
    public final C1552980qPF x;
    public String y;
    public final GestureDetector z;
    public static String A = "";
    public static final Map<String, WeakReference<Runnable>> B = new HashMap();
    public static final HashMap<C964250b5g, WeakReference<FrameLayout>> D = new HashMap<>();

    public final void setLoadFail(boolean z) {
    }

    public final InterfaceC1556170qUO getCallback() {
        return this.n;
    }

    public final C1556020qU9 getParams() {
        return this.f3428m;
    }

    public final boolean getShouldSendCloseLog() {
        return this.q;
    }

    public final int getTitleBarState() {
        return this.o;
    }

    private final ImageView getCloseButton() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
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

    public final boolean getNeedPreload() {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        C1556020qU9 c1556020qU9 = this.f3428m;
        if (c1556020qU9 == null || (aweme = c1556020qU9.LIZJ) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isPreloadExtraWeb()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBusWrapper.unregister(this.x);
        AdVisibleAreaChangeMonitor adVisibleAreaChangeMonitor = this.s;
        if (adVisibleAreaChangeMonitor != null) {
            adVisibleAreaChangeMonitor.LIZ();
        }
        this.s = null;
        InterfaceC1555710qTe interfaceC1555710qTe = this.f3429t;
        if (interfaceC1555710qTe != null) {
            interfaceC1555710qTe.enable(false);
        }
        this.f3429t = null;
        this.r.LIZJ(true);
        getMBulletWebView().release();
        if (!C) {
            C1545000qCN.LIZ(getMBulletWebView().getWebView());
        }
    }

    public final void LIZ() {
        View webView;
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (this.w) {
            this.w = false;
            Context context = getContext();
            if (!(context instanceof Activity) || (activity = (Activity) context) == null || (window = activity.getWindow()) == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null || (webView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.findFocus()) == null) {
                webView = getMBulletWebView().getWebView();
            }
            C1321650kO8.LIZ(getContext(), webView);
            return;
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

    public final void LJ() throws NumberFormatException {
        String str;
        String str2;
        int i;
        String str3;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        AbsBulletContainerActivity absBulletContainerActivity;
        IBulletActivityWrapper activityWrapper;
        AwemeRawAd awemeRawAdLIZIZ2;
        Aweme aweme2;
        C1556020qU9 c1556020qU9;
        if (this.v) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load url=");
        C1556020qU9 c1556020qU92 = this.f3428m;
        if (c1556020qU92 != null) {
            str = c1556020qU92.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        C1556020qU9 c1556020qU93 = this.f3428m;
        if (c1556020qU93 != null) {
            str2 = c1556020qU93.LIZ;
        } else {
            str2 = null;
        }
        if (str2 != null && str2.length() > 0) {
            Uri uri = Uri.parse(str2);
            if (!uri.isOpaque()) {
                try {
                    String queryParameter = uri.getQueryParameter("close_button_style");
                    if (queryParameter == null) {
                        queryParameter = "0";
                    }
                    i = Integer.parseInt(queryParameter);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.adl11", "sclobut", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    i = 0;
                }
                if (i == 2) {
                    getMFlTitleBar().setVisibility(8);
                    getCloseButton().setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = getMBulletWebView().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    layoutParams2.setMargins(layoutParams2.leftMargin, 0, layoutParams2.rightMargin, layoutParams2.bottomMargin);
                    requestLayout();
                } else {
                    getMFlTitleBar().setVisibility(0);
                    getCloseButton().setVisibility(8);
                    ViewGroup.LayoutParams layoutParams3 = getMBulletWebView().getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                    FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                    layoutParams4.setMargins(layoutParams4.leftMargin, (int) UIUtils.dip2Px(getContext(), 28.0f), layoutParams4.rightMargin, layoutParams4.bottomMargin);
                    requestLayout();
                }
            }
            if ((getContext() instanceof Activity) && (c1556020qU9 = this.f3428m) != null && c1556020qU9.LIZIZ != null) {
                Bundle bundle = this.g;
                if (bundle != null) {
                    bundle.putInt("bundle_webview_background", 0);
                }
                CommonBizWebView mBulletWebView = getMBulletWebView();
                String bulletBid = BulletService.createIBulletServicebyMonsterPlugin(false).getBulletBid();
                C1555980qU5 c1555980qU5 = this.r;
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
                C1556020qU9 c1556020qU94 = this.f3428m;
                Intrinsics.checkNotNull(c1556020qU94);
                LifecycleOwner lifecycleOwner = c1556020qU94.LIZIZ;
                Intrinsics.checkNotNull(lifecycleOwner);
                mBulletWebView.LJIJJ(bulletBid, c1555980qU5, c1541590q6s, lifecycleOwner);
            }
            C1549300qJJ rootContainer = getMBulletWebView().getRootContainer();
            if (rootContainer != null) {
                ContextProviderFactory contextProviderFactory = rootContainer.a;
                C1556020qU9 c1556020qU95 = this.f3428m;
                if (c1556020qU95 != null && (aweme2 = c1556020qU95.LIZJ) != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                contextProviderFactory.registerWeakHolder(AwemeRawAd.class, awemeRawAdLIZIZ2);
            }
            BaseBulletActivityDelegate baseBulletActivityDelegate = this.j.get();
            if (baseBulletActivityDelegate != null) {
                Context context2 = getContext();
                if ((context2 instanceof AbsBulletContainerActivity) && (absBulletContainerActivity = (AbsBulletContainerActivity) context2) != null && (activityWrapper = absBulletContainerActivity.getActivityWrapper()) != null) {
                    activityWrapper.LJ(baseBulletActivityDelegate);
                    activityWrapper.LIZLLL(baseBulletActivityDelegate);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("source", "light_landing_page");
            linkedHashMap2.put("preload", Integer.valueOf(getNeedPreload() ? 1 : 0));
            linkedHashMap.put("X-Extra-Data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap2)));
            C1556020qU9 c1556020qU96 = this.f3428m;
            if (c1556020qU96 != null) {
                str3 = c1556020qU96.LIZ;
            } else {
                str3 = null;
            }
            C1552850qP2 c1552850qP2 = new C1552850qP2(str3, this.g, FeedAdLynxOptScene.AD_LIGHT_WEB_PAGE);
            c1552850qP2.LIZ();
            Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
            C1556020qU9 c1556020qU97 = this.f3428m;
            Intrinsics.checkNotNull(c1556020qU97);
            C1034100cuL.LIZ = c1556020qU97.LIZJ;
            CommonBizWebView mBulletWebView2 = getMBulletWebView();
            C1556020qU9 c1556020qU98 = this.f3428m;
            Intrinsics.checkNotNull(c1556020qU98);
            mBulletWebView2.LJIIL(BulletUriBuilder.LIZIZ(c1556020qU98.LIZ, CollectionsKt__CollectionsJVMKt.listOf("ad_commerce"), bundleLIZIZ, new C1526730piu(AppContextManager.INSTANCE.getApplicationContext())), linkedHashMap, bundleLIZIZ, new C1313500kAz() { // from class: X.0qUT
                @Override // X.C1313500kAz, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e2) {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e2, "e");
                    this.a.k = false;
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onRuntimeReady(Uri uri2, IKitViewService iKitViewService) {
                    View viewRealView;
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    if (iKitViewService != null && (viewRealView = iKitViewService.realView()) != null) {
                        final C1555950qU2 c1555950qU2 = this.a;
                        viewRealView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: X.0qUU
                            @Override // android.view.View.OnScrollChangeListener
                            public final void onScrollChange(View view, int i2, int i3, int i4, int i5) {
                                boolean z;
                                AdBottomSheetContainer mBottomSheet = c1555950qU2.getMBottomSheet();
                                if (i3 <= 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                mBottomSheet.setHideable(z);
                            }
                        });
                    }
                    this.a.k = true;
                }
            });
            C1556020qU9 c1556020qU99 = this.f3428m;
            if (c1556020qU99 == null || c1556020qU99.LJ) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("light_page", 1);
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                C1556020qU9 c1556020qU910 = this.f3428m;
                if (c1556020qU910 != null && (aweme = c1556020qU910.LIZJ) != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("ad_wap_stat", awemeRawAdLIZIZ, "preload_start", null);
                c19818112ZcLJ.LIZ(linkedHashMap3);
                c19818112ZcLJ.LJIIIZ();
            }
        }
        this.v = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1555950qU2.onAttachedToWindow():void");
    }

    public final void setCallback(InterfaceC1556170qUO interfaceC1556170qUO) {
        this.n = interfaceC1556170qUO;
    }

    public final void setParams(C1556020qU9 c1556020qU9) {
        this.f3428m = c1556020qU9;
    }

    public final void setShouldSendCloseLog(boolean z) {
        this.q = z;
    }

    public final void setTitleBarState(int i) {
        this.o = i;
    }

    @Override // X.InterfaceC1556470qUs
    public void setAdLightWebPageViewCallback(InterfaceC1556170qUO callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.n = callback;
    }

    @Override // X.InterfaceC1556470qUs
    public void setOnSlideListener(Function1<? super Float, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.p = listener;
    }

    public final void LIZLLL(int i) {
        int i2;
        if (i != 1) {
            if (i != 3) {
                if (i != 5) {
                    if (i == 7 && (i2 = this.o) != 7 && i2 != 5) {
                        this.o = 7;
                        return;
                    }
                    return;
                }
                this.o = 5;
                return;
            }
            this.o = 3;
            return;
        }
        this.o = 1;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.adl11", "com_ss_android_ugc_aweme_commercialize_views_AdLightWebPageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1556470qUs
    public final void show(String str) throws NumberFormatException {
        Aweme aweme;
        InterfaceC1556170qUO interfaceC1556170qUO;
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = getMBottomSheet().b;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(3);
        }
        IAdLandPageService.Companion.getClass();
        IAdLandPageService iAdLandPageServiceLIZ = C1550160qKh.LIZ();
        C1556020qU9 c1556020qU9 = this.f3428m;
        if (c1556020qU9 != null) {
            aweme = c1556020qU9.LIZJ;
        } else {
            aweme = null;
        }
        iAdLandPageServiceLIZ.sendLandPageBottomBarShowLog(aweme);
        if (!getNeedPreload()) {
            LJ();
        }
        this.y = str;
        Map<Integer, String> map = PreRenderWebViewBusiness.LIZLLL;
        if ((Intrinsics.areEqual(C1549140qJ3.LIZIZ(3), str) || Intrinsics.areEqual(C1549140qJ3.LIZIZ(26), str)) && (interfaceC1556170qUO = this.n) != null) {
            interfaceC1556170qUO.LIZ();
        }
        SSWebView webView = getMBulletWebView().getWebView();
        if (webView != null) {
            webView.setScrollY(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0qPF] */
    public C1555950qU2(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1d96, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 356));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 360));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 357));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 358));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 361));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 359));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 355));
        this.j = new WeakReference<>(new BaseBulletActivityDelegate() { // from class: X.0qP7
            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final void onDestroy(Activity activity) {
                AbsBulletContainerActivity absBulletContainerActivity;
                IBulletActivityWrapper activityWrapper;
                Intrinsics.checkNotNullParameter(activity, "activity");
                if ((activity instanceof AbsBulletContainerActivity) && (absBulletContainerActivity = (AbsBulletContainerActivity) activity) != null && (activityWrapper = absBulletContainerActivity.getActivityWrapper()) != null) {
                    activityWrapper.LJ(this);
                }
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public final boolean shouldInterceptBackPressedEvent(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.LIZJ()) {
                    C1555950qU2 c1555950qU2 = this.a;
                    c1555950qU2.u = "back";
                    c1555950qU2.LIZ();
                    return true;
                }
                super.shouldInterceptBackPressedEvent(activity);
                throw null;
            }
        });
        this.o = 5;
        this.q = true;
        C1555980qU5 c1555980qU5 = new C1555980qU5();
        c1555980qU5.f = new InterfaceC1556120qUJ() { // from class: X.0qU4
            @Override // X.InterfaceC1556120qUJ
            public final void onLoadStart() {
                this.LIZ.getMErrorView().setVisibility(8);
            }

            @Override // X.InterfaceC1556120qUJ
            public final void onLoadFail() {
                this.LIZ.getMErrorView().setVisibility(0);
                LIZJ(null, "preload_fail");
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
                AwemeRawAd awemeRawAdLIZIZ;
                Aweme aweme;
                C1556020qU9 c1556020qU9 = this.LIZ.f3428m;
                if (c1556020qU9 != null && !c1556020qU9.LJ) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("light_page", 1);
                if (l != null) {
                    linkedHashMap.put("duration", l);
                }
                IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                C1556020qU9 params = this.LIZ.getParams();
                if (params != null && (aweme = params.LIZJ) != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("ad_wap_stat", awemeRawAdLIZIZ, str, null);
                c19818112ZcLJ.LIZ(linkedHashMap);
                c19818112ZcLJ.LJIIIZ();
            }
        };
        this.r = c1555980qU5;
        this.x = new Object() { // from class: X.0qPF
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

            @Subscribe
            public final void onEvent(C296420Bcr event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (TextUtils.isEmpty(event.LIZ)) {
                    return;
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(LiveOuterService.LLLLLLIL().LLJL(context, event.LIZ));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.vie3.AdLightWebPageView$eventBusObj$1", "oe", "java/lang/Exception", ProfileManager.VERSION);
                    Logger.throwException(e);
                }
            }
        };
        this.z = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0qUA
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1555950qU2 c1555950qU2 = this.a;
                c1555950qU2.u = "button";
                c1555950qU2.LIZ();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.getMBottomSheet().setHideable(true);
                return false;
            }
        });
    }

    public static void LIZIZ(IESJsBridge iESJsBridge, String str, boolean z, Map map) throws JSONException {
        map.put("code", Integer.valueOf(z ? 1 : 0));
        if (iESJsBridge != null) {
            iESJsBridge.invokeJsCallback(str, new JSONObject(map));
        }
    }
}
