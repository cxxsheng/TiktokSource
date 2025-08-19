package com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab;

import X.AbstractC1443570nYm;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C268680AYd;
import X.C270630AcM;
import X.C270860Acj;
import X.C271010Acy;
import X.C307640Bux;
import X.C650330PWa;
import X.C655060Pfx;
import X.C655670Pgw;
import X.C655690Pgy;
import X.C849740XEz;
import X.InterfaceC1162704Zy;
import X.InterfaceC271390Ada;
import X.InterfaceC655010Pfs;
import X.InterfaceC655140Pg5;
import X.InterfaceC918970Zue;
import Y.AConsumerS102S0100000_15;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.ktv.common.commonui.KtvCommonEmptyView;
import com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS470S0000000_5;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class BusinessListSecondLevelTabFragment extends CommonDefaultSecondLevelTabFragment {
    public static final C655060Pfx Companion = new Object() { // from class: X.0Pfx
    };
    public final InterfaceC655010Pfs baseOrderSongViewModel;
    public final Lazy itemExposureCheckHelper$delegate;
    public final Lazy itemExposureListener$delegate;
    public final Map<String, Boolean> lastExposureItemMap;

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/base/karaokestation/ktvcomponent/view/secondleveltab/BusinessListSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BusinessListSecondLevelTabFragment";
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public Function1<C849740XEz, Unit> getCustomItemViewBinderAction() {
        return new ALambdaS899S0100000_15(this, 434);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment
    public Function1<C655670Pgw, Unit> getHandleLoadMoreAction() {
        return new ALambdaS899S0100000_15(this, 435);
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public void resetData() {
        this.lastExposureItemMap.clear();
    }

    public BusinessListSecondLevelTabFragment() {
        this(new C270860Acj(0, 0, 65535), null, null);
    }

    private final C655690Pgy getItemExposureCheckHelper() {
        return (C655690Pgy) this.itemExposureCheckHelper$delegate.getValue();
    }

    private final C270630AcM getItemExposureListener() {
        return (C270630AcM) this.itemExposureListener$delegate.getValue();
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initData() {
        super.initData();
        getItemExposureCheckHelper().LIZIZ(getMusicListRecyclerView(), getItemExposureListener());
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    public Function3<List<MusicPanel>, List<Object>, C270860Acj, Unit> getFillAdapterDataAction(List<? extends Object> list) {
        return AFLambdaS470S0000000_5.get$arr$(3);
    }

    public final void resetLoadState(C655670Pgw c655670Pgw) {
        MutableLiveData<C271010Acy> mutableLiveDataFe1;
        InterfaceC655010Pfs interfaceC655010Pfs = this.baseOrderSongViewModel;
        if (interfaceC655010Pfs != null && (mutableLiveDataFe1 = interfaceC655010Pfs.fe1()) != null) {
            C307640Bux.LIZIZ(mutableLiveDataFe1, AFLambdaS369S0000000_15.get$arr$(163));
        }
        c655670Pgw.LIZ = false;
    }

    public final void emptyAudienceSingEnableChanged(boolean z) {
        if (Intrinsics.areEqual(getSecondLevelTabData().LIZ, "multi_chorus") || Intrinsics.areEqual(getSecondLevelTabData().LIZ, "single_sing")) {
            if (z) {
                KtvCommonEmptyView emptyView = getEmptyView();
                if (emptyView != null) {
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119dce);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119dcf);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    emptyView.LIZ(strLJJIII, strLJJIII2);
                    return;
                }
                return;
            }
            KtvCommonEmptyView emptyView2 = getEmptyView();
            if (emptyView2 == null) {
                return;
            }
            String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119dcc);
            Intrinsics.checkNotNullExpressionValue(strLJJIII3, "getString(...)");
            String strLJJIII4 = C1621630sBy.LJJIII(R.string.__res_0x7f119dcd);
            Intrinsics.checkNotNullExpressionValue(strLJJIII4, "getString(...)");
            emptyView2.LIZ(strLJJIII3, strLJJIII4);
        }
    }

    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.CommonDefaultSecondLevelTabFragment, com.bytedance.android.live.ktv.common.karaokestation.view.BaseTabFragment
    public void initView(View view) {
        boolean zBooleanValue;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl1;
        Observable<AbstractC1443570nYm<Boolean>> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyJl12;
        Boolean value;
        super.initView(view);
        C650330PWa.n.getClass();
        C650330PWa c650330PWaLIZ = C268680AYd.LIZ();
        if (c650330PWaLIZ != null && (interfaceC1162704ZyJl12 = c650330PWaLIZ.jl1()) != null && (value = interfaceC1162704ZyJl12.getValue()) != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        emptyAudienceSingEnableChanged(zBooleanValue);
        C650330PWa c650330PWaLIZ2 = C268680AYd.LIZ();
        if (c650330PWaLIZ2 != null && (interfaceC1162704ZyJl1 = c650330PWaLIZ2.jl1()) != null && (observableOnValueChanged = interfaceC1162704ZyJl1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(C1634230sWI.LIZLLL(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 436), 189));
        }
    }

    @JvmStatic
    public static final InterfaceC655140Pg5 newInstance(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        return new BusinessListSecondLevelTabFragment(secondLevelTabData, interfaceC271390Ada, interfaceC655010Pfs);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessListSecondLevelTabFragment(C270860Acj secondLevelTabData, InterfaceC271390Ada interfaceC271390Ada, InterfaceC655010Pfs interfaceC655010Pfs) {
        super(secondLevelTabData, interfaceC271390Ada);
        Intrinsics.checkNotNullParameter(secondLevelTabData, "secondLevelTabData");
        this.baseOrderSongViewModel = interfaceC655010Pfs;
        this.lastExposureItemMap = new LinkedHashMap();
        this.itemExposureCheckHelper$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(155));
        this.itemExposureListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS289S0300000_15(this, secondLevelTabData, interfaceC271390Ada, 12));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    @Override // com.bytedance.android.live.ktv.common.karaokestation.view.secondleveltab.BaseSecondLevelTabFragment, X.InterfaceC655140Pg5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onSecondLevelTabSelectStateChange(boolean r8, com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType r9, X.C270860Acj r10) {
        /*
            r7 = this;
            java.lang.String r0 = "secondLevelTabViewSelectedType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0Ada r0 = r7.getCommonOrderSongViewModel()
            r6 = 0
            if (r0 == 0) goto L97
            kotlin.Pair r0 = r0.GX()
            if (r0 == 0) goto L97
            java.lang.Object r1 = r0.getFirst()
        L16:
            if (r10 == 0) goto L95
            int r0 = r10.LJIIIIZZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L1e:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            X.0Ada r1 = r7.getCommonOrderSongViewModel()
            r5 = 0
            if (r1 == 0) goto L93
            if (r10 == 0) goto L91
            int r0 = r10.LJIIIIZZ
        L2d:
            X.0Acj r0 = r1.Tj(r0)
            if (r0 == 0) goto L93
            java.lang.String r1 = r0.LIZ
        L35:
            if (r10 == 0) goto L8f
            java.lang.String r0 = r10.LIZ
        L39:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r8 == 0) goto L8e
            if (r2 == 0) goto L8e
            if (r0 == 0) goto L8e
            if (r10 == 0) goto L87
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onSecondLevelTabSelectStateChange ;; "
            r1.append(r0)
            java.lang.String r0 = r10.LIZIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "BusinessListSecondLevelTabFragment"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            X.0Pfs r0 = r7.baseOrderSongViewModel
            if (r0 == 0) goto L66
            java.lang.String r4 = r0.hP0()
            if (r4 != 0) goto L68
        L66:
            java.lang.String r4 = " "
        L68:
            int r3 = r10.LJIIIIZZ
            java.lang.String r2 = r10.LIZIZ
            X.0Pfs r0 = r7.baseOrderSongViewModel
            if (r0 == 0) goto L7a
            X.0Aca r0 = r0.FC()
            if (r0 == 0) goto L7a
            java.lang.String r1 = r0.LIZ
            if (r1 != 0) goto L7c
        L7a:
            java.lang.String r1 = ""
        L7c:
            X.0Pfs r0 = r7.baseOrderSongViewModel
            if (r0 == 0) goto L84
            com.bytedance.android.livesdkapi.model.ModeType r6 = r0.n41()
        L84:
            com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt.LJIIL(r4, r3, r2, r1, r6)
        L87:
            X.0Pgy r0 = r7.getItemExposureCheckHelper()
            r0.LIZ(r5)
        L8e:
            return
        L8f:
            r0 = r6
            goto L39
        L91:
            r0 = 0
            goto L2d
        L93:
            r1 = r6
            goto L35
        L95:
            r0 = r6
            goto L1e
        L97:
            r1 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.view.secondleveltab.BusinessListSecondLevelTabFragment.onSecondLevelTabSelectStateChange(boolean, com.bytedance.android.live.ktv.common.karaokestation.model.SecondLevelTabViewSelectedType, X.0Acj):void");
    }
}
