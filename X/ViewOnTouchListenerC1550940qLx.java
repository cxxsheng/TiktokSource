package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.PermissionRequest;
import android.webkit.WebView;
import android.widget.TextView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IOverScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitViewService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0qLx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class ViewOnTouchListenerC1550940qLx extends BulletWebChromeClient implements View.OnTouchListener, IWebScrollListener, InterfaceC1509500pH7, IOverScrollListener, C19HH {
    public final Context a;
    public final Bundle b;
    public final boolean c;
    public final IBridgeMethodProvider d;
    public final String e;
    public View.OnTouchListener f;
    public InterfaceC1551010qM4 g;
    public boolean h;
    public boolean i;
    public IRifleContainerViewHandler j;
    public InterfaceC1551000qM3 k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f3423m;
    public final Lazy n;
    public ViewGroup o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public ContextProviderFactory f3424t;
    public Function0<Unit> u;

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener
    public final void onScrollChanged(int i, int i2, int i3, int i4, int i5, int i6) {
    }

    @Override // X.C19HH
    public final ViewGroup LJI() {
        return (ViewGroup) this.n.getValue();
    }

    @Override // X.C19HH
    public final void onHide() {
        IContextProvider provider;
        C1545590qDK c1545590qDK;
        ContextProviderFactory contextProviderFactory = this.f3424t;
        if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(C1545590qDK.class)) != null && (c1545590qDK = (C1545590qDK) provider.provideInstance()) != null) {
            c1545590qDK.LIZ("on_hide");
        }
    }

    @Override // X.C19HH
    public final void onShow() {
        IContextProvider provider;
        C1545590qDK c1545590qDK;
        ContextProviderFactory contextProviderFactory = this.f3424t;
        if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(C1545590qDK.class)) != null && (c1545590qDK = (C1545590qDK) provider.provideInstance()) != null) {
            c1545590qDK.LIZ("on_show");
        }
    }

    @Override // X.C19HH
    public final IRifleContainerViewHandler load() {
        String string;
        String strRelease;
        Object objLoad;
        int i;
        int iLIZ;
        IRifleContainerViewHandler iRifleContainerViewHandler = this.j;
        if (iRifleContainerViewHandler != null) {
            return iRifleContainerViewHandler;
        }
        Context context = this.a;
        Bundle bundle = this.b;
        IRifleContainerViewHandler iRifleContainerViewHandler2 = null;
        C1554480qRf c1554480qRf = new C1554480qRf(new C1554000qQt(null, null, bundle.getString("lynx_url")), (String) null, (String) null);
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if ((iAdContainerServiceLIZIZ == null || (string = iAdContainerServiceLIZIZ.LJIIIZ(context, bundle, c1554480qRf)) == null) && (string = this.b.getString("url")) == null) {
            return this.j;
        }
        if (!this.b.getBoolean("force_use_web_url", false)) {
            String string2 = this.b.getString(this.e);
            if (TextUtils.isEmpty(string2)) {
                strRelease = null;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string2);
                sb.append("&is_muted=1");
                strRelease = StringBuilderCache.release(sb);
                if (strRelease != null) {
                    string = strRelease;
                }
            }
        } else {
            strRelease = null;
        }
        if (this.b.getBoolean("hide_nav_bar")) {
            ((View) this.r.getValue()).setVisibility(8);
        } else {
            ((View) this.r.getValue()).setVisibility(0);
            this.h = true;
            ((TextView) this.q.getValue()).setText(" ");
            String string3 = this.b.getString(MiPushMessage.KEY_TITLE);
            if ((string3 != null || (string3 = this.b.getString("bundle_web_title")) != null) && string3.length() > 0) {
                this.h = false;
                ((TextView) this.q.getValue()).setText(string3);
            }
        }
        ContainerViewStrategy containerViewStrategy = new ContainerViewStrategy() { // from class: X.0qLz
            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup.LayoutParams getLayoutParams() {
                return new ViewGroup.LayoutParams(-1, -1);
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
            public final ViewGroup getContainerView() {
                return (ViewGroup) this.LIZ.s.getValue();
            }
        };
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC1509500pH7.class, this);
        contextProviderFactory.registerHolder(InterfaceC1548620qID.class, new InterfaceC1548620qID() { // from class: X.0qM1
            @Override // X.InterfaceC1548620qID
            public final Bundle getParams() {
                return this.LIZ.b;
            }
        });
        this.f3424t = contextProviderFactory;
        RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(string, containerViewStrategy);
        rifleLoaderBuilderWith.params(this.b);
        rifleLoaderBuilderWith.LJJIIJZLJL = "lp_live";
        rifleLoaderBuilderWith.LJIILLIIL = this;
        rifleLoaderBuilderWith.LJIIZILJ = this;
        rifleLoaderBuilderWith.bridgeMethodProvider(new IBridgeMethodProvider() { // from class: X.0pH8
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.LIZ.d.createBridges(providerFactory));
                arrayList.add(new C1509490pH6(providerFactory));
                return arrayList;
            }
        });
        ContextProviderFactory contextProviderFactory2 = this.f3424t;
        if (contextProviderFactory2 == null) {
            rifleLoaderBuilderWith.getClass();
        } else {
            rifleLoaderBuilderWith.LJ = contextProviderFactory2;
        }
        rifleLoaderBuilderWith.LJI = this;
        rifleLoaderBuilderWith.LJIJI = this;
        rifleLoaderBuilderWith.lynxClientDelegate(new BaseLynxClientDelegate() { // from class: X.0qM0
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str) {
                int i2;
                ILynxKitViewService iLynxKitViewService;
                super.onPageStart(iKitViewService, str);
                ViewOnTouchListenerC1550940qLx viewOnTouchListenerC1550940qLx = this.a;
                int i3 = viewOnTouchListenerC1550940qLx.l;
                if (i3 > 0 && (i2 = viewOnTouchListenerC1550940qLx.f3423m) > 0 && iKitViewService != null && (iKitViewService instanceof ILynxKitViewService) && (iLynxKitViewService = (ILynxKitViewService) iKitViewService) != null) {
                    iLynxKitViewService.updateScreenMetrics(i3, i2);
                }
            }
        });
        rifleLoaderBuilderWith.LJIILL = new OnContainerCloseCallback() { // from class: X.0qM2
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
            public final void onClosed() {
                Function0<Unit> function0 = this.LIZIZ.u;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        };
        rifleLoaderBuilderWith.LJJ = new AbsDownloadStatusBarProvider() { // from class: X.0qLy
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
            public final String getClickTag() {
                return "";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
            public final ViewGroup getStatusBarContainer() {
                return this.LIZ.o;
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider
            public final TextView getStatusBarTextView() {
                return (TextView) this.LIZ.p.getValue();
            }
        };
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ != null) {
            iAdHybridServiceLIZ.LJI(rifleLoaderBuilderWith);
            objLoad = rifleLoaderBuilderWith.load();
        } else {
            objLoad = null;
        }
        if (objLoad instanceof IRifleContainerViewHandler) {
            iRifleContainerViewHandler2 = (IRifleContainerViewHandler) objLoad;
        }
        this.j = iRifleContainerViewHandler2;
        int iDip2Px = (int) UIUtils.dip2Px(this.a, 52.0f);
        if (this.c && !this.i) {
            iLIZ = (int) (C0BV7.LIZ(this.a) * 0.73f);
        } else {
            int iLIZ2 = C0BV7.LIZ(this.a);
            if (!this.c && ((View) this.r.getValue()).getVisibility() != 8) {
                i = iDip2Px;
            } else {
                i = 0;
            }
            iLIZ = iLIZ2 - i;
        }
        if (strRelease != null && !this.c) {
            Context context2 = this.a;
            WindowManager windowManager = (WindowManager) context2.getSystemService("window");
            if (windowManager != null) {
                Point point = new Point();
                windowManager.getDefaultDisplay().getSize(point);
                C0BV7.LIZ = point.x;
                C0BV7.LIZIZ = point.y;
            }
            if (C0BV7.LIZ == 0 || C0BV7.LIZIZ == 0) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                C0BV7.LIZ = displayMetrics.widthPixels;
                C0BV7.LIZIZ = displayMetrics.heightPixels;
            }
            iLIZ = C0BV7.LIZ - iDip2Px;
        }
        ((ViewGroup) this.s.getValue()).addView(new View(this.a), 0, new ViewGroup.LayoutParams(-1, iLIZ));
        return this.j;
    }

    @Override // X.C19HH
    public final void LIZIZ(C19HL c19hl) {
        this.g = c19hl;
    }

    @Override // X.C19HH
    public final void LJ(boolean z) {
        this.i = z;
    }

    @Override // X.C19HH
    public final void LJFF(ViewGroup viewGroup) {
        this.o = viewGroup;
    }

    @Override // X.C19HH
    public final void LIZJ(View.OnTouchListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f = listener;
    }

    @Override // X.C19HH
    public final void LIZLLL(InterfaceC1551000qM3 actionListener) {
        Intrinsics.checkNotNullParameter(actionListener, "actionListener");
        this.k = actionListener;
    }

    @Override // X.InterfaceC1509500pH7
    public final void LIZ(JSONObject jsParams) {
        Intrinsics.checkNotNullParameter(jsParams, "jsParams");
        InterfaceC1551000qM3 interfaceC1551000qM3 = this.k;
        if (interfaceC1551000qM3 != null) {
            interfaceC1551000qM3.onClickPlayable(jsParams);
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        Object[] objArr = {permissionRequest};
        if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
            extraInfo.setHashTokenValue(-600624061);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(102604, "com/ss/android/ugc/aweme/ad/container/live_ad/AdPreRenderRootView", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
        }
        Context context = this.a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1545830qDi.LIZ((Activity) context, permissionRequest);
    }

    @Override // X.C19HH
    public final void setSize(int i, int i2) {
        this.l = i;
        this.f3423m = i2;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.f;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        if (this.h && str != null) {
            ((TextView) this.q.getValue()).setText(str);
        }
    }

    public ViewOnTouchListenerC1550940qLx(Context context, Bundle params, boolean z, C1508580pFd bridgeMethodProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(bridgeMethodProvider, "bridgeMethodProvider");
        this.a = context;
        this.b = params;
        this.c = z;
        this.d = bridgeMethodProvider;
        this.e = "playableUrl";
        this.h = true;
        this.i = true;
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 272));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 271));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 274));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 273));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 275));
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IOverScrollListener
    public final void overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        InterfaceC1551010qM4 interfaceC1551010qM4 = this.g;
        if (interfaceC1551010qM4 != null) {
            interfaceC1551010qM4.LIZ(i2, i4, i6);
        }
    }
}
