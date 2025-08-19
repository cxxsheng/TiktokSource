package com.bytedance.android.live.revlink.impl.mergepk.pkmulti;

import X.C0AHR;
import X.C20975516vu;
import X.C20975616vv;
import X.C20975716vw;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1641590siA;
import X.InterfaceC20901816k1;
import X.InterfaceC20911916le;
import X.InterfaceC20912116lg;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.link.model.ISurvivalConfig;
import com.bytedance.android.livesdk.link.model.ISurvivalInfoRef$AnchorStatus;
import com.bytedance.android.livesdk.link.model.ISurvivalInfoRef$IAnchorInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkMultiSurvivalBattleContext implements InterfaceC20911916le {
    public final InterfaceC20901816k1 LIZ;
    public final InterfaceC20912116lg LIZIZ;
    public final boolean LIZJ;
    public final MutableLiveData<Long> LIZLLL;
    public final MutableLiveData<Integer> LJ;
    public final InterfaceC1641590siA LJFF;
    public final MutableLiveData<Long> LJI;
    public final MutableLiveData<Map<String, ISurvivalInfoRef$IAnchorInfo>> LJII;
    public final MutableLiveData<ISurvivalConfig.IStage> LJIIIIZZ;
    public C20975616vv LJIIIZ;
    public C20975716vw LJIIJ;
    public ISurvivalConfig LJIIJJI;
    public final PublishSubject<Pair<String, Integer>> LJIIL;
    public final PublishSubject<Integer> LJIILIIL;
    public final CompositeDisposable LJIILJJIL;
    public Disposable LJIILL;
    public Disposable LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public final C20975516vu LJIJI;
    public final AObjectS180S0100000_43 LJIJJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        Disposable disposableSubscribe;
        this.LIZIZ.Ia0().observeForever(this.LJIJJ);
        Long l = (Long) this.LIZIZ.Ia0().getValue();
        if (l != null) {
            this.LJIJJ.LIZ$0(Long.valueOf(l.longValue()));
        }
        InterfaceC1641590siA interfaceC1641590siA = this.LJFF;
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJIJI.getValue(), false, null);
            if (observableI91 != null && (disposableSubscribe = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new PkMultiSurvivalBattleContext$attach$2(this), 751))) != null) {
                DisposableKt.bind(disposableSubscribe, this.LJIILJJIL);
            }
        }
    }

    @Override // X.InterfaceC20911916le
    public final boolean LIZ(String str) {
        ISurvivalInfoRef$IAnchorInfo iSurvivalInfoRef$IAnchorInfo;
        Map<String, ISurvivalInfoRef$IAnchorInfo> value = this.LJII.getValue();
        if (value == null || (iSurvivalInfoRef$IAnchorInfo = value.get(str)) == null || iSurvivalInfoRef$IAnchorInfo.getAnchorStatus() != ISurvivalInfoRef$AnchorStatus.Out.ordinal()) {
            return false;
        }
        return true;
    }

    public final void LIZJ(C20975616vv c20975616vv, C20975616vv c20975616vv2) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3 = null;
        if (c20975616vv != null) {
            numValueOf = Integer.valueOf(c20975616vv.LIZIZ);
        } else {
            numValueOf = null;
        }
        if (c20975616vv2 != null) {
            numValueOf2 = Integer.valueOf(c20975616vv2.LIZIZ);
        } else {
            numValueOf2 = null;
        }
        if (!Intrinsics.areEqual(numValueOf, numValueOf2)) {
            MutableLiveData<Integer> mutableLiveData = this.LJ;
            if (c20975616vv != null) {
                numValueOf3 = Integer.valueOf(c20975616vv.LIZIZ);
            }
            mutableLiveData.setValue(numValueOf3);
        }
    }

    public final void LIZLLL(C20975616vv c20975616vv, C20975616vv c20975616vv2) {
        Map<String, ISurvivalInfoRef$IAnchorInfo> map;
        ISurvivalInfoRef$IAnchorInfo iSurvivalInfoRef$IAnchorInfo;
        if (c20975616vv2 == null) {
            return;
        }
        for (Map.Entry<String, ISurvivalInfoRef$IAnchorInfo> entry : c20975616vv2.LJ.entrySet()) {
            String key = entry.getKey();
            if (entry.getValue().getAnchorStatus() != ISurvivalInfoRef$AnchorStatus.Default.ordinal()) {
                int i = 0;
                if (c20975616vv == null || (map = c20975616vv.LJ) == null || (iSurvivalInfoRef$IAnchorInfo = map.get(key)) == null || iSurvivalInfoRef$IAnchorInfo.getAnchorStatus() != ISurvivalInfoRef$AnchorStatus.Out.ordinal()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send anchor out event with uid: ");
                    sb.append(key);
                    C21223317um.LIZJ(4, "PkMultiSurvivalBattleContext", StringBuilderCache.release(sb), null);
                    PublishSubject<Pair<String, Integer>> publishSubject = this.LJIIL;
                    Map<String, ISurvivalInfoRef$IAnchorInfo> map2 = c20975616vv2.LJ;
                    if (!map2.isEmpty()) {
                        Iterator<Map.Entry<String, ISurvivalInfoRef$IAnchorInfo>> it = map2.entrySet().iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (it.next().getValue().getAnchorStatus() == ISurvivalInfoRef$AnchorStatus.Out.ordinal()) {
                                i++;
                            }
                        }
                    }
                    publishSubject.onNext(new Pair<>(key, Integer.valueOf(i)));
                }
            }
        }
    }

    public PkMultiSurvivalBattleContext(InterfaceC20901816k1 interfaceC20901816k1, InterfaceC20912116lg pkBaseService, boolean z, MutableLiveData<Long> survivalTimeLeft, MutableLiveData<Integer> survivalStageIndex, InterfaceC1641590siA interfaceC1641590siA) {
        Intrinsics.checkNotNullParameter(pkBaseService, "pkBaseService");
        Intrinsics.checkNotNullParameter(survivalTimeLeft, "survivalTimeLeft");
        Intrinsics.checkNotNullParameter(survivalStageIndex, "survivalStageIndex");
        this.LIZ = interfaceC20901816k1;
        this.LIZIZ = pkBaseService;
        this.LIZJ = z;
        this.LIZLLL = survivalTimeLeft;
        this.LJ = survivalStageIndex;
        this.LJFF = interfaceC1641590siA;
        this.LJI = new MutableLiveData<>();
        this.LJII = new MutableLiveData<>();
        this.LJIIIIZZ = new MutableLiveData<>();
        PublishSubject<Pair<String, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LJIIL = publishSubjectCreate;
        PublishSubject<Integer> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create()");
        this.LJIILIIL = publishSubjectCreate2;
        this.LJIILJJIL = new CompositeDisposable();
        this.LJIJI = new C20975516vu(new AObjectS332S0100000_43(this, 419));
        this.LJIJJ = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 7);
    }
}
