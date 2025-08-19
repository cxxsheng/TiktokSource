package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsSearchUserResultFragment;
import com.ss.android.ugc.aweme.feedliveshare.screen.widget.FlsBottomSheetViewPager;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19264910Ii extends AmeBaseFragment implements ViewPager.OnPageChangeListener {
    public final AwemeListPanelParams c;
    public final InterfaceC830090Waa d;
    public final C10KT e;
    public DmtTabLayout f;
    public FlsBottomSheetViewPager g;
    public C10LM h;
    public final List<AmeBaseFragment> j;
    public final List<FlsFragmentTab> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f3896m;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsAwemeSearchResultFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsAwemeSearchResultFragment";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        C10LK.LJFF(getContext(), this.f);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        uV(i, true);
    }

    public final void uV(int i, boolean z) {
        if (((ArrayList) this.j).size() <= 0) {
            return;
        }
        Iterator it = ((ArrayList) this.j).iterator();
        while (it.hasNext()) {
            ActivityResultCaller activityResultCaller = (AmeBaseFragment) it.next();
            if (activityResultCaller instanceof InterfaceC19265010Ij) {
                ((InterfaceC19265010Ij) activityResultCaller).zw();
            }
        }
        ActivityResultCaller activityResultCaller2 = (AmeBaseFragment) ((ArrayList) this.j).get(i);
        if (activityResultCaller2 instanceof InterfaceC19265010Ij) {
            ((InterfaceC19265010Ij) activityResultCaller2).dw();
        }
        if (activityResultCaller2 instanceof InterfaceC19264610If) {
            ((InterfaceC19264610If) activityResultCaller2).An(this.l, this.f3896m, z);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (DmtTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xgn);
        this.g = (FlsBottomSheetViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xio);
        List<AmeBaseFragment> list = this.j;
        FlsFragmentTab flsFragmentTab = FlsFragmentTab.SearchVideo;
        ((ArrayList) list).add(new C19264410Id(flsFragmentTab, this.c, this.d, this.e));
        ((ArrayList) this.k).add(flsFragmentTab);
        AwemeListPanelParams awemeListPanelParams = this.c;
        if (awemeListPanelParams.LJIIIZ) {
            ((ArrayList) this.j).add(new FlsSearchUserResultFragment(awemeListPanelParams, this.d));
            ((ArrayList) this.k).add(FlsFragmentTab.SearchUser);
        }
        if (IMFlavorServiceImpl.LIZLLL().isLiveEnable()) {
            List<AmeBaseFragment> list2 = this.j;
            FlsFragmentTab flsFragmentTab2 = FlsFragmentTab.SearchLive;
            ((ArrayList) list2).add(new C19264410Id(flsFragmentTab2, this.c, this.d, this.e));
            ((ArrayList) this.k).add(flsFragmentTab2);
        }
        uV(0, true);
        FlsBottomSheetViewPager flsBottomSheetViewPager = this.g;
        if (flsBottomSheetViewPager != null) {
            flsBottomSheetViewPager.setOnPageChangeListener(this);
        }
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        C10LM c10lm = new C10LM(childFragmentManager);
        this.h = c10lm;
        c10lm.LJJ(this.j, this.k);
        FlsBottomSheetViewPager flsBottomSheetViewPager2 = this.g;
        if (flsBottomSheetViewPager2 != null) {
            flsBottomSheetViewPager2.setAdapter(this.h);
        }
        FlsBottomSheetViewPager flsBottomSheetViewPager3 = this.g;
        if (flsBottomSheetViewPager3 != null) {
            flsBottomSheetViewPager3.setCurrentItem(0);
        }
        FlsBottomSheetViewPager flsBottomSheetViewPager4 = this.g;
        if (flsBottomSheetViewPager4 != null) {
            flsBottomSheetViewPager4.setOffscreenPageLimit(1);
        }
        DmtTabLayout dmtTabLayout = this.f;
        if (dmtTabLayout != null) {
            dmtTabLayout.setCustomTabViewResId(R.layout.__res_0x7f0d11b9);
        }
        DmtTabLayout dmtTabLayout2 = this.f;
        if (dmtTabLayout2 != null) {
            dmtTabLayout2.LJIJJ(0, 0);
        }
        DmtTabLayout dmtTabLayout3 = this.f;
        if (dmtTabLayout3 != null) {
            dmtTabLayout3.setTabMode(0);
        }
        DmtTabLayout dmtTabLayout4 = this.f;
        if (dmtTabLayout4 != null) {
            dmtTabLayout4.setAutoFillWhenScrollable(true);
        }
        DmtTabLayout dmtTabLayout5 = this.f;
        if (dmtTabLayout5 != null) {
            dmtTabLayout5.setupWithViewPager(this.g);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11ac, viewGroup, false);
    }

    public C19264910Ii(AwemeListPanelParams params, C0R1V searchListener, C10KT listener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(searchListener, "searchListener");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = params;
        this.d = searchListener;
        this.e = listener;
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = "";
        this.f3896m = "";
    }
}
