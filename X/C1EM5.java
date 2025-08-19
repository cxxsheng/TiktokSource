package X;

import Y.ACListenerS85S0100000_49;
import Y.AConsumerS136S0100000_49;
import Y.AConsumerS182S0000000_19;
import Y.AObserverS275S0100000_49;
import Y.ASListenerS35S0100000_49;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feed.BannerSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.setting.LiveFeedSettings;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Map;

/* renamed from: X.1EM5, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1EM5 extends AbstractC2284181EMb {
    public static final /* synthetic */ int x = 0;
    public BannerSwipeRefreshLayout j;
    public C2284241EMh k;
    public C302660Bmv l;

    /* renamed from: m, reason: collision with root package name */
    public C1EMH f4781m;
    public C1EMB n;
    public C2284731EOe o;
    public C276990Amc p;
    public View q;
    public ImageView r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ImageView f4782t;
    public int u = -1;
    public long v;
    public boolean w;

    public boolean NV() {
        return !(this instanceof C1EMY);
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/feed/fragment/BaseTabFeedFragment";
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseTabFeedFragment";
    }

    @Override // X.AbstractC2284181EMb
    public final void CV() {
        C1EMH c1emh = this.f4781m;
        if (c1emh != null) {
            c1emh.d = true;
        }
    }

    @Override // X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public final long EH() {
        return HV();
    }

    @Override // X.AbstractC2284181EMb, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        LJJLIIIJL();
    }

    public long HV() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getLong("id");
        }
        return -1L;
    }

    public final void FV() {
        TextView textView = this.s;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ImageView imageView = this.f4782t;
        if (imageView != null) {
            if (this.w) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
    }

    @Override // X.AbstractC2284181EMb, X.InterfaceC2284561ENn
    public int Hr() {
        int iIntValue = LiveFeedSettings.FEED_PRELOAD.getValue().intValue();
        if (iIntValue <= 1) {
            return 4;
        }
        return iIntValue;
    }

    public boolean KV() {
        if (LiveFeedSettings.LIVE_DRAWER_OPEN_LIVE.getValue().intValue() != 0) {
            return true;
        }
        return false;
    }

    public void LJJLIIIJL() {
        this.v = 0L;
        C1EMH c1emh = this.f4781m;
        if (c1emh != null && c1emh.f == Long.MAX_VALUE) {
            c1emh.f = System.currentTimeMillis();
        }
    }

    public boolean MV() {
        if (LiveFeedSettings.START_LIVE_ICON_POSITION.getValue().intValue() != 0) {
            return true;
        }
        return false;
    }

    public void IV() {
        C1EMH c1emh = this.f4781m;
        if (c1emh != null) {
            if (!c1emh.d && c1emh.f != Long.MAX_VALUE && System.currentTimeMillis() - c1emh.f > LiveFeedSettings.MAIN_REFRESH_TIME_OUT.getValue().intValue()) {
                c1emh.e.onNext(RxUtil.LIZLLL);
            }
            c1emh.f = Long.MAX_VALUE;
            c1emh.d = false;
        }
    }

    @Override // X.AbstractC2284181EMb
    public C1EN1 vV() {
        C1EMU c1emu = this.d;
        c1emu.c = HV();
        c1emu.d = this;
        C2284241EMh c2284241EMh = (C2284241EMh) ViewModelProviders.of(this, c1emu).get(C2284241EMh.class);
        this.k = c2284241EMh;
        c2284241EMh.e.observe(this, new AObserverS275S0100000_49(this, 17));
        BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.j;
        if (bannerSwipeRefreshLayout != null) {
            bannerSwipeRefreshLayout.setOnRefreshListener(new InterfaceC283240Awh() { // from class: X.1EM9
                @Override // X.InterfaceC283240Awh
                public final void onRefresh() {
                    this.LIZ.k.fl1("feed_refresh");
                }
            });
        }
        return this.k;
    }

    @Override // X.AbstractC2284181EMb
    public RecyclerView.ItemDecoration zV() {
        RecyclerView recyclerView = this.e;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), this.e.getPaddingTop(), this.e.getPaddingRight(), this.e.getPaddingBottom());
        return new C0BLG();
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ((ILiveService) ServiceManager.getService(ILiveService.class)).unMuteLivePlayer();
        IV();
        int i = this.u;
        SettingKey<Integer> settingKey = LiveFeedSettings.START_LIVE_ICON_POSITION;
        if (i != settingKey.getValue().intValue() || !MV()) {
            this.u = settingKey.getValue().intValue();
            if (MV()) {
                this.r.setVisibility(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.r.getLayoutParams();
                int iIntValue = settingKey.getValue().intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 3) {
                        layoutParams.gravity = 81;
                    } else {
                        layoutParams.gravity = 8388693;
                    }
                } else {
                    layoutParams.gravity = 8388691;
                }
            } else {
                this.r.setVisibility(8);
            }
        }
        FV();
    }

    public final void GV() {
        if (System.currentTimeMillis() - this.v <= PageSessionHandleDelay.DEFAULT) {
            return;
        }
        C2359291HGy.LIZLLL().sendFeedClickLog(1);
        this.v = System.currentTimeMillis();
        if (!C1606010rmm.LIZIZ.user().isLogin()) {
            C1606010rmm.LIZIZ.user().login(getActivity(), new C2284091ELs(this), "", "", 0, "", "", "");
            return;
        }
        try {
            if (getContext() != null) {
                ((ILiveService) ServiceManager.getService(ILiveService.class)).muteLivePlayer();
                ((ILiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)).handle(getContext(), "sslocal://webcast_open_live");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.fra.bas109", "gotlivrecpag", "java/lang/Exception", ProfileManager.VERSION);
            ((ILiveService) ServiceManager.getService(ILiveService.class)).unMuteLivePlayer();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // X.AbstractC2284181EMb
    public C2284261EMj wV(C2284261EMj c2284261EMj) {
        c2284261EMj.LJIIIZ = new C0B8Y() { // from class: X.1EM6
            @Override // X.C0B8Y
            public final void LIZIZ(RecyclerView recyclerView) {
                BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.LIZ.j;
                if (bannerSwipeRefreshLayout != null) {
                    bannerSwipeRefreshLayout.G = recyclerView;
                }
            }

            @Override // X.C0B8Y
            public final void LIZ(ViewPager viewPager, View view) {
                BannerSwipeRefreshLayout bannerSwipeRefreshLayout = this.LIZ.j;
                if (bannerSwipeRefreshLayout != null) {
                    bannerSwipeRefreshLayout.E = viewPager;
                    bannerSwipeRefreshLayout.F = view;
                }
            }
        };
        return c2284261EMj;
    }

    @Override // X.AbstractC2284181EMb, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            LJJLIIIJL();
        } else {
            IV();
        }
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey("user_visible")) {
            setUserVisibleHint(arguments.getBoolean("user_visible"));
        }
    }

    public static void JV(Long l) {
        PluginProperty<Map<String, Long>> pluginProperty = LivePluginProperties.LJJ;
        pluginProperty.LIZ().put("show_times", l);
        pluginProperty.LIZ().put("last_show_time", Long.valueOf(System.currentTimeMillis()));
    }

    public void initView(View view) {
        boolean z;
        if (NV()) {
            this.j = (BannerSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zlz);
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0_h_res_0x7f0ab15d);
        this.r = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS85S0100000_49(this, 8));
        if (!C1606010rmm.LIZIZ.user().isLogin()) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            C2359291HGy.LIZLLL().sendFeedClickLog(0);
        } else if (KV() && C1606010rmm.LIZIZ.user().isLogin()) {
            C1606010rmm.LIZIZ.user().requestLivePermission(new InterfaceC2322331Foa() { // from class: X.1ELu
                @Override // X.InterfaceC2322331Foa
                public final void onFailed(Throwable th) {
                    PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
                    Boolean bool2 = Boolean.FALSE;
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, bool2);
                    ALogger.e("BaseTabFeedFragment", th.toString());
                }

                @Override // X.InterfaceC2322331Foa
                public final void onSuccess(boolean z2) {
                    PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_FEED_TO_START_LIVE;
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, boolValueOf);
                    ALogger.e("BaseTabFeedFragment", "Success");
                    this.LIZ.FV();
                    if (z2) {
                        C2359291HGy.LIZLLL().sendFeedClickLog(0);
                    }
                }
            });
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cc7);
        this.s = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS85S0100000_49(this, 9));
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cc8);
        this.f4782t = imageView2;
        imageView2.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f4782t, new ACListenerS85S0100000_49(this, 10));
        if (KV()) {
            Map<String, Long> mapLIZ = LivePluginProperties.LJJ.LIZ();
            if (mapLIZ.get("show_times") == null) {
                JV(1L);
            } else {
                Long l = mapLIZ.get("show_times");
                if (l.longValue() < 3) {
                    JV(Long.valueOf(l.longValue() + 1));
                } else {
                    Long l2 = mapLIZ.get("last_show_time");
                    if (l2 == null) {
                        l2 = 0L;
                    }
                    if (Long.valueOf(System.currentTimeMillis()).longValue() - l2.longValue() > 604800000) {
                        JV(1L);
                    }
                    z = false;
                }
            }
            z = true;
        } else {
            z = false;
        }
        this.w = z;
        if (z) {
            C2359291HGy.LIZLLL().sendLog("livesdk_drawer_page_inspire_live_button_show", null, IRoom.class, C274780Aj3.class);
        }
        this.e.addOnScrollListener(new ASListenerS35S0100000_49(this, 15));
        FV();
    }

    @Override // X.AbstractC2284181EMb, X.C04YA, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C1EMU c1emu = this.d;
        c1emu.c = HV();
        this.l = (C302660Bmv) ViewModelProviders.of(this, c1emu).get(C302660Bmv.class);
        C2284821EOn c2284821EOnLJFF = C2284831EOo.LJFF();
        C805840VcZ c805840VcZ = new C805840VcZ();
        C773800UGx.LIZ.getClass();
        this.n = new C1EMB(c2284821EOnLJFF, c805840VcZ, C773800UGx.LIZIZ());
        this.o = (C2284731EOe) ViewModelProviders.of(getActivity(), this.n).get(C1EMD.class);
        C1EMH c1emh = (C1EMH) ViewModelProviders.of(this, this.d).get(C1EMH.class);
        this.f4781m = c1emh;
        c1emh.e.subscribe(new AConsumerS136S0100000_49(this, 96), new AConsumerS182S0000000_19(31));
        this.p = (C276990Amc) ViewModelProviders.of(this, (ViewModelProvider.Factory) null).get(C276990Amc.class);
        this.c.v.observe(this, new AObserverS275S0100000_49(this, 16));
    }

    @Override // X.AbstractC2284181EMb, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        this.q = viewOnCreateView;
        initView(viewOnCreateView);
        return this.q;
    }
}
