package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS3S0100100_6;
import Y.AConsumerS6S0000100_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.liveinteract.interact.audience.presenter.InteractAudienceApplyPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZ8, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BZ8 extends C0BW2<AbstractC293610BWa> {
    public static final /* synthetic */ int s = 0;
    public ViewPager f;
    public ViewGroup g;
    public C0BZA h;
    public IRoom j;
    public View k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f1409m;
    public DataCenter n;
    public C0BZF o;
    public C0BZE p;
    public TextView q;
    public final C0BZB r = new InterfaceC1698806eF<Integer>() { // from class: X.0BZB
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Integer num) {
            this.a.EV(num.intValue());
        }
    };

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/InteractAudienceContainerFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractAudienceContainerFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        return this.g;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        C0C7H.LJIIJ().LJIIIZ(this.r);
    }

    public final void EV(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.q.setText(R.string.__res_0x7f11a1f5);
                    return;
                }
                return;
            }
            this.q.setText(R.string.__res_0x7f119ad2);
            return;
        }
        this.q.setText(R.string.__res_0x7f11a1ca);
    }

    public static C0BZ8 CV(C0BUS c0bus, DataCenter dataCenter) {
        C0BZ8 c0bz8 = new C0BZ8();
        c0bz8.c = c0bus;
        c0bz8.n = dataCenter;
        c0bz8.f1409m = 0;
        c0bz8.l = ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        return c0bz8;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        InterfaceC295540BbR.S3.getClass();
        if (C297010Bdo.LIZ() != null) {
            C297010Bdo.LIZ().getLinkUserCenter().E();
        }
        C0BZN.R3.getClass();
        if (C294390BZa.LIZ() != null) {
            C294390BZa.LIZ().getLinkUserCenter().E();
        }
        ((InterfaceC918970Zue) Observable.timer(300L, TimeUnit.MILLISECONDS).as(uV())).LIZ(new AConsumerS94S0100000_6(this, 72));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0BZA] */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d399b, viewGroup, false);
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.f = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zyd);
        C0BUS c0bus = this.c;
        DataCenter dataCenter = this.n;
        C0BZF c0bzf = new C0BZF();
        c0bzf.c = c0bus;
        Boolean bool = Boolean.FALSE;
        c0bzf.l = ((Boolean) dataCenter.get("data_is_anchor", (String) bool)).booleanValue();
        this.o = c0bzf;
        C0BUS view = this.c;
        DataCenter dataCenter2 = this.n;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
        C0BZE c0bze = new C0BZE();
        c0bze.e = new InteractAudienceApplyPresenter(c0bze);
        c0bze.c = view;
        c0bze.g = (IRoom) dataCenter2.get("data_room");
        Object obj = dataCenter2.get("data_is_anchor", (String) bool);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        c0bze.h = ((Boolean) obj).booleanValue();
        this.p = c0bze;
        final FragmentManager childFragmentManager = getChildFragmentManager();
        this.h = new FragmentPagerAdapter(childFragmentManager) { // from class: X.0BZA
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return 2;
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i) {
                if (i == 0) {
                    return this.a.p;
                }
                return this.a.o;
            }
        };
        this.f.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0BZ9
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                try {
                    if (i == 0) {
                        this.a.p.logShow();
                        return;
                    }
                    C0BZF c0bzf2 = this.a.o;
                    if (c0bzf2 instanceof C0BZF) {
                        c0bzf2.logShow();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.fra.InteractAudienceContainerFragment$2", "opagsel1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.f.setAdapter(this.h);
        this.f.setCurrentItem(this.f1409m);
        this.j = (IRoom) this.n.get("data_room");
        ViewGroup viewGroup2 = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d399c, (ViewGroup) null);
        this.g = viewGroup2;
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._0tf_res_0x7f0aae86);
        tabLayout.addTab(tabLayout.newTab());
        tabLayout.addTab(tabLayout.newTab());
        tabLayout.setupWithViewPager(this.f);
        tabLayout.getTabAt(0).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119cef));
        tabLayout.getTabAt(0).setTag(C1621630sBy.LJJIII(R.string.__res_0x7f119cef));
        tabLayout.getTabAt(1).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119cf6));
        tabLayout.getTabAt(1).setTag(C1621630sBy.LJJIII(R.string.__res_0x7f119cf6));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.xv3), new ACListenerS40S0100000_2(this, 382));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.close), new ACListenerS40S0100000_2(this, 383));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id.amz);
        this.q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.g, R.id._78_res_0x7f0a05ab);
        if (this.l) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            this.q.setVisibility(8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            this.q.setVisibility(0);
            EV(((Integer) C0C7H.LJIIJ().LIZIZ).intValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, new ACListenerS43S0100000_6(this, 115));
            C0C7H.LJIIJ().LJI(this.r);
        }
        if (this.j != null) {
            if (C0Q6W.LJIIL()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getLinkWaitingList(this.j.getId(), 50L, "").as(uV())).LIZJ(new AConsumerS3S0100100_6(this, jCurrentTimeMillis, 0), new AConsumerS6S0000100_6(jCurrentTimeMillis, 0));
            } else {
                ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).getPageList(this.j.getId(), KtExtFunsKt.parseLong(this.j.getOwner().getIdString()), this.j.getOwner().getIdString(), 1, 0, 0L, false, "", 0L, "", "InteractAudienceFragmentStart").as(uV())).LIZJ(new AConsumerS94S0100000_6(this, 73), new AConsumerS176S0000000_6(3));
            }
        }
        return this.k;
    }
}
