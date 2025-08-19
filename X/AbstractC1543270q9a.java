package X;

import Y.ACListenerS207S0000000_31;
import Y.ACListenerS43S0200000_31;
import Y.ACListenerS68S0100000_31;
import Y.AUListenerS215S0100000_31;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.event.BridgeEventCenter;
import com.bytedance.android.ad.bridges.event.EventType;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle;
import com.bytedance.android.ad.sdk.api.permission.IAdPermissionDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.sif.container.SifContainerActivity;
import com.bytedance.android.sif.event.SifAdLogUtils;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.android.sif.utils.SifUtils;
import com.bytedance.android.sif.views.popup.OperationButton;
import com.bytedance.android.sif.views.statusview.SifStatusView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.android.base.runtime.depend.DialogBuilder;
import com.bytedance.ies.android.base.runtime.depend.IHostStyleUIDepend;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q9a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1543270q9a implements InterfaceC1541530q6m {
    public static final /* synthetic */ int b1 = 0;
    public ISchemaModel A;
    public C1543410q9o B;
    public InterfaceC1543850qAW C;
    public InterfaceC1544050qAq D;
    public C1542640q8Z E;
    public C1548490qI0 F;
    public boolean G;
    public SSWebView H;
    public final Lazy H0;
    public IKitViewService I;

    /* renamed from: J, reason: collision with root package name */
    public View f3411J;
    public Activity K;
    public Context L;
    public InterfaceC1544030qAo L0;
    public BulletContainerView M;
    public final ContextProviderFactory N;

    /* renamed from: O, reason: collision with root package name */
    public String f3412O;
    public Bundle P;
    public final Lazy P0;
    public Boolean Q;
    public InterfaceC1543840qAV R;
    public long S;
    public final boolean T;
    public InterfaceC1544350qBK U;
    public final C1541800q7D V;
    public ILynxClientDelegate V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public C1544930qCG f3413X;

    /* renamed from: Y, reason: collision with root package name */
    public InterfaceC1543880qAZ f3414Y;
    public C1543430q9q Z;
    public String a;
    public SifStatusView b;
    public C1543480q9v c;
    public ACListenerS43S0200000_31 d;
    public boolean e;
    public boolean f;
    public String g;
    public long h;
    public String i;
    public boolean j;
    public boolean k;
    public final C1543610qA8 l;

    /* renamed from: m, reason: collision with root package name */
    public final C1543310q9e f3415m;
    public final C1543460q9t n;
    public final C1543630qAA o;
    public final C1543620qA9 p;
    public final C1542450q8G q;
    public final AtomicBoolean r;
    public final List<Pair<String, Object>> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f3416t;
    public final C1543350q9i u;
    public View v;
    public Space w;
    public AppCompatTextView x;
    public BDXContainerModel y;
    public BDXPageModel z;

    public abstract Pair<Boolean, InterfaceC1543880qAZ> LJII();

    public abstract int LJIIIIZZ();

    public void LJIILIIL() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onOpen() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final ILynxClientDelegate getLynxClient() {
        return this.V0;
    }

    @Override // X.InterfaceC1541530q6m
    public final IBulletActivityDelegate provideActivityDelegate() {
        return new C1542930q92(this);
    }

    public final void LJIILLIIL() {
        SifLogger.d("SifCommonRootContainer", "unbindDownload");
        View view = this.f3411J;
        if (view != null) {
            InterfaceC1543880qAZ second = LJII().getSecond();
            if (second != null) {
                second.LIZJ(view);
            }
            this.e = false;
        }
    }

    public final void LIZ() {
        View view;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindDownload isDownloadUnbind : ");
        sb.append(this.e);
        SifLogger.d("SifCommonRootContainer", StringBuilderCache.release(sb));
        if (!this.e && (view = this.f3411J) != null) {
            Pair<Boolean, InterfaceC1543880qAZ> pairLJII = LJII();
            InterfaceC1543880qAZ second = pairLJII.getSecond();
            if (second != null) {
                second.LIZ(view, this.H);
            }
            this.e = pairLJII.getFirst().booleanValue();
        }
    }

    public final void LIZIZ() {
        for (Map.Entry entry : ((HashMap) this.H0.getValue()).entrySet()) {
            Lazy<BridgeEventCenter> lazy = BridgeEventCenter.LIZIZ;
            C1513140pMz.LIZ().LIZJ((EventType) entry.getKey(), (InterfaceC1541580q6r) entry.getValue());
        }
        ((HashMap) this.H0.getValue()).clear();
    }

    public final void LJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        UIUtils.setViewVisibility(this.u.LIZIZ().getTitleBarRoot(), 8);
        UIUtils.setViewVisibility(this.w, 8);
        View view = this.f3411J;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybm)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    public final void LJIIIZ() {
        SSWebView sSWebView = this.H;
        if (sSWebView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(sSWebView)) {
            SSWebView sSWebView2 = this.H;
            if (sSWebView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(sSWebView2);
                return;
            }
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("method", this.i);
        Lazy lazy = SifLog.LIZ;
        C1541980q7V c1541980q7V = new C1541980q7V();
        c1541980q7V.LJFF = "h5_leave_detail";
        c1541980q7V.LIZJ(jSONObject);
        c1541980q7V.LJFF(false);
        this.U.onClosed();
    }

    public void LJIIL() {
        boolean zLJIILJJIL;
        LIZIZ();
        InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
        if (interfaceC1542160q7n != null) {
            C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
            if (c1542440q8F != null) {
                zLJIILJJIL = c1542440q8F.LJIILJJIL();
            } else {
                zLJIILJJIL = true;
            }
            interfaceC1542160q7n.LJJJJIZL(zLJIILJJIL);
        }
    }

    public final void LJIILL() {
        C1543390q9m c1543390q9m;
        C1542640q8Z c1542640q8Z;
        BulletContainerView bulletContainerView = this.M;
        if (bulletContainerView != null) {
            bulletContainerView.dispatchShowLoading();
        }
        if (this.E == null) {
            IBulletService iBulletService = ServiceCenter.Companion.instance().get("sif", IViewService.class);
            if (iBulletService instanceof C1542640q8Z) {
                c1542640q8Z = (C1542640q8Z) iBulletService;
            } else {
                c1542640q8Z = null;
            }
            this.E = c1542640q8Z;
        }
        C1542640q8Z c1542640q8Z2 = this.E;
        if (c1542640q8Z2 != null && (c1543390q9m = c1542640q8Z2.a) != null) {
            c1543390q9m.show();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewCreate() {
        IBulletLifeCycle iBulletLifeCycle;
        InterfaceC1541820q7F interfaceC1541820q7F;
        if (this.T && (interfaceC1541820q7F = (InterfaceC1541820q7F) BDASdkServiceManager.Companion.getService(InterfaceC1541820q7F.class, null)) != null) {
            interfaceC1541820q7F.LIZJ(this.V);
        }
        C1543430q9q c1543430q9q = this.Z;
        if (c1543430q9q != null && (iBulletLifeCycle = c1543430q9q.LJ) != null) {
            iBulletLifeCycle.onBulletViewCreate();
        }
        this.S = System.currentTimeMillis();
    }

    @Override // X.InterfaceC1541530q6m
    public final ViewGroup provideBulletContainer() {
        ViewGroup frameLayout;
        View view = this.f3411J;
        if (view == null || (frameLayout = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ya__res_0x7f0a9ef9)) == null) {
            Activity activity = this.K;
            if (activity != null) {
                frameLayout = new FrameLayout(activity);
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        return frameLayout;
    }

    public void LJ() {
        this.W = ProfileManager.VERSION;
        UIUtils.setViewVisibility(this.w, 8);
        UIUtils.setViewVisibility(this.v, 0);
        UIUtils.setViewVisibility(this.u.LIZIZ().getTitleBarRoot(), 0);
        AppCompatTextView appCompatTextView = this.x;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        C1543350q9i c1543350q9i = this.u;
        c1543350q9i.LIZ();
        ImageView backView = c1543350q9i.LIZIZ().getBackView();
        if (backView != null) {
            backView.setImageResource(R.drawable.__res_0x7f085bb4);
        }
        ImageView shareView = c1543350q9i.LIZIZ().getShareView();
        if (shareView != null) {
            shareView.setImageResource(R.drawable.__res_0x7f085bbf);
        }
        ImageView reportView = c1543350q9i.LIZIZ().getReportView();
        if (reportView != null) {
            reportView.setImageResource(R.drawable.__res_0x7f085bbc);
        }
    }

    public void LJFF() {
        BooleanParam hideNavBar;
        this.W = "3";
        BDXPageModel bDXPageModel = this.z;
        if (bDXPageModel != null && (hideNavBar = bDXPageModel.getHideNavBar()) != null && Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
            LJI();
            return;
        }
        UIUtils.setViewVisibility(this.w, 0);
        UIUtils.setViewVisibility(this.v, 8);
        AppCompatTextView appCompatTextView = this.x;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        BDXPageModel bDXPageModel2 = this.z;
        if (bDXPageModel2 != null) {
            this.u.LIZLLL(bDXPageModel2);
            ImageView backView = this.u.LIZIZ().getBackView();
            if (backView != null) {
                backView.setImageResource(R.drawable.__res_0x7f085bb5);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public final void onBulletViewRelease() throws JSONException {
        C1548490qI0 c1548490qI0;
        KitType kitType;
        boolean z;
        IBulletLifeCycle iBulletLifeCycle;
        InterfaceC1541820q7F interfaceC1541820q7F;
        if (this.T && (interfaceC1541820q7F = (InterfaceC1541820q7F) BDASdkServiceManager.Companion.getService(InterfaceC1541820q7F.class, null)) != null) {
            interfaceC1541820q7F.LIZIZ(this.V);
        }
        C1543430q9q c1543430q9q = this.Z;
        if (c1543430q9q != null && (iBulletLifeCycle = c1543430q9q.LJ) != null) {
            iBulletLifeCycle.onBulletViewRelease();
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.S;
        BulletContainerView bulletContainerView = this.M;
        if (bulletContainerView != null) {
            c1548490qI0 = (C1548490qI0) bulletContainerView.extraSchemaModelOfType(C1548490qI0.class);
        } else {
            c1548490qI0 = null;
        }
        IKitViewService iKitViewService = this.I;
        if (iKitViewService != null) {
            kitType = iKitViewService.getKitType();
        } else {
            kitType = null;
        }
        if (kitType == KitType.LYNX) {
            z = true;
        } else {
            z = false;
        }
        SifAdLogUtils.LIZIZ(c1548490qI0, jCurrentTimeMillis, z);
        C1542640q8Z c1542640q8Z = this.E;
        if (c1542640q8Z != null) {
            C1543390q9m c1543390q9m = c1542640q8Z.a;
            if (c1543390q9m != null) {
                ValueAnimator valueAnimator = c1543390q9m.d;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator valueAnimator2 = c1543390q9m.e;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                c1543390q9m.d = null;
                c1543390q9m.e = null;
            }
            c1542640q8Z.a = null;
        }
    }

    public void LIZLLL() {
        this.W = ProfileManager.VERSION;
        UIUtils.setViewVisibility(this.w, 8);
        UIUtils.setViewVisibility(this.v, 8);
        AppCompatTextView appCompatTextView = this.x;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        C1543350q9i c1543350q9i = this.u;
        c1543350q9i.LIZIZ().setTitleBarBackgroundColor(0);
        TextView titleView = c1543350q9i.LIZIZ().getTitleView();
        if (titleView != null) {
            titleView.setVisibility(8);
        }
        c1543350q9i.LIZIZ().getTitleBarRoot().setBackgroundColor(0);
        ImageView backView = c1543350q9i.LIZIZ().getBackView();
        if (backView != null) {
            backView.setImageResource(R.drawable.__res_0x7f085bb3);
        }
        ImageView closeAllView = c1543350q9i.LIZIZ().getCloseAllView();
        if (closeAllView != null) {
            closeAllView.setImageResource(R.drawable.__res_0x7f085bb7);
        }
        ImageView shareView = c1543350q9i.LIZIZ().getShareView();
        if (shareView != null) {
            shareView.setImageResource(R.drawable.__res_0x7f085bbe);
        }
        ImageView reportView = c1543350q9i.LIZIZ().getReportView();
        if (reportView != null) {
            reportView.setImageResource(R.drawable.__res_0x7f085bbb);
        }
        ImageView moreButtonView = c1543350q9i.LIZIZ().getMoreButtonView();
        if (moreButtonView != null) {
            moreButtonView.setImageResource(R.drawable.__res_0x7f085bb9);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void setLynxClient(ILynxClientDelegate iLynxClientDelegate) {
        this.V0 = iLynxClientDelegate;
    }

    @Override // X.InterfaceC1541530q6m
    public final ContextProviderFactory provideContextProviderFactory(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.N;
    }

    public final void LJIIJJI(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        String[] strArr = new String[2];
        strArr[0] = "platform = ";
        if (this.B != null) {
            str2 = "webview";
        } else {
            str2 = "unknown";
        }
        strArr[1] = str2;
        StringsKt.append(sb, strArr);
        StringsKt.append(sb, "status = ", str);
        StringsKt.append(sb, "module_name = ", "");
        StringsKt.append(sb, "url = ", this.a);
        ALog.d("bullet_container", sb.toString());
    }

    public final void onCloseEvent(C1513160pN1 c1513160pN1) {
        KitType kitType;
        KitType kitType2;
        Integer numValueOf;
        if (c1513160pN1 != null) {
            Integer num = c1513160pN1.LIZ;
            if (num != null && num.intValue() == 0) {
                return;
            }
            IKitViewService iKitViewService = this.I;
            Integer numValueOf2 = null;
            if (iKitViewService != null) {
                kitType = iKitViewService.getKitType();
            } else {
                kitType = null;
            }
            if (kitType == KitType.LYNX) {
                IKitViewService iKitViewService2 = this.I;
                if (iKitViewService2 != null) {
                    numValueOf = Integer.valueOf(iKitViewService2.hashCode());
                } else {
                    numValueOf = null;
                }
                if (Intrinsics.areEqual(numValueOf, c1513160pN1.LIZ)) {
                    this.U.onClosed();
                    return;
                }
            }
            IKitViewService iKitViewService3 = this.I;
            if (iKitViewService3 != null) {
                kitType2 = iKitViewService3.getKitType();
            } else {
                kitType2 = null;
            }
            if (kitType2 == KitType.WEB) {
                SSWebView sSWebView = this.H;
                if (sSWebView != null) {
                    numValueOf2 = Integer.valueOf(sSWebView.hashCode());
                }
                if (Intrinsics.areEqual(numValueOf2, c1513160pN1.LIZ)) {
                    this.U.onClosed();
                    return;
                }
            }
            if (!(this.K instanceof SifContainerActivity)) {
                return;
            }
            this.U.onClosed();
        }
    }

    @Override // X.InterfaceC1541530q6m
    public ViewGroup provideRootContainer(Context context) {
        SifStatusView sifStatusView;
        AppCompatTextView appCompatTextView;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.L == null) {
            this.L = context;
        }
        Space space = null;
        if (this.K != null) {
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            this.K = activity;
        }
        View viewLIZ = C1542350q86.LIZ(context, LJIIIIZZ(), null, false);
        this.f3411J = viewLIZ;
        if (viewLIZ != null) {
            sifStatusView = (SifStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ybd);
        } else {
            sifStatusView = null;
        }
        this.b = sifStatusView;
        View view = this.f3411J;
        if (view != null) {
            appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ya9);
        } else {
            appCompatTextView = null;
        }
        this.x = appCompatTextView;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        View view2 = this.f3411J;
        if (view2 != null) {
            space = (Space) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ybg);
        }
        this.w = space;
        if (space != null) {
            space.setBackgroundColor(0);
        }
        BDXPageModel bDXPageModel = this.z;
        if (bDXPageModel != null) {
            LJIIJ(bDXPageModel);
        }
        View view3 = this.f3411J;
        Intrinsics.checkNotNull(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) view3;
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0q7D] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0qA8] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0q9e] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0q9t] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0qAA] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0qA9] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0q8G] */
    public AbstractC1543270q9a(ContextProviderFactory bulletCoreContextProviderFactory) {
        Intrinsics.checkNotNullParameter(bulletCoreContextProviderFactory, "bulletCoreContextProviderFactory");
        this.g = "";
        this.k = true;
        this.l = new InterfaceC1541580q6r<InterfaceC1513170pN2>() { // from class: X.0qA8
            @Override // X.InterfaceC1541580q6r
            public final void LIZ(InterfaceC1513170pN2 eventMsg) {
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                if (eventMsg instanceof C1513160pN1) {
                    this.LIZ.onCloseEvent((C1513160pN1) eventMsg);
                }
            }
        };
        this.f3415m = new InterfaceC1541580q6r<InterfaceC1513170pN2>() { // from class: X.0q9e
            @Override // X.InterfaceC1541580q6r
            public final void LIZ(InterfaceC1513170pN2 eventMsg) {
                String asString;
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                if (eventMsg instanceof C1513180pN3) {
                    C1544930qCG c1544930qCG = this.LIZ.f3413X;
                    if (c1544930qCG != null) {
                        JSONObject jSONObject = ((C1513180pN3) eventMsg).LIZ;
                        String TAG = C1544930qCG.LJIIIZ;
                        try {
                            if (jSONObject == null) {
                                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                                SifLogger.d(TAG, "broad cast params is null");
                            } else {
                                JsonObject asJsonObject = new JsonParser().parse(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).getAsJsonObject();
                                JsonElement jsonElement = asJsonObject.get("eventName");
                                C1098390ea2[] c1098390ea2Arr = null;
                                if (jsonElement != null) {
                                    asString = jsonElement.getAsString();
                                } else {
                                    asString = null;
                                }
                                if (Intrinsics.areEqual(asString, "disableIntercept")) {
                                    JsonElement jsonElement2 = asJsonObject.get("data");
                                    if (jsonElement2 != null) {
                                        try {
                                            c1098390ea2Arr = (C1098390ea2[]) ((Gson) SifUtils.LIZ.getValue()).fromJson(jsonElement2, C1098390ea2[].class);
                                        } catch (JsonSyntaxException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.sif.con.WebViewTouchDelegate", "handleJsBroadcastEvent$sif_impl_core_release", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                                        }
                                    }
                                    c1544930qCG.LJ = c1098390ea2Arr;
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.sif.con.WebViewTouchDelegate", "handleJsBroadcastEvent$sif_impl_core_release", "java/lang/Throwable", ProfileManager.VERSION);
                            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                            SifLogger.e(TAG, "handleJsBroadcastEvent failed", th);
                        }
                    }
                    BulletContainerView bulletContainerView = this.LIZ.M;
                    if (bulletContainerView != null) {
                        bulletContainerView.onEvent(new IEvent(eventMsg) { // from class: X.0pVZ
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
                                this.LIZ = ((C1513180pN3) eventMsg).LIZ;
                            }
                        });
                    }
                }
            }
        };
        this.n = new InterfaceC1541580q6r<InterfaceC1513170pN2>() { // from class: X.0q9t
            @Override // X.InterfaceC1541580q6r
            public final void LIZ(InterfaceC1513170pN2 eventMsg) {
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                if (eventMsg instanceof C1544110qAw) {
                    C1544110qAw c1544110qAw = (C1544110qAw) eventMsg;
                    if (c1544110qAw.LIZ != null) {
                        this.LIZ.getClass();
                        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
                        if ((c1542440q8F != null && !c1542440q8F.LJ()) || !Intrinsics.areEqual(c1544110qAw.LIZ, "3") || !Intrinsics.areEqual(ProfileManager.VERSION, this.LIZ.W)) {
                            return;
                        }
                        this.LIZ.LJFF();
                    }
                }
            }
        };
        this.o = new InterfaceC1541580q6r<InterfaceC1513170pN2>() { // from class: X.0qAA
            @Override // X.InterfaceC1541580q6r
            public final void LIZ(InterfaceC1513170pN2 eventMsg) {
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                InterfaceC1544030qAo interfaceC1544030qAo = this.LIZ.L0;
                if (interfaceC1544030qAo != null) {
                    interfaceC1544030qAo.showLoading();
                }
            }
        };
        this.p = new InterfaceC1541580q6r<InterfaceC1513170pN2>() { // from class: X.0qA9
            @Override // X.InterfaceC1541580q6r
            public final void LIZ(InterfaceC1513170pN2 eventMsg) {
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                InterfaceC1544030qAo interfaceC1544030qAo = this.LIZ.L0;
                if (interfaceC1544030qAo != null) {
                    interfaceC1544030qAo.hideLoading();
                }
            }
        };
        this.q = new InterfaceC1541580q6r<InterfaceC1513170pN2>() { // from class: X.0q8G
            @Override // X.InterfaceC1541580q6r
            public final void LIZ(InterfaceC1513170pN2 eventMsg) {
                C1542440q8F c1542440q8F;
                List<String> listLJIL;
                Intrinsics.checkNotNullParameter(eventMsg, "eventMsg");
                if (!(eventMsg instanceof C1513150pN0) || !this.LIZ.G) {
                    return;
                }
                C1513150pN0 c1513150pN0 = (C1513150pN0) eventMsg;
                if (Intrinsics.areEqual(c1513150pN0.LIZJ, "openBrowser") && (c1542440q8F = C19567211aF.LIZ.get()) != null && (listLJIL = c1542440q8F.LJIL()) != null) {
                    Iterator<String> it = listLJIL.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (StringsKt__StringsJVMKt.startsWith$default(c1513150pN0.LIZ, it.next(), false, 2, null)) {
                            String originalUrl = c1513150pN0.LIZ;
                            Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
                            Intrinsics.checkNotNullExpressionValue(Uri.parse(originalUrl).buildUpon().appendQueryParameter("from_open_browser_jsb", ProfileManager.VERSION).build().toString(), "newUri.toString()");
                            break;
                        }
                    }
                }
                AbstractC1543270q9a abstractC1543270q9a = this.LIZ;
                Activity activity = abstractC1543270q9a.K;
                String url = c1513150pN0.LIZ;
                C1548490qI0 c1548490qI0 = c1513150pN0.LIZIZ;
                if (c1548490qI0 == null) {
                    c1548490qI0 = abstractC1543270q9a.F;
                }
                Intrinsics.checkNotNullParameter(url, "url");
                if (activity != null && !TextUtils.isEmpty(url)) {
                    try {
                        C1557850qX6.LIZIZ(activity, C1557850qX6.LIZ(url, c1548490qI0)).LIZ();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sif.ut.SifOpenUtils", "openAdLpLinks", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        };
        this.r = new AtomicBoolean(false);
        this.s = new ArrayList();
        this.u = new C1543350q9i();
        this.N = new ContextProviderFactory();
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        this.T = c1542440q8F != null ? c1542440q8F.LJIIJ() : false;
        this.U = new InterfaceC1544350qBK() { // from class: X.0qAT
            @Override // X.InterfaceC1544350qBK
            public final void onClosed() {
                Activity activity = this.LIZ.K;
                if (activity != null) {
                    activity.finish();
                }
            }
        };
        this.V = new C0HDU() { // from class: X.0q7D
            @Override // X.C0HDU
            public final void LIZ() throws JSONException {
                C1548490qI0 c1548490qI0;
                BulletContainerView bulletContainerView = this.LIZ.M;
                if (bulletContainerView != null) {
                    c1548490qI0 = (C1548490qI0) bulletContainerView.extraSchemaModelOfType(C1548490qI0.class);
                } else {
                    c1548490qI0 = null;
                }
                SifAdLogUtils.LIZ(c1548490qI0, SifAdLogUtils.DisplayType.FULL_SCREEN);
            }
        };
        this.W = "";
        this.H0 = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(80));
        this.P0 = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 73));
    }

    public final void LJIIJ(BDXPageModel uiModel) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(uiModel, "uiModel");
        if (this.j) {
            uiModel.setHideNavBar(new BooleanParam(Boolean.FALSE));
            C1542390q8A.LIZ.getClass();
            C1542390q8A.LIZJ = true;
        }
        Context context = this.L;
        if (context != null) {
            C1543350q9i c1543350q9i = this.u;
            Uri EMPTY = Uri.EMPTY;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            c1543350q9i.initWithParams(context, EMPTY, uiModel);
            AppCompatTextView appCompatTextView = this.x;
            if (appCompatTextView != null) {
                String value = uiModel.getTitle().getValue();
                if (value == null) {
                    value = "";
                }
                appCompatTextView.setText(value);
            }
            View view = this.f3411J;
            if (view != null && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybm)) != null) {
                if (viewGroup.getChildCount() > 1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(viewGroup, 1, viewGroup.getChildCount() - 1);
                }
                viewGroup.addView(this.u.LIZIZ().getTitleBarRoot());
            }
        }
        this.u.setBackListener(new ACListenerS68S0100000_31(this, 3));
        this.u.setCloseAllListener(new ACListenerS68S0100000_31(this, 4));
        IBulletViewProvider.IBulletTitleBar iBulletTitleBarLIZIZ = this.u.LIZIZ();
        Integer value2 = uiModel.getNavBarColor().getValue();
        if (value2 != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = value2.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(iBulletTitleBarLIZIZ.getTitleBarRoot().getContext(), R.color.__res_0x7f061a66);
        }
        iBulletTitleBarLIZIZ.setTitleBarBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        ImageView reportView = iBulletTitleBarLIZIZ.getReportView();
        if (reportView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(reportView, new ACListenerS68S0100000_31(this, 5));
        }
        ImageView shareView = iBulletTitleBarLIZIZ.getShareView();
        if (shareView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shareView, new ACListenerS68S0100000_31(this, 0));
        }
        ImageView moreButtonView = iBulletTitleBarLIZIZ.getMoreButtonView();
        if (moreButtonView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(moreButtonView, new ACListenerS68S0100000_31(this, 1));
        }
        if (Intrinsics.areEqual(uiModel.getHideNavBar().getValue(), Boolean.TRUE)) {
            UIUtils.setViewVisibility(this.u.LIZIZ().getTitleBarRoot(), 8);
            UIUtils.setViewVisibility(this.w, 8);
            View view2 = this.f3411J;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ybm)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                return;
            }
            return;
        }
        UIUtils.setViewVisibility(this.u.LIZIZ().getTitleBarRoot(), 0);
        UIUtils.setViewVisibility(this.w, 0);
        View view3 = this.f3411J;
        if (view3 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ybm)) == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onFallback(Uri uri, Throwable e) {
        IBulletLifeCycle iBulletLifeCycle;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
        if (interfaceC1542160q7n != null) {
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC1542160q7n.LJIJ(message);
        }
        C1543430q9q c1543430q9q = this.Z;
        if (c1543430q9q != null && (iBulletLifeCycle = c1543430q9q.LJ) != null) {
            iBulletLifeCycle.onFallback(uri, e);
        }
        this.j = true;
        LJIILL();
    }

    public final void LJIILJJIL(EventType eventType, InterfaceC1541580q6r<InterfaceC1513170pN2> eventCallback) {
        InterfaceC1541580q6r<InterfaceC1513170pN2> interfaceC1541580q6r = (InterfaceC1541580q6r) ((HashMap) this.H0.getValue()).get(eventType);
        if (interfaceC1541580q6r != null) {
            Lazy<BridgeEventCenter> lazy = BridgeEventCenter.LIZIZ;
            C1513140pMz.LIZ().LIZJ(eventType, interfaceC1541580q6r);
        }
        Lazy<BridgeEventCenter> lazy2 = BridgeEventCenter.LIZIZ;
        BridgeEventCenter bridgeEventCenterLIZ = C1513140pMz.LIZ();
        synchronized (bridgeEventCenterLIZ) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(eventCallback, "eventCallback");
            bridgeEventCenterLIZ.LIZIZ(eventType, eventCallback, (Map) bridgeEventCenterLIZ.LIZ.getValue());
        }
        ((HashMap) this.H0.getValue()).put(eventType, eventCallback);
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
        String sessionId;
        IBulletLifeCycle iBulletLifeCycle;
        Intrinsics.checkNotNullParameter(uri, "uri");
        C1542440q8F c1542440q8F = C19567211aF.LIZ.get();
        Boolean boolValueOf = null;
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJIIL());
        }
        if (C0KXG.LIZ(boolValueOf)) {
            C1542390q8A.LIZ.getClass();
            if (C1542390q8A.LIZJ) {
                LJIILL();
            }
        }
        this.j = false;
        this.a = uri.toString();
        C1543430q9q c1543430q9q = this.Z;
        if (c1543430q9q != null && (iBulletLifeCycle = c1543430q9q.LJ) != null) {
            iBulletLifeCycle.onLoadStart(uri, iBulletContainer);
        }
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        if (iBulletContainer == null || (sessionId = iBulletContainer.getSessionId()) == null) {
            sessionId = "";
        }
        containerStandardMonitorWrapper.getClass();
        ContainerStandardMonitorWrapper.LIZ(sessionId, "enable_sif_monitor", ProfileManager.VERSION);
        InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
        if (interfaceC1542160q7n != null) {
            interfaceC1542160q7n.LJJIJLIJ();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
        KitType kitType;
        C1543430q9q c1543430q9q;
        IBulletLifeCycle iBulletLifeCycle;
        Intrinsics.checkNotNullParameter(uri, "uri");
        SifStatusView sifStatusView = this.b;
        if (sifStatusView != null) {
            sifStatusView.setVisibility(8);
        }
        this.a = uri.toString();
        InterfaceC1543830qAU interfaceC1543830qAU = (InterfaceC1543830qAU) this.P0.getValue();
        if (interfaceC1543830qAU != null) {
            interfaceC1543830qAU.onLoadUriSuccess(uri, iKitViewService);
        }
        if (!Intrinsics.areEqual(this.Q, Boolean.TRUE) && (c1543430q9q = this.Z) != null && (iBulletLifeCycle = c1543430q9q.LJ) != null) {
            iBulletLifeCycle.onLoadUriSuccess(uri, iKitViewService);
        }
        InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
        if (interfaceC1542160q7n != null) {
            if (iKitViewService != null) {
                kitType = iKitViewService.getKitType();
            } else {
                kitType = null;
            }
            interfaceC1542160q7n.LJIILLIIL(true, kitType, "");
        }
        BulletContainerView bulletContainerView = this.M;
        if (bulletContainerView != null) {
            bulletContainerView.dispatchHideLoading();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.r.set(true);
        if (this.r.get()) {
            List<Pair> list = CollectionsKt___CollectionsKt.toList(this.s);
            ((ArrayList) this.s).clear();
            for (Pair pair : list) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (!this.r.get()) {
                    ((ArrayList) this.s).add(TuplesKt.to(str, second));
                } else {
                    IKitViewService iKitViewService2 = this.I;
                    if (iKitViewService2 != null) {
                        iKitViewService2.sendEvent(str, second);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public final void onLoadFail(Uri uri, Throwable e) {
        SccConfig.SccLevel sccLevel;
        C1543390q9m c1543390q9m;
        IBulletLifeCycle iBulletLifeCycle;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail");
        sb.append(e.getMessage());
        KitType kitType = null;
        SifLogger.e("SifCommonRootContainer", StringBuilderCache.release(sb), null);
        IKitViewService iKitViewService = this.I;
        if (iKitViewService != null) {
            sccLevel = iKitViewService.getSccLevel();
        } else {
            sccLevel = null;
        }
        if (sccLevel == SccConfig.SccLevel.SAFE) {
            SifStatusView sifStatusView = this.b;
            if (sifStatusView != null) {
                sifStatusView.setVisibility(0);
                sifStatusView.setStatus(2);
            }
            SifStatusView sifStatusView2 = this.b;
            if (sifStatusView2 != null) {
                sifStatusView2.setVisibility(0);
            }
        }
        C1543430q9q c1543430q9q = this.Z;
        if (c1543430q9q != null && (iBulletLifeCycle = c1543430q9q.LJ) != null) {
            iBulletLifeCycle.onLoadFail(uri, e);
        }
        BulletContainerView bulletContainerView = this.M;
        if (bulletContainerView != null) {
            bulletContainerView.dispatchHideLoading();
        }
        C1542640q8Z c1542640q8Z = this.E;
        if (c1542640q8Z != null && (c1543390q9m = c1542640q8Z.a) != null) {
            c1543390q9m.hide();
        }
        InterfaceC1542160q7n interfaceC1542160q7n = (InterfaceC1542160q7n) ServiceCenter.Companion.instance().get("sif", InterfaceC1542160q7n.class);
        if (interfaceC1542160q7n != null) {
            IKitViewService iKitViewService2 = this.I;
            if (iKitViewService2 != null) {
                kitType = iKitViewService2.getKitType();
            }
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            interfaceC1542160q7n.LJIILLIIL(false, kitType, message);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0qA3] */
    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onKitViewCreate(android.net.Uri r9, com.bytedance.ies.bullet.service.base.IKitViewService r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1543270q9a.onKitViewCreate(android.net.Uri, com.bytedance.ies.bullet.service.base.IKitViewService):void");
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
        Boolean boolValueOf;
        CommonExtraParamsBundle commonExtraParamsBundle;
        String value;
        IBulletLifeCycle iBulletLifeCycle;
        BooleanParam hideNavBar;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Activity activity;
        BDXPageModel bDXPageModel;
        C1543410q9o c1543410q9o;
        C1543410q9o c1543410q9o2;
        StringParam title;
        C1543480q9v c1543480q9v;
        C1543430q9q c1543430q9q;
        InterfaceC1544330qBI interfaceC1544330qBI;
        boolean z;
        List<String> listLJJII;
        BDXPageModel bDXPageModel2;
        ISchemaMutableData iSchemaMutableData;
        BDXContainerModel bDXContainerModel;
        IServiceContext serviceContext;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
        this.I = iKitViewService;
        BulletContainerView bulletContainerView = this.M;
        if (bulletContainerView != null && (serviceContext = bulletContainerView.getServiceContext()) != null) {
            serviceContext.putDependency(InterfaceC1530100poL.class, new InterfaceC1530100poL() { // from class: X.0qAg
                @Override // X.InterfaceC1530100poL
                public final String LIZ() {
                    return this.LIZ.g;
                }
            });
        }
        C19567211aF c19567211aF = C19567211aF.LIZ;
        C1542440q8F c1542440q8F = c19567211aF.get();
        BooleanParam booleanParam = null;
        if (c1542440q8F != null) {
            boolValueOf = Boolean.valueOf(c1542440q8F.LJIIL());
        } else {
            boolValueOf = null;
        }
        if (C0KXG.LIZ(boolValueOf)) {
            C1542390q8A.LIZ.getClass();
            if (C1542390q8A.LIZJ) {
                ISchemaData iSchemaData = schemaModelUnion.LIZ;
                if ((iSchemaData instanceof ISchemaMutableData) && (iSchemaMutableData = (ISchemaMutableData) iSchemaData) != null) {
                    iSchemaMutableData.removeParam("show_loading");
                    Bundle bundle = iSchemaMutableData.getBundle();
                    if (bundle != null) {
                        bundle.putBoolean("show_loading", true);
                    }
                    ISchemaModel iSchemaModel = schemaModelUnion.LIZIZ;
                    if ((iSchemaModel instanceof BDXContainerModel) && (bDXContainerModel = (BDXContainerModel) iSchemaModel) != null) {
                        bDXContainerModel.LJIILL = new BooleanParam(schemaModelUnion.LIZ, "show_loading", Boolean.TRUE);
                    }
                }
            }
        }
        ISchemaModel iSchemaModel2 = schemaModelUnion.LIZJ;
        if ((iSchemaModel2 instanceof BDXPageModel) && (bDXPageModel2 = (BDXPageModel) iSchemaModel2) != null) {
            this.z = bDXPageModel2;
        }
        ISchemaModel kitModel = schemaModelUnion.getKitModel();
        this.A = kitModel;
        if (kitModel instanceof C1543410q9o) {
            this.B = (C1543410q9o) kitModel;
        } else if (kitModel instanceof BDXLynxKitModel) {
        }
        BulletContainerView bulletContainerView2 = this.M;
        if (bulletContainerView2 != null) {
            commonExtraParamsBundle = (CommonExtraParamsBundle) bulletContainerView2.extraSchemaModelOfType(CommonExtraParamsBundle.class);
        } else {
            commonExtraParamsBundle = null;
        }
        if (commonExtraParamsBundle != null) {
            StringParam stringParam = commonExtraParamsBundle.LJFF;
            if (stringParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disablePopGesture");
                stringParam = null;
            }
            if (Intrinsics.areEqual("0", stringParam.getValue())) {
                commonExtraParamsBundle.LJI = true;
            } else {
                StringParam stringParam2 = commonExtraParamsBundle.LJFF;
                if (stringParam2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disablePopGesture");
                    stringParam2 = null;
                }
                if (Intrinsics.areEqual(ProfileManager.VERSION, stringParam2.getValue())) {
                    commonExtraParamsBundle.LJI = false;
                }
            }
            if (uri.isHierarchical()) {
                C1542440q8F c1542440q8F2 = c19567211aF.get();
                if (c1542440q8F2 != null && (listLJJII = c1542440q8F2.LJJII()) != null && CollectionsKt___CollectionsKt.contains(listLJJII, uri.getHost())) {
                    z = false;
                } else {
                    z = true;
                }
                commonExtraParamsBundle.LJI = z;
            }
            if (commonExtraParamsBundle.LJI && (c1543430q9q = this.Z) != null && (interfaceC1544330qBI = c1543430q9q.LJIIIZ) != null) {
                interfaceC1544330qBI.disableSwipe();
            }
        }
        Activity activity2 = this.K;
        if (activity2 != null) {
            if (this.d == null) {
                this.d = new ACListenerS43S0200000_31(this, activity2, 1);
            }
            this.c = new C1543480q9v(activity2, this.d);
            C1543410q9o c1543410q9o3 = this.B;
            if (c1543410q9o3 != null) {
                BooleanParam booleanParam2 = c1543410q9o3.LJJIJ;
                if (booleanParam2 != null) {
                    if (Intrinsics.areEqual(booleanParam2.getValue(), Boolean.TRUE) && (c1543480q9v = this.c) != null && !StringUtils.isEmpty("copylink")) {
                        OperationButton[] operationButtonArrValues = OperationButton.values();
                        int length = operationButtonArrValues.length;
                        int i = 0;
                        while (true) {
                            if (i >= length) {
                                break;
                            }
                            OperationButton operationButton = operationButtonArrValues[i];
                            if (TextUtils.equals("copylink", operationButton.key)) {
                                int i2 = operationButton.id;
                                if (i2 > 0) {
                                    UIUtils.setViewVisibility(c1543480q9v.LJFF.findViewById(i2), 8);
                                    if (c1543480q9v.LJ == null) {
                                        c1543480q9v.LJ = new ArrayList();
                                    }
                                    if (!((ArrayList) c1543480q9v.LJ).contains(Integer.valueOf(i2))) {
                                        ((ArrayList) c1543480q9v.LJ).add(Integer.valueOf(i2));
                                    }
                                }
                            } else {
                                i++;
                            }
                        }
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("copyLinkAction");
                }
            }
        }
        BDXPageModel bDXPageModel3 = this.z;
        if (bDXPageModel3 != null && (title = bDXPageModel3.getTitle()) != null) {
            value = title.getValue();
        } else {
            value = null;
        }
        if (TextUtils.isEmpty(value) && (c1543410q9o2 = this.B) != null) {
            StringParam stringParam3 = c1543410q9o2.LJJ;
            if (stringParam3 != null) {
                BDXPageModel bDXPageModel4 = this.z;
                if (bDXPageModel4 != null) {
                    bDXPageModel4.setTitle(stringParam3);
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("bundleWebTitle");
            }
        }
        C1543410q9o c1543410q9o4 = this.B;
        if (c1543410q9o4 != null) {
            BooleanParam booleanParam3 = c1543410q9o4.LJJIIZI;
            if (booleanParam3 != null) {
                if (Intrinsics.areEqual(booleanParam3.getValue(), Boolean.TRUE) && (c1543410q9o = this.B) != null) {
                    c1543410q9o.LJJIIZ = new BooleanParam(Boolean.FALSE);
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("shouldUseImmersiveMode");
            }
        }
        BDXPageModel bDXPageModel5 = this.z;
        if (bDXPageModel5 != null) {
            LJIIJ(bDXPageModel5);
        }
        C2142708Kw c2142708Kw = this.u.LJ;
        if (c2142708Kw != null && (bDXPageModel = this.z) != null) {
            InterfaceC1543840qAV interfaceC1543840qAV = this.R;
            if (interfaceC1543840qAV != null) {
                interfaceC1543840qAV.LIZIZ(c2142708Kw, bDXPageModel);
            }
            InterfaceC1543840qAV interfaceC1543840qAV2 = this.R;
            if (interfaceC1543840qAV2 != null && interfaceC1543840qAV2.LIZ(c2142708Kw.getRightCustomLayout(), bDXPageModel)) {
                this.f3416t = true;
                c2142708Kw.setRightBtnVisibility(c2142708Kw.getRightCustomLayout());
            }
        }
        C1543410q9o c1543410q9o5 = this.B;
        if (c1543410q9o5 != null) {
            BooleanParam booleanParam4 = c1543410q9o5.LJJI;
            if (booleanParam4 != null) {
                booleanParam = booleanParam4;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("showNotOfficialDialog");
            }
            Boolean value2 = booleanParam.getValue();
            if (value2 != null && value2.booleanValue() && (activity = this.K) != null && !activity.isFinishing()) {
                DialogBuilder dialogBuilder = new DialogBuilder(activity, null, activity.getString(R.string.__res_0x7f1183bd), null, null, activity.getString(R.string.__res_0x7f1183bb), new ACListenerS207S0000000_31(0), null, true);
                IHostStyleUIDepend iHostStyleUIDepend = C1544500qBZ.LJ;
                if (iHostStyleUIDepend == null || iHostStyleUIDepend.showDialog(dialogBuilder) == null) {
                    Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(dialogBuilder.getContext()).setTitle(dialogBuilder.getTitle()).setMessage(dialogBuilder.getMessage()).setPositiveButton(dialogBuilder.getPositiveBtnText(), dialogBuilder.getPositiveClickListener()).setNegativeButton(dialogBuilder.getNegativeBtnText(), dialogBuilder.getNegativeClickListener()).setOnCancelListener(dialogBuilder.getCancelListener())), "Builder(dialogBuilder.co…)\n                .show()");
                }
            }
        }
        BDXPageModel bDXPageModel6 = this.z;
        if (bDXPageModel6 != null && (hideNavBar = bDXPageModel6.getHideNavBar()) != null && Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
            UIUtils.setViewVisibility(this.w, 8);
            View view = this.f3411J;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ybm)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        C1543430q9q c1543430q9q2 = this.Z;
        if (c1543430q9q2 != null && (iBulletLifeCycle = c1543430q9q2.LJ) != null) {
            iBulletLifeCycle.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0q9l] */
    public final void LIZJ(Context context, SifLoaderBuilder sifLoaderBuilder, boolean z, ViewGroup viewGroup) {
        String geckoAccessKey;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sifLoaderBuilder, "sifLoaderBuilder");
        this.L = context;
        Activity activity = null;
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        this.K = activity;
        this.Q = Boolean.valueOf(z);
        this.R = sifLoaderBuilder.LJIL;
        C1543430q9q c1543430q9q = new C1543430q9q(sifLoaderBuilder, sifLoaderBuilder.LJI, new BulletWebChromeClient() { // from class: X.0q9l
            public View a;

            @Override // android.webkit.WebChromeClient
            public final void onHideCustomView() {
                BooleanParam hideNavBar;
                IntegerParam titleBarStyle;
                Integer value;
                ViewGroup viewGroup2;
                View view = this.b.f3411J;
                if (view != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ya__res_0x7f0a9ef9)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, this.a);
                }
                this.a = null;
                AbstractC1543270q9a abstractC1543270q9a = this.b;
                C1543410q9o c1543410q9o = abstractC1543270q9a.B;
                if (c1543410q9o != null) {
                    BooleanParam booleanParam = c1543410q9o.LJJIIZ;
                    if (booleanParam != null) {
                        if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE)) {
                            BDXPageModel bDXPageModel = abstractC1543270q9a.z;
                            if (bDXPageModel != null && (titleBarStyle = bDXPageModel.getTitleBarStyle()) != null && (value = titleBarStyle.getValue()) != null && value.intValue() == 1) {
                                abstractC1543270q9a.LJ();
                                return;
                            }
                            BDXPageModel bDXPageModel2 = abstractC1543270q9a.z;
                            if (bDXPageModel2 != null && (hideNavBar = bDXPageModel2.getHideNavBar()) != null && Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
                                return;
                            }
                            UIUtils.setViewVisibility(abstractC1543270q9a.u.LIZIZ().getTitleBarRoot(), 0);
                            UIUtils.setViewVisibility(abstractC1543270q9a.w, 0);
                            return;
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("useOrdinaryWeb");
                    }
                }
                abstractC1543270q9a.LIZLLL();
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final void onPermissionRequest(final PermissionRequest permissionRequest) {
                IAdPermissionDepend iAdPermissionDepend;
                Object[] objArr = {permissionRequest};
                if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
                    extraInfo.setHashTokenValue(-251188762);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102604, "com/bytedance/android/sif/container/SifCommonRootContainer$createChromeClientDelegate$1", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                final Activity activity2 = this.b.K;
                if (activity2 != null && permissionRequest != null) {
                    final ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    String[] resources = permissionRequest.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "request.resources");
                    for (String it : resources) {
                        if (Intrinsics.areEqual(it, "android.webkit.resource.VIDEO_CAPTURE")) {
                            Intrinsics.checkNotNullExpressionValue(it, "it");
                            arrayList.add(it);
                            arrayList2.add("android.permission.CAMERA");
                        }
                        if (Intrinsics.areEqual(it, "android.webkit.resource.AUDIO_CAPTURE")) {
                            Intrinsics.checkNotNullExpressionValue(it, "it");
                            arrayList.add(it);
                            arrayList2.add("android.permission.RECORD_AUDIO");
                        }
                    }
                    if (!arrayList2.isEmpty() && (iAdPermissionDepend = (IAdPermissionDepend) ExtensionsKt.LIZ(IAdPermissionDepend.class)) != null) {
                        if (iAdPermissionDepend.hasPermissions(activity2, arrayList2)) {
                            C1543650qAC.LIZIZ(activity2, permissionRequest, arrayList);
                        } else {
                            iAdPermissionDepend.requestPermission(activity2, arrayList2, new C0KY8() { // from class: X.0qAB
                                @Override // X.C0KY8
                                public final void onResult(boolean z2, List<String> grantedList, List<String> deniedList) {
                                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                                    if (z2) {
                                        C1543650qAC.LIZIZ(activity2, permissionRequest, arrayList);
                                    }
                                }
                            });
                        }
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                ViewGroup viewGroup2;
                this.a = view;
                View view2 = this.b.f3411J;
                if (view2 != null && (viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ya__res_0x7f0a9ef9)) != null) {
                    viewGroup2.addView(this.a);
                }
                this.b.LJI();
            }

            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView, int i) {
                C1543390q9m c1543390q9m;
                C1542640q8Z c1542640q8Z = this.b.E;
                if (c1542640q8Z != null && (c1543390q9m = c1542640q8Z.a) != null) {
                    C1544410qBQ c1544410qBQ = c1543390q9m.a;
                    if (!c1543390q9m.c) {
                        ValueAnimator valueAnimator = c1543390q9m.d;
                        if (valueAnimator != null) {
                            valueAnimator.addUpdateListener(new AUListenerS215S0100000_31(c1544410qBQ, 1));
                        }
                        ValueAnimator valueAnimator2 = c1543390q9m.d;
                        if (valueAnimator2 != null) {
                            valueAnimator2.start();
                        }
                        c1543390q9m.c = true;
                    }
                    if (i == 100) {
                        ValueAnimator valueAnimator3 = c1543390q9m.d;
                        if (valueAnimator3 != null) {
                            valueAnimator3.cancel();
                        }
                        float progress = c1544410qBQ.getProgress() / 100;
                        if (!c1543390q9m.b) {
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(progress, 1.0f);
                            valueAnimatorOfFloat.setDuration(300L);
                            valueAnimatorOfFloat.addUpdateListener(new AUListenerS215S0100000_31(c1543390q9m, 2));
                            valueAnimatorOfFloat.start();
                            c1543390q9m.e = valueAnimatorOfFloat;
                            c1543390q9m.b = true;
                        }
                    }
                }
            }

            @Override // android.webkit.WebChromeClient
            public final void onReceivedTitle(WebView view, String str) {
                String str2;
                C1543410q9o c1543410q9o;
                Intrinsics.checkNotNullParameter(view, "view");
                AbstractC1543270q9a abstractC1543270q9a = this.b;
                abstractC1543270q9a.getClass();
                int i = C1531990prO.LIZ;
                if (str != null) {
                    str.toString();
                    str2 = str;
                } else {
                    str2 = "";
                }
                if (!StringsKt__StringsJVMKt.startsWith$default(str2, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str2, "https://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str2, "about:", false, 2, null) && (c1543410q9o = abstractC1543270q9a.B) != null) {
                    BooleanParam booleanParam = c1543410q9o.LJJIIJ;
                    if (booleanParam != null) {
                        if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE) && !TextUtils.isEmpty(str)) {
                            TextView titleView = abstractC1543270q9a.u.LIZIZ().getTitleView();
                            if (titleView != null) {
                                titleView.setText(str);
                            }
                            AppCompatTextView appCompatTextView = abstractC1543270q9a.x;
                            if (appCompatTextView != null) {
                                appCompatTextView.setText(str);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("shouldUseWebTitle");
                }
            }
        });
        this.Z = c1543430q9q;
        sifLoaderBuilder.LJFF.registerHolder(InterfaceC1543700qAH.class, c1543430q9q);
        sifLoaderBuilder.LJFF.registerHolder(InterfaceC1544490qBY.class, new InterfaceC1544490qBY() { // from class: X.0q9w
            @Override // X.InterfaceC1544490qBY
            public final void LIZ() {
                AbstractC1543270q9a abstractC1543270q9a = this.LIZ;
                SSWebView sSWebView = abstractC1543270q9a.H;
                if (sSWebView != null && GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(sSWebView)) {
                    UIUtils.setViewVisibility(abstractC1543270q9a.u.LIZIZ().getCloseAllView(), 0);
                } else {
                    UIUtils.setViewVisibility(abstractC1543270q9a.u.LIZIZ().getCloseAllView(), 8);
                }
            }
        });
        InterfaceC1544350qBK interfaceC1544350qBK = sifLoaderBuilder.LJIIJJI;
        if (interfaceC1544350qBK != null) {
            this.U = interfaceC1544350qBK;
        }
        Map map = (Map) sifLoaderBuilder.LJIJ.getValue();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                ((HashMap) this.H0.getValue()).put(entry.getKey(), entry.getValue());
            }
        }
        this.D = sifLoaderBuilder.LJIJJLI;
        this.C = sifLoaderBuilder.LJJ;
        this.N.merge(sifLoaderBuilder.LJFF);
        this.f3412O = sifLoaderBuilder.LIZ;
        this.P = sifLoaderBuilder.LIZJ;
        if (viewGroup != null) {
            this.f3411J = viewGroup;
        }
        InterfaceC1543830qAU interfaceC1543830qAU = (InterfaceC1543830qAU) this.P0.getValue();
        if (interfaceC1543830qAU != null) {
            interfaceC1543830qAU.LIZ(context, sifLoaderBuilder);
        }
        List<? extends Class<? extends IXResourceLoader>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(C1529970po8.class);
        if (sifLoaderBuilder.LJIJI != null) {
            listMutableListOf.add(C1530140poP.class);
        }
        ContextProviderFactory contextProviderFactory = this.N;
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setPriorityHigh(listMutableListOf);
        contextProviderFactory.registerHolder(CustomLoaderConfig.class, customLoaderConfig);
        final Bundle bundle = sifLoaderBuilder.LIZJ;
        if (bundle != null) {
            this.N.registerHolder(InterfaceC1544320qBH.class, new InterfaceC1544320qBH() { // from class: X.0qAj
                @Override // X.InterfaceC1544320qBH
                public final Bundle getParams() {
                    return bundle;
                }
            });
        }
        InterfaceC1542170q7o interfaceC1542170q7o = sifLoaderBuilder.LJIIIZ;
        if (interfaceC1542170q7o == null || (geckoAccessKey = interfaceC1542170q7o.getGeckoAccessKey()) == null) {
            geckoAccessKey = "";
        }
        this.g = geckoAccessKey;
    }
}
