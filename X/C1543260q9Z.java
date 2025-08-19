package X;

import Y.ACListenerS39S0200000_26;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS63S0100000_26;
import Y.ACListenerS68S0100000_31;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.android.rifle.initializer.bridge.EventType;
import com.bytedance.ies.android.rifle.initializer.depend.business.AbsTitleBarIconResIdProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ILoadingViewSetter;
import com.bytedance.ies.android.rifle.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.android.rifle.settings.RifleSettingManager;
import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import com.bytedance.ies.android.rifle.utils.RifleUtils;
import com.bytedance.ies.android.rifle.views.statusview.RifleStatusView;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.lancet.WebLancet;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q9Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1543260q9Z implements InterfaceC1541330q6S {
    public static final /* synthetic */ KProperty[] U;
    public BulletContainerView A;
    public long B;
    public String C;
    public C1544940qCH E;
    public InterfaceC1543920qAd F;
    public C1543340q9h G;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public Bundle f3407J;
    public Boolean K;
    public InterfaceC1543890qAa L;
    public boolean M;

    /* renamed from: O, reason: collision with root package name */
    public InterfaceC1544060qAr f3408O;
    public boolean P;
    public final InterfaceC1543990qAk R;
    public final InterfaceC1543990qAk S;
    public ILynxClientDelegate T;
    public View a;
    public View c;
    public Space d;
    public AppCompatTextView e;
    public SSWebView f;
    public IKitViewService g;
    public BDXContainerModel h;
    public BDXPageModel i;
    public ISchemaModel j;
    public C1543400q9n k;
    public BDXLynxKitModel l;

    /* renamed from: m, reason: collision with root package name */
    public C1544560qBf f3409m;
    public String n;
    public RifleStatusView o;
    public C1216740hev p;
    public ACListenerS39S0200000_26 q;
    public boolean r;
    public boolean s;
    public InterfaceC1543750qAM u;
    public ILoadingViewSetter v;
    public InterfaceC1223540hpt w;
    public Activity y;
    public Context z;
    public final C1543360q9j b = new C1543360q9j();

    /* renamed from: t, reason: collision with root package name */
    public String f3410t = "";
    public OnContainerCloseCallback x = new OnContainerCloseCallback() { // from class: X.0qAL
        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.OnContainerCloseCallback
        public final void onClosed() {
            Activity activity = this.LIZIZ.y;
            if (activity != null) {
                activity.finish();
            }
        }
    };
    public String D = "";
    public final ContextProviderFactory H = new ContextProviderFactory();
    public final Lazy N = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(29));
    public final C1515570pQu Q = new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0pQu
        @Override // X.InterfaceC1515020pQ1
        public final void LIZ(InterfaceC1513470pNW interfaceC1513470pNW) {
            if (interfaceC1513470pNW instanceof C1513430pNS) {
                this.LIZ.onCloseEvent((C1513430pNS) interfaceC1513470pNW);
            }
        }
    };

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1543260q9Z.class), "callbackRefList", "getCallbackRefList()Ljava/util/HashMap;");
        Reflection.property1(propertyReference1Impl);
        U = new KProperty[]{propertyReference1Impl};
    }

    public final HashMap<EventType, InterfaceC1515020pQ1<InterfaceC1513470pNW>> LJI() {
        Lazy lazy = this.N;
        KProperty[] kPropertyArr = U;
        return (HashMap) lazy.getValue();
    }

    public int LJIIIIZZ() {
        return R.layout.__res_0x7f0d2ce4;
    }

    public void LJIIL(Activity activity) {
    }

    public void LJIILLIIL() {
    }

    public void LJIIZILJ() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.T;
    }

    @Override // X.InterfaceC1541330q6S
    public final IBulletActivityDelegate provideActivityDelegate() {
        return new C1542940q93(this);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
        IBulletLifeCycle iBulletLifeCycle;
        C1543340q9h c1543340q9h = this.G;
        if (c1543340q9h != null && (iBulletLifeCycle = c1543340q9h.LJ) != null) {
            iBulletLifeCycle.onBulletViewCreate();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() {
        IBulletLifeCycle iBulletLifeCycle;
        C1543340q9h c1543340q9h = this.G;
        if (c1543340q9h != null && (iBulletLifeCycle = c1543340q9h.LJ) != null) {
            iBulletLifeCycle.onBulletViewRelease();
        }
    }

    public void LJIIIZ() {
        SSWebView sSWebView = this.f;
        if (sSWebView != null && sSWebView.copyBackForwardList().getCurrentIndex() >= 2) {
            SSWebView sSWebView2 = this.f;
            if (sSWebView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(sSWebView2);
                return;
            }
            return;
        }
        LJIILJJIL();
    }

    public final void LJIILJJIL() {
        HashMap map = new HashMap();
        String str = this.C;
        if (str == null) {
            str = "";
        }
        map.put("method", str);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("h5_leave_detail", map);
        }
        this.x.onClosed();
    }

    public final void LJIJJ() {
        C0KZV.LIZ("RifleCommonRootContainer");
        View view = this.a;
        if (view != null) {
            InterfaceC1543920qAd second = LJII().getSecond();
            if (second != null) {
                second.LIZJ(view, this.f);
            }
            this.r = false;
        }
    }

    @Override // X.InterfaceC1541330q6S
    public final ViewGroup provideBulletContainer() {
        View view = this.a;
        if (view == null) {
            Intrinsics.throwNpe();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9m);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView!!.findViewById(…d.rifle_container_layout)");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void LIZ() {
        View view;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindDownload isDownloadUnbind : ");
        sb.append(this.r);
        StringBuilderCache.release(sb);
        C0KZV.LIZ("RifleCommonRootContainer");
        if (!this.r && (view = this.a) != null) {
            Pair<Boolean, InterfaceC1543920qAd> pairLJII = LJII();
            InterfaceC1543920qAd second = pairLJII.getSecond();
            if (second != null) {
                second.LIZ(view, this.f);
            }
            this.r = pairLJII.getFirst().booleanValue();
        }
    }

    public final void LIZIZ() {
        for (Map.Entry<EventType, InterfaceC1515020pQ1<InterfaceC1513470pNW>> entry : LJI().entrySet()) {
            RifleEventCenter.LIZLLL.getClass();
            C1515000pPz.LIZ().LIZLLL(entry.getKey(), entry.getValue());
        }
        LJI().clear();
    }

    public void LJIILL() {
        try {
            ContextProviderFactory contextProviderFactory = this.H;
            C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
            if (c1543000q99 != null) {
                c1543000q99.LIZIZ(BuildConfig.BUILD_TYPE);
            }
            InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
            if (interfaceC1542580q8T != null) {
                interfaceC1542580q8T.LJ(contextProviderFactory);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleCommonRootContainer", "onContainerRelease", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            C0KZV.LIZ("RifleCommonRootContainer");
        }
        LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<java.lang.Boolean, X.InterfaceC1543920qAd> LJII() {
        /*
            r8 = this;
            X.0qBf r3 = r8.f3409m
            r7 = 0
            if (r3 != 0) goto Lc
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r7)
            return r0
        Lc:
            X.0qAd r0 = r8.F
            if (r0 != 0) goto L30
            X.0qAM r1 = r8.u
            if (r1 == 0) goto L45
            android.app.Activity r2 = r8.y
            if (r2 != 0) goto L1a
            android.content.Context r2 = r8.z
        L1a:
            X.0q9n r4 = r8.k
            com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel r5 = r8.l
            X.0q9h r0 = r8.G
            if (r0 == 0) goto L43
            com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider r6 = r0.LJIIJJI
        L24:
            X.0qIB r2 = r1.LIZ(r2, r3, r4, r5, r6)
            if (r2 == 0) goto L45
        L2a:
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r0 = r8.H
            r2.LIZJ = r0
            r8.F = r2
        L30:
            kotlin.Pair r2 = new kotlin.Pair
            X.0qBf r0 = r8.f3409m
            if (r0 == 0) goto L41
            r0 = 1
        L37:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            X.0qAd r0 = r8.F
            r2.<init>(r1, r0)
            return r2
        L41:
            r0 = 0
            goto L37
        L43:
            r6 = r7
            goto L24
        L45:
            X.0qIE r2 = new X.0qIE
            android.app.Activity r3 = r8.y
            if (r3 != 0) goto L4d
            android.content.Context r3 = r8.z
        L4d:
            X.0qBf r4 = r8.f3409m
            X.0q9n r5 = r8.k
            com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel r6 = r8.l
            X.0q9h r0 = r8.G
            if (r0 == 0) goto L59
            com.bytedance.ies.android.rifle.initializer.depend.business.AbsDownloadStatusBarProvider r7 = r0.LJIIJJI
        L59:
            r2.<init>(r3, r4, r5, r6, r7)
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543260q9Z.LJII():kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0054 A[PHI: r3
      0x0054: PHI (r3v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v1 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:43:0x00c9, B:16:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086 A[PHI: r3
      0x0086: PHI (r3v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v2 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:48:0x00dc, B:27:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9 A[PHI: r3
      0x00b9: PHI (r3v1 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v0 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v0 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:6:0x002d, B:8:0x0031, B:10:0x0037, B:12:0x003d, B:14:0x004b, B:16:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cc A[PHI: r3
      0x00cc: PHI (r3v2 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v1 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:43:0x00c9, B:23:0x006f, B:25:0x007d, B:27:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00df A[PHI: r3
      0x00df: PHI (r3v3 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v2 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:48:0x00dc, B:29:0x008a, B:31:0x0098, B:33:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJ() {
        /*
            r4 = this;
            java.lang.String r0 = "1"
            r4.D = r0
            android.widget.Space r0 = r4.d
            r2 = 8
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r2)
            android.view.View r0 = r4.c
            r1 = 0
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r1)
            X.0q9j r0 = r4.b
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r0.LIZIZ()
            android.view.View r0 = r0.getTitleBarRoot()
            com.bytedance.common.utility.UIUtils.setViewVisibility(r0, r1)
            androidx.appcompat.widget.AppCompatTextView r0 = r4.e
            if (r0 == 0) goto L25
            r0.setVisibility(r2)
        L25:
            X.0q9j r2 = r4.b
            r2.LIZ()
            X.0q9h r0 = r4.G
            r3 = 0
            if (r0 == 0) goto Lb9
            com.bytedance.ies.android.rifle.initializer.depend.business.AbsTitleBarIconResIdProvider r0 = r0.LJIILL
            if (r0 == 0) goto Lb9
            com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes r3 = r0.nightStyle()
            if (r3 == 0) goto Lb9
            java.lang.Integer r0 = r3.getBackIcon()
            if (r0 == 0) goto Lb9
            int r1 = r0.intValue()
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r2.LIZIZ()
            android.widget.ImageView r0 = r0.getBackView()
            if (r0 == 0) goto Lb9
            r0.setImageResource(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 == 0) goto Lb9
        L54:
            java.lang.Integer r0 = r3.getCloseAllIcon()
            if (r0 == 0) goto L6b
            int r1 = r0.intValue()
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r2.LIZIZ()
            android.widget.ImageView r0 = r0.getCloseAllView()
            if (r0 == 0) goto L6b
            r0.setImageResource(r1)
        L6b:
            java.lang.Integer r0 = r3.getShareIcon()
            if (r0 == 0) goto Lcc
            int r1 = r0.intValue()
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r2.LIZIZ()
            android.widget.ImageView r0 = r0.getShareView()
            if (r0 == 0) goto Lcc
            r0.setImageResource(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 == 0) goto Lcc
        L86:
            java.lang.Integer r0 = r3.getReportIcon()
            if (r0 == 0) goto Ldf
            int r1 = r0.intValue()
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r2.LIZIZ()
            android.widget.ImageView r0 = r0.getReportView()
            if (r0 == 0) goto Ldf
            r0.setImageResource(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 == 0) goto Ldf
        La1:
            java.lang.Integer r0 = r3.getMoreIcon()
            if (r0 == 0) goto Lb8
            int r1 = r0.intValue()
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r2.LIZIZ()
            android.widget.ImageView r0 = r0.getMoreButtonView()
            if (r0 == 0) goto Lb8
            r0.setImageResource(r1)
        Lb8:
            return
        Lb9:
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r2.LIZIZ()
            android.widget.ImageView r1 = r0.getBackView()
            if (r1 == 0) goto Lc9
            r0 = 2131251938(0x7f0852e2, float:1.8120536E38)
            r1.setImageResource(r0)
        Lc9:
            if (r3 == 0) goto Lcc
            goto L54
        Lcc:
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r2.LIZIZ()
            android.widget.ImageView r1 = r0.getShareView()
            if (r1 == 0) goto Ldc
            r0 = 2131251949(0x7f0852ed, float:1.8120558E38)
            r1.setImageResource(r0)
        Ldc:
            if (r3 == 0) goto Ldf
            goto L86
        Ldf:
            com.bytedance.ies.bullet.ui.common.IBulletViewProvider$IBulletTitleBar r0 = r2.LIZIZ()
            android.widget.ImageView r1 = r0.getReportView()
            if (r1 == 0) goto Lef
            r0 = 2131251946(0x7f0852ea, float:1.8120552E38)
            r1.setImageResource(r0)
        Lef:
            if (r3 == 0) goto Lb8
            goto La1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543260q9Z.LJ():void");
    }

    public void LJFF() {
        AbsTitleBarIconResIdProvider absTitleBarIconResIdProvider;
        TitleBarIconRes titleBarIconResNormalStyle;
        Integer backIcon;
        BooleanParam hideNavBar;
        this.D = "3";
        BDXPageModel bDXPageModel = this.i;
        Boolean value = null;
        if (bDXPageModel != null && (hideNavBar = bDXPageModel.getHideNavBar()) != null) {
            value = hideNavBar.getValue();
        }
        if (Intrinsics.areEqual(value, Boolean.TRUE)) {
            UIUtils.setViewVisibility(this.b.LIZIZ().getTitleBarRoot(), 8);
            UIUtils.setViewVisibility(this.d, 8);
            return;
        }
        UIUtils.setViewVisibility(this.d, 0);
        UIUtils.setViewVisibility(this.c, 8);
        AppCompatTextView appCompatTextView = this.e;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        BDXPageModel bDXPageModel2 = this.i;
        if (bDXPageModel2 != null) {
            this.b.LIZLLL(bDXPageModel2);
            C1543340q9h c1543340q9h = this.G;
            if (c1543340q9h != null && (absTitleBarIconResIdProvider = c1543340q9h.LJIILL) != null && (titleBarIconResNormalStyle = absTitleBarIconResIdProvider.normalStyle()) != null && (backIcon = titleBarIconResNormalStyle.getBackIcon()) != null) {
                int iIntValue = backIcon.intValue();
                ImageView backView = this.b.LIZIZ().getBackView();
                if (backView != null) {
                    backView.setImageResource(iIntValue);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            ImageView backView2 = this.b.LIZIZ().getBackView();
            if (backView2 == null) {
                return;
            }
            backView2.setImageResource(R.drawable.__res_0x7f0852e3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063 A[PHI: r3
      0x0063: PHI (r3v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v2 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:48:0x00e0, B:19:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007e A[PHI: r3
      0x007e: PHI (r3v8 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v3 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:53:0x00f3, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099 A[PHI: r3
      0x0099: PHI (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v4 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v8 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:58:0x0106, B:31:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b4 A[PHI: r3
      0x00b4: PHI (r3v6 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:63:0x0119, B:37:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d0 A[PHI: r3
      0x00d0: PHI (r3v2 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v1 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v1 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v10 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:9:0x003c, B:11:0x0040, B:13:0x0046, B:15:0x004c, B:17:0x005a, B:19:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e3 A[PHI: r3
      0x00e3: PHI (r3v3 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v2 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v9 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:48:0x00e0, B:21:0x0067, B:23:0x0075, B:25:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6 A[PHI: r3
      0x00f6: PHI (r3v4 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v3 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v8 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v8 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v8 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:53:0x00f3, B:27:0x0082, B:29:0x0090, B:31:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0109 A[PHI: r3
      0x0109: PHI (r3v5 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes) = 
      (r3v4 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
      (r3v7 com.bytedance.ies.android.rifle.initializer.depend.business.TitleBarIconRes)
     binds: [B:58:0x0106, B:33:0x009d, B:35:0x00ab, B:37:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZLLL() {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543260q9Z.LIZLLL():void");
    }

    public void LJIILIIL(Activity activity) {
        LJIJJ();
    }

    @Override // X.InterfaceC1541330q6S
    public final ContextProviderFactory provideContextProviderFactory(Context context) {
        return this.H;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.T = iLynxClientDelegate;
    }

    public void LJIJ(IKitViewService iKitViewService) {
        C1515570pQu c1515570pQu = this.Q;
        if (c1515570pQu != null) {
            LJIJI(EventType.CLOSE, c1515570pQu);
        }
        LJIJI(EventType.BROADCAST, new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0q9f
            @Override // X.InterfaceC1515020pQ1
            public final void LIZ(final InterfaceC1513470pNW interfaceC1513470pNW) {
                String asString;
                if (interfaceC1513470pNW instanceof C1543970qAi) {
                    C1544940qCH c1544940qCH = this.LIZ.E;
                    if (c1544940qCH != null) {
                        JSONObject jSONObject = ((C1543970qAi) interfaceC1513470pNW).LIZ;
                        try {
                            if (jSONObject == null) {
                                String TAG = C1544940qCH.LJIIJ;
                                Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                                C0KZV.LIZ(TAG);
                            } else {
                                JsonElement jsonElement = new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                Intrinsics.checkExpressionValueIsNotNull(jsonElement, "JsonParser().parse(params.toString())");
                                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                                JsonElement jsonElement2 = asJsonObject.get("eventName");
                                C1544950qCI[] c1544950qCIArr = null;
                                if (jsonElement2 != null) {
                                    asString = jsonElement2.getAsString();
                                } else {
                                    asString = null;
                                }
                                if (Intrinsics.areEqual(asString, "disableIntercept")) {
                                    JsonElement jsonElement3 = asJsonObject.get("data");
                                    if (jsonElement3 != null) {
                                        try {
                                            RifleUtils.LIZLLL.getClass();
                                            c1544950qCIArr = (C1544950qCI[]) RifleUtils.LIZIZ().fromJson(jsonElement3, C1544950qCI[].class);
                                        } catch (JsonSyntaxException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.WebViewTouchDelegate", "handleJsBroadcastEvent$rifle_impl_core_cnRelease", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                        }
                                    }
                                    c1544940qCH.LIZ = c1544950qCIArr;
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.con.WebViewTouchDelegate", "handleJsBroadcastEvent$rifle_impl_core_cnRelease", "java/lang/Throwable", ProfileManager.VERSION);
                            String TAG2 = C1544940qCH.LJIIJ;
                            Intrinsics.checkExpressionValueIsNotNull(TAG2, "TAG");
                            C0KZV.LIZIZ(TAG2);
                        }
                    }
                    BulletContainerView bulletContainerView = this.LIZ.A;
                    if (bulletContainerView != null) {
                        bulletContainerView.onEvent(new IEvent(interfaceC1513470pNW) { // from class: X.0qAK
                            public final Object LIZ;

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final String getName() {
                                return "notification";
                            }

                            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                            public final Object getParams() {
                                return this.LIZ;
                            }

                            {
                                this.LIZ = ((C1543970qAi) interfaceC1513470pNW).LIZ;
                            }
                        });
                    }
                }
            }
        });
        LJIJI(EventType.UPDATE_NAV_BAR, new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0q6G
            @Override // X.InterfaceC1515020pQ1
            public final void LIZ(InterfaceC1513470pNW interfaceC1513470pNW) {
                C1544460qBV c1544460qBVLIZLLL;
                String str;
                if (interfaceC1513470pNW instanceof C1513560pNf) {
                    C1513560pNf c1513560pNf = (C1513560pNf) interfaceC1513470pNW;
                    if (c1513560pNf.LIZ != null) {
                        this.LIZ.getClass();
                        RifleSettingManager.LIZJ.getClass();
                        RifleSettingManager rifleSettingManagerLIZ = C453280HjH.LIZ();
                        synchronized (rifleSettingManagerLIZ) {
                            c1544460qBVLIZLLL = rifleSettingManagerLIZ.LIZ.LIZLLL();
                        }
                        if ((c1544460qBVLIZLLL == null || c1544460qBVLIZLLL.LIZIZ()) && (str = c1513560pNf.LIZ) != null && str.hashCode() == 51 && str.equals("3") && Intrinsics.areEqual(ProfileManager.VERSION, this.LIZ.D)) {
                            this.LIZ.LJFF();
                        }
                    }
                }
            }
        });
        LJIJI(EventType.SHOW_LOADING, new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0qAF
            @Override // X.InterfaceC1515020pQ1
            public final void LIZ(InterfaceC1513470pNW interfaceC1513470pNW) {
                InterfaceC1544060qAr interfaceC1544060qAr = this.LIZ.f3408O;
                if (interfaceC1544060qAr != null) {
                    interfaceC1544060qAr.showLoading();
                }
            }
        });
        LJIJI(EventType.HIDE_LOADING, new InterfaceC1515020pQ1<InterfaceC1513470pNW>() { // from class: X.0qAG
            @Override // X.InterfaceC1515020pQ1
            public final void LIZ(InterfaceC1513470pNW interfaceC1513470pNW) {
                InterfaceC1544060qAr interfaceC1544060qAr = this.LIZ.f3408O;
                if (interfaceC1544060qAr != null) {
                    interfaceC1544060qAr.hideLoading();
                }
            }
        });
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0pQu] */
    public C1543260q9Z(ContextProviderFactory contextProviderFactory) {
        InterfaceC1543990qAk lynxRootContainerDelegate;
        InterfaceC1526700pir interfaceC1526700pirLIZ = C1515510pQo.LIZ();
        if (interfaceC1526700pirLIZ != null) {
            lynxRootContainerDelegate = interfaceC1526700pirLIZ.getLynxRootContainerDelegate(this);
        } else {
            lynxRootContainerDelegate = null;
        }
        this.R = lynxRootContainerDelegate;
        InterfaceC1526670pio interfaceC1526670pioLIZIZ = C1515510pQo.LIZIZ();
        this.S = interfaceC1526670pioLIZIZ != null ? interfaceC1526670pioLIZIZ.getWebRootContainerDelegate(this) : null;
    }

    public final void LJIIJJI(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        String[] strArr = new String[2];
        strArr[0] = "platform = ";
        if (this.k != null) {
            str2 = "webview";
        } else {
            str2 = "unknown";
        }
        strArr[1] = str2;
        StringsKt.append(sb, strArr);
        StringsKt.append(sb, "status = ", str);
        StringsKt.append(sb, "module_name = ", "");
        StringsKt.append(sb, "url = ", this.n);
        ALog.d("bullet_container", sb.toString());
    }

    public final void onCloseEvent(C1513430pNS c1513430pNS) {
        KitType kitType;
        if (c1513430pNS != null) {
            Integer num = c1513430pNS.LIZ;
            if (num != null && num.intValue() == 0) {
                return;
            }
            IKitViewService iKitViewService = this.g;
            Integer numValueOf = null;
            if (iKitViewService != null) {
                kitType = iKitViewService.getKitType();
            } else {
                kitType = null;
            }
            if (kitType == KitType.LYNX) {
                IKitViewService iKitViewService2 = this.g;
                if (iKitViewService2 != null) {
                    numValueOf = Integer.valueOf(iKitViewService2.hashCode());
                }
                if (!Intrinsics.areEqual(numValueOf, c1513430pNS.LIZ)) {
                    return;
                }
                this.x.onClosed();
                return;
            }
            SSWebView sSWebView = this.f;
            if (sSWebView != null) {
                numValueOf = Integer.valueOf(sSWebView.hashCode());
            }
            if (!Intrinsics.areEqual(numValueOf, c1513430pNS.LIZ)) {
                return;
            }
            this.x.onClosed();
        }
    }

    @Override // X.InterfaceC1541330q6S
    public ViewGroup provideRootContainer(Context context) {
        RifleStatusView rifleStatusView;
        AppCompatTextView appCompatTextView;
        Context context2;
        if (this.z == null) {
            this.z = context;
        }
        Space space = null;
        if (this.y != null) {
            if (!(context instanceof Activity)) {
                context2 = null;
            } else {
                context2 = context;
            }
            this.y = (Activity) context2;
        }
        View viewLIZ = C1541080q63.LIZ(context, LJIIIIZZ(), null, false);
        this.a = viewLIZ;
        if (viewLIZ != null) {
            rifleStatusView = (RifleStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.v9s);
        } else {
            rifleStatusView = null;
        }
        this.o = rifleStatusView;
        View view = this.a;
        if (view != null) {
            appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9i);
        } else {
            appCompatTextView = null;
        }
        this.e = appCompatTextView;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        View view2 = this.a;
        if (view2 != null) {
            space = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v9v);
        }
        this.d = space;
        if (space != null) {
            space.setBackgroundColor(0);
        }
        BDXPageModel bDXPageModel = this.i;
        if (bDXPageModel != null) {
            LJIIJ(bDXPageModel);
        }
        View view3 = this.a;
        if (view3 != null) {
            return (ViewGroup) view3;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    public final void LJIIJ(BDXPageModel bDXPageModel) {
        AbsTitleBarIconResIdProvider absTitleBarIconResIdProvider;
        TitleBarIconRes titleBarIconResNormalStyle;
        ViewGroup viewGroup;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initNavBar: isFallback = ");
        sb.append(this.P);
        StringBuilderCache.release(sb);
        C0KZV.LIZ("RifleCommonRootContainer");
        if (this.P) {
            bDXPageModel.setHideNavBar(new BooleanParam(Boolean.FALSE));
        }
        Context context = this.z;
        if (context != null) {
            C1543360q9j c1543360q9j = this.b;
            Uri uri = Uri.EMPTY;
            Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.EMPTY");
            c1543360q9j.initWithParams(context, uri, bDXPageModel);
            AppCompatTextView appCompatTextView = this.e;
            if (appCompatTextView != null) {
                String value = bDXPageModel.getTitle().getValue();
                if (value == null) {
                    value = "";
                }
                appCompatTextView.setText(value);
            }
            View view = this.a;
            if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v91)) != null) {
                if (viewGroup.getChildCount() > 1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(viewGroup, 1, viewGroup.getChildCount() - 1);
                }
                viewGroup.addView(this.b.LIZIZ().getTitleBarRoot());
            }
        }
        this.b.setBackListener(new ACListenerS40S0100000_2(this, 1074));
        this.b.setCloseAllListener(new ACListenerS40S0100000_2(this, 1075));
        IBulletViewProvider.IBulletTitleBar iBulletTitleBarLIZIZ = this.b.LIZIZ();
        iBulletTitleBarLIZIZ.setTitleBarBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(iBulletTitleBarLIZIZ.getTitleBarRoot().getContext(), R.color.__res_0x7f06170d));
        ImageView reportView = iBulletTitleBarLIZIZ.getReportView();
        if (reportView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(reportView, new ACListenerS68S0100000_31(this, 7));
        }
        ImageView shareView = iBulletTitleBarLIZIZ.getShareView();
        if (shareView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shareView, new ACListenerS68S0100000_31(this, 8));
        }
        ImageView moreButtonView = iBulletTitleBarLIZIZ.getMoreButtonView();
        if (moreButtonView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(moreButtonView, new ACListenerS63S0100000_26(this, 1));
        }
        C1543340q9h c1543340q9h = this.G;
        if (c1543340q9h != null && (absTitleBarIconResIdProvider = c1543340q9h.LJIILL) != null && (titleBarIconResNormalStyle = absTitleBarIconResIdProvider.normalStyle()) != null) {
            Integer backIcon = titleBarIconResNormalStyle.getBackIcon();
            if (backIcon != null) {
                int iIntValue = backIcon.intValue();
                ImageView backView = iBulletTitleBarLIZIZ.getBackView();
                if (backView != null) {
                    backView.setImageResource(iIntValue);
                }
            }
            Integer closeAllIcon = titleBarIconResNormalStyle.getCloseAllIcon();
            if (closeAllIcon != null) {
                int iIntValue2 = closeAllIcon.intValue();
                ImageView closeAllView = iBulletTitleBarLIZIZ.getCloseAllView();
                if (closeAllView != null) {
                    closeAllView.setImageResource(iIntValue2);
                }
            }
            Integer reportIcon = titleBarIconResNormalStyle.getReportIcon();
            if (reportIcon != null) {
                int iIntValue3 = reportIcon.intValue();
                ImageView reportView2 = iBulletTitleBarLIZIZ.getReportView();
                if (reportView2 != null) {
                    reportView2.setImageResource(iIntValue3);
                }
            }
            Integer shareIcon = titleBarIconResNormalStyle.getShareIcon();
            if (shareIcon != null) {
                int iIntValue4 = shareIcon.intValue();
                ImageView shareView2 = iBulletTitleBarLIZIZ.getShareView();
                if (shareView2 != null) {
                    shareView2.setImageResource(iIntValue4);
                }
            }
            Integer moreIcon = titleBarIconResNormalStyle.getMoreIcon();
            if (moreIcon != null) {
                int iIntValue5 = moreIcon.intValue();
                ImageView moreButtonView2 = iBulletTitleBarLIZIZ.getMoreButtonView();
                if (moreButtonView2 != null) {
                    moreButtonView2.setImageResource(iIntValue5);
                }
            }
        }
        if (Intrinsics.areEqual(bDXPageModel.getHideNavBar().getValue(), Boolean.TRUE)) {
            UIUtils.setViewVisibility(this.b.LIZIZ().getTitleBarRoot(), 8);
            UIUtils.setViewVisibility(this.d, 8);
        } else {
            UIUtils.setViewVisibility(this.b.LIZIZ().getTitleBarRoot(), 0);
            UIUtils.setViewVisibility(this.d, 0);
        }
    }

    public final void LJIJI(EventType eventType, InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ1) {
        InterfaceC1515020pQ1<InterfaceC1513470pNW> interfaceC1515020pQ12 = LJI().get(eventType);
        if (interfaceC1515020pQ12 != null) {
            RifleEventCenter.LIZLLL.getClass();
            C1515000pPz.LIZ().LIZLLL(eventType, interfaceC1515020pQ12);
        }
        RifleEventCenter.LIZLLL.getClass();
        RifleEventCenter rifleEventCenterLIZ = C1515000pPz.LIZ();
        synchronized (rifleEventCenterLIZ) {
            rifleEventCenterLIZ.LIZJ(eventType, interfaceC1515020pQ1, rifleEventCenterLIZ.LIZIZ());
        }
        LJI().put(eventType, interfaceC1515020pQ1);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable th) {
        IBulletLifeCycle iBulletLifeCycle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFallback: uri = ");
        sb.append(uri);
        StringBuilderCache.release(sb);
        C0KZV.LIZ("RifleCommonRootContainer");
        C1543340q9h c1543340q9h = this.G;
        if (c1543340q9h != null && (iBulletLifeCycle = c1543340q9h.LJ) != null) {
            iBulletLifeCycle.onFallback(uri, th);
        }
        this.P = true;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(Uri uri, Throwable th) {
        IBulletLifeCycle iBulletLifeCycle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail");
        sb.append(th.getMessage());
        StringBuilderCache.release(sb);
        C0KZV.LIZIZ("RifleCommonRootContainer");
        RifleStatusView rifleStatusView = this.o;
        if (rifleStatusView != null) {
            rifleStatusView.setVisibility(0);
            rifleStatusView.setStatus(2);
        }
        RifleStatusView rifleStatusView2 = this.o;
        if (rifleStatusView2 != null) {
            rifleStatusView2.setVisibility(0);
        }
        C1543340q9h c1543340q9h = this.G;
        if (c1543340q9h != null && (iBulletLifeCycle = c1543340q9h.LJ) != null) {
            iBulletLifeCycle.onLoadFail(uri, th);
        }
        ContextProviderFactory contextProviderFactory = this.H;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LIZIZ = th;
            c1543000q99.LIZIZ("failed");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJIJI(contextProviderFactory);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        IBulletLifeCycle iBulletLifeCycle;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStart: uri = ");
        sb.append(uri);
        StringBuilderCache.release(sb);
        C0KZV.LIZ("RifleCommonRootContainer");
        this.P = false;
        this.n = uri.toString();
        ContextProviderFactory contextProviderFactory = this.H;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            Intrinsics.checkExpressionValueIsNotNull(uri.toString(), "uri.toString()");
            c1543000q99.LIZIZ("start");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJIILIIL(contextProviderFactory);
        }
        ILoadingViewSetter iLoadingViewSetter = this.v;
        if (iLoadingViewSetter != null) {
            iLoadingViewSetter.onLoadStart();
        }
        C1543340q9h c1543340q9h = this.G;
        if (c1543340q9h != null && (iBulletLifeCycle = c1543340q9h.LJ) != null) {
            iBulletLifeCycle.onLoadStart(uri, iBulletContainer);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        C1543340q9h c1543340q9h;
        IBulletLifeCycle iBulletLifeCycle;
        this.n = uri.toString();
        InterfaceC1543990qAk interfaceC1543990qAk = this.R;
        if (interfaceC1543990qAk != null) {
            interfaceC1543990qAk.LIZ(iKitViewService);
        }
        InterfaceC1543990qAk interfaceC1543990qAk2 = this.S;
        if (interfaceC1543990qAk2 != null) {
            interfaceC1543990qAk2.LIZ(iKitViewService);
        }
        if ((!Intrinsics.areEqual(this.K, Boolean.TRUE)) && (c1543340q9h = this.G) != null && (iBulletLifeCycle = c1543340q9h.LJ) != null) {
            iBulletLifeCycle.onLoadUriSuccess(uri, iKitViewService);
        }
        ContextProviderFactory contextProviderFactory = this.H;
        C1543000q99 c1543000q99 = (C1543000q99) contextProviderFactory.provideInstance(C1543000q99.class);
        if (c1543000q99 != null) {
            c1543000q99.LIZIZ("success");
        }
        InterfaceC1542580q8T interfaceC1542580q8T = (InterfaceC1542580q8T) contextProviderFactory.provideInstance(InterfaceC1542580q8T.class);
        if (interfaceC1542580q8T != null) {
            interfaceC1542580q8T.LJII(contextProviderFactory);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012b  */
    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onKitViewCreate(android.net.Uri r10, com.bytedance.ies.bullet.service.base.IKitViewService r11) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543260q9Z.onKitViewCreate(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x019c A[EDGE_INSN: B:178:0x019c->B:104:0x019c BREAK  A[LOOP:0: B:93:0x015f->B:173:0x0289], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0161  */
    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLoadModelSuccess(android.net.Uri r19, com.bytedance.ies.bullet.service.base.IKitViewService r20, com.bytedance.ies.bullet.service.schema.SchemaModelUnion r21) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1543260q9Z.onLoadModelSuccess(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService, com.bytedance.ies.bullet.service.schema.SchemaModelUnion):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0q9k] */
    public void LIZJ(Context context, RifleLoaderBuilder rifleLoaderBuilder, boolean z, ViewGroup viewGroup) {
        String geckoAccessKey;
        this.z = context;
        if (!(context instanceof Activity)) {
            context = null;
        }
        this.y = (Activity) context;
        this.K = Boolean.valueOf(z);
        this.L = rifleLoaderBuilder.LJJIJLIJ;
        final BulletWebChromeClient bulletWebChromeClient = rifleLoaderBuilder.LJI;
        C1543340q9h c1543340q9h = new C1543340q9h(rifleLoaderBuilder, new C0W86(CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new BulletWebViewClient[]{rifleLoaderBuilder.LJFF, new BulletWebViewClient() { // from class: X.0q9u
            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str) {
                C1543260q9Z c1543260q9Z = this.b;
                SSWebView sSWebView = c1543260q9Z.f;
                if (sSWebView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(sSWebView)) {
                    UIUtils.setViewVisibility(c1543260q9Z.b.LIZIZ().getCloseAllView(), 0);
                } else {
                    UIUtils.setViewVisibility(c1543260q9Z.b.LIZIZ().getCloseAllView(), 8);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                this.b.getClass();
            }
        }})), new BulletWebChromeClient() { // from class: X.0q9k
            public View a;

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final void onGeolocationPermissionsHidePrompt() {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onGeolocationPermissionsHidePrompt();
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onHideCustomView() {
                Boolean value;
                BooleanParam hideNavBar;
                IntegerParam titleBarStyle;
                Integer value2;
                ViewGroup viewGroup2;
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onHideCustomView();
                }
                View view = this.b.a;
                if (view != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9m)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.a);
                }
                Boolean value3 = null;
                this.a = null;
                C1543260q9Z c1543260q9Z = this.b;
                C1543400q9n c1543400q9n = c1543260q9Z.k;
                if (c1543400q9n != null) {
                    BooleanParam booleanParam = c1543400q9n.LJJIJIIJI;
                    if (booleanParam == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("useOrdinaryWeb");
                        value = null;
                    } else {
                        value = booleanParam.getValue();
                    }
                } else {
                    value = null;
                }
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value, bool)) {
                    c1543260q9Z.LIZLLL();
                    return;
                }
                BDXPageModel bDXPageModel = c1543260q9Z.i;
                if (bDXPageModel != null && (titleBarStyle = bDXPageModel.getTitleBarStyle()) != null && (value2 = titleBarStyle.getValue()) != null && value2.intValue() == 1) {
                    c1543260q9Z.LJ();
                    return;
                }
                BDXPageModel bDXPageModel2 = c1543260q9Z.i;
                if (bDXPageModel2 != null && (hideNavBar = bDXPageModel2.getHideNavBar()) != null) {
                    value3 = hideNavBar.getValue();
                }
                if (Intrinsics.areEqual(value3, bool)) {
                    return;
                }
                UIUtils.setViewVisibility(c1543260q9Z.b.LIZIZ().getTitleBarRoot(), 0);
                UIUtils.setViewVisibility(c1543260q9Z.d, 0);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final void onPermissionRequest(PermissionRequest permissionRequest) {
                Object[] objArr = {permissionRequest};
                if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
                    extraInfo.setHashTokenValue(434826426);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102604, "com/bytedance/ies/android/rifle/container/RifleCommonRootContainer$wrapWebChromeClientDelegate$1", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onPermissionRequest(permissionRequest);
                }
            }

            public final void LJII(String str, GeolocationPermissions.Callback callback) throws JSONException {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onGeolocationPermissionsShowPrompt(str, callback);
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView, int i) {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onProgressChanged(webView, i);
                }
                ILoadingViewSetter iLoadingViewSetter = this.b.v;
                if (iLoadingViewSetter != null) {
                    iLoadingViewSetter.onWebProgressUpdate(webView, i);
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                ViewGroup viewGroup2;
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onShowCustomView(view, customViewCallback);
                }
                this.a = view;
                View view2 = this.b.a;
                if (view2 != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v9m)) != null) {
                    viewGroup2.addView(this.a);
                }
                C1543260q9Z c1543260q9Z = this.b;
                UIUtils.setViewVisibility(c1543260q9Z.b.LIZIZ().getTitleBarRoot(), 8);
                UIUtils.setViewVisibility(c1543260q9Z.d, 8);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) throws JSONException {
                Object[] objArr = {str, callback};
                if (!(HeliosOptimize.shouldSkip(100003, this, objArr) | HeliosOptimize.shouldSkip(100003, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;Landroid/webkit/GeolocationPermissions$Callback;)V");
                    extraInfo.setHashTokenValue(1432844822);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100003, "com/bytedance/ies/android/rifle/container/RifleCommonRootContainer$wrapWebChromeClientDelegate$1", "onGeolocationPermissionsShowPrompt", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    LJII(str, callback);
                } else {
                    WebLancet.reportMonitor(str);
                    LJII(str, callback);
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onReceivedTitle(WebView webView, String str) {
                String str2;
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onReceivedTitle(webView, str);
                }
                C1543260q9Z c1543260q9Z = this.b;
                c1543260q9Z.getClass();
                int i = C1531970prM.LIZ;
                if (str != null) {
                    str.toString();
                    str2 = str;
                } else {
                    str2 = "";
                }
                Boolean value = null;
                if (!StringsKt__StringsJVMKt.startsWith$default(str2, "http", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str2, "https", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str2, "about:", false, 2, null)) {
                    C1543400q9n c1543400q9n = c1543260q9Z.k;
                    if (c1543400q9n != null) {
                        BooleanParam booleanParam = c1543400q9n.LJJIIZI;
                        if (booleanParam == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("shouldUseWebTitle");
                        } else {
                            value = booleanParam.getValue();
                        }
                    }
                    if (Intrinsics.areEqual(value, Boolean.TRUE) && !TextUtils.isEmpty(str)) {
                        TextView titleView = c1543260q9Z.b.LIZIZ().getTitleView();
                        if (titleView != null) {
                            titleView.setText(str);
                        }
                        AppCompatTextView appCompatTextView = c1543260q9Z.e;
                        if (appCompatTextView != null) {
                            appCompatTextView.setText(str);
                        }
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onConsoleMessage(String str, int i, String str2) {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onConsoleMessage(str, i, str2);
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, int i, WebChromeClient.CustomViewCallback customViewCallback) {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    bulletWebChromeClient2.onShowCustomView(view, i, customViewCallback);
                }
            }

            public final boolean LJIIIIZZ(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    return bulletWebChromeClient2.onShowFileChooser(webView, valueCallback, fileChooserParams);
                }
                return false;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                boolean zLJIIIIZZ;
                String url = webView.getUrl();
                String name = C1543370q9k.class.getName();
                IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
                if (!TextUtils.isEmpty(url)) {
                    iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", name);
                }
                try {
                    try {
                        zLJIIIIZZ = LJIIIIZZ(webView, valueCallback, fileChooserParams);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.con.RifleCommonRootContainer$wrapWebChromeClientDelegate$1", "com_bytedance_ies_android_rifle_container_RifleCommonRootContainer$wrapWebChromeClientDelegate$1_com_ss_android_ugc_aweme_lancet_XBridgeLancet_onShowFileChooser", "java/lang/Exception", ProfileManager.VERSION);
                        if (!TextUtils.isEmpty(url)) {
                            zLJIIIIZZ = false;
                        } else {
                            return false;
                        }
                    }
                    if (!TextUtils.isEmpty(url)) {
                        iUITrackerServiceLIZ.removeJSBInfo();
                    }
                    return zLJIIIIZZ;
                } catch (Throwable th) {
                    if (!TextUtils.isEmpty(url)) {
                        iUITrackerServiceLIZ.removeJSBInfo();
                    }
                    throw th;
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    return bulletWebChromeClient2.onJsAlert(webView, str, str2, jsResult);
                }
                return false;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    return bulletWebChromeClient2.onJsBeforeUnload(webView, str, str2, jsResult);
                }
                return false;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    return bulletWebChromeClient2.onJsConfirm(webView, str, str2, jsResult);
                }
                return false;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
                BulletWebChromeClient bulletWebChromeClient2 = bulletWebChromeClient;
                if (bulletWebChromeClient2 != null) {
                    return bulletWebChromeClient2.onJsPrompt(webView, str, str2, str3, jsPromptResult);
                }
                return false;
            }
        });
        this.G = c1543340q9h;
        rifleLoaderBuilder.LJ.registerHolder(InterfaceC1542060q7d.class, c1543340q9h);
        OnContainerCloseCallback onContainerCloseCallback = rifleLoaderBuilder.LJIILL;
        if (onContainerCloseCallback != null) {
            this.x = onContainerCloseCallback;
        }
        Lazy lazy = rifleLoaderBuilder.LJJIII;
        KProperty[] kPropertyArr = RifleLoaderBuilder.LJJJIL;
        Map map = (Map) lazy.getValue();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                LJI().put(entry.getKey(), entry.getValue());
            }
        }
        this.w = rifleLoaderBuilder.LJJIJIIJIL;
        this.v = rifleLoaderBuilder.LJJIJIIJI;
        this.u = rifleLoaderBuilder.LJJIL;
        this.H.merge(rifleLoaderBuilder.LJ);
        this.I = rifleLoaderBuilder.LJJJ;
        this.f3407J = rifleLoaderBuilder.LIZ;
        if (viewGroup != null) {
            this.a = viewGroup;
        }
        InterfaceC1543990qAk interfaceC1543990qAk = this.R;
        if (interfaceC1543990qAk != null) {
            interfaceC1543990qAk.config();
        }
        InterfaceC1543990qAk interfaceC1543990qAk2 = this.S;
        if (interfaceC1543990qAk2 != null) {
            interfaceC1543990qAk2.config();
        }
        List<? extends Class<? extends IXResourceLoader>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C1529980po9.class);
        if (rifleLoaderBuilder.LJJIIZ != null) {
            listMutableListOf.add(C1530130poO.class);
        }
        ContextProviderFactory contextProviderFactory = this.H;
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setPriorityHigh(listMutableListOf);
        contextProviderFactory.registerHolder(CustomLoaderConfig.class, customLoaderConfig);
        IResourceLoadDepend iResourceLoadDepend = rifleLoaderBuilder.LJIIJ;
        if (iResourceLoadDepend == null || (geckoAccessKey = iResourceLoadDepend.getGeckoAccessKey()) == null) {
            geckoAccessKey = "";
        }
        this.f3410t = geckoAccessKey;
    }
}
