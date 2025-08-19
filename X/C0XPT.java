package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.viewpager.IBtmFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.profile.sidebar.ProfileSideBarLog;
import com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

@BtmPage(auto = false, value = "a1128.b0740")
/* renamed from: X.0XPT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XPT extends CommonPageFragment implements InterfaceC1853410yDo, IBtmFragment, ViewPager.OnPageChangeListener {
    public boolean c;
    public ScrollableViewPager d;
    public AbstractC21647719h2 e;
    public boolean f;
    public C0XPU g;

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sidebar/ProfileHomeSideBarFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ProfileHomeSideBarFragment";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "page_setting";
    }

    @Override // com.bytedance.android.btm.api.viewpager.IBtmFragment
    public final Boolean disableUserVisibleHint() {
        return Boolean.TRUE;
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(C0XPT.class, "a1128.b0740", false);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.LJJL("right_sidebar");
        }
        this.f = true;
        this.g = null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.Tl0("right_sidebar");
        }
        ScrollableViewPager scrollableViewPager = this.d;
        if (scrollableViewPager != null) {
            scrollableViewPager.LJJIJLIJ(this);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause, mInSideBar=");
        sb.append(this.c);
        String strRelease = StringBuilderCache.release(sb);
        c0xp6.getClass();
        ProfileSideBarLog.LIZLLL("ProfileHomeSideBarFragment", strRelease);
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.onPause("right_sidebar");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C0XP6 c0xp6 = C0XP6.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume, isInSideBar=");
        sb.append(this.c);
        String strRelease = StringBuilderCache.release(sb);
        c0xp6.getClass();
        ProfileSideBarLog.LIZLLL("ProfileHomeSideBarFragment", strRelease);
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.onResume("right_sidebar");
        }
    }

    public final C0XPU uV() {
        HomeSideBarLogicManager homeSideBarLogicManagerUl = null;
        if (this.f) {
            return null;
        }
        C0XPU c0xpu = this.g;
        if (c0xpu != null) {
            return c0xpu;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC852170XOi interfaceC852170XOi = (InterfaceC852170XOi) C788130Up6.LJFF(InterfaceC852170XOi.class, activity);
            if (interfaceC852170XOi != null) {
                homeSideBarLogicManagerUl = interfaceC852170XOi.ul("right_sidebar");
            }
            this.g = homeSideBarLogicManagerUl;
        }
        return homeSideBarLogicManagerUl;
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.Ql0(i, "right_sidebar");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0XP6.LIZIZ.LIZJ("ProfileHomeSideBarFragment", "onCreate start");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            Intrinsics.checkNotNullParameter(abstractC21647719h2LIZ, "<set-?>");
            this.e = abstractC21647719h2LIZ;
        }
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.LLJJJ("right_sidebar");
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        AbstractC21647719h2 abstractC21647719h2 = this.e;
        if (abstractC21647719h2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
            abstractC21647719h2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(abstractC21647719h2.getPagerNameByIndex(i), "page_setting");
        if ((C0XT5.LIZ() || LargeFontModeService.LIZ().fontHotSwitchEnable()) && zAreEqual && this.c) {
            C0XP6.LIZIZ.LIZJ("ProfileHomeSideBarFragment", "selected Repeat，do nothing");
            return;
        }
        if (zAreEqual) {
            C0XPU c0xpuUV = uV();
            if (c0xpuUV != null) {
                c0xpuUV.gM0("right_sidebar");
            }
            AccountProxyService.loginService().LJIILIIL();
            C19270310Kk.LIZIZ.LJJJI(getContext());
            BtmSDK.INSTANCE.onPageShow((Fragment) this, Boolean.TRUE);
        } else if (this.c) {
            C0XPU c0xpuUV2 = uV();
            if (c0xpuUV2 != null) {
                c0xpuUV2.cS("right_sidebar");
            }
            BtmSDK.INSTANCE.onPageHide((Fragment) this, Boolean.FALSE);
        }
        C0XPU c0xpuUV3 = uV();
        if (c0xpuUV3 != null) {
            c0xpuUV3.W71("right_sidebar");
        }
        this.c = zAreEqual;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ScrollableViewPager viewPager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            c0xpuUV.uz("right_sidebar");
        }
        FragmentActivity activity = getActivity();
        AbstractC21647719h2 abstractC21647719h2 = null;
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
            if (iScrollSwitchAbility != null) {
                viewPager = iScrollSwitchAbility.getViewPager();
            } else {
                viewPager = null;
            }
            this.d = viewPager;
            if (viewPager != null) {
                viewPager.LIZJ(this);
            }
        }
        if (C0XT5.LIZ() || LargeFontModeService.LIZ().fontHotSwitchEnable()) {
            AbstractC21647719h2 abstractC21647719h22 = this.e;
            if (abstractC21647719h22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
                abstractC21647719h22 = null;
            }
            if (abstractC21647719h22.isCurrentPager("page_setting")) {
                AbstractC21647719h2 abstractC21647719h23 = this.e;
                if (abstractC21647719h23 != null) {
                    abstractC21647719h2 = abstractC21647719h23;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
                }
                onPageSelected(abstractC21647719h2.kl1("page_setting"));
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C0XPU c0xpuUV = uV();
        if (c0xpuUV != null) {
            return c0xpuUV.fO0("right_sidebar", inflater);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        C0XPU c0xpuUV;
        AbstractC21647719h2 abstractC21647719h2 = this.e;
        String strCurrentShowTab = null;
        if (abstractC21647719h2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
            abstractC21647719h2 = null;
        }
        int i3 = 1;
        int iKl1 = abstractC21647719h2.kl1("page_setting") - 1;
        if (iKl1 >= 0) {
            i3 = iKl1;
        }
        if (i == i3) {
            C0XPU c0xpuUV2 = uV();
            if (c0xpuUV2 != null) {
                c0xpuUV2.NX(f, "right_sidebar");
                return;
            }
            return;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, "homepage_profile") || (c0xpuUV = uV()) == null) {
            return;
        }
        c0xpuUV.jz0("right_sidebar");
    }
}
