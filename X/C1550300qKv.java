package X;

import Y.ACListenerS37S0200000_24;
import Y.AObjectS13S0000000_3;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.event.EventType;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.android.sif.container.SifContainerFragment;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider;
import com.bytedance.ies.android.rifle.initializer.depend.business.ad.IOpenUrlHintConfig;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ISifAdSdkService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.SifAdSdkServiceImpl;
import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.landpage.IAdLandPageService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550300qKv implements InterfaceC1569490qps, InterfaceC1550770qLg {
    public static final /* synthetic */ int LJIJI = 0;
    public long LIZ;
    public InterfaceC1550700qLZ LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public Activity LJI;
    public Bundle LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public IKitViewService LJIIJ;
    public AbsFragment LJIIJJI;
    public Runnable LJIIL;
    public ContextProviderFactory LJIILIIL;
    public IKitViewService LJIILL;
    public SchemaModelUnion LJIILLIIL;
    public boolean LJIJ;
    public int LIZIZ = 1;
    public boolean LIZJ = true;
    public List<BaseProfilePageDelegate> LJIILJJIL = new ArrayList();
    public long LJIIZILJ = -1;

    @Override // X.InterfaceC1550770qLg
    public final int LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1569490qps
    public final boolean isViewValid() {
        AbsFragment absFragment = this.LJIIJJI;
        if (absFragment != null) {
            return absFragment.isViewValid();
        }
        return false;
    }

    @Override // X.InterfaceC1569490qps
    public final ViewGroup getRootView() {
        View view;
        AbsFragment absFragment = this.LJIIJJI;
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

    @Override // X.InterfaceC1569490qps
    public final void onHide() throws JSONException, NumberFormatException {
        this.LJIIIZ = false;
        C787810Uoa.LIZ(hashCode());
        C787810Uoa.LJ(hashCode(), ConvertPageType.AD_PROFILE_PAGE);
        InterfaceC1550700qLZ interfaceC1550700qLZ = this.LIZLLL;
        if (interfaceC1550700qLZ != null) {
            interfaceC1550700qLZ.onHide();
        }
        LJII();
        Iterator<BaseProfilePageDelegate> it = this.LJIILJJIL.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
    }

    @Override // X.InterfaceC1569490qps
    public final ViewGroup LIZIZ() {
        ViewGroup viewGroupLIZJ;
        ViewGroup rootView = getRootView();
        if (rootView == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.v4__res_0x7f0a90bb);
        if (viewGroup != null) {
            return viewGroup;
        }
        Activity activity = this.LJI;
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        FrameLayout frameLayout = new FrameLayout(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
        frameLayout.setId(R.id.v4__res_0x7f0a90bb);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.ad.container.profile.SifProfilePageFragment.getAppendedView()");
        InterfaceC1550700qLZ interfaceC1550700qLZ = this.LIZLLL;
        if (interfaceC1550700qLZ != null && (viewGroupLIZJ = interfaceC1550700qLZ.LIZJ()) != null) {
            viewGroupLIZJ.addView(frameLayout, 1);
        }
        return frameLayout;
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
        Iterator it = ((ArrayList) this.LJIILJJIL).iterator();
        while (it.hasNext()) {
            ((BaseProfilePageDelegate) it.next()).onBackEvent();
        }
        if (this.LJ) {
            this.LJ = false;
            IKitViewService iKitViewService = this.LJIILL;
            if (iKitViewService != null) {
                iKitViewService.sendEvent("onCloseWebview", null);
            }
            return true;
        }
        Bundle bundle = this.LJII;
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
            Iterator it2 = ((ArrayList) this.LJIILJJIL).iterator();
            while (it2.hasNext()) {
                if (((BaseProfilePageDelegate) it2.next()).LIZIZ()) {
                    return true;
                }
            }
            return false;
        }
        Bundle bundle2 = this.LJII;
        if (bundle2 != null) {
            i = bundle2.getInt("lp_dislike_seconds", 0);
        } else {
            i = 0;
        }
        int i2 = i * 1000;
        Bundle bundle3 = this.LJII;
        if (bundle3 == null || !bundle3.getBoolean("lp_dislike", false) || System.currentTimeMillis() - this.LIZ <= i2 || i2 <= 0 || this.LJFF || (iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ()) == null || (depend = iAdContainerServiceLIZIZ.getDepend()) == null || !depend.LJIIIIZZ() || (iAdContainerServiceLIZIZ2 = AdContainerServiceProvider.LIZIZ()) == null || (depend2 = iAdContainerServiceLIZIZ2.getDepend()) == null) {
            return false;
        }
        return depend2.LIZIZ(this.LJI, String.valueOf(j), new Runnable() { // from class: X.0qLR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable = this.a.LJIIL;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }, "");
    }

    @Override // X.InterfaceC1569490qps
    public final void onShow() {
        String string;
        View view;
        AbsFragment absFragment;
        Lifecycle lifecycle;
        InterfaceC1553080qPP depend;
        this.LJIIIZ = true;
        C787810Uoa.LIZJ(hashCode(), ConvertPageType.AD_PROFILE_PAGE);
        C787810Uoa.LIZIZ(hashCode());
        InterfaceC1550700qLZ interfaceC1550700qLZ = this.LIZLLL;
        if (interfaceC1550700qLZ != null) {
            interfaceC1550700qLZ.onShow();
        }
        this.LIZ = System.currentTimeMillis();
        this.LJIIZILJ = SystemClock.elapsedRealtime();
        this.LJIJ = false;
        Bundle bundle = this.LJII;
        String string2 = null;
        if (bundle == null || (string = Long.valueOf(bundle.getLong("ad_id")).toString()) == null || string.length() == 0) {
            Bundle bundle2 = this.LJII;
            if (bundle2 != null) {
                string2 = bundle2.getString("aweme_creative_id");
            }
            string = string2;
        }
        AbsFragment absFragment2 = this.LJIIJJI;
        if (absFragment2 != null && (view = absFragment2.getView()) != null && (absFragment = this.LJIIJJI) != null && (lifecycle = absFragment.getLifecycle()) != null && string != null) {
            IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
            if (iAdContainerServiceLIZIZ != null && (depend = iAdContainerServiceLIZIZ.getDepend()) != null) {
                depend.LIZ(lifecycle, view, string);
            }
            Activity activity = this.LJI;
            if (!TiktokSkinHelper.isNightMode()) {
                StatusBarUtil.LJ(activity, true);
            }
        }
        Iterator it = ((ArrayList) this.LJIILJJIL).iterator();
        while (it.hasNext()) {
            ((BaseProfilePageDelegate) it.next()).LJIILIIL();
        }
    }

    public final void LJII() throws JSONException, NumberFormatException {
        InterfaceC895170YxM contextProviderFactory;
        ContextProviderFactory contextProviderFactory2;
        IBulletContainer iBulletContainer;
        C1548490qI0 c1548490qI0;
        boolean z;
        KitType kitType;
        int i;
        int i2;
        KitType kitType2;
        ISchemaModel kitModel;
        String value;
        C1548510qI2 c1548510qI2;
        IKitViewService iKitViewService = this.LJIILL;
        KitType kitType3 = null;
        if (iKitViewService != null) {
            contextProviderFactory = iKitViewService.getContextProviderFactory();
        } else {
            contextProviderFactory = null;
        }
        if ((contextProviderFactory instanceof ContextProviderFactory) && (contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory) != null && (iBulletContainer = (IBulletContainer) contextProviderFactory2.provideInstance(IBulletContainer.class)) != null && (c1548490qI0 = (C1548490qI0) iBulletContainer.extraSchemaModelOfType(C1548490qI0.class)) != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJIIZILJ;
            this.LJIIZILJ = 0L;
            if (c1548490qI0.LIZ() > 0 && jElapsedRealtime > 0 && !this.LJIJ) {
                long jLIZ = c1548490qI0.LIZ();
                String strLJIIIZ = c1548490qI0.LJIIIZ();
                String strLJIIIIZZ = c1548490qI0.LJIIIIZZ();
                String str = "";
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = "";
                }
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject.put("log_extra", strLJIIIZ);
                    jSONObject.put("is_ad_event", ProfileManager.VERSION);
                    jSONObject.put("tag", "draw_ad");
                    IKitViewService iKitViewService2 = this.LJIILL;
                    if (iKitViewService2 != null) {
                        kitType = iKitViewService2.getKitType();
                    } else {
                        kitType = null;
                    }
                    if (kitType == KitType.WEB) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    jSONObject2.put("is_web_url", i);
                    jSONObject2.put("is_from_main_frame", false);
                    Bundle bundle = this.LJII;
                    if (bundle == null) {
                        i2 = 0;
                    } else {
                        i2 = bundle.getInt("is_common_entrance");
                    }
                    jSONObject2.put("is_common_entrance", i2);
                    jSONObject2.put("present_url", this.LJIIIIZZ);
                    jSONObject2.put("container_type", "bullet");
                    jSONObject2.put("stay_time", jElapsedRealtime);
                    IKitViewService iKitViewService3 = this.LJIILL;
                    if (iKitViewService3 != null) {
                        kitType2 = iKitViewService3.getKitType();
                    } else {
                        kitType2 = null;
                    }
                    KitType kitType4 = KitType.LYNX;
                    if (kitType2 == kitType4) {
                        jSONObject2.put("render_type", "lynx");
                        SchemaModelUnion schemaModelUnion = this.LJIILLIIL;
                        if (schemaModelUnion != null) {
                            kitModel = schemaModelUnion.getKitModel();
                        } else {
                            kitModel = null;
                        }
                        if ((kitModel instanceof C1548510qI2) && (c1548510qI2 = (C1548510qI2) kitModel) != null) {
                            StringParam stringParam = c1548510qI2.LJJIJL;
                            if (stringParam == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("channelName");
                                stringParam = null;
                            }
                            value = stringParam.getValue();
                            if (value == null) {
                                value = "";
                            }
                        } else {
                            value = null;
                        }
                        jSONObject2.put("channel_name", value);
                    }
                    jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    IKitViewService iKitViewService4 = this.LJIILL;
                    if (iKitViewService4 != null) {
                        kitType3 = iKitViewService4.getKitType();
                    }
                    if (kitType3 == kitType4 && strLJIIIIZZ.length() > 0) {
                        jElapsedRealtime = Long.parseLong(strLJIIIIZZ);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.pr.sif3", "sendStayPageEvent", "org/json/JSONException", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message != null) {
                        str = message;
                    }
                    SifLogger.e("sendStayPageEvent", str, null);
                    jElapsedRealtime = 0;
                }
                IAdEventDepend iAdEventDepend = (IAdEventDepend) ExtensionsKt.LIZ(IAdEventDepend.class);
                if (iAdEventDepend != null) {
                    z = true;
                    iAdEventDepend.onAdEvent("ad_wap_stat", "stay_page", jLIZ, jElapsedRealtime, jSONObject, "umeng");
                } else {
                    z = true;
                }
                this.LJIJ = z;
            }
        }
    }

    @Override // X.InterfaceC1569490qps
    public final void LJ(BaseProfilePageDelegate delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        ((ArrayList) this.LJIILJJIL).add(delegate);
    }

    @Override // X.InterfaceC1569490qps
    public final void LJFF(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Iterator<T> it = this.LJIILJJIL.iterator();
        while (it.hasNext()) {
            ((BaseProfilePageDelegate) it.next()).LJIILJJIL(user);
        }
    }

    @Override // X.InterfaceC1569490qps
    public final void LIZ(String str, String str2) {
        String string;
        C1550670qLW c1550670qLW;
        Bundle bundle = this.LJII;
        if (bundle != null) {
            bundle.remove("__x_session_id");
        }
        Bundle bundle2 = this.LJII;
        if (bundle2 != null) {
            string = bundle2.getString("qpon_landing_bg_url");
        } else {
            string = null;
        }
        ContextProviderFactory contextProviderFactory = this.LJIILIIL;
        if (contextProviderFactory != null && (c1550670qLW = (C1550670qLW) contextProviderFactory.provideInstance(C1550670qLW.class)) != null) {
            c1550670qLW.LIZ = str2;
        }
        if (string != null) {
            str = string;
        }
        Iterator<BaseProfilePageDelegate> it = this.LJIILJJIL.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
        if (str != null) {
            this.LIZJ = true;
            InterfaceC1550700qLZ interfaceC1550700qLZ = this.LIZLLL;
            if (interfaceC1550700qLZ != null) {
                interfaceC1550700qLZ.loadNewUrl(str);
            }
        }
        Iterator<BaseProfilePageDelegate> it2 = this.LJIILJJIL.iterator();
        while (it2.hasNext()) {
            it2.next().LJIIIZ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0qAD] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0qKz] */
    @Override // X.InterfaceC1569490qps
    public final void LIZLLL(final FragmentActivity activity, String str, Bundle paramsBundle, C1554480qRf c1554480qRf, final boolean z, final C1569500qpt c1569500qpt, final Runnable backDelegate, final Function1 function1, final AObjectS13S0000000_3 aObjectS13S0000000_3, C1569520qpv c1569520qpv, FragmentManager fragmentManager, C1569690qqC c1569690qqC) {
        String string;
        Bundle bundle;
        Bundle bundleLIZIZ;
        InterfaceC1544330qBI interfaceC1544330qBI;
        String string2;
        InterfaceC1034020cuD interfaceC1034020cuD;
        C1545650qDQ depend;
        BulletWebViewClient bulletWebViewClientLIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(paramsBundle, "paramsBundle");
        Intrinsics.checkNotNullParameter(backDelegate, "backDelegate");
        this.LJIIL = backDelegate;
        this.LJII = paramsBundle;
        String string3 = paramsBundle.getString("bundle_web_title");
        if (!TextUtils.isEmpty(string3)) {
            Bundle bundle2 = this.LJII;
            if (bundle2 != null) {
                bundle2.putString(MiPushMessage.KEY_TITLE, string3);
            }
            Bundle bundle3 = this.LJII;
            if (bundle3 != null) {
                bundle3.putBoolean("use_webview_title", false);
            }
        } else {
            Bundle bundle4 = this.LJII;
            if (bundle4 != null) {
                bundle4.putString(MiPushMessage.KEY_TITLE, " ");
            }
            Bundle bundle5 = this.LJII;
            if (bundle5 != null) {
                bundle5.putBoolean("use_webview_title", true);
            }
        }
        this.LJI = activity;
        this.LIZIZ = 1;
        Bundle bundle6 = this.LJII;
        if (bundle6 == null || (string = bundle6.getString("qpon_landing_bg_url")) == null) {
            string = str;
        }
        this.LJIIIIZZ = string;
        final ?? r6 = new C1541670q70() { // from class: X.0qKz
            @Override // X.C1541670q70
            public final void LIZIZ() {
                Iterator<BaseProfilePageDelegate> it = this.LIZ.LJIILJJIL.iterator();
                while (it.hasNext()) {
                    it.next().LIZLLL();
                }
            }

            @Override // X.C1541670q70
            public final void LIZ() {
                InterfaceC1550700qLZ interfaceC1550700qLZ = this.LIZ.LIZLLL;
                if (interfaceC1550700qLZ != null) {
                    interfaceC1550700qLZ.reload();
                }
                Iterator it = ((ArrayList) this.LIZ.LJIILJJIL).iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }

            @Override // X.C1541670q70
            public final void LIZJ() throws JSONException, NumberFormatException {
                C1550300qKv c1550300qKv = this.LIZ;
                if (c1550300qKv.LJIIIZ) {
                    C787810Uoa.LIZ(c1550300qKv.hashCode());
                }
                Iterator<BaseProfilePageDelegate> it = this.LIZ.LJIILJJIL.iterator();
                while (it.hasNext()) {
                    it.next().LJIIJ();
                }
                this.LIZ.LJII();
            }

            @Override // X.C1541670q70
            public final void LIZLLL() {
                C1550300qKv c1550300qKv = this.LIZ;
                if (c1550300qKv.LJIIIZ) {
                    C787810Uoa.LIZIZ(c1550300qKv.hashCode());
                }
                Iterator it = ((ArrayList) this.LIZ.LJIILJJIL).iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJIIJJI();
                }
                C1550300qKv c1550300qKv2 = this.LIZ;
                c1550300qKv2.getClass();
                c1550300qKv2.LJIIZILJ = SystemClock.elapsedRealtime();
                c1550300qKv2.LJIJ = false;
            }

            @Override // X.C1541670q70
            public final void LJ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                Iterator it = ((ArrayList) this.LIZ.LJIILJJIL).iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJIILL(view);
                }
            }
        };
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(InterfaceC1549620qJp.class, new InterfaceC1549620qJp() { // from class: X.0qLJ
            @Override // X.InterfaceC1549620qJp
            public final int LIZ() {
                Bundle bundle7 = this.LIZ.LJII;
                if (bundle7 != null) {
                    return bundle7.getInt("is_common_entrance");
                }
                return 0;
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1509770pHY.class, new InterfaceC1509770pHY() { // from class: X.0qLX
            @Override // X.InterfaceC1509770pHY
            public final void LIZ(boolean z2) {
                C1550300qKv c1550300qKv = this.LIZ;
                c1550300qKv.LJ = true;
                c1550300qKv.LJFF = z2;
            }
        });
        contextProviderFactory.registerHolder(InterfaceC1514600pPL.class, new InterfaceC1514600pPL() { // from class: X.0qLa
            @Override // X.InterfaceC1514600pPL
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1514600pPL
            public final boolean LIZIZ() {
                return this.LIZ.LJI();
            }
        });
        contextProviderFactory.registerHolder(C1550670qLW.class, new C1550670qLW(0));
        this.LJIILIIL = contextProviderFactory;
        Bundle bundle7 = this.LJII;
        if (bundle7 == null) {
            bundle = new Bundle();
        } else {
            bundle = bundle7;
        }
        String strLIZ = C1554450qRc.LIZ(activity, bundle, c1554480qRf);
        if (strLIZ == null) {
            strLIZ = this.LJIIIIZZ;
        }
        ContextProviderFactory contextProviderFactory2 = this.LJIILIIL;
        C1543440q9r c1543440q9r = new C1543440q9r(activity);
        c1543440q9r.LIZIZ = strLIZ;
        IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
        InterfaceC1550700qLZ interfaceC1550700qLZLJII = null;
        if (iAdHybridServiceLIZ != null) {
            C1552850qP2 c1552850qP2 = new C1552850qP2(strLIZ, bundle7, FeedAdLynxOptScene.AD_RIFLE_LAND_PAGE);
            c1552850qP2.LIZLLL();
            bundleLIZIZ = c1552850qP2.LIZIZ();
            iAdHybridServiceLIZ.LJ(bundleLIZIZ);
        } else {
            bundleLIZIZ = null;
        }
        c1543440q9r.LIZJ = bundleLIZIZ;
        if (c1569500qpt == null) {
            interfaceC1544330qBI = null;
        } else {
            interfaceC1544330qBI = new InterfaceC1544330qBI() { // from class: X.0qLV
                @Override // X.InterfaceC1544330qBI
                public final void disableSwipe() {
                    c1569500qpt.disableSwipe();
                }
            };
        }
        c1543440q9r.LIZLLL = interfaceC1544330qBI;
        c1543440q9r.LJIIJ = new IBulletLifeCycle.Base() { // from class: X.0qKx
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                super.onKitViewCreate(uri, iKitViewService);
                C1550300qKv c1550300qKv = this.a;
                c1550300qKv.LJIIJ = iKitViewService;
                Iterator<T> it = c1550300qKv.LJIILJJIL.iterator();
                while (it.hasNext()) {
                    it.next().getClass();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri, e);
                e.getMessage();
                Iterator<BaseProfilePageDelegate> it = this.a.LJIILJJIL.iterator();
                while (it.hasNext()) {
                    it.next().LJFF();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                Function0<Unit> function0;
                View viewRealView;
                WebView webView;
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a.LIZ = System.currentTimeMillis();
                String str2 = this.a.LJIIIIZZ;
                KitType kitType = null;
                if (str2 != null && (!TextUtils.isEmpty(str2))) {
                    C1550300qKv c1550300qKv = this.a;
                    if (c1550300qKv.LIZJ) {
                        String string4 = uri.toString();
                        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) string4, (CharSequence) str2, false, 2, (Object) null)) {
                            if (iKitViewService != null) {
                                viewRealView = iKitViewService.realView();
                            } else {
                                viewRealView = null;
                            }
                            if (viewRealView instanceof WebView) {
                                c1550300qKv.LIZJ = false;
                                View viewRealView2 = iKitViewService.realView();
                                if ((viewRealView2 instanceof WebView) && (webView = (WebView) viewRealView2) != null) {
                                    webView.clearHistory();
                                }
                            }
                        }
                    }
                }
                this.a.LJIIIIZZ = uri.toString();
                if (iKitViewService != null) {
                    kitType = iKitViewService.getKitType();
                }
                if (kitType == KitType.LYNX) {
                    this.a.LIZIZ = 2;
                }
                if (z && (function0 = aObjectS13S0000000_3) != null) {
                    function0.invoke();
                }
                Iterator it = ((ArrayList) this.a.LJIILJJIL).iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJIIIIZZ(iKitViewService);
                }
                Iterator it2 = ((ArrayList) this.a.LJIILJJIL).iterator();
                while (it2.hasNext()) {
                    ((BaseProfilePageDelegate) it2.next()).LJII();
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                C1550300qKv c1550300qKv = this.a;
                c1550300qKv.LJIILL = iKitViewService;
                c1550300qKv.LJIILLIIL = schemaModelUnion;
                Iterator it = ((ArrayList) c1550300qKv.LJIILJJIL).iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJI(schemaModelUnion);
                }
            }
        };
        c1543440q9r.LJII = new C1548050qHI() { // from class: X.0qL7
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadSuccess(IKitViewService iKitViewService) {
                Iterator<BaseProfilePageDelegate> it = this.a.LJIILJJIL.iterator();
                while (it.hasNext()) {
                    it.next().LJII();
                }
            }

            @Override // X.C1548050qHI, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str2) {
                C1550300qKv c1550300qKv = this.a;
                c1550300qKv.LIZIZ = 3;
                Iterator<BaseProfilePageDelegate> it = c1550300qKv.LJIILJJIL.iterator();
                while (it.hasNext()) {
                    it.next().LJFF();
                }
            }
        };
        c1543440q9r.LJIIIZ = new InterfaceC1544350qBK() { // from class: X.0qLQ
            @Override // X.InterfaceC1544350qBK
            public final void onClosed() {
                if (!this.LIZ.LJI()) {
                    backDelegate.run();
                }
            }
        };
        c1543440q9r.LJIILL = new InterfaceC1544340qBJ() { // from class: X.0qKy
            @Override // X.InterfaceC1544340qBJ
            public final void onScrollChanged(int i, int i2, int i3, int i4, int i5, int i6) throws JSONException {
                this.LIZ.getClass();
                if (System.currentTimeMillis() - 0 > 1000) {
                    try {
                        ISifAdSdkService iSifAdSdkServiceLJIIJJI = SifAdSdkServiceImpl.LJIIJJI();
                        EventType eventType = EventType.BROADCAST;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("eventName", "scroll");
                        iSifAdSdkServiceLJIIJJI.LJIIIIZZ(eventType, new C1513180pN3(jSONObject));
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.con.pr.sif3", "senscr1flatfe", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
                Iterator it = ((ArrayList) this.LIZ.LJIILJJIL).iterator();
                while (it.hasNext()) {
                    ((BaseProfilePageDelegate) it.next()).LJIIL(i2, i4);
                }
            }
        };
        c1543440q9r.LJFF = new C1513680pNr(new IBridgeMethodProvider() { // from class: X.0pHa
            @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IBridgeMethodProvider
            public final List<IBridgeMethod> createBridges(ContextProviderFactory providerFactory) {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C1509750pHW(providerFactory));
                return arrayList;
            }
        });
        c1543440q9r.LJ = contextProviderFactory2;
        c1543440q9r.LJIILJJIL = new AbstractC1553150qPW() { // from class: X.0qLD
            @Override // X.AbstractC1553150qPW
            public final String LIZ() {
                return "lynx-landing-page-scroll-view-container";
            }

            @Override // X.AbstractC1553150qPW
            public final void LIZIZ(int i, int i2, int i3, int i4, float f, float f2) {
                Iterator<BaseProfilePageDelegate> it = this.LIZ.LJIILJJIL.iterator();
                while (it.hasNext()) {
                    it.next().LJIIL(i2, i4);
                }
            }
        };
        c1543440q9r.LJIILLIIL = new AbstractC1544040qAp() { // from class: X.0qL2
            @Override // X.AbstractC1544040qAp
            public final void LIZ(Context context, ViewGroup containerView) {
                ViewGroup viewGroupLIZ;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(containerView, "containerView");
                Bundle bundle8 = this.LIZ.LJII;
                long j = 0;
                if (bundle8 != null) {
                    j = bundle8.getLong("ad_id", 0L);
                }
                Aweme awemeLJIIJJI = AwemeService.LJIJI().LJIIJJI(String.valueOf(j));
                InterfaceC1550700qLZ interfaceC1550700qLZ = this.LIZ.LIZLLL;
                if (interfaceC1550700qLZ != null && (viewGroupLIZ = interfaceC1550700qLZ.LIZ()) != null) {
                    IAdLandPageService.Companion.getClass();
                    C1550160qKh.LIZ().addBottomDeeplinkBar(viewGroupLIZ, awemeLJIIJJI);
                }
            }
        };
        c1543440q9r.LJIILIIL = new C1544550qBe(new C1220670hlG());
        c1543440q9r.LJI = "2240075df776751327a0f078f51a39e6";
        Bundle bundle8 = this.LJII;
        if (bundle8 != null && bundle8.getBoolean("lp_dislike", false)) {
            c1543440q9r.LJIIZILJ = new InterfaceC1543840qAV() { // from class: X.0qLE
                @Override // X.InterfaceC1543840qAV
                public final void LIZIZ(C2142708Kw titleBar, BDXPageModel params) {
                    Intrinsics.checkNotNullParameter(titleBar, "titleBar");
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // X.InterfaceC1543840qAV
                public final boolean LIZ(FrameLayout parent, BDXPageModel params) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(params, "params");
                    C831320WcZ c831320WcZ = C831320WcZ.LIZ;
                    ACListenerS37S0200000_24 aCListenerS37S0200000_24 = new ACListenerS37S0200000_24(activity, this.LIZ, 9);
                    c831320WcZ.getClass();
                    C831320WcZ.LIZ(parent, aCListenerS37S0200000_24);
                    return true;
                }
            };
        }
        IAdHybridService iAdHybridServiceLIZ2 = AdHybridServiceProvider.LIZ();
        if (iAdHybridServiceLIZ2 != null && (depend = iAdHybridServiceLIZ2.getDepend()) != null && (bulletWebViewClientLIZIZ = depend.LIZIZ()) != null) {
            c1543440q9r.LJIIJJI = new C0W88(new C0W86(CollectionsKt__CollectionsJVMKt.listOf(bulletWebViewClientLIZIZ)));
        }
        String string4 = paramsBundle.getString("bundle_open_url");
        if (string4 != null && (string2 = paramsBundle.getString("aweme_creative_id")) != null) {
            IAdLandPageService.Companion.getClass();
            final IOpenUrlHintConfig rifleOpenUrlHintConfig = C1550160qKh.LIZ().getRifleOpenUrlHintConfig(activity, string4, string2, paramsBundle);
            if (rifleOpenUrlHintConfig == null) {
                interfaceC1034020cuD = null;
            } else {
                interfaceC1034020cuD = new InterfaceC1034020cuD() { // from class: X.0cuE
                    @Override // X.InterfaceC1034020cuD
                    public final String getOpenUrl() {
                        return rifleOpenUrlHintConfig.getOpenUrl();
                    }

                    @Override // X.InterfaceC1034020cuD
                    public final String getScheme() {
                        return rifleOpenUrlHintConfig.getScheme();
                    }

                    @Override // X.InterfaceC1034020cuD
                    public final int getTipsType() {
                        return rifleOpenUrlHintConfig.getTipsType();
                    }

                    @Override // X.InterfaceC1034020cuD
                    public void onCloseEvent() {
                        rifleOpenUrlHintConfig.onCloseEvent();
                    }

                    @Override // X.InterfaceC1034020cuD
                    public void onJumpEvent() {
                        rifleOpenUrlHintConfig.onJumpEvent();
                    }

                    @Override // X.InterfaceC1034020cuD
                    public final void openWithOpenUrl(String openUrl) {
                        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
                        rifleOpenUrlHintConfig.openWithOpenUrl(openUrl);
                    }
                };
            }
            c1543440q9r.LJIJ = interfaceC1034020cuD;
        }
        ISifAdSdkService iSifAdSdkServiceLJIIJJI = SifAdSdkServiceImpl.LJIIJJI();
        if (iSifAdSdkServiceLJIIJJI != 0) {
            interfaceC1550700qLZLJII = iSifAdSdkServiceLJIIJJI.LJII(c1543440q9r, new AbstractC1541720q75() { // from class: X.0qAD
                @Override // X.AbstractC1541720q75
                public final Activity LIZ() {
                    return activity;
                }

                @Override // X.AbstractC1541720q75
                public final C1541670q70 LIZIZ() {
                    return r6;
                }

                @Override // X.AbstractC1541720q75
                public final boolean LIZJ() {
                    return z;
                }

                @Override // X.AbstractC1541720q75
                public final void LIZLLL(SifContainerFragment fragment) {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    Function1<AbsFragment, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(fragment);
                    }
                    this.LJIIJJI = fragment;
                }
            });
        }
        this.LIZLLL = interfaceC1550700qLZLJII;
        this.LJIILJJIL = C1569610qq4.LIZIZ(new C1569680qqB(activity, paramsBundle, new ALambdaS862S0100000_31(this, 277), c1569520qpv, backDelegate, new Runnable() { // from class: X.0qLL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Runnable runnable;
                if (!this.a.LJI() && (runnable = this.a.LJIIL) != null) {
                    runnable.run();
                }
            }
        }, false, fragmentManager, c1569690qqC, this.LIZLLL, 64));
    }
}
