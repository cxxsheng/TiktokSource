package X;

import Y.ACListenerS40S0100000_2;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.collect.view.ChatContentListFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AVI, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AVI extends AbstractC1866010yY8 {
    public View e;
    public DmtTabLayout f;
    public ViewPager g;
    public int h = 1;
    public final List<String> j = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C817760Vvn.LJFF(R.string.__res_0x7f1140bf), C817760Vvn.LJFF(R.string.__res_0x7f1140c4)});
    public final List<Fragment> k = new ArrayList();
    public String l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f4579m = "";
    public int n = this.h;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "GroupContentAndCollectFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/group/impl/business/collect/view/GroupContentAndCollectFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GroupContentAndCollectFragment";
    }

    public final String getConversationId() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("conversation_id")) == null) {
            return "";
        }
        return string;
    }

    public final String getEnterFrom() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            return "";
        }
        return string;
    }

    public final String getEnterMethod() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_method")) == null) {
            return "";
        }
        return string;
    }

    public final void IV(int i) {
        ActivityResultCaller activityResultCaller = (Fragment) CollectionsKt___CollectionsKt.getOrNull(this.k, i);
        if (activityResultCaller instanceof InterfaceC549900Laj) {
            C552400Lel.LIZIZ(getConversationId(), ((InterfaceC549900Laj) activityResultCaller).q7(), this.l, this.f4579m);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        String string;
        int i2;
        C2235411CUm c2235411CUm;
        TextView textView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1892, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j_g_res_0x7f0a4588);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2571));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j_h_res_0x7f0a4589);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (DmtTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j_i_res_0x7f0a458a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.g = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("container_select_index", 1);
        } else {
            i = 1;
        }
        this.h = i;
        if (i < 0 || i >= this.j.size()) {
            this.h = 1;
        }
        this.n = this.h;
        this.l = getEnterFrom();
        this.f4579m = getEnterMethod();
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("key_message_id");
        } else {
            string = null;
        }
        List<Integer> list = ChatContentListFragment.l;
        String conversationId = getConversationId();
        String enterFrom = getEnterFrom();
        String enterMethod = getEnterMethod();
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        ChatContentListFragment chatContentListFragment = new ChatContentListFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("conversation_id", conversationId);
        if (string == null) {
            string = "";
        }
        bundle2.putString("message_uuid", string);
        bundle2.putString("enter_from", enterFrom);
        bundle2.putString("enter_method", enterMethod);
        chatContentListFragment.setArguments(bundle2);
        String conversationId2 = getConversationId();
        String enterFrom2 = getEnterFrom();
        String enterMethod2 = getEnterMethod();
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            i2 = arguments3.getInt("collect_select_index", 0);
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(conversationId2, "conversationId");
        Intrinsics.checkNotNullParameter(enterFrom2, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod2, "enterMethod");
        C550800LcB c550800LcB = new C550800LcB();
        Bundle bundle3 = new Bundle();
        bundle3.putString("conversation_id", conversationId2);
        bundle3.putString("enter_from", enterFrom2);
        bundle3.putString("enter_method", enterMethod2);
        bundle3.putInt("collect_select_index", i2);
        c550800LcB.setArguments(bundle3);
        ((ArrayList) this.k).add(chatContentListFragment);
        ((ArrayList) this.k).add(c550800LcB);
        ViewPager viewPager = this.g;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager = null;
        }
        final FragmentManager childFragmentManager = getChildFragmentManager();
        viewPager.setAdapter(new FragmentPagerAdapter(childFragmentManager) { // from class: X.18P3
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return ((ArrayList) this.a.k).size();
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i3) {
                return (Fragment) ((ArrayList) this.a.k).get(i3);
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final CharSequence getPageTitle(int i3) {
                return this.a.j.get(i3);
            }
        });
        ViewPager viewPager2 = this.g;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        viewPager2.setCurrentItem(this.h);
        DmtTabLayout dmtTabLayout = this.f;
        if (dmtTabLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout = null;
        }
        ViewPager viewPager3 = this.g;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager3 = null;
        }
        dmtTabLayout.setupWithViewPager(viewPager3);
        DmtTabLayout dmtTabLayout2 = this.f;
        if (dmtTabLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout2 = null;
        }
        dmtTabLayout2.setTabMode(0);
        DmtTabLayout dmtTabLayout3 = this.f;
        if (dmtTabLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout3 = null;
        }
        DmtTabLayout dmtTabLayout4 = this.f;
        if (dmtTabLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout4 = null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTabLayout4.getContext(), R.color.__res_0x7f060198);
        DmtTabLayout dmtTabLayout5 = this.f;
        if (dmtTabLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout5 = null;
        }
        dmtTabLayout3.LJIJJLI(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTabLayout5.getContext(), R.color.TextPrimary));
        DmtTabLayout dmtTabLayout6 = this.f;
        if (dmtTabLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout6 = null;
        }
        dmtTabLayout6.setTabTextSize(UnitExtKt.LIZIZ(17));
        DmtTabLayout dmtTabLayout7 = this.f;
        if (dmtTabLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout7 = null;
        }
        dmtTabLayout7.setSelectedTabIndicatorRadius(UnitExtKt.LIZIZ(30));
        DmtTabLayout dmtTabLayout8 = this.f;
        if (dmtTabLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout8 = null;
        }
        dmtTabLayout8.LJIIIIZZ();
        DmtTabLayout dmtTabLayout9 = this.f;
        if (dmtTabLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout9 = null;
        }
        dmtTabLayout9.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.1AVJ
            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabReselected(DmtTabLayout.Tab tab) {
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabUnselected(DmtTabLayout.Tab tab) {
                C2235411CUm c2235411CUm2;
                TextView textView2;
                if (tab != null && (c2235411CUm2 = tab.LJII) != null && (textView2 = c2235411CUm2.getTextView()) != null) {
                    textView2.setTypeface(null, 0);
                }
            }

            @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
            public final void onTabSelected(DmtTabLayout.Tab tab) throws Resources.NotFoundException {
                int position;
                int position2;
                String enterFrom3;
                InterfaceC549900Laj interfaceC549900Laj;
                InterfaceC549900Laj interfaceC549900Laj2;
                C2235411CUm c2235411CUm2;
                TextView textView2;
                ViewPager viewPager4 = this.a.g;
                if (viewPager4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewPager");
                    viewPager4 = null;
                }
                int position3 = 0;
                if (tab != null) {
                    position = tab.getPosition();
                } else {
                    position = 0;
                }
                viewPager4.setCurrentItem(position, true);
                if (tab != null && (c2235411CUm2 = tab.LJII) != null && (textView2 = c2235411CUm2.getTextView()) != null) {
                    textView2.setTypeface(null, 1);
                }
                C1AVI c1avi = this.a;
                if (tab != null) {
                    position2 = tab.getPosition();
                } else {
                    position2 = 0;
                }
                c1avi.h = position2;
                C1AVI c1avi2 = this.a;
                int i3 = c1avi2.h;
                int i4 = c1avi2.n;
                if (i3 != i4) {
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(c1avi2.k, i4);
                    if (!(orNull instanceof InterfaceC549900Laj) || (interfaceC549900Laj2 = (InterfaceC549900Laj) orNull) == null || (enterFrom3 = interfaceC549900Laj2.q7()) == null) {
                        enterFrom3 = this.a.getEnterFrom();
                    }
                    c1avi2.l = enterFrom3;
                    C1AVI c1avi3 = this.a;
                    c1avi3.f4579m = "click_or_scroll_tab";
                    for (ActivityResultCaller activityResultCaller : c1avi3.k) {
                        boolean z = activityResultCaller instanceof InterfaceC549900Laj;
                        if (z) {
                            InterfaceC549900Laj interfaceC549900Laj3 = (InterfaceC549900Laj) activityResultCaller;
                            if (interfaceC549900Laj3 != null) {
                                interfaceC549900Laj3.setEnterFrom(c1avi3.l);
                            }
                            if (z && (interfaceC549900Laj = (InterfaceC549900Laj) activityResultCaller) != null) {
                                interfaceC549900Laj.setEnterMethod(c1avi3.f4579m);
                            }
                        }
                    }
                }
                C1AVI c1avi4 = this.a;
                c1avi4.n = c1avi4.h;
                if (tab != null) {
                    position3 = tab.getPosition();
                }
                c1avi4.IV(position3);
            }
        });
        DmtTabLayout dmtTabLayout10 = this.f;
        if (dmtTabLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabLayout");
            dmtTabLayout10 = null;
        }
        DmtTabLayout.Tab tabAt = dmtTabLayout10.getTabAt(this.h);
        if (tabAt != null && (c2235411CUm = tabAt.LJII) != null && (textView = c2235411CUm.getTextView()) != null) {
            textView.setTypeface(null, 1);
        }
        IV(this.h);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
