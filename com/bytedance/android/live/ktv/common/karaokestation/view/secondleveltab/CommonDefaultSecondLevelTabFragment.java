package com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab;

import X.C270860Acj;
import X.C655180Pg9;
import X.InterfaceC271390Ada;
import X.InterfaceC655140Pg5;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class CommonDefaultSecondLevelTabFragment extends BaseSecondLevelTabFragment {
    public static final C655180Pg9 Companion = new Object() { // from class: X.0Pg9
    };
    public ConstraintLayout swipeRefresh;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d69;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/ktv/common/karaokestation/view/secondleveltab/CommonDefaultSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommonDefaultSecondLevelTabFragment";
    }

    public final ConstraintLayout getSwipeRefresh() {
        return this.swipeRefresh;
    }

    public CommonDefaultSecondLevelTabFragment() {
        this(new C270860Acj(0, 0, 65535), null);
    }

    public final void setSwipeRefresh(ConstraintLayout constraintLayout) {
        this.swipeRefresh = constraintLayout;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        ConstraintLayout constraintLayout;
        CommonSongListView commonSongListView;
        KtvCommonEmptyView ktvCommonEmptyView = null;
        if (view != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zlz);
        } else {
            constraintLayout = null;
        }
        this.swipeRefresh = constraintLayout;
        if (view != null) {
            commonSongListView = (CommonSongListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rs__res_0x7f0a75a2);
        } else {
            commonSongListView = null;
        }
        setMusicListRecyclerView(commonSongListView);
        if (view != null) {
            ktvCommonEmptyView = (KtvCommonEmptyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f83);
        }
        setEmptyView(ktvCommonEmptyView);
        KtvCommonEmptyView emptyView = getEmptyView();
        if (emptyView != null) {
            emptyView.LIZIZ(getSecondLevelTabData().LIZ, false);
        }
    }

    @JvmStatic
    public static final InterfaceC655140Pg5 newInstance(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        return new CommonDefaultSecondLevelTabFragment(secondLevelTabData, interfaceC271390Ada);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonDefaultSecondLevelTabFragment(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada) {
        super(secondLevelTabData, interfaceC271390Ada);
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
    }
}
