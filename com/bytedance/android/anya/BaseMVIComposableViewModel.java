package com.bytedance.android.anya;

import X.AbstractC21113017cz;
import X.AbstractC21113417d3;
import X.AbstractC21113517d4;
import X.C1651970syu;
import X.C1996007l5;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21112417ct;
import X.C21113617d5;
import X.C21113917d8;
import X.C21117517di;
import X.C21118917dw;
import X.InterfaceC1642620sjp;
import X.InterfaceC21107017c1;
import X.InterfaceC289520BGh;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.GiftPanelViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes39.dex */
public abstract class BaseMVIComposableViewModel<STATE extends MVIState<STATE>, ACTION extends InterfaceC289520BGh> extends BaseMVIViewModel<STATE, ACTION> {
    public final C21108617cH<STATE, ACTION> q;
    public final Function1<ACTION, Unit> r;
    public final Function2<C21102717bK<STATE>, ACTION, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function2<InterfaceC1642620sjp, ACTION, Unit> f5283t;
    public final Function2<InterfaceC1642620sjp, ACTION, Unit> u;

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public boolean LJJIIZ(ACTION action) {
        return false;
    }

    public boolean LJJIJIL() {
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public void LJJ() {
        super.LJJ();
        if (this instanceof GiftPanelViewModel) {
            C21118917dw c21118917dwLJIIIZ = LJIIIZ();
            if (c21118917dwLJIIIZ.i) {
                c21118917dwLJIIIZ.LJIIJ(null, true);
                c21118917dwLJIIIZ.i = false;
            }
        }
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Sequence<Map.Entry<C21117517di<?, ?>, AbstractC21113017cz<?>>> LJJIJIIJIL() {
        return SequencesKt___SequencesKt.plus(MapsKt___MapsKt.asSequence((Map) this.p.getValue()), SequencesKt___SequencesKt.flatMap(CollectionsKt___CollectionsKt.asSequence(this.q.LIZ), AFLambdaS402S0000000_43.get$arr$(1)));
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel, X.AbstractC1651150sxa
    public final void LIZJ() {
        super.LIZJ();
        this.f5284m.dispose();
        if (C21112417ct.LIZLLL) {
            Iterator it = this.q.LIZ().iterator();
            while (it.hasNext()) {
                Object obj = ((C21108717cI) it.next()).LIZ;
                if (obj != null) {
                    BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) obj;
                    if ((baseMVIViewModel instanceof AbstractC21113517d4) && baseMVIViewModel != null) {
                        baseMVIViewModel.dispose();
                    }
                    if ((baseMVIViewModel instanceof AbstractC21113417d3) && baseMVIViewModel != null) {
                        baseMVIViewModel.dispose();
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIViewModel<*, *>");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJIJJ() {
        BaseMVIViewModel baseMVIViewModel;
        super.LJIJJ();
        if (this instanceof GiftPanelViewModel) {
            LJIIIZ().i = LJJIJIL();
        }
        Iterator it = this.q.LIZ().iterator();
        while (it.hasNext()) {
            C21108717cI c21108717cI = (C21108717cI) it.next();
            Object obj = c21108717cI.LIZ;
            if (obj != null) {
                BaseMVIViewModel baseMVIViewModel2 = (BaseMVIViewModel) obj;
                BaseMVIViewModel baseMVIViewModel3 = null;
                if (!(baseMVIViewModel2 instanceof AbstractC21113517d4)) {
                    baseMVIViewModel = null;
                } else {
                    baseMVIViewModel = baseMVIViewModel2;
                }
                AbstractC21113517d4 abstractC21113517d4 = (AbstractC21113517d4) baseMVIViewModel;
                if (abstractC21113517d4 != null) {
                    C21118917dw c21118917dwLJIIIZ = LJIIIZ();
                    C21113917d8 c21113917d8LJIILIIL = LJIILIIL();
                    BaseMVIComposableViewModel$initializeInternal$1$1 baseMVIComposableViewModel$initializeInternal$1$1 = new BaseMVIComposableViewModel$initializeInternal$1$1(this);
                    abstractC21113517d4.q = c21118917dwLJIIIZ;
                    abstractC21113517d4.r = c21113917d8LJIILIIL;
                    abstractC21113517d4.s = baseMVIComposableViewModel$initializeInternal$1$1;
                    abstractC21113517d4.f4431t = true;
                }
                if (baseMVIViewModel2 instanceof AbstractC21113417d3) {
                    baseMVIViewModel3 = baseMVIViewModel2;
                }
                AbstractC21113417d3 abstractC21113417d3 = (AbstractC21113417d3) baseMVIViewModel3;
                if (abstractC21113417d3 != null) {
                    C21118917dw c21118917dwLJIIIZ2 = LJIIIZ();
                    C21113917d8 c21113917d8LJIILIIL2 = LJIILIIL();
                    BaseMVIComposableViewModel$initializeInternal$1$2 baseMVIComposableViewModel$initializeInternal$1$2 = new BaseMVIComposableViewModel$initializeInternal$1$2(this);
                    abstractC21113417d3.v = c21118917dwLJIIIZ2;
                    abstractC21113417d3.w = c21113917d8LJIILIIL2;
                    abstractC21113417d3.x = baseMVIComposableViewModel$initializeInternal$1$2;
                    abstractC21113417d3.y = true;
                }
                Object objInvoke = c21108717cI.LIZIZ.invoke(this.l, LJIIJ());
                if (objInvoke != null) {
                    ((SubStatePropertyImpl) objInvoke).LIZLLL(baseMVIViewModel2.LJIIJ());
                    Disposable disposableLIZ = baseMVIViewModel2.k.LIZ(new ALambdaS927S0100000_43(this, 9));
                    CompositeDisposable compositeDisposable = this.f5284m;
                    TransmitHandler transmitHandler = C1996007l5.LIZ;
                    compositeDisposable.add(disposableLIZ);
                    C21102717bK<STATE> c21102717bK = baseMVIViewModel2.i;
                    C21102717bK c21102717bK2 = this.i;
                    c21102717bK.LJFF = c21102717bK2;
                    c21102717bK2.LIZ.add(c21102717bK);
                    baseMVIViewModel2.LJIJI();
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.internal.SubStatePropertyImpl<STATE, *>");
                }
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.BaseMVIViewModel<*, *>");
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = this.q.LIZ().iterator();
        while (it2.hasNext()) {
            C21108717cI c21108717cI2 = (C21108717cI) it2.next();
            Object obj2 = c21108717cI2.LIZ;
            Object objInvoke2 = c21108717cI2.LIZIZ.invoke(this.l, LJIIJ());
            Object arrayList2 = linkedHashMap.get(objInvoke2);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(objInvoke2, arrayList2);
            }
            List list = (List) arrayList2;
            list.add(obj2);
            if (list.size() > 1) {
                arrayList.add(objInvoke2);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return;
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, new ALambdaS927S0100000_43(linkedHashMap, 7), 30, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("There are multiple viewModels binding to same subState: ");
        sb.append(strJoinToString$default);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public BaseMVIComposableViewModel(Collection<? extends InterfaceC21107017c1<STATE, ?, ?>> collection) {
        LJIIJ();
        C21108617cH<STATE, ACTION> c21108617cH = new C21108617cH<>();
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC21107017c1 interfaceC21107017c1 = (InterfaceC21107017c1) it.next();
            if (interfaceC21107017c1 != null) {
                interfaceC21107017c1.LIZ(c21108617cH);
            } else {
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.MVIViewModelChildNode<STATE, *, ACTION>");
            }
        }
        this.q = c21108617cH;
        this.r = new ALambdaS927S0100000_43(this, 8);
        this.s = new ALambdaS980S0100000_43((BaseMVIComposableViewModel) this, 1);
        this.f5283t = new ALambdaS980S0100000_43((BaseMVIComposableViewModel) this, 2);
        this.u = new ALambdaS980S0100000_43((BaseMVIComposableViewModel) this, 0);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJIJ(C21113617d5 c21113617d5, InterfaceC289520BGh interfaceC289520BGh) {
        if (LJJIIZ(interfaceC289520BGh)) {
            LJIILLIIL(interfaceC289520BGh, c21113617d5.LIZ);
            return;
        }
        Function2<InterfaceC1642620sjp, ACTION, Unit> function2 = this.f5283t;
        Function2<InterfaceC1642620sjp, ACTION, Unit> function22 = this.u;
        function2.invoke(c21113617d5, interfaceC289520BGh);
        function22.invoke(c21113617d5, interfaceC289520BGh);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    @Deprecated(message = "consider using data layer.", replaceWith = @ReplaceWith(expression = "PickDataPropertyContext<STATE>.reduce(state: STATE)", imports = {}))
    public final void LJJII(C1651970syu<STATE> c1651970syu, STATE state, ACTION action) {
        LJJIJLIJ(c1651970syu, state, action, this.r);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh interfaceC289520BGh) {
        "won't go in here".toString();
        throw new IllegalStateException("won't go in here");
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIFFI(C21102717bK<STATE> c21102717bK, ACTION action, C21108117cC c21108117cC) {
        c21102717bK.LJ = c21108117cC;
        c21102717bK.LIZIZ = false;
        ((LinkedHashMap) c21102717bK.LIZJ).clear();
        try {
            LJJIJL(c21102717bK, LJIIJ(), action, this.s);
        } finally {
            c21102717bK.LIZLLL.putAll(c21102717bK.LIZJ);
        }
    }

    public void LJJIJL(C21102717bK<STATE> c21102717bK, STATE state, ACTION action, Function2<? super C21102717bK<STATE>, ? super ACTION, Unit> function2) {
        function2.invoke(c21102717bK, action);
    }

    public void LJJIJLIJ(C1651970syu<STATE> c1651970syu, STATE state, ACTION action, Function1<? super ACTION, Unit> function1) {
        function1.invoke(action);
    }
}
