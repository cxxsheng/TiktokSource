package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab;

import X.AbstractC1443570nYm;
import X.C04DF;
import X.C0PS0;
import X.C0PWP;
import X.C0PWW;
import X.C268680AYd;
import X.C269530Aaa;
import X.C269830Ab4;
import X.C270760AcZ;
import X.C270860Acj;
import X.C271010Acy;
import X.C271280AdP;
import X.C307620Buv;
import X.C307640Bux;
import X.C310600Bzj;
import X.C650330PWa;
import X.C654990Pfq;
import X.C655030Pfu;
import X.C655060Pfx;
import X.C655100Pg1;
import X.InterfaceC1162704Zy;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655050Pfw;
import X.InterfaceC655140Pg5;
import Y.AConsumerS102S0100000_15;
import Y.AObjectS145S0100000_5;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonOrderedFirstLevelTabFragment;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CustomSecondLevelTabFragment;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.BusinessListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.MusicListSecondLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS942S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class OrderedFirstLevelTabFragment extends CommonOrderedFirstLevelTabFragment {
    public static final C654990Pfq Companion = new Object() { // from class: X.0Pfq
    };
    public final InterfaceC655010Pfs baseOrderSongViewModel;
    public InterfaceC655050Pfw playListView;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonOrderedFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/karaokestation/ktvmode/view/firstleveltab/OrderedFirstLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.CommonOrderedFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "OrderedFirstLevelTabFragment";
    }

    public OrderedFirstLevelTabFragment() {
        this(null, null, null);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public Function1<Context, C04DF> getCreateCustomViewTabAction() {
        return KSongOrderSongUtilKt.LIZ();
    }

    private final void addBaseObserver() {
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.Xq0(this, new AObjectS153S0100000_15(this, 118));
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null) {
            interfaceC655010Pfs2.wD0(this, new AObjectS153S0100000_15(this, 119));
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
            c270860Acj.LIZ = "play_list";
            c270860Acj.LJIIIIZZ = getFirstLevelTab().getValue();
            c270860Acj.LIZIZ = "播放列表";
            c270860Acj.LJIIJJI = 0;
            c270860Acj.LJII = true;
            map.put("play_list", c270860Acj);
            if (!KtvUtilsKt.LJJ()) {
                C270860Acj c270860Acj2 = new C270860Acj(0, 0, 65535);
                c270860Acj2.LIZ = "sung";
                c270860Acj2.LJIIIIZZ = getFirstLevelTab().getValue();
                c270860Acj2.LIZIZ = "已唱";
                c270860Acj2.LJIIJJI = 1;
                map.put("sung", c270860Acj2);
            }
            if (!KtvUtilsKt.LJJ()) {
                KtvContext.L1.getClass();
                if (C0PWP.LIZJ(1) && !C270760AcZ.LJIIIIZZ() && !C310600Bzj.LIZJ()) {
                    C270860Acj c270860Acj3 = new C270860Acj(0, 0, 65535);
                    c270860Acj3.LIZ = "mine_want_sing";
                    c270860Acj3.LJIIIIZZ = getFirstLevelTab().getValue();
                    c270860Acj3.LIZIZ = "我的想唱";
                    c270860Acj3.LJIIJJI = 2;
                    map.put("mine_want_sing", c270860Acj3);
                }
            }
            InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
            if (commonOrderSongViewModel2 != null) {
                commonOrderSongViewModel2.yW(c271280AdP);
            }
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() throws Resources.NotFoundException {
        int iIntValue;
        InterfaceC1162704Zy<List<MusicPanel>> interfaceC1162704ZyAl1;
        Observable<AbstractC1443570nYm<List<MusicPanel>>> observableOnValueChanged;
        Disposable disposableSubscribe;
        C0PS0 c0ps0Ij1;
        Disposable disposableLl1;
        InterfaceC1162704Zy<C0PWW> interfaceC1162704ZyEl1;
        C0PWW value;
        MutableLiveData<Long> mutableLiveData;
        Integer numHp;
        super.initData();
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        int iIntValue2 = 0;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.fL0(null, false);
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs2 != null) {
            interfaceC655010Pfs2.Px0(false);
        }
        InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs3 != null && (numHp = interfaceC655010Pfs3.Hp()) != null) {
            iIntValue = numHp.intValue();
        } else {
            iIntValue = 0;
        }
        processSungCount(iIntValue);
        InterfaceC655010Pfs interfaceC655010Pfs4 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs4 != null) {
            interfaceC655010Pfs4.qq0(this, new AObjectS145S0100000_5(this, 9));
        }
        processMineWantSingCount();
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyEl1 = c650330PWaLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null && (mutableLiveData = value.g) != null) {
            mutableLiveData.observe(this, new AObjectS153S0100000_15(this, 120));
        }
        Integer numLJ = KSongOrderSongUtilKt.LJ(this.baseOrderSongViewModel);
        if (numLJ != null) {
            iIntValue2 = numLJ.intValue();
        }
        processOrderedCount(iIntValue2);
        InterfaceC655010Pfs interfaceC655010Pfs5 = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs5 != null && (c0ps0Ij1 = interfaceC655010Pfs5.ij1()) != null && (disposableLl1 = c0ps0Ij1.ll1(null, false, new AConsumerS102S0100000_15(this, 191))) != null) {
            bind(disposableLl1);
        }
        C307620Buv.f.getClass();
        C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
        if (c307620BuvLIZIZ != null && (interfaceC1162704ZyAl1 = c307620BuvLIZIZ.al1()) != null && (observableOnValueChanged = interfaceC1162704ZyAl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 445), 192))) != null) {
            bind(disposableSubscribe);
        }
        addBaseObserver();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void processMineWantSingCount() {
        /*
            r9 = this;
            X.0AYd r0 = X.C650330PWa.n
            r0.getClass()
            X.0PWa r0 = X.C268680AYd.LIZ()
            r7 = 0
            if (r0 == 0) goto L9f
            X.04Zy r0 = r0.el1()
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r0.getValue()
            X.0PWW r0 = (X.C0PWW) r0
            if (r0 == 0) goto L9f
            androidx.lifecycle.MutableLiveData<java.lang.Long> r0 = r0.g
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r0.getValue()
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L9f
            long r2 = r0.longValue()
        L2b:
            X.0Ada r1 = r9.getCommonOrderSongViewModel()
            r6 = 0
            if (r1 == 0) goto L99
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = r9.getFirstLevelTab()
            int r0 = r0.getValue()
            java.util.List r0 = r1.Zi1(r0)
            if (r0 == 0) goto L99
            java.util.Iterator r5 = r0.iterator()
        L44:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r4 = r5.next()
            r0 = r4
            X.0Acj r0 = (X.C270860Acj) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "mine_want_sing"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L44
        L5b:
            X.0Acj r4 = (X.C270860Acj) r4
            if (r4 == 0) goto L99
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 <= 0) goto L9a
            X.0PV9 r0 = X.C0PV9.LIZ
            r0.getClass()
            boolean r0 = X.C0PV9.LJIIIIZZ()
            if (r0 != 0) goto L9a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "我的想唱 "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L7e:
            java.lang.String r0 = r4.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L99
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r4.LIZIZ = r1
            r0 = 1
            if (r0 == 0) goto L99
            X.0Ada r0 = r9.getCommonOrderSongViewModel()
            if (r0 == 0) goto L99
            r0.JL(r4)
        L99:
            return
        L9a:
            java.lang.String r1 = "我的想唱"
            goto L7e
        L9d:
            r4 = r6
            goto L5b
        L9f:
            r2 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderedFirstLevelTabFragment.processMineWantSingCount():void");
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public InterfaceC655140Pg5 createSecondLevelTabFragment(C270860Acj secondLevelTabData) {
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        if (Intrinsics.areEqual(secondLevelTabData.LIZ, "play_list")) {
            C655030Pfu c655030Pfu = CustomSecondLevelTabFragment.Companion;
            InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
            ALambdaS846S0100000_15 aLambdaS846S0100000_15 = new ALambdaS846S0100000_15(this, 312);
            ALambdaS1002S0100000_15 aLambdaS1002S0100000_15 = new ALambdaS1002S0100000_15(this, 10);
            ALambdaS942S0100000_5 aLambdaS942S0100000_5 = new ALambdaS942S0100000_5(this, 2);
            c655030Pfu.getClass();
            return C655030Pfu.LIZ(commonOrderSongViewModel, secondLevelTabData, aLambdaS846S0100000_15, aLambdaS1002S0100000_15, aLambdaS942S0100000_5);
        }
        if (Intrinsics.areEqual(secondLevelTabData.LIZ, "mine_want_sing")) {
            C655060Pfx c655060Pfx = BusinessListSecondLevelTabFragment.Companion;
            InterfaceC271390Ada commonOrderSongViewModel2 = getCommonOrderSongViewModel();
            InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
            c655060Pfx.getClass();
            return new BusinessListSecondLevelTabFragment(secondLevelTabData, commonOrderSongViewModel2, interfaceC655010Pfs);
        }
        C655100Pg1 c655100Pg1 = MusicListSecondLevelTabFragment.Companion;
        InterfaceC271390Ada commonOrderSongViewModel3 = getCommonOrderSongViewModel();
        InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
        c655100Pg1.getClass();
        return C655100Pg1.LIZ(secondLevelTabData, commonOrderSongViewModel3, interfaceC655010Pfs2);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment, X.InterfaceC654820PfZ
    public void onFirstLevelTabSelectStateChange(boolean z) {
        String str;
        InterfaceC655010Pfs interfaceC655010Pfs;
        InterfaceC655010Pfs interfaceC655010Pfs2;
        InterfaceC655010Pfs interfaceC655010Pfs3;
        C270860Acj c270860AcjTj;
        super.onFirstLevelTabSelectStateChange(z);
        InterfaceC271390Ada commonOrderSongViewModel = getCommonOrderSongViewModel();
        if (commonOrderSongViewModel != null && (c270860AcjTj = commonOrderSongViewModel.Tj(getFirstLevelTab().getValue())) != null) {
            str = c270860AcjTj.LIZ;
        } else {
            str = null;
        }
        if (z) {
            if (str != null) {
                int iHashCode = str.hashCode();
                if (iHashCode != -2123439502) {
                    if (iHashCode != -1877754167) {
                        if (iHashCode == 3541915 && str.equals("sung") && (interfaceC655010Pfs3 = this.baseOrderSongViewModel) != null) {
                            interfaceC655010Pfs3.fL0(null, false);
                        }
                    } else if (str.equals("play_list") && (interfaceC655010Pfs2 = this.baseOrderSongViewModel) != null) {
                        interfaceC655010Pfs2.if0(false);
                    }
                } else if (str.equals("mine_want_sing") && (interfaceC655010Pfs = this.baseOrderSongViewModel) != null) {
                    interfaceC655010Pfs.Px0(false);
                }
            }
            if (Intrinsics.areEqual(str, "play_list")) {
                InterfaceC655050Pfw interfaceC655050Pfw = this.playListView;
                if (interfaceC655050Pfw != null) {
                    interfaceC655050Pfw.LJI();
                    return;
                }
                return;
            }
        }
        InterfaceC655050Pfw interfaceC655050Pfw2 = this.playListView;
        if (interfaceC655050Pfw2 == null) {
            return;
        }
        interfaceC655050Pfw2.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void processOrderedCount(int r6) {
        /*
            r5 = this;
            X.0Ada r1 = r5.getCommonOrderSongViewModel()
            r4 = 0
            if (r1 == 0) goto L6c
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = r5.getFirstLevelTab()
            int r0 = r0.getValue()
            java.util.List r0 = r1.Zi1(r0)
            if (r0 == 0) goto L6c
            java.util.Iterator r3 = r0.iterator()
        L19:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0Acj r0 = (X.C270860Acj) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "play_list"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L19
        L30:
            X.0Acj r2 = (X.C270860Acj) r2
            if (r2 == 0) goto L6c
            if (r6 <= 0) goto L6d
            X.0PV9 r0 = X.C0PV9.LIZ
            r0.getClass()
            boolean r0 = X.C0PV9.LJIIIIZZ()
            if (r0 != 0) goto L6d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "播放列表 "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L51:
            java.lang.String r0 = r2.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L6c
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZIZ = r1
            r0 = 1
            if (r0 == 0) goto L6c
            X.0Ada r0 = r5.getCommonOrderSongViewModel()
            if (r0 == 0) goto L6c
            r0.JL(r2)
        L6c:
            return
        L6d:
            java.lang.String r1 = "播放列表"
            goto L51
        L70:
            r2 = r4
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderedFirstLevelTabFragment.processOrderedCount(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void processSungCount(int r6) {
        /*
            r5 = this;
            X.0Ada r1 = r5.getCommonOrderSongViewModel()
            r4 = 0
            if (r1 == 0) goto L6c
            com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab r0 = r5.getFirstLevelTab()
            int r0 = r0.getValue()
            java.util.List r0 = r1.Zi1(r0)
            if (r0 == 0) goto L6c
            java.util.Iterator r3 = r0.iterator()
        L19:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0Acj r0 = (X.C270860Acj) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "sung"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L19
        L30:
            X.0Acj r2 = (X.C270860Acj) r2
            if (r2 == 0) goto L6c
            if (r6 <= 0) goto L6d
            X.0PV9 r0 = X.C0PV9.LIZ
            r0.getClass()
            boolean r0 = X.C0PV9.LJIIIIZZ()
            if (r0 != 0) goto L6d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "已唱 "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L51:
            java.lang.String r0 = r2.LIZIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L6c
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZIZ = r1
            r0 = 1
            if (r0 == 0) goto L6c
            X.0Ada r0 = r5.getCommonOrderSongViewModel()
            if (r0 == 0) goto L6c
            r0.JL(r2)
        L6c:
            return
        L6d:
            java.lang.String r1 = "已唱"
            goto L51
        L70:
            r2 = r4
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderedFirstLevelTabFragment.processSungCount(int):void");
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.firstleveltab.BaseFirstLevelTabFragment
    public void onSecondLevelTabSelected(C270860Acj c270860Acj) {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        MutableLiveData<C271010Acy> mutableLiveDataFe12;
        if (c270860Acj != null && !shouldInterceptTabSelected(c270860Acj)) {
            if (Intrinsics.areEqual(c270860Acj.LIZ, "sung")) {
                InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs != null && (mutableLiveDataFe12 = interfaceC655010Pfs.fe1()) != null) {
                    C307640Bux.LIZIZ(mutableLiveDataFe12, AFLambdaS369S0000000_15.get$arr$(168));
                }
                InterfaceC655010Pfs interfaceC655010Pfs2 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs2 != null) {
                    interfaceC655010Pfs2.fL0(new ALambdaS899S0100000_15(this, 446), false);
                }
            }
            if (Intrinsics.areEqual(c270860Acj.LIZ, "mine_want_sing")) {
                C650330PWa.n.getClass();
                C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
                if (c650330PWaLIZ != null) {
                    c650330PWaLIZ.kl1(0L);
                }
                InterfaceC655010Pfs interfaceC655010Pfs3 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs3 != null && (mutableLiveDataFe1 = interfaceC655010Pfs3.fe1()) != null) {
                    C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(170));
                }
                InterfaceC655010Pfs interfaceC655010Pfs4 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs4 != null) {
                    new ALambdaS899S0100000_15(this, 447);
                    interfaceC655010Pfs4.Px0(false);
                }
            }
            if (Intrinsics.areEqual(c270860Acj.LIZ, "play_list")) {
                C269830Ab4.LIZ(true);
                InterfaceC655010Pfs interfaceC655010Pfs5 = this.baseOrderSongViewModel;
                if (interfaceC655010Pfs5 != null) {
                    interfaceC655010Pfs5.if0(false);
                }
                InterfaceC655050Pfw interfaceC655050Pfw = this.playListView;
                if (interfaceC655050Pfw != null) {
                    interfaceC655050Pfw.LJI();
                    return;
                }
                return;
            }
            InterfaceC655050Pfw interfaceC655050Pfw2 = this.playListView;
            if (interfaceC655050Pfw2 == null) {
                return;
            }
            interfaceC655050Pfw2.LIZIZ();
        }
    }

    public OrderedFirstLevelTabFragment(String str, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs) {
        super(str, interfaceC271390Ada);
        this.baseOrderSongViewModel = interfaceC655010Pfs;
    }
}
