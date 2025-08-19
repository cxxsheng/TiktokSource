package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab;

import X.C04DF;
import X.C0PWP;
import X.C0PWW;
import X.C1621630sBy;
import X.C268680AYd;
import X.C270760AcZ;
import X.C270860Acj;
import X.C271010Acy;
import X.C271160AdD;
import X.C271280AdP;
import X.C298690BgW;
import X.C307640Bux;
import X.C650330PWa;
import X.C654950Pfm;
import X.C655060Pfx;
import X.InterfaceC1162704Zy;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655140Pg5;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType;
import com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.SecondLevelTabView;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.BusinessListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes8.dex */
public final class AudienceSingFirstLevelTabFragment extends BaseFirstLevelTabFragment {
    public static final C654950Pfm Companion = new Object() { // from class: X.0Pfm
    };
    public final InterfaceC655010Pfs baseOrderSongViewModel;
    public boolean isFirstLoad;
    public DialogLoadingView loadingView;
    public final List<String> secondLevelTabList;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public boolean enableScrollHorizontally() {
        return false;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3d64;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/karaokestation/ktvcomponent/view/firstleveltab/AudienceSingFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AudienceSingFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public FirstLevelTab getFirstLevelTab() {
        return FirstLevelTab.AudienceSingTab;
    }

    public AudienceSingFirstLevelTabFragment() {
        this(null, null, null);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public Function1<Context, C04DF> getCreateCustomViewTabAction() {
        return KSongOrderSongUtilKt.LIZ();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public String getFirstLevelTabFragmentName() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f22);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    private final void handleSingApplyUnreadCount() {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        MutableLiveData<C271010Acy> mutableLiveDataFe12;
        if (C270760AcZ.LJIIIIZZ()) {
            KtvContext.L1.getClass();
            if (C0PWP.LIZJ(1)) {
                InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs != null && (mutableLiveDataFe12 = interfaceC655010Pfs.fe1()) != null) {
                    C307640Bux.LIZ(mutableLiveDataFe12, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab.AudienceSingFirstLevelTabFragment.handleSingApplyUnreadCount.1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((C271010Acy) obj).LIZJ;
                        }
                    }, new AObjectS153S0100000_15(this, 99));
                }
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs2 != null && (mutableLiveDataFe1 = interfaceC655010Pfs2.fe1()) != null) {
                    C307640Bux.LIZ(mutableLiveDataFe1, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab.AudienceSingFirstLevelTabFragment.handleSingApplyUnreadCount.3
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return ((C271010Acy) obj).LIZLLL;
                        }
                    }, new AObjectS153S0100000_15(this, 100));
                }
            }
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public void fillCustomFirstLevelTabData() {
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel == null || commonOrderSongViewModel.Oq(getFirstLevelTab().getValue()) == null) {
            C271280AdP c271280AdP = new C271280AdP(0, 15);
            c271280AdP.LIZLLL = getFirstLevelTab().getValue();
            Map<String, C270860Acj> map = c271280AdP.LIZ;
            C270860Acj c270860Acj = new C270860Acj(0, 0, 65535);
            c270860Acj.LIZ = "multi_chorus";
            c270860Acj.LJIIIIZZ = getFirstLevelTab().getValue();
            c270860Acj.LIZIZ = "一起唱";
            c270860Acj.LJIIJJI = 0;
            c270860Acj.LJII = true;
            map.put("multi_chorus", c270860Acj);
            C270860Acj c270860Acj2 = new C270860Acj(0, 0, 65535);
            c270860Acj2.LIZ = "single_sing";
            c270860Acj2.LJIIIIZZ = getFirstLevelTab().getValue();
            c270860Acj2.LIZIZ = "单人唱";
            c270860Acj2.LJIIJJI = 1;
            map.put("single_sing", c270860Acj2);
            InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
            if (commonOrderSongViewModel2 != null) {
                commonOrderSongViewModel2.yW(c271280AdP);
            }
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() throws Resources.NotFoundException {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        super.initData();
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.q20(new ALambdaS899S0100000_15(this, 425), false);
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null) {
            interfaceC655010Pfs2.kU(new ALambdaS899S0100000_15(this, 426), false);
        }
        InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs3 != null && (mutableLiveDataFe1 = interfaceC655010Pfs3.fe1()) != null) {
            C307640Bux.LIZ(mutableLiveDataFe1, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab.AudienceSingFirstLevelTabFragment.initData.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C271010Acy) obj).LJIIIIZZ;
                }
            }, new AObjectS153S0100000_15(this, 101));
        }
        C298690BgW.f.getClass();
        updateApplyUserListStyle(Boolean.valueOf(C271160AdD.LIZLLL()));
        Disposable disposableLJII = C271160AdD.LJII(new AConsumerS102S0100000_15(this, 187));
        if (disposableLJII != null) {
            bind(disposableLJII);
        }
        handleSingApplyUnreadCount();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public InterfaceC655140Pg5 createSecondLevelTabFragment(C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        C655060Pfx c655060Pfx = BusinessListSecondLevelTabFragment.Companion;
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        c655060Pfx.getClass();
        return new BusinessListSecondLevelTabFragment(secondLevelTabData, commonOrderSongViewModel, interfaceC655010Pfs);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        C271010Acy value;
        super.initView(view);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DialogLoadingView dialogLoadingView = new DialogLoadingView(contextRequireContext, null, 6);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(C1621630sBy.LIZJ(100.0f), C1621630sBy.LIZJ(90.0f));
        boolean zAreEqual = false;
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.topToBottom = R.id.xke;
        layoutParams.bottomToBottom = 0;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dialogLoadingView, layoutParams);
        if (view instanceof ViewGroup) {
            ((ViewGroup) view).addView(dialogLoadingView);
        }
        if (KSongOrderSongUtilKt.LJIIIZ(getCommonOrderSongViewModel(), getFirstLevelTab())) {
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null && (value = mutableLiveDataFe1.getValue()) != null) {
                zAreEqual = Intrinsics.areEqual(value.LJIIIIZZ, Boolean.TRUE);
            }
            dialogLoadingView.LIZ(zAreEqual);
        }
        this.loadingView = dialogLoadingView;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public void onFirstLevelTabSelectStateChange(boolean z) {
        String str;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Long> mutableLiveData;
        C270860Acj c270860AcjTj;
        super.onFirstLevelTabSelectStateChange(z);
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel != null && (c270860AcjTj = commonOrderSongViewModel.Tj(getFirstLevelTab().getValue())) != null) {
            str = c270860AcjTj.LIZ;
        } else {
            str = null;
        }
        if (z) {
            if (Intrinsics.areEqual(str, "multi_chorus")) {
                C650330PWa.n.getClass();
                C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.f) != null) {
                    mutableLiveData.setValue(0L);
                }
                InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs != null) {
                    interfaceC655010Pfs.q20(new ALambdaS899S0100000_15(this, 427), false);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(str, "single_sing")) {
                return;
            }
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
            if (c650330PWaLIZ2 != null) {
                c650330PWaLIZ2.kl1(0L);
            }
            InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs2 == null) {
                return;
            }
            interfaceC655010Pfs2.kU(new ALambdaS899S0100000_15(this, 428), false);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public void onSecondLevelTabSelected(C270860Acj c270860Acj) {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        MutableLiveData<C271010Acy> mutableLiveDataFe12;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Long> mutableLiveData;
        if (c270860Acj != null && !shouldInterceptTabSelected(c270860Acj)) {
            if (Intrinsics.areEqual(c270860Acj.LIZ, "multi_chorus")) {
                C650330PWa.n.getClass();
                C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.f) != null) {
                    mutableLiveData.setValue(0L);
                }
                InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs != null && (mutableLiveDataFe12 = interfaceC655010Pfs.fe1()) != null) {
                    C307640Bux.LIZIZ(mutableLiveDataFe12, AFLambdaS369S0000000_15.get$arr$(156));
                }
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs2 != null) {
                    interfaceC655010Pfs2.q20(new ALambdaS899S0100000_15(this, 429), false);
                }
            }
            if (Intrinsics.areEqual(c270860Acj.LIZ, "single_sing")) {
                C650330PWa.n.getClass();
                C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
                if (c650330PWaLIZ2 != null) {
                    c650330PWaLIZ2.kl1(0L);
                }
                InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs3 != null && (mutableLiveDataFe1 = interfaceC655010Pfs3.fe1()) != null) {
                    C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(158));
                }
                InterfaceC655010Pfs interfaceC655010Pfs4 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs4 != null) {
                    interfaceC655010Pfs4.kU(new ALambdaS899S0100000_15(this, 430), false);
                }
            }
        }
    }

    public final void updateApplyUserListStyle(Boolean bool) {
        String defaultSelectedSecondLevelTabName;
        String defaultSelectedSecondLevelTabName2;
        C270860Acj c270860AcjRa0 = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            String str = "multi_chorus";
            if (this.isFirstLoad) {
                this.isFirstLoad = false;
                if (CollectionsKt___CollectionsKt.contains(this.secondLevelTabList, getDefaultSelectedSecondLevelTabName()) && (defaultSelectedSecondLevelTabName2 = getDefaultSelectedSecondLevelTabName()) != null) {
                    str = defaultSelectedSecondLevelTabName2;
                }
            }
            InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
            if (commonOrderSongViewModel != null) {
                c270860AcjRa0 = commonOrderSongViewModel.ra0(getFirstLevelTab().getValue(), str);
            }
            onSecondLevelTabViewSelected(c270860AcjRa0, SecondLevelTabViewSelectedType.CLICK);
            SecondLevelTabView secondLevelTabView = getSecondLevelTabView();
            if (secondLevelTabView != null) {
                secondLevelTabView.setVisibility(0);
                return;
            }
            return;
        }
        String str2 = "single_sing";
        if (this.isFirstLoad) {
            this.isFirstLoad = false;
            if (CollectionsKt___CollectionsKt.contains(this.secondLevelTabList, getDefaultSelectedSecondLevelTabName()) && (defaultSelectedSecondLevelTabName = getDefaultSelectedSecondLevelTabName()) != null) {
                str2 = defaultSelectedSecondLevelTabName;
            }
        }
        InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel2 != null) {
            c270860AcjRa0 = commonOrderSongViewModel2.ra0(getFirstLevelTab().getValue(), str2);
        }
        onSecondLevelTabViewSelected(c270860AcjRa0, SecondLevelTabViewSelectedType.CLICK);
        SecondLevelTabView secondLevelTabView2 = getSecondLevelTabView();
        if (secondLevelTabView2 == null) {
            return;
        }
        secondLevelTabView2.setVisibility(8);
    }

    public AudienceSingFirstLevelTabFragment(String str, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs) {
        super(str, interfaceC271390Ada);
        this.baseOrderSongViewModel = interfaceC655010Pfs;
        this.isFirstLoad = true;
        this.secondLevelTabList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"single_sing", "multi_chorus"});
    }
}
