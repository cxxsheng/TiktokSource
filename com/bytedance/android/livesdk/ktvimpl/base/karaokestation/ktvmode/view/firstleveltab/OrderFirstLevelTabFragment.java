package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab;

import X.C04DF;
import X.C0B7F;
import X.C0PWP;
import X.C0PWW;
import X.C1621630sBy;
import X.C268680AYd;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C270860Acj;
import X.C271010Acy;
import X.C271350AdW;
import X.C271380AdZ;
import X.C307640Bux;
import X.C309490Bxw;
import X.C310600Bzj;
import X.C405110Fnm;
import X.C650330PWa;
import X.C654980Pfp;
import X.C655100Pg1;
import X.C655610Pgq;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655140Pg5;
import X.InterfaceC655600Pgp;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonOrderFirstLevelTabFragment;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.live.ktv.common.ordersong.view.KtvTextSwitcher;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.search.SearchOuterCallback;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.MusicListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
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
public final class OrderFirstLevelTabFragment extends CommonOrderFirstLevelTabFragment {
    public static final C654980Pfp Companion = new Object() { // from class: X.0Pfp
    };
    public final InterfaceC655010Pfs baseOrderSongViewModel;
    public C655610Pgq commonSearchContainer;
    public final Lazy commonSearchOuterCallback$delegate;
    public final InterfaceC655600Pgp commonSearchViewModel;
    public DialogLoadingView loadingView;
    public long playAllShowTime;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonOrderFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/karaokestation/ktvmode/view/firstleveltab/OrderFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonOrderFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "OrderFirstLevelTabFragment";
    }

    public OrderFirstLevelTabFragment() {
        this(null, null, null, null);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public Function1<Context, C04DF> getCreateCustomViewTabAction() {
        return KSongOrderSongUtilKt.LIZ();
    }

    public final SearchOuterCallback getCommonSearchOuterCallback() {
        return (SearchOuterCallback) this.commonSearchOuterCallback$delegate.getValue();
    }

    public final void initObserveSecondLevelTabBanner() {
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.BG(this, new AObjectS153S0100000_15(this, 117));
        }
    }

    public final KtvMusicFeedbackDialog.FeedbackType obtainFeedbackType() {
        if (C269880Ab9.LIZ() == KtvMode.SOLO_KTV) {
            return KtvMusicFeedbackDialog.FeedbackType.PERSONAL_KARAOKE;
        }
        return KtvMusicFeedbackDialog.FeedbackType.KSONG_SONG_INFO;
    }

    private final void addBaseObserver() {
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.Xq0(this, new AObjectS153S0100000_15(this, 111));
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null) {
            interfaceC655010Pfs2.wD0(this, new AObjectS153S0100000_15(this, 112));
        }
    }

    private final void initTextSwitcher() {
        KtvTextSwitcher textSwitcher = getTextSwitcher();
        if (textSwitcher != null) {
            textSwitcher.setItems(new ArrayList());
        }
        KtvTextSwitcher textSwitcher2 = getTextSwitcher();
        if (textSwitcher2 != null) {
            textSwitcher2.LIZ(KtvOrderSongThemeManager.LIZ(8));
        }
        KtvTextSwitcher textSwitcher3 = getTextSwitcher();
        if (textSwitcher3 != null) {
            textSwitcher3.setTextSwitchClickListener(new C0B7F() { // from class: X.0Pg0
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
        ConstraintLayout searchEnterContainer = getSearchEnterContainer();
        if (searchEnterContainer != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJII, searchEnterContainer);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonOrderFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public String getFirstLevelTabFragmentName() {
        ModeType modeTypeN41;
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            modeTypeN41 = interfaceC655010Pfs.n41();
        } else {
            modeTypeN41 = null;
        }
        if (modeTypeN41 == ModeType.MUSIC_EFFECT) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119610);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            return strLJJIII;
        }
        KtvContext.L1.getClass();
        if (!C0PWP.LJIIIZ() && !C270760AcZ.LJIIIIZZ() && !C310600Bzj.LIZJ()) {
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119f28);
            Intrinsics.checkNotNull(strLJJIII2);
            return strLJJIII2;
        }
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119f26);
        Intrinsics.checkNotNull(strLJJIII3);
        return strLJJIII3;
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
        ConstraintLayout searchEnterContainer = getSearchEnterContainer();
        if (searchEnterContainer != null) {
            searchEnterContainer.setVisibility(8);
        }
        FrameLayout searchPageContainer = getSearchPageContainer();
        if (searchPageContainer != null) {
            searchPageContainer.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handlePlayAll() {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderFirstLevelTabFragment.handlePlayAll():void");
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() throws Resources.NotFoundException {
        C270860Acj c270860AcjTj;
        InterfaceC655010Pfs interfaceC655010Pfs;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        MutableLiveData<C271010Acy> mutableLiveDataFe12;
        super.initData();
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C405110Fnm.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 441), BuildConfig.VERSION_CODE));
        if (disposableSubscribe != null) {
            bind(disposableSubscribe);
        }
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel != null) {
            commonOrderSongViewModel.gv(this, new AObjectS153S0100000_15(this, 113));
        }
        if (getKtvOrderSongDialogLoadOpt()) {
            Disposable disposableSubscribe2 = Observable.timer(getDelayTime(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 442), BuildConfig.VERSION_CODE), new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 443), BuildConfig.VERSION_CODE));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
            bind(disposableSubscribe2);
        } else {
            initObserveSecondLevelTabBanner();
        }
        InterfaceC655600Pgp interfaceC655600Pgp = this.commonSearchViewModel;
        if (interfaceC655600Pgp != null) {
            interfaceC655600Pgp.Sr(this, new AObjectS153S0100000_15(this, 114));
        }
        InterfaceC655600Pgp interfaceC655600Pgp2 = this.commonSearchViewModel;
        if (interfaceC655600Pgp2 != null) {
            interfaceC655600Pgp2.eQ0();
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null && (mutableLiveDataFe12 = interfaceC655010Pfs2.fe1()) != null) {
            C307640Bux.LIZ(mutableLiveDataFe12, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderFirstLevelTabFragment.initData.6
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C271010Acy) obj).LJIIIIZZ;
                }
            }, new AObjectS153S0100000_15(this, 115));
        }
        if (C270760AcZ.LJIIIIZZ()) {
            KtvContext.L1.getClass();
            if (C0PWP.LIZJ(1) && (interfaceC655010Pfs = this.baseOrderSongViewModel) != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
                C307640Bux.LIZ(mutableLiveDataFe1, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderFirstLevelTabFragment.initData.8
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C271010Acy) obj).LIZIZ;
                    }
                }, new AObjectS153S0100000_15(this, 116));
            }
        }
        addBaseObserver();
        InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
        ModeType modeTypeN41 = null;
        if (commonOrderSongViewModel2 != null) {
            c270860AcjTj = commonOrderSongViewModel2.Tj(getFirstLevelTab().getValue());
        } else {
            c270860AcjTj = null;
        }
        ConstraintLayout playAll = getPlayAll();
        TextView playAllTv = getPlayAllTv();
        InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs3 != null) {
            modeTypeN41 = interfaceC655010Pfs3.n41();
        }
        KSongOrderSongUtilKt.LJI(c270860AcjTj, playAll, playAllTv, modeTypeN41);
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

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public void onSecondLevelTabSelected(C270860Acj c270860Acj) {
        ModeType modeTypeN41;
        if (c270860Acj != null && !shouldInterceptTabSelected(c270860Acj)) {
            ConstraintLayout playAll = getPlayAll();
            TextView playAllTv = getPlayAllTv();
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null) {
                modeTypeN41 = interfaceC655010Pfs.n41();
            } else {
                modeTypeN41 = null;
            }
            KSongOrderSongUtilKt.LJI(c270860Acj, playAll, playAllTv, modeTypeN41);
            InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs2 != null) {
                interfaceC655010Pfs2.Jw();
            }
            syncRecommendSongListIfNeed(c270860Acj);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public void postUpdateSecondLevelTabSongList(C270860Acj secondLevelTabData) {
        String str;
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        if (secondLevelTabData.LJIIIIZZ != getFirstLevelTab().getValue()) {
            return;
        }
        C270860Acj c270860AcjLIZJ = KSongOrderSongUtilKt.LIZJ(getCommonOrderSongViewModel());
        ModeType modeTypeN41 = null;
        if (c270860AcjLIZJ != null) {
            str = c270860AcjLIZJ.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, secondLevelTabData.LIZ)) {
            ConstraintLayout playAll = getPlayAll();
            TextView playAllTv = getPlayAllTv();
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null) {
                modeTypeN41 = interfaceC655010Pfs.n41();
            }
            KSongOrderSongUtilKt.LJI(secondLevelTabData, playAll, playAllTv, modeTypeN41);
        }
    }

    private final void reLoadSongList(C270860Acj c270860Acj) {
        ModeType modeTypeN41;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
            C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(166));
        }
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel != null) {
            long id = C309490Bxw.LIZJ().getId();
            InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
            String strEj = null;
            if (interfaceC655010Pfs2 != null) {
                modeTypeN41 = interfaceC655010Pfs2.n41();
            } else {
                modeTypeN41 = null;
            }
            int iLJFF = KSongOrderSongUtilKt.LJFF(modeTypeN41);
            InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs3 != null) {
                strEj = interfaceC655010Pfs3.ej();
            }
            C271380AdZ.LIZIZ(commonOrderSongViewModel, id, true, 0, iLJFF, c270860Acj, 0L, 0L, strEj, new ALambdaS899S0100000_15(this, 444), 100);
        }
    }

    private final void syncRecommendSongListIfNeed(C270860Acj c270860Acj) {
        ModeType modeTypeN41;
        C0PWW value;
        KtvContext.L1.getClass();
        if (C0PWP.LIZJ(1) && Intrinsics.areEqual(c270860Acj.LIZ, "recommend")) {
            C650330PWa.n.getClass();
            C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
            if (c650330PWaLIZ != null && (value = c650330PWaLIZ.el1().getValue()) != null) {
                value.e.setValue(0L);
            }
            reLoadSongList(c270860Acj);
        }
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            modeTypeN41 = interfaceC655010Pfs.n41();
        } else {
            modeTypeN41 = null;
        }
        if (modeTypeN41 == ModeType.MUSIC_EFFECT) {
            reLoadSongList(c270860Acj);
        }
        if (C0PWP.LJIIIZ() && !C310600Bzj.LIZ()) {
            reLoadSongList(c270860Acj);
        }
    }

    public final void initSearchContainer(View view) {
        C655610Pgq c655610Pgq;
        FrameLayout searchPageContainer;
        Context context;
        if (view != null && (context = view.getContext()) != null) {
            c655610Pgq = new C655610Pgq(getCommonSearchOuterCallback(), context, false, 28);
            c655610Pgq.setGoFeedbackAction(new ALambdaS488S0200000_15(this, context, 77));
            UtilityKotlinExtentionsKt.LJIJI(c655610Pgq);
        } else {
            c655610Pgq = null;
        }
        this.commonSearchContainer = c655610Pgq;
        FrameLayout searchPageContainer2 = getSearchPageContainer();
        if (searchPageContainer2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(searchPageContainer2);
        }
        C655610Pgq c655610Pgq2 = this.commonSearchContainer;
        if (c655610Pgq2 != null && (searchPageContainer = getSearchPageContainer()) != null) {
            searchPageContainer.addView(c655610Pgq2);
        }
        FrameLayout searchPageContainer3 = getSearchPageContainer();
        if (searchPageContainer3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(searchPageContainer3);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public void onFirstLevelTabSelectStateChange(boolean z) {
        ModeType modeTypeN41;
        C270860Acj c270860AcjTj;
        if (z) {
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            String strEj = null;
            if (interfaceC655010Pfs != null) {
                modeTypeN41 = interfaceC655010Pfs.n41();
            } else {
                modeTypeN41 = null;
            }
            InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
            FirstLevelTab firstLevelTab = getFirstLevelTab();
            InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs2 != null) {
                strEj = interfaceC655010Pfs2.ej();
            }
            KSongOrderSongUtilKt.LJIILJJIL(modeTypeN41, commonOrderSongViewModel, firstLevelTab, strEj, false, null, 48);
            InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
            if (commonOrderSongViewModel2 != null && (c270860AcjTj = commonOrderSongViewModel2.Tj(getFirstLevelTab().getValue())) != null) {
                syncRecommendSongListIfNeed(c270860AcjTj);
                return;
            }
            return;
        }
        RxBus.LIZJ().LIZ(new C405110Fnm("leave_order_song_tab"));
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonOrderFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        C271010Acy value;
        super.initView(view);
        ConstraintLayout playAll = getPlayAll();
        if (playAll != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(playAll, new ACListenerS40S0100000_2(this, 791));
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        DialogLoadingView dialogLoadingView = new DialogLoadingView(contextRequireContext, null, 6);
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(C1621630sBy.LIZJ(100.0f), C1621630sBy.LIZJ(90.0f));
        boolean zAreEqual = false;
        layoutParams.leftToLeft = 0;
        layoutParams.rightToRight = 0;
        layoutParams.topToBottom = R.id.tho;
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
        View ktvSearchIcon = getKtvSearchIcon();
        if (ktvSearchIcon != null) {
            KtvOrderSongThemeManager.LIZJ(KtvOrderSongThemeManager.LJIIIIZZ, ktvSearchIcon);
        }
        initTextSwitcher();
        initSearchContainer(view);
    }

    public OrderFirstLevelTabFragment(String str, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs, InterfaceC655600Pgp interfaceC655600Pgp) {
        super(str, interfaceC271390Ada);
        this.baseOrderSongViewModel = interfaceC655010Pfs;
        this.commonSearchViewModel = interfaceC655600Pgp;
        this.commonSearchOuterCallback$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS540S0200000_15(this, interfaceC271390Ada, 45));
    }
}
