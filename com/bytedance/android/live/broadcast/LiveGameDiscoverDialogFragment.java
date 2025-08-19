package com.bytedance.android.live.broadcast;

import X.C071K;
import X.C071L;
import X.C0QIM;
import X.C12M5;
import X.C1455070nrK;
import X.C1479880oVL;
import X.C1479890oVM;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.GameTabItem;
import com.bytedance.android.live.broadcast.api.LiveGameDiscoverApi;
import com.bytedance.android.live.broadcast.api.LiveGameTab;
import com.bytedance.android.live.broadcast.category.LiveGameCategoryFragment;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class LiveGameDiscoverDialogFragment extends BaseLiveGameDiscoverDialogFragment {
    public static final C1455070nrK Companion = new Object() { // from class: X.0nrK
    };
    public TabLayout categoryTab;
    public ViewPager categoryViewPager;
    public View contentView;
    public LiveGameTab gameTab;
    public Integer preStatusBarColor;
    public boolean preStatusBarLightMode;
    public boolean preSystemUiStable;
    public final Lazy viewModel$delegate = getDataContext(C1479880oVL.class);
    public C1479890oVM tabSelectedListener = new TabLayout.OnTabSelectedListener() { // from class: X.0oVM
        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabReselected(TabLayout.Tab tab) {
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabSelected(TabLayout.Tab tab) {
            if (tab != null) {
                tab.setText(this.a.toBoldStyle(tab.getText()));
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
        public final void onTabUnselected(TabLayout.Tab tab) {
            if (tab != null) {
                tab.setText(this.a.toNormalStyle(tab.getText()));
            }
        }
    };

    @Override // com.bytedance.android.live.broadcast.BaseLiveGameDiscoverDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/broadcast/LiveGameDiscoverDialogFragment";
    }

    @Override // com.bytedance.android.live.broadcast.BaseLiveGameDiscoverDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveGameDiscoverDialogFragment";
    }

    @Override // com.bytedance.android.live.broadcast.BaseLiveGameDiscoverDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        resetStatusBar();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        updateStatusBarColor(-1);
    }

    private final C1479880oVL getViewModel() {
        return (C1479880oVL) this.viewModel$delegate.getValue();
    }

    private final void init() {
        initWindow();
        initStatusBarColor();
        initCategoryTab();
        initTitleBar();
        initData();
    }

    private final void initTitleBar() {
        View view = this.contentView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.anp), new ACListenerS40S0100000_2(this, 150));
    }

    private final void initCategoryTab() {
        View view = this.contentView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            view = null;
        }
        this.categoryTab = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jq0);
        View view3 = this.contentView;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            view2 = view3;
        }
        this.categoryViewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jqz);
        TabLayout tabLayout = this.categoryTab;
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(this.categoryViewPager);
        }
        TabLayout tabLayout2 = this.categoryTab;
        if (tabLayout2 != null) {
            tabLayout2.addOnTabSelectedListener(this.tabSelectedListener);
        }
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -1;
            }
            if (window != null) {
                window.setAttributes(attributes);
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.setDimAmount(0.0f);
            }
        }
    }

    private final void initData() {
        C1479880oVL viewModel = getViewModel();
        RxUtilKt.LJIIJ(((InterfaceC1162704Zy) viewModel.e.LIZ(viewModel, C1479880oVL.f[0])).onValueChanged(), "LiveGameDiscoverDialogFragment", new ALambdaS914S0100000_30(this, 12));
        C1479880oVL viewModel2 = getViewModel();
        viewModel2.getClass();
        Observable<C12M5<LiveGameTab>> liveGameTab = ((LiveGameDiscoverApi) LiveClient.get().getService(LiveGameDiscoverApi.class)).getLiveGameTab("discover_page-live_game_game");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = liveGameTab.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(viewModel2, 13), 95), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(viewModel2, 14), 95));
        if (disposableSubscribe != null) {
            viewModel2.Zk1(disposableSubscribe);
        }
    }

    private final void resetStatusBar() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        FragmentActivity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Integer num = this.preStatusBarColor;
        if (num != null) {
            updateStatusBarColor(num.intValue());
        }
        Window window2 = null;
        if (!this.preStatusBarLightMode && (activity = getActivity()) != null && (window = activity.getWindow()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2);
            if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & 8192) != 0) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-8193));
            }
        }
        if (!this.preSystemUiStable) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                window2 = activity2.getWindow();
            }
            C071K.LIZJ.LIZ();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 & 256) != 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility2 & (-257));
                }
            }
        }
    }

    private final void initStatusBarColor() {
        int statusBarColor;
        Window window;
        boolean z;
        Window window2;
        Window window3;
        Window window4;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        Window window5;
        FragmentActivity activity = getActivity();
        if (activity != null && (window5 = activity.getWindow()) != null) {
            statusBarColor = window5.getStatusBarColor();
        } else {
            statusBarColor = -1;
        }
        this.preStatusBarColor = Integer.valueOf(statusBarColor);
        FragmentActivity activity2 = getActivity();
        Window window6 = null;
        if (activity2 != null) {
            window = activity2.getWindow();
        } else {
            window = null;
        }
        boolean z2 = true;
        boolean z3 = false;
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2) & 8192) == 8192) {
            z = true;
        } else {
            z = false;
        }
        this.preStatusBarLightMode = z;
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            window2 = activity3.getWindow();
        } else {
            window2 = null;
        }
        C071L c071l = C071K.LIZJ;
        c071l.LIZ();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) & 256) != 256) {
                z2 = false;
            }
            z3 = z2;
        }
        this.preSystemUiStable = z3;
        Dialog dialog = getDialog();
        if (dialog != null && (window4 = dialog.getWindow()) != null) {
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            window3 = dialog2.getWindow();
        } else {
            window3 = null;
        }
        c071l.LIZ();
        C0QIM.LIZ(window3, 256);
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            window6 = dialog3.getWindow();
        }
        setStatusBarLightMode(window6);
    }

    @JvmStatic
    public static final LiveGameDiscoverDialogFragment newInstance(Bundle bundle) {
        Companion.getClass();
        LiveGameDiscoverDialogFragment liveGameDiscoverDialogFragment = new LiveGameDiscoverDialogFragment();
        liveGameDiscoverDialogFragment.setArguments(bundle);
        return liveGameDiscoverDialogFragment;
    }

    public final void setStatusBarLightMode(Window window) {
        if (window == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null) {
            return;
        }
        C0QIM.LIZ(window, 8192);
    }

    private final void updateStatusBarColor(int i) {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && window.getStatusBarColor() != i) {
            window.setStatusBarColor(i);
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

    public final void updateCategoryTab(LiveGameTab liveGameTab) {
        final List<GameTabItem> list;
        TabLayout.Tab tabAt;
        CharSequence boldStyle;
        this.gameTab = liveGameTab;
        if (liveGameTab != null && (list = liveGameTab.a) != null) {
            ViewPager viewPager = this.categoryViewPager;
            if (viewPager != null) {
                viewPager.setOffscreenPageLimit(list.size());
            }
            ViewPager viewPager2 = this.categoryViewPager;
            if (viewPager2 != null) {
                final FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                viewPager2.setAdapter(new FragmentStatePagerAdapter(childFragmentManager, list) { // from class: X.0oVP
                    public final List<GameTabItem> a;

                    @Override // androidx.viewpager.widget.PagerAdapter
                    public final int getCount() {
                        List<GameTabItem> list2 = this.a;
                        if (list2 != null) {
                            return list2.size();
                        }
                        return 0;
                    }

                    @Override // androidx.fragment.app.FragmentStatePagerAdapter
                    public final Fragment getItem(int i) {
                        GameTabItem gameTabItem;
                        C1479950oVS c1479950oVS = LiveGameCategoryFragment.Companion;
                        Bundle bundle = new Bundle();
                        List<GameTabItem> list2 = this.a;
                        if (list2 != null) {
                            gameTabItem = list2.get(i);
                        } else {
                            gameTabItem = null;
                        }
                        bundle.putParcelable("game_category", gameTabItem);
                        c1479950oVS.getClass();
                        LiveGameCategoryFragment liveGameCategoryFragment = new LiveGameCategoryFragment();
                        liveGameCategoryFragment.setArguments(bundle);
                        return liveGameCategoryFragment;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(childFragmentManager);
                        Intrinsics.checkNotNullParameter(childFragmentManager, "fragmentManager");
                        this.a = list;
                    }
                });
            }
            int i = 0;
            for (GameTabItem gameTabItem : list) {
                int i2 = i + 1;
                TabLayout tabLayout = this.categoryTab;
                if (tabLayout != null && (tabAt = tabLayout.getTabAt(i)) != null) {
                    if (i == 0) {
                        boldStyle = toBoldStyle(gameTabItem.b);
                    } else {
                        boldStyle = gameTabItem.b;
                    }
                    tabAt.setText(boldStyle);
                }
                i = i2;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        init();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f16, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
