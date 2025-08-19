package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab;

import X.C0B7F;
import X.C1621630sBy;
import X.C269880Ab9;
import X.C270860Acj;
import X.C271010Acy;
import X.C271280AdP;
import X.C271350AdW;
import X.C307640Bux;
import X.C405110Fnm;
import X.C654960Pfn;
import X.C655100Pg1;
import X.C655610Pgq;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655140Pg5;
import X.InterfaceC655600Pgp;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.live.ktv.common.ordersong.view.KtvTextSwitcher;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.WantListenSearchOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.MusicListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes8.dex */
public final class WantListenFirstLevelTabFragment extends BaseFirstLevelTabFragment {
    public static final C654960Pfn Companion = new Object() { // from class: X.0Pfn
    };
    public final InterfaceC655010Pfs baseOrderSongViewModel;
    public C655610Pgq commonSearchContainer;
    public final Lazy commonSearchOuterCallback$delegate;
    public final InterfaceC655600Pgp commonSearchViewModel;
    public FrameLayout customMusicListContainer;
    public View ktvSearchIcon;
    public DialogLoadingView loadingView;
    public ConstraintLayout searchEnterContainer;
    public FrameLayout searchPageContainer;
    public KtvTextSwitcher textSwitcher;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3dc7;
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/karaokestation/ktvcomponent/view/firstleveltab/WantListenFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WantListenFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public FirstLevelTab getFirstLevelTab() {
        return FirstLevelTab.WantListenTab;
    }

    public WantListenFirstLevelTabFragment() {
        this(null, null, null, null);
    }

    public final WantListenSearchOuterCallback getCommonSearchOuterCallback() {
        return (WantListenSearchOuterCallback) this.commonSearchOuterCallback$delegate.getValue();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public String getFirstLevelTabFragmentName() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f29);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    public final KtvMusicFeedbackDialog.FeedbackType obtainFeedbackType() {
        if (C269880Ab9.LIZ() == KtvMode.SOLO_KTV) {
            return KtvMusicFeedbackDialog.FeedbackType.PERSONAL_KARAOKE;
        }
        return KtvMusicFeedbackDialog.FeedbackType.KSONG_SONG_INFO;
    }

