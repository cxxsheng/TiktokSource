package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab;

import X.C04DF;
import X.C0BZ7;
import X.C1621630sBy;
import X.C270860Acj;
import X.C271010Acy;
import X.C271380AdZ;
import X.C307640Bux;
import X.C309490Bxw;
import X.C310600Bzj;
import X.C311420C2n;
import X.C648770PQa;
import X.C654970Pfo;
import X.C655030Pfu;
import X.C655100Pg1;
import X.C655520Pgh;
import X.C659100PmT;
import X.C671030QDq;
import X.InterfaceC271390Ada;
import X.InterfaceC654820PfZ;
import X.InterfaceC655010Pfs;
import X.InterfaceC655140Pg5;
import X.InterfaceC659110PmU;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate;
import com.bytedance.android.live.hybrid.HybridComponentDelegate;
import com.bytedance.android.live.ktv.common.karaokestation.model.PlaylistTabType;
import com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonMineFirstLevelTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CustomSecondLevelTabFragment;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.ordersong.view.DialogLoadingView;
import com.bytedance.android.live.ktv.common.ordersong.view.SongTextSwitcher;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.MusicListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS942S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MineFirstLevelTabFragment extends CommonMineFirstLevelTabFragment {
    public static final C654970Pfo Companion = new Object() { // from class: X.0Pfo
    };
    public final InterfaceC655010Pfs baseOrderSongViewModel;
    public boolean isFirstLoad;
    public final InterfaceC659110PmU ktvDressViewModel;
    public DialogLoadingView loadingView;
    public final Lazy mKtvDressWidget$delegate;
    public HybridComponentDelegate mLynxComponentDelegate;
    public long playAllShowTime;
    public final ArrayList<String> sortType;
    public WidgetManager widgetManager;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonMineFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/karaokestation/ktvmode/view/firstleveltab/MineFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonMineFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MineFirstLevelTabFragment";
    }

    public MineFirstLevelTabFragment() {
        this(null, null, null, null);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public Function1<Context, C04DF> getCreateCustomViewTabAction() {
        return KSongOrderSongUtilKt.LIZ();
    }

    private final boolean hasNewKtvDress() {
        InterfaceC659110PmU interfaceC659110PmU = this.ktvDressViewModel;
        if (interfaceC659110PmU == null || !interfaceC659110PmU.Im()) {
            return false;
        }
        return true;
    }

    public final C659100PmT getMKtvDressWidget() {
        return (C659100PmT) this.mKtvDressWidget$delegate.getValue();
    }

    private final void addBaseObserver() {
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.Xq0(this, new AObjectS153S0100000_15(this, 105));
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null) {
            interfaceC655010Pfs2.wD0(this, new AObjectS153S0100000_15(this, 106));
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        WidgetManager widgetManager = this.widgetManager;
        if (widgetManager != null) {
            widgetManager.unload(getMKtvDressWidget());
        }
        FrameLayout selfInfoLynxDynamicBanner = getSelfInfoLynxDynamicBanner();
        if (selfInfoLynxDynamicBanner != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(selfInfoLynxDynamicBanner);
        }
        HybridComponentDelegate hybridComponentDelegate = this.mLynxComponentDelegate;
        if (hybridComponentDelegate != null) {
            hybridComponentDelegate.release();
        }
        this.mLynxComponentDelegate = null;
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
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment.handlePlayAll():void");
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() throws Resources.NotFoundException {
        C270860Acj c270860AcjTj;
        FrameLayout selfInfoLynxDynamicBanner;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        MutableLiveData<C271010Acy> mutableLiveDataFe12;
        long jLIZ;
        super.initData();
        SongTextSwitcher sortSwitcher = getSortSwitcher();
        if (sortSwitcher != null) {
            KtvOrderSongThemeManager.LIZLLL(10, sortSwitcher);
        }
        SongTextSwitcher sortSwitcher2 = getSortSwitcher();
        if (sortSwitcher2 != null) {
            sortSwitcher2.setSwitcherTextList(this.sortType);
        }
        SongTextSwitcher sortSwitcher3 = getSortSwitcher();
        if (sortSwitcher3 != null) {
            String str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) this.sortType);
            if (str == null) {
                str = "";
            }
            sortSwitcher3.LJIJJ(str);
        }
        if (!KtvUtilsKt.LJJ()) {
            C311420C2n.c.getClass();
            if (!C648770PQa.LJI() && !C310600Bzj.LIZJ()) {
                C0BZ7 c0bz7LIZ = C671030QDq.LIZ();
                if (c0bz7LIZ != null && c0bz7LIZ.LIZIZ()) {
                    FrameLayout contentContainer = getContentContainer();
                    if (contentContainer != null) {
                        Runnable runnable = new Runnable() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment.initData.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                MutableLiveData<C271010Acy> mutableLiveDataFe13;
                                InterfaceC655010Pfs interfaceC655010Pfs = MineFirstLevelTabFragment.this.baseOrderSongViewModel;
                                if (interfaceC655010Pfs != null) {
                                    interfaceC655010Pfs.j20(true);
                                }
                                InterfaceC655010Pfs interfaceC655010Pfs2 = MineFirstLevelTabFragment.this.baseOrderSongViewModel;
                                if (interfaceC655010Pfs2 != null && (mutableLiveDataFe13 = interfaceC655010Pfs2.fe1()) != null) {
                                    MineFirstLevelTabFragment mineFirstLevelTabFragment = MineFirstLevelTabFragment.this;
                                    C307640Bux.LIZ(mutableLiveDataFe13, mineFirstLevelTabFragment, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment.initData.1.1
                                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                                        public Object get(Object obj) {
                                            return ((C271010Acy) obj).LJI;
                                        }
                                    }, new AObjectS153S0100000_15(mineFirstLevelTabFragment, 110));
                                }
                            }
                        };
                        C0BZ7 c0bz7LIZ2 = C671030QDq.LIZ();
                        if (c0bz7LIZ2 != null) {
                            jLIZ = c0bz7LIZ2.LIZ();
                        } else {
                            jLIZ = 1000;
                        }
                        TimonTransmit.android_view_View_postDelayed(contentContainer, runnable, jLIZ);
                    }
                } else {
                    InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
                    if (interfaceC655010Pfs != null) {
                        interfaceC655010Pfs.j20(true);
                    }
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
                    if (interfaceC655010Pfs2 != null && (mutableLiveDataFe12 = interfaceC655010Pfs2.fe1()) != null) {
                        C307640Bux.LIZ(mutableLiveDataFe12, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment.initData.2
                            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                            public Object get(Object obj) {
                                return ((C271010Acy) obj).LJI;
                            }
                        }, new AObjectS153S0100000_15(this, 107));
                    }
                }
            }
        }
        InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs3 != null && (mutableLiveDataFe1 = interfaceC655010Pfs3.fe1()) != null) {
            C307640Bux.LIZ(mutableLiveDataFe1, this, new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment.initData.4
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C271010Acy) obj).LJIIIIZZ;
                }
            }, new AObjectS153S0100000_15(this, 108));
        }
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel != null) {
            commonOrderSongViewModel.gv(this, new AObjectS153S0100000_15(this, 109));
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
        InterfaceC655010Pfs interfaceC655010Pfs4 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs4 != null) {
            modeTypeN41 = interfaceC655010Pfs4.n41();
        }
        KSongOrderSongUtilKt.LJI(c270860AcjTj, playAll, playAllTv, modeTypeN41);
        checkMidiDataChange(c270860AcjTj);
        C311420C2n.c.getClass();
        if ((C648770PQa.LJI() || C310600Bzj.LIZJ()) && (selfInfoLynxDynamicBanner = getSelfInfoLynxDynamicBanner()) != null) {
            selfInfoLynxDynamicBanner.setVisibility(8);
        }
    }

    private final void setSortViewVisibility(boolean z) {
        int i;
        SongTextSwitcher sortSwitcher = getSortSwitcher();
        if (sortSwitcher != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            sortSwitcher.setVisibility(i);
        }
    }

    public final void handleMaskInShow(boolean z) {
        if (z) {
            View mask = getMask();
            if (mask != null) {
                mask.setVisibility(8);
                return;
            }
            return;
        }
        View mask2 = getMask();
        if (mask2 == null) {
            return;
        }
        mask2.setVisibility(0);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public InterfaceC655140Pg5 createSecondLevelTabFragment(C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        if (secondLevelTabData.LJ == PlaylistTabType.TAB_TYPE_DRESS_LIST.getValue()) {
            C655030Pfu c655030Pfu = CustomSecondLevelTabFragment.Companion;
            InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
            ALambdaS1002S0100000_15 aLambdaS1002S0100000_15 = new ALambdaS1002S0100000_15(this, 9);
            ALambdaS942S0100000_5 aLambdaS942S0100000_5 = new ALambdaS942S0100000_5(this, 1);
            c655030Pfu.getClass();
            return C655030Pfu.LIZ(commonOrderSongViewModel, secondLevelTabData, null, aLambdaS1002S0100000_15, aLambdaS942S0100000_5);
        }
        C655100Pg1 c655100Pg1 = MusicListSecondLevelTabFragment.Companion;
        InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        c655100Pg1.getClass();
        return C655100Pg1.LIZ(secondLevelTabData, commonOrderSongViewModel2, interfaceC655010Pfs);
    }

    public final void loadSelfInfoView(final String str) {
        final Context context;
        C311420C2n.c.getClass();
        if (!C648770PQa.LJI() && !C310600Bzj.LIZJ() && (context = getContext()) != null) {
            final Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(str);
            final int iLJJI = C1621630sBy.LJJI();
            final WeakReference weakReference = new WeakReference(getSelfInfoLynxDynamicBanner());
            AnnieHybridComponentDelegate annieHybridComponentDelegate = new AnnieHybridComponentDelegate(iLJJI, context, uriCreateLynxSchemeByUrl, str, weakReference) { // from class: X.0Pg4
                public final String LIZJ;
                public final WeakReference<FrameLayout> LIZLLL;

                @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
                public final void LIZ(HybridCard hybridCard, String str2) {
                    String str3 = String.format("initYourselfInfoView, onLoadFailed failed, infoLynxUrl: %s, errMsg: %s", Arrays.copyOf(new Object[]{this.LIZJ, str2}, 2));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    ALogger.e("BannerWidget", str3);
                    FrameLayout frameLayout = this.LIZLLL.get();
                    if (frameLayout != null) {
                        frameLayout.setVisibility(8);
                    }
                }

                @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
                public final void LIZIZ(HybridCard hybridCard, View view, int i) {
                    String str2 = String.format("initYourselfInfoView, onViewCreated success, infoLynxUrl: %s", Arrays.copyOf(new Object[]{this.LIZJ}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    ALogger.i("BannerWidget", str2);
                    FrameLayout frameLayout = this.LIZLLL.get();
                    if (frameLayout != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
                        frameLayout.addView(hybridCard);
                        frameLayout.setVisibility(0);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(uriCreateLynxSchemeByUrl, "originUri");
                    Intrinsics.checkNotNullParameter(str, "infoLynxUrl");
                    Intrinsics.checkNotNullParameter(weakReference, "lynxContainer");
                    this.LIZJ = str;
                    this.LIZLLL = weakReference;
                }
            };
            this.mLynxComponentDelegate = annieHybridComponentDelegate;
            annieHybridComponentDelegate.loadUrl(str);
        }
    }

    private final void checkMidiDataChange(C270860Acj c270860Acj) {
        Boolean boolValueOf;
        String strHP0;
        InterfaceC655010Pfs interfaceC655010Pfs;
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        String str = null;
        if (interfaceC655010Pfs2 != null) {
            boolValueOf = Boolean.valueOf(interfaceC655010Pfs2.vg1(c270860Acj));
        } else {
            boolValueOf = null;
        }
        if (c270860Acj != null) {
            str = c270860Acj.LIZ;
        }
        if (Intrinsics.areEqual(str, "recently") && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs3 != null && (strHP0 = interfaceC655010Pfs3.hP0()) != null && (interfaceC655010Pfs = this.baseOrderSongViewModel) != null) {
                interfaceC655010Pfs.TT0(strHP0, c270860Acj);
            }
            SongTextSwitcher sortSwitcher = getSortSwitcher();
            if (sortSwitcher != null) {
                sortSwitcher.setOnTextSelectedListener(new ALambdaS478S0200000_5(this, c270860Acj, 28));
            }
            setSortViewVisibility(true);
            return;
        }
        setSortViewVisibility(false);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public C270860Acj getDefaultSecondLevelTabData(String str) {
        List<C270860Acj> listZi1;
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        Object obj = null;
        if (commonOrderSongViewModel != null && (listZi1 = commonOrderSongViewModel.Zi1(getFirstLevelTab().getValue())) != null) {
            Iterator<T> it = listZi1.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((C270860Acj) next).LJ == PlaylistTabType.TAB_TYPE_DRESS_LIST.getValue()) {
                    obj = next;
                    break;
                }
            }
            C270860Acj c270860Acj = (C270860Acj) obj;
            if (c270860Acj != null && hasNewKtvDress()) {
                return c270860Acj;
            }
        }
        return super.getDefaultSecondLevelTabData(str);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public void onFirstLevelTabSelectStateChange(boolean z) throws JSONException {
        ModeType modeTypeN41;
        super.onFirstLevelTabSelectStateChange(z);
        if (z) {
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null) {
                modeTypeN41 = interfaceC655010Pfs.n41();
            } else {
                modeTypeN41 = null;
            }
            KSongOrderSongUtilKt.LJIILJJIL(modeTypeN41, getCommonOrderSongViewModel(), getFirstLevelTab(), null, false, null, 56);
            if (!KtvUtilsKt.LJJ()) {
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs2 != null) {
                    interfaceC655010Pfs2.j20(false);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventName", "event_ktv_personal_card_show");
                ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
            }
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
        if (this.isFirstLoad && Intrinsics.areEqual(secondLevelTabData.LIZ, "recently")) {
            this.isFirstLoad = false;
            checkMidiDataChange(secondLevelTabData);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonMineFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        boolean zAreEqual;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        C271010Acy value;
        super.initView(view);
        SongTextSwitcher sortSwitcher = getSortSwitcher();
        if (sortSwitcher != null) {
            sortSwitcher.setOnWindowStateListener(new ALambdaS899S0100000_15(this, 439));
        }
        ConstraintLayout playAll = getPlayAll();
        if (playAll != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(playAll, new ACListenerS40S0100000_2(this, 790));
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ViewGroup.LayoutParams layoutParams = null;
        DialogLoadingView dialogLoadingView = new DialogLoadingView(contextRequireContext, null, 6);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dialogLoadingView, layoutParams2);
        FrameLayout contentContainer = getContentContainer();
        if (contentContainer != null) {
            contentContainer.addView(dialogLoadingView);
        }
        if (KSongOrderSongUtilKt.LJIIIZ(getCommonOrderSongViewModel(), getFirstLevelTab())) {
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null && (value = mutableLiveDataFe1.getValue()) != null) {
                zAreEqual = Intrinsics.areEqual(value.LJIIIIZZ, Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            dialogLoadingView.LIZ(zAreEqual);
        }
        this.loadingView = dialogLoadingView;
        FrameLayout selfInfoLynxDynamicBanner = getSelfInfoLynxDynamicBanner();
        if (selfInfoLynxDynamicBanner != null && (layoutParams = selfInfoLynxDynamicBanner.getLayoutParams()) != null) {
            layoutParams.height = (int) (((C1621630sBy.LJJI() - C1621630sBy.LIZIZ(32.0f)) / 343) * 80);
        }
        FrameLayout selfInfoLynxDynamicBanner2 = getSelfInfoLynxDynamicBanner();
        if (selfInfoLynxDynamicBanner2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(selfInfoLynxDynamicBanner2, layoutParams);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public void onSecondLevelTabSelected(C270860Acj c270860Acj) {
        ModeType modeTypeN41;
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        InterfaceC659110PmU interfaceC659110PmU;
        if (c270860Acj != null && !shouldInterceptTabSelected(c270860Acj)) {
            if (c270860Acj.LJ == PlaylistTabType.TAB_TYPE_DRESS_LIST.getValue() && (interfaceC659110PmU = this.ktvDressViewModel) != null) {
                interfaceC659110PmU.aX0();
            }
            ModeType modeTypeN412 = null;
            if (Intrinsics.areEqual(c270860Acj.LIZ, "recently") || Intrinsics.areEqual(c270860Acj.LIZ, "favorite")) {
                InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
                    C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(164));
                }
                InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
                if (commonOrderSongViewModel != null) {
                    long id = C309490Bxw.LIZJ().getId();
                    InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
                    if (interfaceC655010Pfs2 != null) {
                        modeTypeN41 = interfaceC655010Pfs2.n41();
                    } else {
                        modeTypeN41 = null;
                    }
                    C271380AdZ.LIZIZ(commonOrderSongViewModel, id, true, 0, KSongOrderSongUtilKt.LJFF(modeTypeN41), c270860Acj, 0L, 0L, null, new ALambdaS899S0100000_15(this, 440), 228);
                }
            }
            ConstraintLayout playAll = getPlayAll();
            TextView playAllTv = getPlayAllTv();
            InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
            if (interfaceC655010Pfs3 != null) {
                modeTypeN412 = interfaceC655010Pfs3.n41();
            }
            KSongOrderSongUtilKt.LJI(c270860Acj, playAll, playAllTv, modeTypeN412);
            checkMidiDataChange(c270860Acj);
        }
    }

    @JvmStatic
    public static final InterfaceC654820PfZ newInstance(String str, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs, InterfaceC659110PmU interfaceC659110PmU) {
        Companion.getClass();
        return new MineFirstLevelTabFragment(str, interfaceC271390Ada, interfaceC655010Pfs, interfaceC659110PmU);
    }

    public MineFirstLevelTabFragment(String str, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs, InterfaceC659110PmU interfaceC659110PmU) {
        super(str, interfaceC271390Ada);
        this.baseOrderSongViewModel = interfaceC655010Pfs;
        this.ktvDressViewModel = interfaceC659110PmU;
        this.isFirstLoad = true;
        this.mKtvDressWidget$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 310));
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(C655520Pgh.LIZIZ);
        arrayList.add(C655520Pgh.LIZ);
        this.sortType = arrayList;
    }
}
