package com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab;

import X.C1621630sBy;
import X.InterfaceC271390Ada;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.ordersong.view.KtvTextSwitcher;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class CommonOrderFirstLevelTabFragment extends BaseFirstLevelTabFragment {
    public View ktvSearchIcon;
    public ConstraintLayout playAll;
    public TextView playAllBtn;
    public TextView playAllTv;
    public ConstraintLayout searchEnterContainer;
    public FrameLayout searchPageContainer;
    public KtvTextSwitcher textSwitcher;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d6e;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/ktv/common/karaokestation/view/firstleveltab/CommonOrderFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommonOrderFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public FirstLevelTab getFirstLevelTab() {
        return FirstLevelTab.OrderSongTab;
    }

    public final View getKtvSearchIcon() {
        return this.ktvSearchIcon;
    }

    public final ConstraintLayout getPlayAll() {
        return this.playAll;
    }

    public final TextView getPlayAllBtn() {
        return this.playAllBtn;
    }

    public final TextView getPlayAllTv() {
        return this.playAllTv;
    }

    public final ConstraintLayout getSearchEnterContainer() {
        return this.searchEnterContainer;
    }

    public final FrameLayout getSearchPageContainer() {
        return this.searchPageContainer;
    }

    public final KtvTextSwitcher getTextSwitcher() {
        return this.textSwitcher;
    }

    public CommonOrderFirstLevelTabFragment() {
        this(null, null);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public String getFirstLevelTabFragmentName() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e95);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    public final void setKtvSearchIcon(View view) {
        this.ktvSearchIcon = view;
    }

    public final void setPlayAll(ConstraintLayout constraintLayout) {
        this.playAll = constraintLayout;
    }

    public final void setPlayAllBtn(TextView textView) {
        this.playAllBtn = textView;
    }

    public final void setPlayAllTv(TextView textView) {
        this.playAllTv = textView;
    }

    public final void setSearchEnterContainer(ConstraintLayout constraintLayout) {
        this.searchEnterContainer = constraintLayout;
    }

    public final void setSearchPageContainer(FrameLayout frameLayout) {
        this.searchPageContainer = frameLayout;
    }

    public final void setTextSwitcher(KtvTextSwitcher ktvTextSwitcher) {
        this.textSwitcher = ktvTextSwitcher;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        ConstraintLayout constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        KtvTextSwitcher ktvTextSwitcher;
        ConstraintLayout constraintLayout2;
        TextView textView;
        TextView textView2;
        super.initView(view);
        FrameLayout frameLayout = null;
        if (view != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n26);
        } else {
            constraintLayout = null;
        }
        this.searchEnterContainer = constraintLayout;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n27);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.ktvSearchIcon = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view != null) {
            ktvTextSwitcher = (KtvTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0d7_res_0x7f0aac0b);
        } else {
            ktvTextSwitcher = null;
        }
        this.textSwitcher = ktvTextSwitcher;
        if (view != null) {
            constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tho);
        } else {
            constraintLayout2 = null;
        }
        this.playAll = constraintLayout2;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tht);
        } else {
            textView = null;
        }
        this.playAllTv = textView;
        if (view != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.thp);
        } else {
            textView2 = null;
        }
        this.playAllBtn = textView2;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xi7);
        }
        this.searchPageContainer = frameLayout;
    }

    public CommonOrderFirstLevelTabFragment(String str, InterfaceC271390Ada interfaceC271390Ada) {
        super(str, interfaceC271390Ada);
    }
}
