package X;

import Y.ACListenerS37S0200000_24;
import Y.AObjectS13S0000000_3;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.PermissionRequest;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy;
import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate;
import com.bytedance.ies.android.rifle.loader.IRifleContainerFragmentHandler;
import com.bytedance.ies.android.rifle.loader.IRifleContainerHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.exp.AdProfilePageInitDelayOpt;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.container.business.AdLynxStatRifleBusiness;
import com.ss.android.ugc.aweme.ad.container.business.PreRenderRifleBusiness;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550290qKu implements InterfaceC1569490qps, InterfaceC1550770qLg {
    public long LIZ;
    public long LIZIZ;
    public RifleLoaderBuilder LJ;
    public IRifleContainerFragmentHandler LJFF;
    public boolean LJI;
    public boolean LJII;
    public Activity LJIIIIZZ;
    public Bundle LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public C1554480qRf LJIIL;
    public IKitViewService LJIILIIL;
    public AbsFragment LJIILJJIL;
    public Runnable LJIILL;
    public ContextProviderFactory LJIIZILJ;
    public int LIZJ = 1;
    public boolean LIZLLL = true;
    public final C1550180qKj LJIILLIIL = new C1550180qKj();
    public List<BaseProfilePageDelegate> LJIJ = new ArrayList();

    @Override // X.InterfaceC1550770qLg
    public final int LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1569490qps
    public final boolean isViewValid() {
        AbsFragment absFragment = this.LJIILJJIL;
        if (absFragment != null) {
            return absFragment.isViewValid();
        }
        return false;
    }

    @Override // X.InterfaceC1569490qps
    public final ViewGroup getRootView() {
        View view;
        AbsFragment absFragment = this.LJIILJJIL;
        if (absFragment != null) {
            view = absFragment.getView();
        } else {
            view = null;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) view;
    }

    public final IRifleContainerFragmentHandler LJII() {
        IRifleContainerHandler iRifleContainerHandlerLJIJJLI;
        IRifleContainerFragmentHandler iRifleContainerFragmentHandler = this.LJFF;
        if (iRifleContainerFragmentHandler != null) {
            return iRifleContainerFragmentHandler;
        }
        Activity activity = this.LJIIIIZZ;
        IRifleContainerFragmentHandler iRifleContainerFragmentHandler2 = null;
        if (activity != null) {
            C1550650qLU c1550650qLU = new C1550650qLU(activity);
            c1550650qLU.LIZJ = this.LJIIIZ;
            c1550650qLU.LJIIJ = this.LJ;
            c1550650qLU.LJ = this.LJIIL;
            IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
            if (iAdContainerServiceLIZIZ != null) {
                iRifleContainerHandlerLJIJJLI = iAdContainerServiceLIZIZ.LJIJJLI(c1550650qLU);
            } else {
                iRifleContainerHandlerLJIJJLI = null;
            }
            if (iRifleContainerHandlerLJIJJLI instanceof IRifleContainerFragmentHandler) {
                iRifleContainerFragmentHandler2 = (IRifleContainerFragmentHandler) iRifleContainerHandlerLJIJJLI;
            }
        }
        this.LJFF = iRifleContainerFragmentHandler2;
        return iRifleContainerFragmentHandler2;
    }

    public final void LJIIIIZZ() {
        IContextProvider provider;
        C1545590qDK c1545590qDK;
        PreRenderRifleBusiness preRenderRifleBusinessLIZ = C1549780qK5.LIZ(this.LJIILLIIL);
        if (preRenderRifleBusinessLIZ != null) {
            preRenderRifleBusinessLIZ.LIZIZ = 0;
            preRenderRifleBusinessLIZ.LIZ.onEvent("webViewDidHide", null);
        }
        ContextProviderFactory contextProviderFactory = this.LJIIZILJ;
        if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(C1545590qDK.class)) != null && (c1545590qDK = (C1545590qDK) provider.provideInstance()) != null) {
            c1545590qDK.LIZ("on_hide");
        }
        IKitViewService iKitViewService = this.LJIILLIIL.LJ;
        if (iKitViewService != null) {
            iKitViewService.onHide();
        }
        WebView webView = this.LJIILLIIL.LJFF;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // X.InterfaceC1569490qps
    public final ViewGroup LIZIZ() {
        ViewGroup rootView = getRootView();
        if (rootView == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v4__res_0x7f0a90bb);
        if (viewGroup != null) {
            return viewGroup;
        }
        Activity activity = this.LJIIIIZZ;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        FrameLayout frameLayout = new FrameLayout(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setId(R.id.v4__res_0x7f0a90bb);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.ad.container.profile.AdProfilePageFragment.getAppendedView()");
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v9u);
        if (viewGroup2 == null) {
            return null;
        }
        viewGroup2.addView(frameLayout, 1);
        return frameLayout;
    }

    public final void LJIIIZ() throws JSONException {
        IContextProvider provider;
        C1545590qDK c1545590qDK;
        PreRenderRifleBusiness preRenderRifleBusinessLIZ = C1549780qK5.LIZ(this.LJIILLIIL);
        if (preRenderRifleBusinessLIZ != null) {
            preRenderRifleBusinessLIZ.LIZIZ = 2;
            InterfaceC1549640qJr interfaceC1549640qJr = preRenderRifleBusinessLIZ.LIZ;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("clickFrom", (Object) null);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.bu.pre170", "os", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            interfaceC1549640qJr.onEvent("webViewDidShow", jSONObject);
            preRenderRifleBusinessLIZ.LIZJ = null;
        }
        ContextProviderFactory contextProviderFactory = this.LJIIZILJ;
        if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(C1545590qDK.class)) != null && (c1545590qDK = (C1545590qDK) provider.provideInstance()) != null) {
            c1545590qDK.LIZ("on_show");
        }
        IKitViewService iKitViewService = this.LJIILLIIL.LJ;
        if (iKitViewService != null) {
            iKitViewService.onShow();
        }
        WebView webView = this.LJIILLIIL.LJFF;
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override // X.InterfaceC1569490qps
    public final void onHide() {
        this.LJIIJJI = false;
        C787810Uoa.LIZ(hashCode());
        C787810Uoa.LJ(hashCode(), ConvertPageType.AD_PROFILE_PAGE);
        IRifleContainerFragmentHandler iRifleContainerFragmentHandlerLJII = LJII();
        if (iRifleContainerFragmentHandlerLJII != null) {
            iRifleContainerFragmentHandlerLJII.onHide();
        }
        LJIIIIZZ();
        AdLynxStatRifleBusiness adLynxStatRifleBusiness = (AdLynxStatRifleBusiness) this.LJIILLIIL.get(AdLynxStatRifleBusiness.class);
        if (adLynxStatRifleBusiness != null) {
            adLynxStatRifleBusiness.LJII(true);
        }
        Iterator<BaseProfilePageDelegate> it = this.LJIJ.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    @Override // X.InterfaceC1569490qps
    public final boolean LJI() {
        int i;
        IAdContainerService iAdContainerServiceLIZIZ;
        InterfaceC1553080qPP depend;
        IAdContainerService iAdContainerServiceLIZIZ2;
        InterfaceC1553080qPP depend2;
        AdConvertCommentModel adConvertCommentModel;
        InterfaceC1553080qPP depend3;
        Iterator it = ((ArrayList) this.LJIJ).iterator();
        while (it.hasNext()) {
            ((BaseProfilePageDelegate) it.next()).onBackEvent();
        }
        if (this.LJI) {
            this.LJI = false;
            IKitViewService iKitViewService = this.LJIILLIIL.LJ;
            if (iKitViewService != null) {
                iKitViewService.sendEvent("onCloseWebview", null);
            }
            return true;
        }
        Bundle bundle = this.LJIIIZ;
        long j = 0;
        if (bundle != null) {
            j = bundle.getLong("ad_id", 0L);
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(AwemeService.LJIJI().LJIIJJI(String.valueOf(j)));
        if (awemeRawAdLIZIZ != null && (adConvertCommentModel = awemeRawAdLIZIZ.getAdConvertCommentModel()) != null && adConvertCommentModel.getConvertFeedbackDetailModel() != null) {
            IAdContainerService iAdContainerServiceLIZIZ3 = AdContainerServiceProvider.LIZIZ();
            if (iAdContainerServiceLIZIZ3 == null || (depend3 = iAdContainerServiceLIZIZ3.getDepend()) == null || !depend3.LJIIIIZZ()) {
                return false;
            }
            Iterator it2 = ((ArrayList) this.LJIJ).iterator();
            while (it2.hasNext()) {
                if (((BaseProfilePageDelegate) it2.next()).LIZIZ()) {
                    return true;
                }
            }
            return false;
        }
        Bundle bundle2 = this.LJIIIZ;
        if (bundle2 != null) {
            i = bundle2.getInt("lp_dislike_seconds", 0);
        } else {
            i = 0;
        }
        int i2 = i * 1000;
        Bundle bundle3 = this.LJIIIZ;
        if (bundle3 == null || !bundle3.getBoolean("lp_dislike", false) || System.currentTimeMillis() - this.LIZ <= i2 || i2 <= 0 || this.LJII || (iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ()) == null || (depend = iAdContainerServiceLIZIZ.getDepend()) == null || !depend.LJIIIIZZ() || (iAdContainerServiceLIZIZ2 = AdContainerServiceProvider.LIZIZ()) == null || (depend2 = iAdContainerServiceLIZIZ2.getDepend()) == null) {
            return false;
        }
        return depend2.LIZIZ(this.LJIIIIZZ, String.valueOf(j), new Runnable() { // from class: X.0qLS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable = this.a.LJIILL;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }, "");
    }

    @Override // X.InterfaceC1569490qps
    public final void onShow() throws JSONException {
        String string;
        View view;
        AbsFragment absFragment;
        Lifecycle lifecycle;
        InterfaceC1553080qPP depend;
        this.LJIIJJI = true;
        C787810Uoa.LIZJ(hashCode(), ConvertPageType.AD_PROFILE_PAGE);
        C787810Uoa.LIZIZ(hashCode());
        AdLynxStatRifleBusiness adLynxStatRifleBusiness = (AdLynxStatRifleBusiness) this.LJIILLIIL.get(AdLynxStatRifleBusiness.class);
        if (adLynxStatRifleBusiness != null) {
            adLynxStatRifleBusiness.LJIIIIZZ();
        }
        IRifleContainerFragmentHandler iRifleContainerFragmentHandlerLJII = LJII();
        if (iRifleContainerFragmentHandlerLJII != null) {
            iRifleContainerFragmentHandlerLJII.onShow();
        }
        this.LIZ = System.currentTimeMillis();
        LJIIIZ();
        Bundle bundle = this.LJIIIZ;
        String string2 = null;
        if (bundle == null || (string = Long.valueOf(bundle.getLong("ad_id")).toString()) == null || string.length() == 0) {
            Bundle bundle2 = this.LJIIIZ;
            if (bundle2 != null) {
                string2 = bundle2.getString("aweme_creative_id");
            }
            string = string2;
        }
        AbsFragment absFragment2 = this.LJIILJJIL;
        if (absFragment2 != null && (view = absFragment2.getView()) != null && (absFragment = this.LJIILJJIL) != null && (lifecycle = absFragment.getLifecycle()) != null && string != null) {
            IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
            if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
                depend.LIZ(lifecycle, view, string);
            }
            Activity activity = this.LJIIIIZZ;
            if (!TiktokSkinHelper.isNightMode()) {
                StatusBarUtil.LJ(activity, true);
            }
        }
        Iterator<BaseProfilePageDelegate> it = this.LJIJ.iterator();
        while (it.hasNext()) {
            it.next().LJIILIIL();
        }
    }

    @Override // X.InterfaceC1569490qps
    public final void LJ(BaseProfilePageDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        ((ArrayList) this.LJIJ).add(delegate);
    }

    @Override // X.InterfaceC1569490qps
    public final void LJFF(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<T> it = this.LJIJ.iterator();
        while (it.hasNext()) {
            ((BaseProfilePageDelegate) it.next()).LJIILJJIL(user);
        }
    }

    @Override // X.InterfaceC1569490qps
    public final void LIZ(String str, String str2) {
        String string;
        C1550670qLW c1550670qLW;
        Bundle bundle = this.LJIIIZ;
        if (bundle != null) {
            bundle.remove("__x_session_id");
        }
        Bundle bundle2 = this.LJIIIZ;
        if (bundle2 != null) {
            string = bundle2.getString("qpon_landing_bg_url");
        } else {
            string = null;
        }
        ContextProviderFactory contextProviderFactory = this.LJIIZILJ;
        if (contextProviderFactory != null && (c1550670qLW = (C1550670qLW) contextProviderFactory.provideInstance(C1550670qLW.class)) != null) {
            c1550670qLW.LIZ = str2;
        }
        if (string != null) {
            str = string;
        }
        Iterator it = ((ArrayList) this.LJIJ).iterator();
        while (it.hasNext()) {
            ((BaseProfilePageDelegate) it.next()).LIZ();
        }
        if (str != null) {
            this.LIZLLL = true;
            IRifleContainerFragmentHandler iRifleContainerFragmentHandlerLJII = LJII();
            if (iRifleContainerFragmentHandlerLJII != null) {
                iRifleContainerFragmentHandlerLJII.loadNewUrl(str);
            }
        }
        Iterator it2 = ((ArrayList) this.LJIJ).iterator();
        while (it2.hasNext()) {
            ((BaseProfilePageDelegate) it2.next()).LJIIIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [X.0qL0] */
    @Override // X.InterfaceC1569490qps
    public final void LIZLLL(final FragmentActivity activity, String str, Bundle paramsBundle, C1554480qRf c1554480qRf, final boolean z, C1569500qpt c1569500qpt, final Runnable backDelegate, final Function1 function1, final AObjectS13S0000000_3 aObjectS13S0000000_3, C1569520qpv c1569520qpv, FragmentManager fragmentManager, C1569690qqC c1569690qqC) {
        String string;
        String string2;
        Object objLJIJJLI;
        String string3;
        RifleLoaderBuilder rifleLoaderBuilder;
        RifleLoaderBuilder rifleLoaderBuilder2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(paramsBundle, "paramsBundle");
        Intrinsics.checkNotNullParameter(backDelegate, "backDelegate");
        this.LJIILL = backDelegate;
        this.LJIIIZ = paramsBundle;
        this.LJIJ = C1569610qq4.LIZIZ(new C1569680qqB(activity, paramsBundle, new ALambdaS862S0100000_31(this, 276), c1569520qpv, backDelegate, new Runnable() { // from class: X.0qLM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable;
                if (!this.a.LJI() && (runnable = this.a.LJIILL) != null) {
                    runnable.run();
                }
            }
        }, false, fragmentManager, c1569690qqC, null, 576));
        this.LJIIL = c1554480qRf;
        Bundle bundle = this.LJIIIZ;
        IRifleContainerFragmentHandler iRifleContainerFragmentHandler = null;
        if (bundle != null) {
            string = bundle.getString("bundle_web_title");
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            Bundle bundle2 = this.LJIIIZ;
            if (bundle2 != null) {
                bundle2.putString(MiPushMessage.KEY_TITLE, string);
            }
            Bundle bundle3 = this.LJIIIZ;
            if (bundle3 != null) {
                bundle3.putBoolean("use_webview_title", false);
            }
        } else {
            Bundle bundle4 = this.LJIIIZ;
            if (bundle4 != null) {
                bundle4.putString(MiPushMessage.KEY_TITLE, " ");
            }
            Bundle bundle5 = this.LJIIIZ;
            if (bundle5 != null) {
                bundle5.putBoolean("use_webview_title", true);
            }
        }
        this.LJIIIIZZ = activity;
        this.LIZJ = 1;
        Bundle bundle6 = this.LJIIIZ;
        if (bundle6 == null || (string2 = bundle6.getString("qpon_landing_bg_url")) == null) {
            string2 = str;
        }
        this.LJIIJ = string2;
        C1550180qKj c1550180qKj = this.LJIILLIIL;
        c1550180qKj.getClass();
        c1550180qKj.LIZ = new WeakReference<>(activity);
        final ?? r7 = new C1541660q6z() { // from class: X.0qL0
            @Override // X.C1541660q6z
            public final void LIZLLL() {
                Iterator<T> it = this.LIZ.LJIJ.iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LIZLLL();
                }
            }

            @Override // X.C1541660q6z
            public final void LIZ() {
                IRifleContainerFragmentHandler iRifleContainerFragmentHandlerLJII = this.LIZ.LJII();
                if (iRifleContainerFragmentHandlerLJII != null) {
                    iRifleContainerFragmentHandlerLJII.reload();
                }
                Iterator it = ((ArrayList) this.LIZ.LJIJ).iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }

            @Override // X.C1541660q6z
            public final void LJ() {
                C1550290qKu c1550290qKu = this.LIZ;
                if (c1550290qKu.LJIIJJI) {
                    C787810Uoa.LIZ(c1550290qKu.hashCode());
                }
                Iterator<BaseProfilePageDelegate> it = this.LIZ.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJIIJ();
                }
                this.LIZ.LJIIIIZZ();
            }

            @Override // X.C1541660q6z
            public final void LJFF() throws JSONException {
                C1550290qKu c1550290qKu = this.LIZ;
                if (c1550290qKu.LJIIJJI) {
                    C787810Uoa.LIZIZ(c1550290qKu.hashCode());
                }
                Iterator<BaseProfilePageDelegate> it = this.LIZ.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJIIJJI();
                }
                this.LIZ.LJIIIZ();
            }

            @Override // X.C1541660q6z
            public final void LJI(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Iterator it = ((ArrayList) this.LIZ.LJIJ).iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJIILL(view);
                }
            }
        };
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC1549640qJr.class, this.LJIILLIIL);
        contextProviderFactory.registerHolder(InterfaceC1549620qJp.class, new InterfaceC1549620qJp() { // from class: X.0qLK
            @Override // X.InterfaceC1549620qJp
            public final int LIZ() {
                Bundle bundle7 = this.LIZ.LJIIIZ;
                if (bundle7 != null) {
                    return bundle7.getInt("is_common_entrance");
                }
                return 0;
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1509770pHY.class, new InterfaceC1509770pHY() { // from class: X.0qLY
            @Override // X.InterfaceC1509770pHY
            public final void LIZ(boolean z2) {
                C1550290qKu c1550290qKu = this.LIZ;
                c1550290qKu.LJI = true;
                c1550290qKu.LJII = z2;
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1514600pPL.class, new InterfaceC1514600pPL() { // from class: X.0qLb
            @Override // X.InterfaceC1514600pPL
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1514600pPL
            public final boolean LIZIZ() {
                return this.LIZ.LJI();
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1509550pHC.class, new InterfaceC1509550pHC() { // from class: X.0qK8
            @Override // X.InterfaceC1509550pHC
            public final void LIZ(BaseBridgeMethod.IReturn iReturn) throws JSONException {
                Intrinsics.checkNotNullParameter(iReturn, "iReturn");
                PreRenderRifleBusiness preRenderRifleBusinessLIZ = C1549780qK5.LIZ(this.LIZ.LJIILLIIL);
                if (preRenderRifleBusinessLIZ != null) {
                    preRenderRifleBusinessLIZ.LIZ(iReturn);
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("code", 1);
                    jSONObject.put("preloadType", 0);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.pr.AdProfilePageFragment$initContextProviderFactory$1$4", "pr", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                iReturn.onRawSuccess(jSONObject);
            }
        });
        contextProviderFactory.registerHolder(C1550670qLW.class, new C1550670qLW(0));
        this.LJIIZILJ = contextProviderFactory;
        Rifle.Companion companion = Rifle.Companion;
        String str2 = this.LJIIJ;
        if (str2 == null) {
            str2 = "";
        }
        RifleLoaderBuilder rifleLoaderBuilderWith = companion.with(str2, new ContainerFragmentStrategy() { // from class: X.0qL8
            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Activity getContext() {
                return activity;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final C1541660q6z getFragmentDelegate() {
                return r7;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final boolean needLoadAfterActivityCreated() {
                return z;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy, com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
            public final Context getContext() {
                return activity;
            }

            @Override // com.bytedance.ies.android.rifle.container.ContainerFragmentStrategy
            public final void replaceFragment(AbsFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Function1<AbsFragment, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(fragment);
                }
                this.LJIILJJIL = fragment;
            }
        });
        rifleLoaderBuilderWith.LJIL = c1569500qpt;
        rifleLoaderBuilderWith.params(this.LJIIIZ);
        rifleLoaderBuilderWith.LJJIIJZLJL = "fake_ad";
        rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0qKl
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onKitViewCreate(uri, iKitViewService);
                C1550290qKu c1550290qKu = this.a;
                c1550290qKu.LJIILIIL = iKitViewService;
                Iterator<T> it = c1550290qKu.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                e.getMessage();
                Iterator<BaseProfilePageDelegate> it = this.a.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJFF();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x008e A[LOOP:0: B:33:0x0088->B:35:0x008e, LOOP_END] */
            /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00b1 A[LOOP:1: B:42:0x00ab->B:44:0x00b1, LOOP_END] */
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onLoadUriSuccess(android.net.Uri r8, com.bytedance.ies.bullet.service.base.IKitViewService r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "uri"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    X.0qKu r2 = r7.a
                    long r0 = java.lang.System.currentTimeMillis()
                    r2.LIZ = r0
                    X.0qKu r0 = r7.a
                    java.lang.String r6 = r0.LJIIJ
                    r3 = 2
                    r4 = 0
                    if (r6 == 0) goto L9d
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L9d
                    X.0qKu r5 = r7.a
                    boolean r0 = r5.LIZLLL
                    if (r0 == 0) goto L9d
                    java.lang.String r2 = r8.toString()
                    java.lang.String r0 = "toString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    r1 = 0
                    boolean r0 = kotlin.text.StringsKt.contains$default(r2, r6, r1, r3, r4)
                    if (r0 == 0) goto L9d
                    if (r9 == 0) goto L9b
                    android.view.View r0 = r9.realView()
                L39:
                    boolean r0 = r0 instanceof android.webkit.WebView
                    if (r0 == 0) goto L9d
                    r5.LIZLLL = r1
                    android.view.View r1 = r9.realView()
                    boolean r0 = r1 instanceof android.webkit.WebView
                    if (r0 == 0) goto L4e
                    android.webkit.WebView r1 = (android.webkit.WebView) r1
                    if (r1 == 0) goto L4e
                    r1.clearHistory()
                L4e:
                    android.view.View r0 = r9.realView()
                L52:
                    boolean r0 = r0 instanceof android.webkit.WebView
                    if (r0 == 0) goto L98
                    X.0qKu r0 = r7.a
                    X.0qKj r2 = r0.LJIILLIIL
                    android.view.View r1 = r9.realView()
                    java.lang.String r0 = "null cannot be cast to non-null type android.webkit.WebView"
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                    android.webkit.WebView r1 = (android.webkit.WebView) r1
                    r2.LJFF = r1
                L67:
                    com.bytedance.ies.bullet.service.base.utils.KitType r4 = r9.getKitType()
                L6b:
                    com.bytedance.ies.bullet.service.base.utils.KitType r0 = com.bytedance.ies.bullet.service.base.utils.KitType.LYNX
                    if (r4 != r0) goto L73
                    X.0qKu r0 = r7.a
                    r0.LIZJ = r3
                L73:
                    boolean r0 = r2
                    if (r0 == 0) goto L7e
                    kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r3
                    if (r0 == 0) goto L7e
                    r0.invoke()
                L7e:
                    X.0qKu r0 = r7.a
                    java.util.List<com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate> r0 = r0.LJIJ
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    java.util.Iterator r1 = r0.iterator()
                L88:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto La1
                    java.lang.Object r0 = r1.next()
                    com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate r0 = (com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate) r0
                    r0.LJIIIIZZ(r9)
                    goto L88
                L98:
                    if (r9 == 0) goto L6b
                    goto L67
                L9b:
                    r0 = r4
                    goto L39
                L9d:
                    if (r9 != 0) goto L4e
                    r0 = r4
                    goto L52
                La1:
                    X.0qKu r0 = r7.a
                    java.util.List<com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate> r0 = r0.LJIJ
                    java.util.ArrayList r0 = (java.util.ArrayList) r0
                    java.util.Iterator r1 = r0.iterator()
                Lab:
                    boolean r0 = r1.hasNext()
                    if (r0 == 0) goto Lbb
                    java.lang.Object r0 = r1.next()
                    com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate r0 = (com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate) r0
                    r0.LJII()
                    goto Lab
                Lbb:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1550200qKl.onLoadUriSuccess(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService):void");
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                InterfaceC895170YxM contextProviderFactory2;
                ContextProviderFactory contextProviderFactory3;
                IBulletContainer iBulletContainer;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                C1550180qKj c1550180qKj2 = this.a.LJIILLIIL;
                c1550180qKj2.LJ = iKitViewService;
                c1550180qKj2.LIZ(schemaModelUnion);
                C1548480qHz c1548480qHz = null;
                if (iKitViewService != null) {
                    contextProviderFactory2 = iKitViewService.getContextProviderFactory();
                } else {
                    contextProviderFactory2 = null;
                }
                if ((contextProviderFactory2 instanceof ContextProviderFactory) && (contextProviderFactory3 = (ContextProviderFactory) contextProviderFactory2) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory3.provideInstance(IBulletContainer.class)) != null) {
                    c1548480qHz = (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
                }
                C1550290qKu c1550290qKu = this.a;
                c1550290qKu.LJIILLIIL.LIZLLL = c1548480qHz;
                Iterator<BaseProfilePageDelegate> it = c1550290qKu.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJI(schemaModelUnion);
                }
            }
        });
        rifleLoaderBuilderWith.lynxClientDelegate(new BaseLynxClientDelegate() { // from class: X.0qK7
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                AdLynxStatRifleBusiness adLynxStatRifleBusiness = (AdLynxStatRifleBusiness) this.a.LJIILLIIL.get(AdLynxStatRifleBusiness.class);
                if (adLynxStatRifleBusiness != null) {
                    adLynxStatRifleBusiness.LIZJ(iKitViewService);
                }
                Iterator<BaseProfilePageDelegate> it = this.a.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJII();
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstLoadPerfReady(IKitViewService iKitViewService, JSONObject jSONObject) {
                AdLynxStatRifleBusiness adLynxStatRifleBusiness = (AdLynxStatRifleBusiness) this.a.LJIILLIIL.get(AdLynxStatRifleBusiness.class);
                if (adLynxStatRifleBusiness != null) {
                    long jOptLong = -1;
                    if (jSONObject != null) {
                        jOptLong = jSONObject.optLong("first_page_layout", -1L);
                    }
                    adLynxStatRifleBusiness.LJ = jOptLong;
                    adLynxStatRifleBusiness.LIZJ = true;
                    adLynxStatRifleBusiness.LJIIIZ(iKitViewService);
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str3) {
                C1550290qKu c1550290qKu = this.a;
                c1550290qKu.LIZJ = 3;
                AdLynxStatRifleBusiness adLynxStatRifleBusiness = (AdLynxStatRifleBusiness) c1550290qKu.LJIILLIIL.get(AdLynxStatRifleBusiness.class);
                if (adLynxStatRifleBusiness != null) {
                    adLynxStatRifleBusiness.LIZIZ(str3);
                }
                Iterator<BaseProfilePageDelegate> it = this.a.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJFF();
                }
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.kit.BaseLynxClientDelegate, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onPageStart(IKitViewService iKitViewService, String str3) {
                AdLynxStatRifleBusiness adLynxStatRifleBusiness = (AdLynxStatRifleBusiness) this.a.LJIILLIIL.get(AdLynxStatRifleBusiness.class);
                if (adLynxStatRifleBusiness != null) {
                    adLynxStatRifleBusiness.LIZIZ = false;
                    adLynxStatRifleBusiness.LIZLLL = false;
                    ((ArrayList) adLynxStatRifleBusiness.LJFF).clear();
                    adLynxStatRifleBusiness.LIZJ = false;
                    adLynxStatRifleBusiness.LJI = false;
                    adLynxStatRifleBusiness.LJII = System.currentTimeMillis();
                }
            }
        });
        rifleLoaderBuilderWith.LJIILL = new OnContainerCloseCallback() { // from class: X.0qLP
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
            public final void onClosed() {
                if (!this.LIZIZ.LJI()) {
                    backDelegate.run();
                }
            }
        };
        rifleLoaderBuilderWith.LJIILLIIL = new IWebScrollListener() { // from class: X.0qKB
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IWebScrollListener
            public final void onScrollChanged(int i, int i2, int i3, int i4, int i5, int i6) throws JSONException {
                C1550290qKu c1550290qKu = this.a;
                c1550290qKu.getClass();
                if (System.currentTimeMillis() - c1550290qKu.LIZIZ > 1000) {
                    Rifle companion2 = Rifle.Companion.getInstance();
                    EventType eventType = EventType.BROADCAST;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("eventName", "scroll");
                    companion2.dispatchEvent(eventType, new C1543970qAi(jSONObject, true));
                    c1550290qKu.LIZIZ = System.currentTimeMillis();
                }
                Iterator<BaseProfilePageDelegate> it = this.a.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJIIL(i2, i4);
                }
            }
        };
        rifleLoaderBuilderWith.bridgeMethodProvider(new IBridgeMethodProvider() { // from class: X.0pHZ
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C1509750pHW(providerFactory));
                return arrayList;
            }
        });
        ContextProviderFactory contextProviderFactory2 = this.LJIIZILJ;
        if (contextProviderFactory2 == null) {
            rifleLoaderBuilderWith.getClass();
        } else {
            rifleLoaderBuilderWith.LJ = contextProviderFactory2;
        }
        rifleLoaderBuilderWith.LJI = new BulletWebChromeClient() { // from class: X.0pL4
            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final void onPermissionRequest(PermissionRequest permissionRequest) {
                Object[] objArr = {permissionRequest};
                if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
                    extraInfo.setHashTokenValue(-817182640);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102604, "com/ss/android/ugc/aweme/ad/container/profile/AdProfilePageFragment$initWebChromeClient$1", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                C1545830qDi.LIZ(activity, permissionRequest);
                Iterator<BaseProfilePageDelegate> it = this.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }
        };
        rifleLoaderBuilderWith.LJIIIIZZ = new BaseUriLoadDelegate() { // from class: X.0qKA
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onFallback(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                AdLynxStatRifleBusiness adLynxStatRifleBusiness = (AdLynxStatRifleBusiness) this.a.LJIILLIIL.get(AdLynxStatRifleBusiness.class);
                if (adLynxStatRifleBusiness != null) {
                    adLynxStatRifleBusiness.LIZ(e.getMessage());
                }
            }
        };
        IAdLandPageService.Companion.getClass();
        rifleLoaderBuilderWith.LJJIIZI = C1550160qKh.LIZ().getRifleBottomBarContainer();
        rifleLoaderBuilderWith.LJJIFFI = new BaseLynxInnerViewScrollListener() { // from class: X.0qLB
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener
            public final String getInnerViewName() {
                return "lynx-landing-page-scroll-view-container";
            }

            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseLynxInnerViewScrollListener
            public final void onScrollChanged(int i, int i2, int i3, int i4, float f, float f2) {
                Iterator<BaseProfilePageDelegate> it = this.LIZ.LJIJ.iterator();
                while (it.hasNext()) {
                    it.next().LJIIL(i2, i4);
                }
            }
        };
        this.LJ = rifleLoaderBuilderWith;
        Bundle bundle7 = this.LJIIIZ;
        if (bundle7 != null && bundle7.getBoolean("lp_dislike", false) && (rifleLoaderBuilder2 = this.LJ) != null) {
            rifleLoaderBuilder2.LJJIJLIJ = new InterfaceC1543890qAa() { // from class: X.0qLF
                @Override // X.InterfaceC1543890qAa
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1543890qAa
                public final void LIZ(FrameLayout parent, BDXPageModel uiModel) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(uiModel, "uiModel");
                    C831320WcZ c831320WcZ = C831320WcZ.LIZ;
                    ACListenerS37S0200000_24 aCListenerS37S0200000_24 = new ACListenerS37S0200000_24(activity, this, 8);
                    c831320WcZ.getClass();
                    C831320WcZ.LIZ(parent, aCListenerS37S0200000_24);
                }
            };
        }
        String string4 = paramsBundle.getString("bundle_open_url");
        if (string4 != null && (string3 = paramsBundle.getString("aweme_creative_id")) != null && (rifleLoaderBuilder = this.LJ) != null) {
            rifleLoaderBuilder.LJIJJLI = C1550160qKh.LIZ().getRifleOpenUrlHintConfig(activity, string4, string3, paramsBundle);
        }
        final C1550650qLU c1550650qLU = new C1550650qLU(activity);
        c1550650qLU.LIZJ = this.LJIIIZ;
        c1550650qLU.LJIIJ = this.LJ;
        c1550650qLU.LJ = this.LJIIL;
        Lazy lazy = AdProfilePageInitDelayOpt.LIZ;
        if (((Number) lazy.getValue()).longValue() > 0) {
            ThreadUtils.LIZJ(((Number) lazy.getValue()).longValue(), new Runnable() { // from class: X.0qL9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IRifleContainerHandler iRifleContainerHandlerLJIJJLI;
                    C1550290qKu c1550290qKu = this.a;
                    IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
                    IRifleContainerFragmentHandler iRifleContainerFragmentHandler2 = null;
                    if (iAdContainerServiceLIZIZ != null) {
                        iRifleContainerHandlerLJIJJLI = iAdContainerServiceLIZIZ.LJIJJLI(c1550650qLU);
                    } else {
                        iRifleContainerHandlerLJIJJLI = null;
                    }
                    if (iRifleContainerHandlerLJIJJLI instanceof IRifleContainerFragmentHandler) {
                        iRifleContainerFragmentHandler2 = (IRifleContainerFragmentHandler) iRifleContainerHandlerLJIJJLI;
                    }
                    c1550290qKu.LJFF = iRifleContainerFragmentHandler2;
                }
            });
            return;
        }
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ != null) {
            objLJIJJLI = iAdContainerServiceLIZIZ.LJIJJLI(c1550650qLU);
        } else {
            objLJIJJLI = null;
        }
        if (objLJIJJLI instanceof IRifleContainerFragmentHandler) {
            iRifleContainerFragmentHandler = (IRifleContainerFragmentHandler) objLJIJJLI;
        }
        this.LJFF = iRifleContainerFragmentHandler;
    }
}
