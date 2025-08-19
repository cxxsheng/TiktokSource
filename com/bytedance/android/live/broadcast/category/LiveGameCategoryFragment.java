package com.bytedance.android.live.broadcast.category;

import X.C1479950oVS;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.BaseLiveGameDiscoverDialogFragment;
import com.bytedance.android.live.broadcast.api.GameTabItem;
import com.bytedance.android.live.broadcast.category.LiveGameCategoryFragment;
import com.bytedance.android.live.broadcast.game.LiveGameFragment;
import com.bytedance.android.live.broadcast.ui.CustomSlideViewPager;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class LiveGameCategoryFragment extends BaseLiveGameDiscoverDialogFragment {
    public static final C1479950oVS Companion = new Object() { // from class: X.0oVS
    };
    public GameTabItem category;
    public View contentView;
    public TabLayout gameTab;
    public CustomSlideViewPager gameViewPager;
    public boolean isFirstLoad;
    public boolean isViewCreated;

    @Override // com.bytedance.android.live.broadcast.BaseLiveGameDiscoverDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/category/LiveGameCategoryFragment";
    }

    @Override // com.bytedance.android.live.broadcast.BaseLiveGameDiscoverDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveGameCategoryFragment";
    }

    private final void init() {
        initTab();
        initData();
    }

    private final void onUserVisible() throws Resources.NotFoundException {
        if (this.isViewCreated && !this.isFirstLoad) {
            updateTab();
            this.isFirstLoad = true;
        }
    }

    private final void initData() {
        GameTabItem gameTabItem;
        Bundle arguments = getArguments();
        GameTabItem gameTabItem2 = null;
        if (arguments != null) {
            gameTabItem = (GameTabItem) arguments.getParcelable("game_category");
        } else {
            gameTabItem = null;
        }
        if (gameTabItem instanceof GameTabItem) {
            gameTabItem2 = gameTabItem;
        }
        this.category = gameTabItem2;
    }

    private final void initTab() {
        View view = this.contentView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        this.gameTab = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jsw);
        View view3 = this.contentView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            view2 = view3;
        }
        CustomSlideViewPager customSlideViewPager = (CustomSlideViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jsy);
        this.gameViewPager = customSlideViewPager;
        if (customSlideViewPager != null) {
            customSlideViewPager.setCanSlide(false);
        }
        TabLayout tabLayout = this.gameTab;
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(this.gameViewPager);
        }
        TabLayout tabLayout2 = this.gameTab;
        if (tabLayout2 != null) {
            tabLayout2.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0oVR
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(TabLayout.Tab tab) {
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(TabLayout.Tab tab) {
                    if (tab != null) {
                        tab.setText(this.a.toNormalStyle(tab.getText()));
                    }
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabSelected(TabLayout.Tab tab) throws Resources.NotFoundException {
                    if (tab != null) {
                        LiveGameCategoryFragment liveGameCategoryFragment = this.a;
                        CustomSlideViewPager customSlideViewPager2 = liveGameCategoryFragment.gameViewPager;
                        if (customSlideViewPager2 != null) {
                            customSlideViewPager2.setCurrentItem(tab.getPosition(), false);
                        }
                        tab.setText(liveGameCategoryFragment.toBoldStyle(tab.getText()));
                    }
                }
            });
        }
    }

    private final void updateTab() throws Resources.NotFoundException {
        List<GameTabItem> list;
        TabLayout.Tab tabAt;
        CharSequence boldStyle;
        final GameTabItem gameTabItem = this.category;
        if (gameTabItem != null && (list = gameTabItem.c) != null) {
            CustomSlideViewPager customSlideViewPager = this.gameViewPager;
            if (customSlideViewPager != null) {
                final FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                customSlideViewPager.setAdapter(new FragmentStatePagerAdapter(gameTabItem, childFragmentManager) { // from class: X.0oVQ
                    public final GameTabItem a;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        List<GameTabItem> list2;
                        GameTabItem gameTabItem2 = this.a;
                        if (gameTabItem2 != null && (list2 = gameTabItem2.c) != null) {
                            return list2.size();
                        }
                        return 0;
                    }

                    @Override // androidx.fragment.app.FragmentStatePagerAdapter
                    public final Fragment getItem(int i) {
                        GameTabItem gameTabItem2;
                        List<GameTabItem> list2;
                        Bundle bundle = new Bundle();
                        GameTabItem gameTabItem3 = this.a;
                        String str = null;
                        if (gameTabItem3 != null && (list2 = gameTabItem3.c) != null) {
                            gameTabItem2 = list2.get(i);
                        } else {
                            gameTabItem2 = null;
                        }
                        bundle.putParcelable("key_game_item", gameTabItem2);
                        GameTabItem gameTabItem4 = this.a;
                        if (gameTabItem4 != null) {
                            str = gameTabItem4.b;
                        }
                        bundle.putString("key_game_category", str);
                        LiveGameFragment liveGameFragment = new LiveGameFragment();
                        liveGameFragment.setArguments(bundle);
                        return liveGameFragment;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(childFragmentManager);
                        Intrinsics.checkNotNullParameter(childFragmentManager, "fragmentManager");
                        this.a = gameTabItem;
                    }
                });
            }
            int i = 0;
            for (GameTabItem gameTabItem2 : list) {
                int i2 = i + 1;
                TabLayout tabLayout = this.gameTab;
                if (tabLayout != null && (tabAt = tabLayout.getTabAt(i)) != null) {
                    if (i == 0) {
                        boldStyle = toBoldStyle(gameTabItem2.b);
                    } else {
                        boldStyle = gameTabItem2.b;
                    }
                    tabAt.setText(boldStyle);
                }
                i = i2;
            }
        }
    }

    @JvmStatic
    public static final LiveGameCategoryFragment newInstance(Bundle bundle) {
        Companion.getClass();
        LiveGameCategoryFragment liveGameCategoryFragment = new LiveGameCategoryFragment();
        liveGameCategoryFragment.setArguments(bundle);
        return liveGameCategoryFragment;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) throws Resources.NotFoundException {
        super.setUserVisibleHint(z);
        if (z) {
            onUserVisible();
        }
    }

    public final CharSequence toBoldStyle(CharSequence charSequence) {
        if (charSequence != null && (!StringsKt__StringsKt.isBlank(charSequence))) {
            SpannableString spannableString = new SpannableString(charSequence.toString());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 0, spannableString.length(), 17);
            return spannableString;
        }
        return "";
    }

    public final CharSequence toNormalStyle(CharSequence charSequence) {
        if (charSequence != null && (!StringsKt__StringsKt.isBlank(charSequence))) {
            SpannableString spannableString = new SpannableString(charSequence.toString());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(0), 0, spannableString.length(), 17);
            return spannableString;
        }
        return "";
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.isViewCreated = true;
        init();
        if (getUserVisibleHint()) {
            updateTab();
            this.isFirstLoad = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f15, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
