package X;

import Y.ACListenerS42S0100000_4;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.RequestStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumHorizontalTag;
import com.ss.android.ugc.aweme.poi.photopage.view.PoiAlbumTagLayout;
import com.ss.android.ugc.aweme.poi.photopage.view.ScrollFlexViewPager;
import com.ss.android.ugc.aweme.poi.ui.PoiRewardLabel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.16H2, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16H2 extends AmeBaseFragment {
    public C16H1 c;
    public PoiAlbumTagLayout d;
    public ScrollFlexViewPager e;
    public DmtStatusView f;
    public View g;
    public DmtTabLayout h;
    public LinearLayout j;
    public PoiRewardLabel k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f4274m;
    public final C20789216Gp n = new ViewPager.OnPageChangeListener() { // from class: X.16Gp
        public boolean a;

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrolled(int i, float f, int i2) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            if (i != 0) {
                if (i == 1) {
                    this.a = true;
                    return;
                }
                return;
            }
            this.a = false;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageSelected(int i) {
            int i2;
            if (this.a) {
                C16H1 c16h1 = this.b.c;
                if (c16h1 != null) {
                    i2 = c16h1.E;
                } else {
                    i2 = 0;
                }
                C20788216Gf.LJIIIZ(c16h1, i2, i);
                C16H1 c16h12 = this.b.c;
                if (c16h12 != null) {
                    c16h12.E = i;
                }
            }
        }
    };
    public int o;
    public int p;
    public int q;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/poi/photopage/fragment/PoiAlbumContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PoiAlbumContainerFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final boolean uV() {
        C16H1 c16h1;
        PoiAlbumParams poiAlbumParams;
        PoiAlbumParams poiAlbumParams2;
        C16H1 c16h12 = this.c;
        if ((c16h12 == null || (poiAlbumParams2 = c16h12.j) == null || !poiAlbumParams2.getShowMultiPager()) && ((c16h1 = this.c) == null || (poiAlbumParams = c16h1.j) == null || !poiAlbumParams.getShowSingleLineFilterOnly())) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        PoiAlbumTagLayout poiAlbumTagLayout;
        PoiAlbumHorizontalTag poiAlbumHorizontalTag;
        super.onHiddenChanged(z);
        if (!z && (poiAlbumTagLayout = this.d) != null && (poiAlbumHorizontalTag = poiAlbumTagLayout.e) != null) {
            poiAlbumHorizontalTag.LIZ();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        PoiAlbumHorizontalTag poiAlbumHorizontalTag;
        MutableLiveData<List<TabInfo>> mutableLiveData;
        List<TabInfo> value;
        PoiAlbumTagLayout poiAlbumTagLayout;
        FlowLayout flowTagContainer;
        super.setUserVisibleHint(z);
        if (z) {
            C16H1 c16h1 = this.c;
            if (c16h1 != null && (mutableLiveData = c16h1.l) != null && (value = mutableLiveData.getValue()) != null && value.size() > 0 && (poiAlbumTagLayout = this.d) != null && (flowTagContainer = poiAlbumTagLayout.getFlowTagContainer()) != null) {
                TimonTransmit.android_view_View_postDelayed(flowTagContainer, new Runnable() { // from class: X.16HO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PoiAlbumTagLayout poiAlbumTagLayout2 = this.a.d;
                        if (poiAlbumTagLayout2 != null) {
                            poiAlbumTagLayout2.LIZIZ(true);
                        }
                    }
                }, PageSessionHandleDelay.DEFAULT);
            }
            PoiAlbumTagLayout poiAlbumTagLayout2 = this.d;
            if (poiAlbumTagLayout2 != null && (poiAlbumHorizontalTag = poiAlbumTagLayout2.e) != null) {
                poiAlbumHorizontalTag.LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<RequestStatus> mutableLiveData;
        MutableLiveData<C16HE> mutableLiveData2;
        MutableLiveData<RequestStatus> mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4;
        MutableLiveData<AlbumPageStatus> mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6;
        MutableLiveData<List<TabInfo>> mutableLiveData7;
        MutableLiveData<RequestStatus> mutableLiveData8;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (C16H1) C0XUD.LIZ(getActivity(), C16H1.class);
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            C16H1 c16h1 = this.c;
            if (c16h1 != null && (mutableLiveData8 = c16h1.s) != null) {
                mutableLiveData8.setValue(RequestStatus.FAIL);
            }
        } else {
            C16H1 c16h12 = this.c;
            if (c16h12 != null && (mutableLiveData = c16h12.s) != null) {
                mutableLiveData.setValue(RequestStatus.LOADING);
            }
            C16H1 c16h13 = this.c;
            if (c16h13 != null) {
                c16h13.Zk1();
            }
        }
        C16H1 c16h14 = this.c;
        if (c16h14 != null && (mutableLiveData7 = c16h14.l) != null) {
            mutableLiveData7.observe(this, new C2281408q1(new ALambdaS926S0100000_42(this, 415)));
        }
        C16H1 c16h15 = this.c;
        if (c16h15 != null && (mutableLiveData6 = c16h15.I) != null) {
            mutableLiveData6.observe(this, new C2281408q1(new ALambdaS888S0100000_4(this, 638)));
        }
        C16H1 c16h16 = this.c;
        if (c16h16 != null && (mutableLiveData5 = c16h16.i) != null) {
            mutableLiveData5.observe(this, new C2281408q1(new ALambdaS926S0100000_42(this, 412)));
        }
        C16H1 c16h17 = this.c;
        if (c16h17 != null && (mutableLiveData4 = c16h17.D) != null) {
            mutableLiveData4.observe(this, new C2281408q1(new ALambdaS888S0100000_4(this, 637)));
        }
        C16H1 c16h18 = this.c;
        if (c16h18 != null && (mutableLiveData3 = c16h18.s) != null) {
            mutableLiveData3.observe(this, new C2281408q1(new ALambdaS926S0100000_42(this, 413)));
        }
        C16H1 c16h19 = this.c;
        if (c16h19 != null && (mutableLiveData2 = c16h19.H) != null) {
            mutableLiveData2.observe(this, new C2281408q1(new ALambdaS926S0100000_42(this, 414)));
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getActivity());
        builder.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        ButtonStyle buttonStyle = ButtonStyle.BORDER;
        builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 463));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getActivity());
        builder2.title(R.string.__res_0x7f116952);
        builder2.desc(R.string.__res_0x7f1169b3);
        builder2.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 462));
        DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
        DmtStatusView dmtStatusView = this.f;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getActivity());
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        DmtStatusView dmtStatusView2 = this.f;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setForceLightTheme(Boolean.TRUE);
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.Transparent);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d28f9, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tha);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams.height = StatusBarUtil.getStatusBarHeight() + ((int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 44.0f));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        this.d = (PoiAlbumTagLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aik);
        this.e = (ScrollFlexViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aiu);
        this.f = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aii);
        this.h = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aih);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3ya_res_0x7f0ac232);
        this.k = (PoiRewardLabel) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3x__res_0x7f0ac22e);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i_f_res_0x7f0a3f8f);
        this.f4274m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b9g);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
