package com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab;

import X.C1621630sBy;
import X.InterfaceC271390Ada;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.ordersong.view.SongTextSwitcher;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class CommonMineFirstLevelTabFragment extends BaseFirstLevelTabFragment {
    public View mask;
    public ConstraintLayout playAll;
    public TextView playAllBtn;
    public TextView playAllTv;
    public FrameLayout selfInfoLynxDynamicBanner;
    public SongTextSwitcher sortSwitcher;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public boolean enableScrollHorizontally() {
        return false;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d6d;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/ktv/common/karaokestation/view/firstleveltab/CommonMineFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommonMineFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public FirstLevelTab getFirstLevelTab() {
        return FirstLevelTab.MySongTab;
    }

    public final View getMask() {
        return this.mask;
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

    public final FrameLayout getSelfInfoLynxDynamicBanner() {
        return this.selfInfoLynxDynamicBanner;
    }

    public final SongTextSwitcher getSortSwitcher() {
        return this.sortSwitcher;
    }

    public CommonMineFirstLevelTabFragment() {
        this(null, null);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public String getFirstLevelTabFragmentName() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119e55);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    public final void setMask(View view) {
        this.mask = view;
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

    public final void setSelfInfoLynxDynamicBanner(FrameLayout frameLayout) {
        this.selfInfoLynxDynamicBanner = frameLayout;
    }

    public final void setSortSwitcher(SongTextSwitcher songTextSwitcher) {
        this.sortSwitcher = songTextSwitcher;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        FrameLayout frameLayout;
        SongTextSwitcher songTextSwitcher;
        ConstraintLayout constraintLayout;
        TextView textView;
        TextView textView2;
        super.initView(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xq__res_0x7f0a9b2e);
        } else {
            frameLayout = null;
        }
        this.selfInfoLynxDynamicBanner = frameLayout;
        if (view != null) {
            songTextSwitcher = (SongTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ype);
        } else {
            songTextSwitcher = null;
        }
        this.sortSwitcher = songTextSwitcher;
        if (view != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tho);
        } else {
            constraintLayout = null;
        }
        this.playAll = constraintLayout;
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
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p5w);
        }
        this.mask = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public CommonMineFirstLevelTabFragment(String str, InterfaceC271390Ada interfaceC271390Ada) {
        super(str, interfaceC271390Ada);
    }
}
