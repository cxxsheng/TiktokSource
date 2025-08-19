package X;

import Y.ACListenerS84S0100000_48;
import Y.AObjectS333S0100000_44;
import Y.AObjectS335S0100000_48;
import Y.ARunnableS384S0100000_48;
import android.content.Intent;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xrsdk.api.ab.IXrtcAbService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.common.views.LargeFontOptSettings;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.business.service.privacy.DefaultPrivacyProtocalService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.settings.SchemaSettingsPageDouyinLicenses;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.bl.IBenchmarkService;
import com.ss.android.ugc.aweme.setting.DataSaverSetting;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.ab.SettingActivityNightStyleOptimizeExp;
import com.ss.android.ugc.aweme.setting.ui.CellDotType;
import com.ss.android.ugc.aweme.setting.ui.CellTitle;
import com.ss.android.ugc.aweme.setting.ui.LoginAuthLoadingDialog;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotAB;
import com.ss.android.ugc.aweme.update.HomePageSideBarShowUpdateDotTextAB;
import com.ss.android.ugc.awemepushapi.IPushSettingsManager;
import com.ss.android.ugc.awemepushlib.interaction.PushSettingManagerService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Cyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractViewOnClickListenerC2252161Cyh extends C0XE4 implements View.OnClickListener, IAccountService.ILoginOrLogoutListener {
    public static final /* synthetic */ int v1 = 0;
    public CommonItemView A;
    public CommonItemView B;
    public CommonItemView C;
    public CommonItemView D;
    public CommonItemView E;
    public CommonItemView F;
    public CommonItemView G;
    public CommonItemView H;
    public List<Aweme> H0;
    public CommonItemView I;

    /* renamed from: J, reason: collision with root package name */
    public CommonItemView f4674J;
    public CommonItemView K;
    public CommonItemView L;
    public CommonItemView M;
    public CommonItemView N;

    /* renamed from: O, reason: collision with root package name */
    public CommonItemView f4675O;
    public CommonItemView P;
    public LoginAuthLoadingDialog P0;
    public CommonItemView Q;
    public View R;
    public RelativeLayout S;
    public DuxSearchBar T;
    public RecyclerView U;
    public AppCompatEditText V;
    public C2252301Cyv V0;
    public DmtStatusView W;

    /* renamed from: X, reason: collision with root package name */
    public View f4676X;

    /* renamed from: Y, reason: collision with root package name */
    public int f4677Y;
    public long Z;
    public View a;
    public ViewGroup b;
    public TextTitleBar c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public CommonItemView h;
    public CommonItemView i;
    public CommonItemView j;
    public CommonItemView k;
    public CommonItemView l;

    /* renamed from: m, reason: collision with root package name */
    public CommonItemView f4678m;
    public CommonItemView n;
    public CommonItemView o;
    public LinearLayout p;
    public CommonItemView q;
    public CommonItemView r;
    public CommonItemView s;

    /* renamed from: t, reason: collision with root package name */
    public CommonItemView f4679t;
    public TextView u;
    public TextView v;
    public NestedScrollView w;
    public CommonItemView x;
    public CommonItemView y;
    public CommonItemView z;
    public final SparseArray<CommonItemView> L0 = new SparseArray<>();
    public String b1 = "";
    public String g1 = "";
    public long p1 = -1;
    public int u1 = 0;

    public void B4() {
    }

    public abstract void F4();

    public abstract void N4();

    public abstract void X3();

    public abstract void Y3();

    public abstract void Z3();

    public abstract void c4();

    public abstract void d4();

    @Override // X.C0XE4
    public int getLayout() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "SettingNewVersionActivity";
    }

    public abstract void h4();

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public boolean isRegisterEventBus() {
        return true;
    }

    public abstract void j4();

    public abstract void k4();

    public abstract void o4();

    public abstract void q4();

    public abstract void r4();

    public abstract void t4();

    public abstract void v4();

    public abstract void w4();

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
    }

    public void a4() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("display_settings", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickCommonDisplaySettings", "()V", "0");
    }

    public void n4() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_account_safety", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickManageAccount", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (C1321460kNp.LIZJ == this.H0) {
            C1321460kNp.LIZJ = null;
        }
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        IBenchmarkService iBenchmarkServiceBenchmarkService = IExternalService.Companion.getOrDefault().benchmarkService();
        if (iBenchmarkServiceBenchmarkService != null) {
            iBenchmarkServiceBenchmarkService.startBenchmark(1);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    public final boolean H4() {
        if (this.o == null) {
            return false;
        }
        Rect rect = new Rect();
        if (!this.o.getGlobalVisibleRect(rect) || rect.height() <= 0 || rect.width() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        IBenchmarkService iBenchmarkServiceBenchmarkService = IExternalService.Companion.getOrDefault().benchmarkService();
        if (iBenchmarkServiceBenchmarkService != null) {
            iBenchmarkServiceBenchmarkService.stopBenchmark();
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.SettingNewVersionActivity", "com_ss_android_ugc_aweme_setting_ui_SettingNewVersionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void l4() {
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("click_insight", null, "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickInsights", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "settings_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_insight", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickInsights", "()V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "settings_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_insight_detail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickInsights", "()V", "0");
    }

    public void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.k, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4678m, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.n, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.o, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.r, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.s, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4679t, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.x, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.y, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.z, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.A, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.B, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.C, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.D, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.E, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.F, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.G, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.H, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.I, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.K, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.L, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.M, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.N, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.v, new ACListenerS84S0100000_48(this, 30));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, new ACListenerS84S0100000_48(this, 31));
        if (DataSaverSetting.INSTANCE.showDataSaver()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4675O, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
    }

    public void E4() {
        this.L0.put(R.id.hh__res_0x7f0a348c, this.d);
        this.L0.put(R.id.rw, this.f);
        this.L0.put(R.id.e5f, this.e);
        this.L0.put(R.id.sea, this.g);
        this.L0.put(R.id.df0, this.h);
        this.L0.put(R.id.un5, this.i);
        this.L0.put(R.id._3r__res_0x7f0ac13f, this.j);
        this.L0.put(R.id.es1, this.k);
        this.L0.put(R.id.km2, this.l);
        this.L0.put(R.id.ilb, this.f4678m);
        this.L0.put(R.id.z_h_res_0x7f0aab4e, this.n);
        this.L0.put(R.id.about_ame, this.o);
        this.L0.put(R.id.un__res_0x7f0a87c5, this.q);
        this.L0.put(R.id.e80, this.r);
        this.L0.put(R.id.c_a_res_0x7f0a1944, this.s);
        this.L0.put(R.id.zsx, this.f4679t);
        this.L0.put(R.id.ske, this.x);
        this.L0.put(R.id.skh, this.y);
        this.L0.put(R.id.pzg, this.z);
        this.L0.put(R.id._30_res_0x7f0a0503, this.A);
        this.L0.put(R.id.logout, this.B);
        this.L0.put(R.id.rxu, this.C);
        this.L0.put(R.id.x5q, this.D);
        this.L0.put(R.id.rxm, this.E);
        this.L0.put(R.id.etr, this.F);
        this.L0.put(R.id.xzt, this.G);
        this.L0.put(R.id.kbi, this.H);
        this.L0.put(R.id.lzh, this.I);
        this.L0.put(R.id.qyx, this.f4674J);
        this.L0.put(R.id.wrq, this.K);
        this.L0.put(R.id.l7i, this.L);
        this.L0.put(R.id.accessibility, this.M);
        this.L0.put(R.id.uei, this.N);
        this.L0.put(R.id.foz, this.f4675O);
        this.L0.put(R.id.dhm, this.P);
        this.L0.put(R.id.nu8, this.Q);
    }

    public void initView() {
        E4();
        if (HomePageSideBarShowUpdateDotAB.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.p, this.o);
            this.p.addView(this.o, 0);
        }
        if (HomePageSideBarShowUpdateDotAB.LIZ()) {
            if (C12V0.LIZIZ.canShowRedDot(C192210101l.LIZJ)) {
                this.o.setRightText((String) HomePageSideBarShowUpdateDotTextAB.LIZIZ.getValue());
                this.o.setYellowDotMode(3);
                this.o.LJIILL();
            }
            TimonTransmit.android_view_View_post(this.o, new ARunnableS384S0100000_48(this, 10));
        }
        IPushSettingsManager iPushSettingsManagerLIZLLL = PushSettingManagerService.LIZLLL();
        if (iPushSettingsManagerLIZLLL.canShowRedDot()) {
            this.g.setYellowDotMode(3);
            this.g.LJIILL();
            iPushSettingsManagerLIZLLL.LIZJ();
        }
        this.c.setTitle(R.string.__res_0x7f1115fe);
        if (LargeFontOptSettings.LIZ()) {
            TextTitleBar textTitleBar = this.c;
            if (textTitleBar != null) {
                textTitleBar.adaptLargeFont();
            }
            TextView textView = this.v;
            if (textView != null) {
                textView.setTextAppearance(R.style.__res_0x7f120602);
            }
            TextView textView2 = this.u;
            if (textView2 != null) {
                textView2.setTextAppearance(R.style.__res_0x7f120602);
            }
            DuxSearchBar duxSearchBar = this.T;
            if (duxSearchBar != null) {
                DuxSearchBar.Config config = duxSearchBar.getConfig();
                config.LJIJ = Boolean.TRUE;
                this.T.E1(config);
            }
        }
        this.c.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.1Cyr
            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
            }

            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                RelativeLayout relativeLayout = this.a.S;
                if (relativeLayout != null && relativeLayout.getVisibility() == 0) {
                    this.a.B4();
                } else {
                    this.a.exit(view);
                }
            }
        });
        ViewCompat.setImportantForAccessibility(this.c.getEndText(), 2);
        if (C20715015uz.LJFF()) {
            this.z.setVisibility(8);
        } else {
            this.z.setVisibility(0);
        }
        this.a.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        AccountProxyService.loginService().LJIILIIL();
        if (AccountProxyService.userService().isLogin()) {
            this.A.setVisibility(0);
        }
        if (C10W6.LJIIIZ()) {
            this.M.setVisibility(8);
        }
        this.N.setVisibility(8);
        if (DataSaverSetting.INSTANCE.showDataSaver()) {
            this.f4675O.setVisibility(0);
        }
        this.e.setVisibility(8);
        if (AppContextManager.INSTANCE.isHotsoon()) {
            this.o.setLeftText("关于火山");
        }
        if (IMProxy.get().isImReduction()) {
            this.h.setVisibility(8);
        }
        if (AccountProxyService.userService().isBusinessAccount()) {
            this.n.setLeftText(getString(R.string.__res_0x7f117c5c));
        }
        AwemePaasTargetUtilsKt.call(new AObjectS335S0100000_48(this, 5));
        this.q.setLeftText(DefaultPrivacyProtocalService.LIZ().getConcisePrivacyPotocalText(this));
        if (SettingActivityNightStyleOptimizeExp.LIZ()) {
            findViewById(R.id.r__res_0x7f0a0343).setBackground(ContextCompat.getDrawable(this, R.drawable.__res_0x7f08588f));
            findViewById(R.id.p0).setBackground(ContextCompat.getDrawable(this, R.drawable.__res_0x7f08588f));
            findViewById(R.id.jxd).setBackground(ContextCompat.getDrawable(this, R.drawable.__res_0x7f08588f));
            findViewById(R.id.sr7).setBackground(ContextCompat.getDrawable(this, R.drawable.__res_0x7f08588f));
        }
        if (AnonymousClass1164.LIZIZ.LJIIJJI().LJIILJJIL()) {
            this.f4679t.setVisibility(0);
        } else {
            this.f4679t.setVisibility(8);
        }
        for (int i = 0; i < this.L0.size(); i++) {
            CommonItemView commonItemViewValueAt = this.L0.valueAt(i);
            if (commonItemViewValueAt != null) {
                if (SettingActivityNightStyleOptimizeExp.LIZ()) {
                    commonItemViewValueAt.setBackground(ContextCompat.getDrawable(this, R.drawable.__res_0x7f085891));
                }
                if (commonItemViewValueAt.getSwitchRight() == null || commonItemViewValueAt.getSwitchRight().getVisibility() != 0) {
                    C564520LyJ.LIZ(commonItemViewValueAt);
                }
            }
        }
    }

    public void exit(View view) {
        finish();
    }

    public void onUserInfoClick(View view) {
        C1476605jV.LIZ("user_info", this, this.u.getText().toString());
        DmtToast.makePositiveToast(this, R.string.__res_0x7f113a74).show();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00db, code lost:
    
        if (r0 == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J4(boolean r11) {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.services.IExternalService$Companion r1 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r1.getOrNull()
            if (r0 == 0) goto L21
            com.ss.android.ugc.aweme.services.IExternalService r0 = r1.getOrDefault()
            com.ss.android.ugc.aweme.services.video.IAVPublishService r0 = r0.publishService()
            boolean r0 = r0.isPublishable()
            if (r0 != 0) goto L21
            r0 = 2131849754(0x7f11721a, float:1.933305E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r10, r0)
            r0.show()
            return
        L21:
            boolean r0 = com.ss.android.common.util.NetworkUtils.isNetworkAvailable(r10)
            if (r0 != 0) goto L32
            r0 = 2131845674(0x7f11622a, float:1.9324776E38)
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNegativeToast(r10, r0)
            r0.show()
            return
        L32:
            boolean r0 = r10.isActive()
            if (r0 != 0) goto L39
            return
        L39:
            com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService r2 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.settingsService()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SettingNewVersionActivity logout afterUpdateUserSetting="
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.LIZJ(r0)
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isRuleValid()
            if (r0 == 0) goto Ldd
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = r0.getRole()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.CHILD
            if (r1 == r0) goto L9d
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r1 = r0.getRole()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.UNLINK_LOCKED
            if (r1 == r0) goto L9d
            java.lang.String r3 = "time_lock_block_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r1 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            java.lang.String r2 = "logout"
            r1.appendParam(r0, r2)
            java.util.Map r4 = r1.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity"
            java.lang.String r6 = "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity"
            java.lang.String r7 = "showTeenagerLockDialogIfNeeded"
            java.lang.String r8 = "(Z)Z"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r1 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            X.1Cys r0 = new X.1Cys
            r0.<init>()
            r1.showLock(r0, r2)
            return
        L9d:
            if (r11 != 0) goto Lc9
            com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService r1 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.settingsService()
            java.lang.String r0 = "SettingNewVersionActivity showTeenagerLockDialogIfNeeded"
            r1.LIZJ(r0)
            com.ss.android.ugc.aweme.compliance.api.services.settings.IComplianceSettingsService r1 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.settingsService()
            java.lang.String r0 = "SettingNewVersionActivity updateSettingBeforeLogout"
            r1.LIZJ(r0)
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService r2 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.parentalService()
            X.0XfZ r1 = new X.0XfZ
            com.ss.android.ugc.aweme.compliance.api.config.TokenEnum r0 = com.ss.android.ugc.aweme.compliance.api.config.TokenEnum.NEW_VERSION_SETTING_PAGE_UPDATE_SETTING_BEFORE_LOGOUT
            r1.<init>(r0)
            X.0kEs r1 = r1.LIZJ()
            X.1Cyt r0 = new X.1Cyt
            r0.<init>()
            r2.syncComplianceParentSettings(r1, r0)
            return
        Lc9:
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r1 = r0.isTimeLockOn()
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isContentFilterOn()
            if (r1 != 0) goto Le1
            if (r0 != 0) goto Lee
        Ldd:
            r10.N4()
            return
        Le1:
            if (r0 != 0) goto Lee
            r0 = 2131824581(0x7f110fc5, float:1.9281994E38)
        Le6:
            com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makePositiveToast(r10, r0)
            r0.show()
            return
        Lee:
            r0 = 2131824580(0x7f110fc4, float:1.9281992E38)
            goto Le6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractViewOnClickListenerC2252161Cyh.J4(boolean):void");
    }

    public void onVersionClick(View view) {
        if (System.currentTimeMillis() - this.Z < 500) {
            this.f4677Y++;
        } else {
            this.f4677Y = 0;
        }
        if (this.f4677Y >= 4) {
            this.u.setVisibility(0);
            this.u.setText(C2252561CzL.LIZ());
            C664002bj.LIZIZ("setting_versions");
            if ((ReplayUploadExp.LIZ() & 16) != 0 && ReplaySdkExp.LIZ()) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                C2252331Cyy c2252331Cyy = new C0KUW() { // from class: X.1Cyy
                    @Override // X.C0KUW
                    public final String getTypeName() {
                        return "replay_setting_upload";
                    }
                };
                eventMapBuilder.appendParam("trigger", "replay_setting_upload");
                eventMapBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "start");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "reportReplay", "()V", "0");
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(Long.valueOf(System.currentTimeMillis()), ""));
                if (C851880XNf.LJI(c2252331Cyy, C468610IJc.LIZ, arrayList, GeckoXAdapter.INVALID_BUCKET_ID, 604800000L)) {
                    EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                    eventMapBuilder2.appendParam("trigger", "replay_setting_upload");
                    eventMapBuilder2.appendParam(MiPushCommandMessage.KEY_REASON, "success_screen_shot");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "reportReplay", "()V", "0");
                }
                if (C851880XNf.LJI(c2252331Cyy, C468670IJi.LIZ, arrayList, GeckoXAdapter.INVALID_BUCKET_ID, 604800000L)) {
                    EventMapBuilder eventMapBuilder3 = new EventMapBuilder();
                    eventMapBuilder3.appendParam("trigger", "replay_setting_upload");
                    eventMapBuilder3.appendParam(MiPushCommandMessage.KEY_REASON, "success_screen_record");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("replay_upload", eventMapBuilder3.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "reportReplay", "()V", "0");
                }
            }
            this.f4677Y = 0;
        }
        this.Z = System.currentTimeMillis();
    }

    public final Pair<String, String> M4(int i) {
        String resourceEntryName;
        if (i == R.id.h66) {
            return new Pair<>("settings_search_container", "搜索框");
        }
        String string = "";
        if (i == R.id.rw) {
            resourceEntryName = "security";
        } else if (i == R.id.un5) {
            resourceEntryName = "privacy";
        } else if (i == R.id.s6g) {
            resourceEntryName = "payment_setting";
        } else if (i == R.id.es1) {
            resourceEntryName = "general_setting";
        } else if (i == R.id.sea) {
            resourceEntryName = "inform_setting";
        } else if (i == R.id.etf) {
            resourceEntryName = "inform_manage";
        } else if (i == R.id.df0) {
            resourceEntryName = "chat_call_setting";
        } else if (i == R.id.tky) {
            resourceEntryName = "play_setting";
        } else if (i == R.id.pzg) {
            resourceEntryName = "livewallpapers";
        } else if (i == R.id.ekd) {
            resourceEntryName = "background_setting";
        } else if (i == R.id.zou) {
            resourceEntryName = "elder_mode";
        } else if (i == R.id.zpp) {
            resourceEntryName = "font_size";
        } else if (i == R.id.c_a_res_0x7f0a1944) {
            resourceEntryName = "clean_cache";
        } else if (i == R.id.zsx) {
            resourceEntryName = "system_control";
        } else if (i == R.id.about_ame) {
            resourceEntryName = "about_aweme";
        } else if (i == R.id.ilb) {
            resourceEntryName = "feedback_help";
        } else if (i == R.id._8__res_0x7f0a05d5) {
            resourceEntryName = "advertising_push";
        } else if (i == R.id.etr) {
            resourceEntryName = "rule_center";
        } else if (i == R.id.xzt) {
            resourceEntryName = "qualification";
        } else if (i == R.id.z_h_res_0x7f0aab4e) {
            resourceEntryName = "user_agreement";
        } else if (i == R.id.un__res_0x7f0a87c5) {
            resourceEntryName = "privacy_policy";
        } else if (i == R.id.s_q) {
            resourceEntryName = "app_permission";
        } else if (i == R.id.s_o_res_0x7f0a7ee9) {
            resourceEntryName = "collection_list";
        } else if (i == R.id._0g8_res_0x7f0aac88) {
            resourceEntryName = "inform_share";
        } else if (i == R.id.xra) {
            resourceEntryName = "inform_managemen";
        } else if (i == R.id.slb) {
            resourceEntryName = "software_statement";
        } else if (i == R.id._30_res_0x7f0a0503) {
            resourceEntryName = "switch_account";
        } else if (i == R.id.logout) {
            resourceEntryName = "logout";
        } else {
            try {
                resourceEntryName = getResources().getResourceEntryName(i);
                if (resourceEntryName != null) {
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingNewVersionActivity", "ridToItemId", "java/lang/Exception", ProfileManager.VERSION);
                resourceEntryName = "";
            }
            return new Pair<>("", "");
        }
        if (!resourceEntryName.isEmpty()) {
            CommonItemView commonItemView = this.L0.get(i);
            if (commonItemView != null) {
                string = commonItemView.getTextLeft().toString();
            }
            return new Pair<>(resourceEntryName, string);
        }
        return new Pair<>("", "");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        int id = view.getId();
        if (id == R.id.hh__res_0x7f0a348c) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_setting_profile");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickEditUserProfile", "()V", "0");
            SmartRouter.buildRoute(this, "aweme://profile_edit").open();
            return;
        }
        if (id == R.id.rw) {
            n4();
            return;
        }
        if (id == R.id.sea) {
            q4();
            return;
        }
        if (id == R.id.df0) {
            Y3();
            return;
        }
        if (id == R.id.un5) {
            t4();
            return;
        }
        if (id == R.id._3r__res_0x7f0ac13f) {
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_method", "click_button");
            eventMapBuilderNewBuilder2.appendParam("enter_from", "settings_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_teen_protection", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickUnderProtection", "()V", "0");
            ComplianceServiceProvider.parentalService().enterDigitalWellbeing(this, new C858660XfZ(TokenEnum.NEW_VERSION_SETTING_PAGE_CLICK_PROTECTION).LIZJ());
            ComplianceServiceProvider.settingsService().LIZJ("SettingNewVersionActivity clickUnderProtection");
            return;
        }
        if (id == R.id.es1) {
            a4();
            return;
        }
        if (id == R.id.ilb) {
            h4();
            return;
        }
        if (id == R.id.km2) {
            k4();
            return;
        }
        if (id == R.id.z_h_res_0x7f0aab4e) {
            w4();
            return;
        }
        if (id == R.id.about_ame) {
            if (!NetworkUtils.isNetworkAvailable(this)) {
                DmtToast.makeNegativeToast(this, R.string.network_unavailable).show();
                return;
            } else {
                AwemePaasTargetUtilsKt.call(new AObjectS335S0100000_48(this, 4));
                return;
            }
        }
        if (id == R.id.un__res_0x7f0a87c5) {
            r4();
            return;
        }
        if (id == R.id.e80) {
            d4();
            return;
        }
        if (id == R.id.ln3) {
            return;
        }
        if (id == R.id.c_a_res_0x7f0a1944) {
            Z3();
            return;
        }
        if (id == R.id.ske) {
            LocalTest.get().openTestSetting(this);
            return;
        }
        if (id == R.id.skh) {
            ALog.i("Sandbox_SettingsNewVersion", "not support yet");
            return;
        }
        if (id == R.id.pzg) {
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("enter_from", "settings_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("live_photo_manage", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickLiveWallpaper", "()V", "0");
            SmartRouter.buildRoute(this, "aweme://livewallpaper").open();
            return;
        }
        if (id == R.id._30_res_0x7f0a0503) {
            AccountProxyService.loginService().LJJIFFI(this, "personal_settings", "switch_account");
            return;
        }
        if (id == R.id.logout) {
            EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder4.appendParam("params_for_special", "uc_login");
            eventMapBuilderNewBuilder4.appendParam("uid", AccountProxyService.userService().getCurUserId());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_user_logout_click", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "onClick", "(Landroid/view/View;)V", "0");
            J4(false);
            return;
        }
        if (id == R.id.rxu) {
            o4();
            return;
        }
        if (id == R.id.x5q) {
            EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder5.appendParam("enter_from", "settings_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_person", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickShareProfile", "()V", "0");
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser == null) {
                return;
            }
            ShareUtilImpl.LJJJLIIL().LJJIII(this, curUser, this.H0);
            return;
        }
        if (id == R.id.rxm) {
            return;
        }
        if (id == R.id.etr) {
            c4();
            return;
        }
        if (id == R.id.xzt) {
            SmartRouter.buildRoute(this, (String) SchemaSettingsPageDouyinLicenses.LIZIZ.getValue()).open();
            return;
        }
        if (id == R.id.kbi) {
            j4();
            return;
        }
        if (id == R.id.lzh) {
            C2201991Azy.LIZLLL("show_insights_red").LJIIIZ("show_insights_red", false);
            l4();
            return;
        }
        if (id == R.id.wrq) {
            v4();
            return;
        }
        if (id == R.id.l7i) {
            return;
        }
        if (id == R.id.accessibility) {
            SmartRouter.buildRoute(this, "aweme://setting/accessibility").open();
            return;
        }
        if (id == R.id.uei) {
            SmartRouter.buildRoute(this, "aweme://setting/powermode").open();
            return;
        }
        if (id == R.id.foz) {
            SmartRouter.buildRoute(this, "aweme://setting/datasaver").open();
            TrackerAttributionWrapper.LIZLLL("enter_data_saver", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickDataSaver", "()V", "0");
            return;
        }
        if (id == R.id.dhm) {
            X3();
            return;
        }
        if (id == R.id.nu8 || id == R.id.e5f || id != R.id.zsx) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder6 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder6.appendParam("enter_from", "settings_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_device_auth_settings", eventMapBuilderNewBuilder6.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "clickSystemAuthority", "()V", "0");
        SmartRouter.buildRoute(this, "aweme://setting/system_permission").open();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Uri data;
        Uri data2;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.a = findViewById(R.id.status_bar);
        this.b = (ViewGroup) findViewById(R.id.root);
        this.c = (TextTitleBar) findViewById(R.id.title_bar);
        this.d = (CommonItemView) findViewById(R.id.hh__res_0x7f0a348c);
        this.e = (CommonItemView) findViewById(R.id.e5f);
        this.f = (CommonItemView) findViewById(R.id.rw);
        this.g = (CommonItemView) findViewById(R.id.sea);
        this.h = (CommonItemView) findViewById(R.id.df0);
        Hive.INSTANCE.getClass();
        IXrtcAbService iXrtcAbService = (IXrtcAbService) Hive.LIZIZ(IXrtcAbService.class);
        if (iXrtcAbService != null && iXrtcAbService.LIZ()) {
            this.h.setLeftText(getString(R.string.__res_0x7f117b75));
        } else {
            this.h.setLeftText(getString(R.string.__res_0x7f117b81));
        }
        this.i = (CommonItemView) findViewById(R.id.un5);
        this.j = (CommonItemView) findViewById(R.id._3r__res_0x7f0ac13f);
        this.k = (CommonItemView) findViewById(R.id.es1);
        this.p = (LinearLayout) findViewById(R.id.p0);
        this.l = (CommonItemView) findViewById(R.id.km2);
        this.w = (NestedScrollView) findViewById(R.id.sr_);
        this.f4678m = (CommonItemView) findViewById(R.id.ilb);
        this.n = (CommonItemView) findViewById(R.id.z_h_res_0x7f0aab4e);
        this.o = (CommonItemView) findViewById(R.id.about_ame);
        this.q = (CommonItemView) findViewById(R.id.un__res_0x7f0a87c5);
        this.r = (CommonItemView) findViewById(R.id.e80);
        this.s = (CommonItemView) findViewById(R.id.c_a_res_0x7f0a1944);
        this.f4679t = (CommonItemView) findViewById(R.id.zsx);
        this.u = (TextView) findViewById(R.id._31o_res_0x7f0ac2b9);
        this.v = (TextView) findViewById(R.id._3_f_res_0x7f0ac493);
        this.x = (CommonItemView) findViewById(R.id.ske);
        this.y = (CommonItemView) findViewById(R.id.skh);
        this.f4676X = findViewById(R.id.ski);
        this.z = (CommonItemView) findViewById(R.id.pzg);
        this.A = (CommonItemView) findViewById(R.id._30_res_0x7f0a0503);
        this.B = (CommonItemView) findViewById(R.id.logout);
        this.C = (CommonItemView) findViewById(R.id.rxu);
        this.D = (CommonItemView) findViewById(R.id.x5q);
        this.E = (CommonItemView) findViewById(R.id.rxm);
        this.F = (CommonItemView) findViewById(R.id.etr);
        this.G = (CommonItemView) findViewById(R.id.xzt);
        this.H = (CommonItemView) findViewById(R.id.kbi);
        this.I = (CommonItemView) findViewById(R.id.lzh);
        this.f4674J = (CommonItemView) findViewById(R.id.qyx);
        this.K = (CommonItemView) findViewById(R.id.wrq);
        this.L = (CommonItemView) findViewById(R.id.l7i);
        this.M = (CommonItemView) findViewById(R.id.accessibility);
        this.N = (CommonItemView) findViewById(R.id.uei);
        this.f4675O = (CommonItemView) findViewById(R.id.foz);
        this.P = (CommonItemView) findViewById(R.id.dhm);
        findViewById(R.id.ln3);
        this.Q = (CommonItemView) findViewById(R.id.nu8);
        Window window = getWindow();
        if (window != null) {
            window.setSoftInputMode(2);
        }
        this.R = findViewById(R.id.h66);
        AwemePaasTargetUtilsKt.call(new AObjectS335S0100000_48(this, 7));
        this.S = (RelativeLayout) findViewById(R.id.xzv);
        this.T = (DuxSearchBar) findViewById(R.id.xzu);
        this.U = (RecyclerView) findViewById(R.id.xzw);
        this.U = (RecyclerView) findViewById(R.id.xzw);
        DuxSearchBar duxSearchBar = this.T;
        if (duxSearchBar != null) {
            this.V = duxSearchBar.getDuxInputView().getEditText();
        }
        this.W = (DmtStatusView) findViewById(R.id.uje);
        Intent intent = getIntent();
        if (intent != null) {
            String stringExtra = intent.getStringExtra("previous_page");
            this.b1 = stringExtra;
            if (TextUtils.isEmpty(stringExtra) && (data2 = intent.getData()) != null) {
                this.b1 = data2.getQueryParameter("previous_page");
            }
            if (TextUtils.isEmpty(this.b1)) {
                this.b1 = "others";
            }
            this.g1 = intent.getStringExtra("enter_sidebar_method");
            this.p1 = intent.getLongExtra("enter_sidebar_time", -1L);
            if ((TextUtils.isEmpty(this.g1) || this.p1 <= 0) && (data = intent.getData()) != null) {
                if (TextUtils.isEmpty(this.g1)) {
                    this.g1 = data.getQueryParameter("enter_sidebar_method");
                }
                if (this.p1 <= 0) {
                    String queryParameter = data.getQueryParameter("enter_sidebar_time");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        try {
                            this.p1 = Long.parseLong(queryParameter);
                        } catch (NumberFormatException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.SettingNewVersionActivity", "initSideBarParams", "java/lang/NumberFormatException", ProfileManager.VERSION);
                            this.p1 = -1L;
                        }
                    }
                }
            }
            if (TextUtils.isEmpty(this.g1)) {
                this.g1 = "others";
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", this.b1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_setting_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "com.ss.android.ugc.aweme.setting.ui.SettingNewVersionActivity", "initPreviousPageAndMob", "()V", "0");
        this.V0 = new C2252301Cyv(this.b1);
        initView();
        this.x.setLeftText("Debug Test");
        this.x.setVisibility(8);
        ALog.i("Sandbox_SettingsNewVersion", "init Open Developer Mode View,do nothing");
        if (AccountProxyService.userService().getCurUser() != null && AccountProxyService.userService().getCurUser().getIsCreater() && SharePrefCache.inst().getCanCreateInsights().getCache().booleanValue()) {
            this.I.setVisibility(0);
        }
        this.H0 = C1321460kNp.LIZJ;
        initListener();
        F4();
        AwemePaasTargetUtilsKt.call(new AObjectS333S0100000_44(this, 21));
    }

    public final void L4(CellTitle cellTitle, CellDotType dotType) {
        C2252301Cyv c2252301Cyv = this.V0;
        if (c2252301Cyv != null) {
            c2252301Cyv.getClass();
            Intrinsics.checkNotNullParameter(cellTitle, "cellTitle");
            Intrinsics.checkNotNullParameter(dotType, "dotType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("previous_page", c2252301Cyv.LIZ);
            eventMapBuilderNewBuilder.appendParam("cell_title", cellTitle.getTitle());
            eventMapBuilderNewBuilder.appendParam("red_dot_type", dotType.getType());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_setting_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.setting.ui.SettingsMobHelper", "com.ss.android.ugc.aweme.setting.ui.SettingsMobHelper", "mobSettingCellShow", "(Lcom/ss/android/ugc/aweme/setting/ui/CellTitle;Lcom/ss/android/ugc/aweme/setting/ui/CellDotType;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        LoginAuthLoadingDialog loginAuthLoadingDialog;
        if (!isFinishing() && (loginAuthLoadingDialog = this.P0) != null && loginAuthLoadingDialog.isShowing()) {
            this.P0.dismiss();
        }
    }
}
