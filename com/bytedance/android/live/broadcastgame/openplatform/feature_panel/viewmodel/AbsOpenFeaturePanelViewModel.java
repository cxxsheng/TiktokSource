package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel;

import X.C1424200n3X;
import X.C1428370nAG;
import X.C1460360nzr;
import X.C1462500o3J;
import X.C1463030o4A;
import X.C1463150o4M;
import X.C1463170o4O;
import X.C1464070o5q;
import X.C1465310o7q;
import X.C637580Osr;
import X.InterfaceC1463110o4I;
import X.InterfaceC1463120o4J;
import X.InterfaceC1463180o4P;
import X.InterfaceC1463210o4S;
import X.InterfaceC1463240o4V;
import X.InterfaceC1463870o5W;
import X.InterfaceC1464620o6j;
import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.ReloadPanelType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class AbsOpenFeaturePanelViewModel extends ViewModel implements InterfaceC1463870o5W {
    public static final /* synthetic */ int A = 0;
    public final /* synthetic */ C1428370nAG a;
    public volatile boolean b;
    public List<InteractEntranceCell> c;
    public final List<C1462500o3J> d;
    public final NextLiveData<Boolean> e;
    public final NextLiveData<Boolean> f;
    public final NextLiveData<Pair<String, String>> g;
    public final NextLiveData<Boolean> h;
    public final NextLiveData<Boolean> i;
    public final NextLiveData<Boolean> j;
    public final NextLiveData<List<Object>> k;
    public final NextLiveData<C1463150o4M> l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Triple<List<String>, List<List<C1462500o3J>>, Boolean>> f5728m;
    public final NextLiveData<Integer> n;
    public final NextLiveData<Boolean> o;
    public final NextLiveData<Boolean> p;
    public final NextLiveData<Boolean> q;
    public final NextLiveData<Boolean> r;
    public final NextLiveData<List<C1462500o3J>> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5729t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    public abstract InterfaceC1463240o4V Yk1();

    public abstract InterfaceC1464620o6j<InteractEntranceCell, ?> dl1();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        onDestroy();
    }

    public final InterfaceC1463180o4P Zk1() {
        return (InterfaceC1463180o4P) this.y.getValue();
    }

    public final InterfaceC1463210o4S al1() {
        return (InterfaceC1463210o4S) this.x.getValue();
    }

    public final InterfaceC1463120o4J bl1() {
        return (InterfaceC1463120o4J) this.u.getValue();
    }

    public final InterfaceC1463110o4I cl1() {
        return (InterfaceC1463110o4I) this.v.getValue();
    }

    public final void onDestroy() {
        this.i.setValue(Boolean.TRUE);
        bl1().onDestroy();
        cl1().onDestroy();
        Yk1().onDestroy();
        Zk1().clear();
        al1().clear();
        this.a.LIZIZ();
    }

    public AbsOpenFeaturePanelViewModel() {
        C1428370nAG c1428370nAG = new C1428370nAG();
        this.a = c1428370nAG;
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1463170o4O.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 695), 308));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        c1428370nAG.LIZ(disposableSubscribe);
        Disposable disposableSubscribe2 = RxBus.LIZJ().LIZIZ(C1424200n3X.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 696), 308));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        c1428370nAG.LIZ(disposableSubscribe2);
        Disposable disposableSubscribe3 = RxBus.LIZJ().LIZIZ(C1464070o5q.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 697), 308));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
        c1428370nAG.LIZ(disposableSubscribe3);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new NextLiveData<>();
        new NextLiveData();
        new NextLiveData();
        this.f = new NextLiveData<>();
        new NextLiveData();
        this.g = new NextLiveData<>();
        this.h = new NextLiveData<>();
        this.i = new NextLiveData<>();
        this.j = new NextLiveData<>();
        this.k = new NextLiveData<>();
        this.l = new NextLiveData<>();
        this.f5728m = new NextLiveData<>();
        this.n = new NextLiveData<>();
        new NextLiveData();
        new NextLiveData();
        this.o = new NextLiveData<>();
        this.p = new NextLiveData<>();
        this.q = new NextLiveData<>();
        this.r = new NextLiveData<>();
        this.s = new NextLiveData<>();
        new NextLiveData();
        this.f5729t = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(241));
        this.u = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 426));
        this.v = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 428));
        this.w = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 427));
        this.x = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(ReportExperiment.MASK_REPORT));
        this.y = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(239));
        this.z = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(242));
    }

    public final void hl1(List<C1462500o3J> list) {
        this.s.setValue(list);
    }

    public final void el1(boolean z) {
        this.j.setValue(Boolean.valueOf(z));
    }

    public void fl1(C1463150o4M data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if ((!data.LIZ.isEmpty()) || (!data.LIZJ.isEmpty())) {
            this.b = true;
        }
        int i = 0;
        if (data.LIZ.isEmpty() && data.LIZJ.isEmpty()) {
            this.b = false;
            if (!this.b) {
                el1(false);
                this.q.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (data.LIZ.isEmpty() && (!data.LIZJ.isEmpty())) {
            this.o.setValue(Boolean.TRUE);
            this.l.setValue(data);
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : data.LIZ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            List list = (List) obj;
            if (i < data.LIZIZ.size()) {
                arrayList.add(new C1460360nzr(data.LIZIZ.get(i)));
            } else {
                arrayList.add(new C1460360nzr(""));
            }
            if (Intrinsics.areEqual(data.LIZIZ.get(i), "最近使用") && C637580Osr.LIZ()) {
                arrayList.add(new C1463030o4A(list));
            } else if (Intrinsics.areEqual(data.LIZIZ.get(i), "最近使用") && list.size() > 5) {
                arrayList.add(new C1463030o4A(list));
            } else {
                arrayList.addAll(list);
            }
            i = i2;
        }
        this.k.setValue(arrayList);
        if (data.LIZJ.isEmpty()) {
            this.p.setValue(Boolean.TRUE);
        } else {
            this.l.setValue(data);
        }
    }

    public final void onEvent(Object obj) {
        if (obj instanceof C1463170o4O) {
            C1463170o4O c1463170o4O = (C1463170o4O) obj;
            C1465310o7q.LJI(c1463170o4O.toString(), "AbsOpenFeaturePanelViewModel");
            if (c1463170o4O.LIZJ && IsNotNullOrEmptyKt.isNotNullOrEmpty(c1463170o4O.LIZ)) {
                Zk1().LIZJ(c1463170o4O.LIZ);
            }
            if (c1463170o4O.LIZLLL && IsNotNullOrEmptyKt.isNotNullOrEmpty(c1463170o4O.LIZ)) {
                al1().LIZIZ(c1463170o4O.LIZ, isInLive());
            } else {
                al1().LIZ(c1463170o4O.LIZ);
            }
            if (c1463170o4O.LIZIZ == ReloadPanelType.FROM_CAHCE) {
                bl1().LIZJ();
                hl1(this.s.getValue());
            }
            if (c1463170o4O.LIZIZ == ReloadPanelType.FROM_SEVER) {
                bl1().LJIIIZ();
            }
            if (!isInLive() && c1463170o4O.LIZLLL) {
                this.i.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (obj instanceof C1424200n3X) {
            if (((C1424200n3X) obj).LIZ != isInLive()) {
                return;
            }
            this.i.setValue(Boolean.TRUE);
        } else {
            if (!(obj instanceof C1464070o5q) || isInLive()) {
                return;
            }
            this.f.setValue(Boolean.TRUE);
        }
    }

    public void gl1(List<List<C1462500o3J>> groupIconList, List<String> groupNameList, List<List<C1462500o3J>> tabIconList, List<String> tabNameList, boolean z) {
        Intrinsics.checkNotNullParameter(groupIconList, "groupIconList");
        Intrinsics.checkNotNullParameter(groupNameList, "groupNameList");
        Intrinsics.checkNotNullParameter(tabIconList, "tabIconList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        if ((!groupIconList.isEmpty()) || (!tabIconList.isEmpty())) {
            this.b = true;
        }
        ArrayList arrayList = (ArrayList) groupIconList;
        int i = 0;
        if (arrayList.isEmpty() && ((ArrayList) tabIconList).isEmpty()) {
            this.b = false;
            if (!this.b) {
                el1(false);
                this.q.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (arrayList.isEmpty() && (!tabIconList.isEmpty())) {
            this.o.setValue(Boolean.TRUE);
            this.f5728m.setValue(new Triple<>(tabNameList, tabIconList, Boolean.valueOf(z)));
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (List<C1462500o3J> list : groupIconList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            List<C1462500o3J> list2 = list;
            ArrayList arrayList3 = (ArrayList) groupNameList;
            if (i < arrayList3.size()) {
                arrayList2.add(new C1460360nzr((String) arrayList3.get(i)));
            } else {
                arrayList2.add(new C1460360nzr(""));
            }
            if (Intrinsics.areEqual(arrayList3.get(i), "最近使用") && list2.size() > 5) {
                arrayList2.add(new C1463030o4A(list2));
            } else {
                arrayList2.addAll(list2);
            }
            i = i2;
        }
        this.k.setValue(arrayList2);
        if (((ArrayList) tabIconList).isEmpty()) {
            this.p.setValue(Boolean.TRUE);
        } else {
            this.f5728m.setValue(new Triple<>(tabNameList, tabIconList, Boolean.valueOf(z)));
        }
    }
}
