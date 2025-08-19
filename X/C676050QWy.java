package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.readedpage.bottom.HasReadLikeBottomDialog;
import com.ss.android.ugc.aweme.im.business.readedpage.bottom.HasReadLikeViewPagerAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676050QWy extends Fragment implements SceneInterface {
    public final String c;
    public HasReadLikeViewPagerAdapter d;
    public ViewPager e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/readedpage/bottom/HasReadLikeViewPagerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HasReadLikeViewPagerFragment";
    }

    public C676050QWy() {
        this("from_like");
    }

    public C676050QWy(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.c = from;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.d = new HasReadLikeViewPagerAdapter(childFragmentManager);
        if (this.e == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._41t_res_0x7f0ac908);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.e = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        ViewPager viewPager = this.e;
        ViewPager viewPager2 = null;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        HasReadLikeViewPagerAdapter hasReadLikeViewPagerAdapter = this.d;
        if (hasReadLikeViewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            hasReadLikeViewPagerAdapter = null;
        }
        viewPager.setAdapter(hasReadLikeViewPagerAdapter);
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0ri_res_0x7f0aae26);
        ViewPager viewPager3 = this.e;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        tabLayout.setupWithViewPager(viewPager3);
        if (Intrinsics.areEqual(this.c, "from_has_read")) {
            ViewPager viewPager4 = this.e;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager4 = null;
            }
            viewPager4.setCurrentItem(1);
        } else {
            ViewPager viewPager5 = this.e;
            if (viewPager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                viewPager5 = null;
            }
            viewPager5.setCurrentItem(0);
        }
        ViewPager viewPager6 = this.e;
        if (viewPager6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
        } else {
            viewPager2 = viewPager6;
        }
        viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0QWz
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                String str;
                if (i == 0) {
                    str = "message_like";
                } else {
                    str = "message_read";
                }
                HasReadLikeBottomDialog.Companion.getClass();
                C1854550yFe.LLFFF(HasReadLikeBottomDialog.CONVERSATION_ID, str, "im_search_slide", str);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1af4, viewGroup, false);
    }
}