    private final void fetchWantListenSongList() {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
            C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(BalanceExecutionNormalLow.ID));
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null) {
            interfaceC655010Pfs2.lg1(new ALambdaS899S0100000_15(this, 431), false);
        }
    }

    private final void initTextSwitcher() {
        KtvTextSwitcher ktvTextSwitcher = this.textSwitcher;
        if (ktvTextSwitcher != null) {
            ktvTextSwitcher.setItems(new ArrayList());
        }
        KtvTextSwitcher ktvTextSwitcher2 = this.textSwitcher;
        if (ktvTextSwitcher2 != null) {
            ktvTextSwitcher2.LIZ(KtvOrderSongThemeManager.LIZ(8));
        }
        KtvTextSwitcher ktvTextSwitcher3 = this.textSwitcher;
        if (ktvTextSwitcher3 != null) {
            ktvTextSwitcher3.setTextSwitchClickListener(new C0B7F() { // from class: X.0Pfz
                @Override // X.C0B7F
                public final void LIZ(String specialText) {
                    Intrinsics.checkNotNullParameter(specialText, "specialText");
                    InterfaceC655600Pgp interfaceC655600Pgp = this.LIZ.commonSearchViewModel;
                    if (interfaceC655600Pgp != null) {
                        interfaceC655600Pgp.NK(specialText);
                    }
                    C655610Pgq c655610Pgq = this.LIZ.commonSearchContainer;
                    if (c655610Pgq != null) {
                        UtilityKotlinExtentionsKt.LJIL(c655610Pgq);
                    }
                    this.LIZ.openSearchWidget();
                }

                @Override // X.C0B7F
                public final void LIZIZ(String defaultText) {
                    Intrinsics.checkNotNullParameter(defaultText, "defaultText");
                    C655610Pgq c655610Pgq = this.LIZ.commonSearchContainer;
                    if (c655610Pgq != null) {
                        UtilityKotlinExtentionsKt.LJIL(c655610Pgq);
                    }
                    this.LIZ.openSearchWidget();
                }
            });
        }
        ConstraintLayout constraintLayout = this.searchEnterContainer;
        if (constraintLayout != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJII, constraintLayout);
        }
    }

    public final void openSearchWidget() {
        String str;
        C270860Acj c270860AcjTj;
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel == null || (c270860AcjTj = commonOrderSongViewModel.Tj(getFirstLevelTab().getValue())) == null || (str = c270860AcjTj.LIZ) == null) {
            str = "";
        }
        InterfaceC655600Pgp interfaceC655600Pgp = this.commonSearchViewModel;
        if (interfaceC655600Pgp != null) {
            interfaceC655600Pgp.CR(new C271350AdW(str, 3));
        }
        C655610Pgq c655610Pgq = this.commonSearchContainer;
        if (c655610Pgq != null) {
            c655610Pgq.LIZ();
        }
        ConstraintLayout constraintLayout = this.searchEnterContainer;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        FrameLayout frameLayout = this.searchPageContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        }
    }

    private final void loadCustomMusicListFragment() {
        Object next;
        Fragment fragment;
        if (isAdded()) {
            Iterator<InterfaceC655140Pg5> it = getSecondLevelTabFragmentList().iterator();
            do {
                next = null;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            } while (!Intrinsics.areEqual(((InterfaceC655140Pg5) next).getSecondLevelTabName(), "want_listen"));
            Object obj = (InterfaceC655140Pg5) next;
            if ((obj instanceof Fragment) && (fragment = (Fragment) obj) != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.fi3, fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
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
            c270860Acj.LIZ = "want_listen";
            c270860Acj.LJIIIIZZ = getFirstLevelTab().getValue();
            c270860Acj.LIZIZ = "听歌";
            c270860Acj.LJIIJJI = 0;
            c270860Acj.LJII = true;
            map.put("want_listen", c270860Acj);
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
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C405110Fnm.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 432), 188));
        if (disposableSubscribe != null) {
            bind(disposableSubscribe);
        }
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.lg1(null, false);
        }
        InterfaceC655600Pgp interfaceC655600Pgp = this.commonSearchViewModel;
        if (interfaceC655600Pgp != null) {
            interfaceC655600Pgp.Sr(this, new AObjectS153S0100000_15(this, 102));
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null && (mutableLiveDataFe1 = interfaceC655010Pfs2.fe1()) != null) {
            C307640Bux.LIZ(mutableLiveDataFe1, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.firstleveltab.WantListenFirstLevelTabFragment.initData.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C271010Acy) obj).LJIIIIZZ;
                }
            }, new AObjectS153S0100000_15(this, 103));
        }
        InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs3 != null) {
            interfaceC655010Pfs3.wD0(this, new AObjectS153S0100000_15(this, 104));
        }
        loadCustomMusicListFragment();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public InterfaceC655140Pg5 createSecondLevelTabFragment(C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        C655100Pg1 c655100Pg1 = MusicListSecondLevelTabFragment.Companion;
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        c655100Pg1.getClass();
        return C655100Pg1.LIZ(secondLevelTabData, commonOrderSongViewModel, interfaceC655010Pfs);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public void onFirstLevelTabSelectStateChange(boolean z) {
        super.onFirstLevelTabSelectStateChange(z);
        if (z) {
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null) {
                interfaceC655010Pfs.lg1(null, false);
                return;
            }
            return;
        }
        RxBus.LIZJ().LIZ(new C405110Fnm("leave_listen_song_tab"));
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public void onSecondLevelTabSelected(C270860Acj c270860Acj) {
        if (c270860Acj != null && !shouldInterceptTabSelected(c270860Acj) && Intrinsics.areEqual(c270860Acj.LIZ, "want_listen")) {
            fetchWantListenSongList();
        }
    }

    public final void initSearchContainer(View view) {
        C655610Pgq c655610Pgq;
        FrameLayout frameLayout;
        Context context;
        if (view != null && (context = view.getContext()) != null) {
            c655610Pgq = new C655610Pgq(getCommonSearchOuterCallback(), context, false, 28);
            c655610Pgq.setGoFeedbackAction(new ALambdaS488S0200000_15(this, context, 69));
            UtilityKotlinExtentionsKt.LJIJI(c655610Pgq);
        } else {
            c655610Pgq = null;
        }
        this.commonSearchContainer = c655610Pgq;
        FrameLayout frameLayout2 = this.searchPageContainer;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout2);
        }
        C655610Pgq c655610Pgq2 = this.commonSearchContainer;
        if (c655610Pgq2 != null && (frameLayout = this.searchPageContainer) != null) {
            frameLayout.addView(c655610Pgq2);
        }
        FrameLayout frameLayout3 = this.searchPageContainer;
        if (frameLayout3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout3);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        ConstraintLayout constraintLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        KtvTextSwitcher ktvTextSwitcher;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        C271010Acy value;
        super.initView(view);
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
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fi3);
        } else {
            frameLayout = null;
        }
        this.customMusicListContainer = frameLayout;
        if (view != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xi7);
        } else {
            frameLayout2 = null;
        }
        this.searchPageContainer = frameLayout2;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DialogLoadingView dialogLoadingView = new DialogLoadingView(contextRequireContext, null, 6);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(C1621630sBy.LIZJ(100.0f), C1621630sBy.LIZJ(90.0f));
        boolean zAreEqual = false;
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.topToBottom = R.id.n26;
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
        View view2 = this.ktvSearchIcon;
        if (view2 != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJIIIIZZ, view2);
        }
        initTextSwitcher();
        initSearchContainer(view);
    }

    public WantListenFirstLevelTabFragment(String str, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs, InterfaceC655600Pgp interfaceC655600Pgp) {
        super(str, interfaceC271390Ada);
        this.baseOrderSongViewModel = interfaceC655010Pfs;
        this.commonSearchViewModel = interfaceC655600Pgp;
        this.commonSearchOuterCallback$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS540S0200000_15(this, interfaceC271390Ada, 44));
    }
}
