package com.bytedance.android.live.profit.redpacket;

import X.AbstractC1443570nYm;
import X.C07VH;
import X.C1443580nYn;
import X.C1616840s4F;
import X.C17SA;
import X.C17SD;
import X.C17SE;
import X.C17SF;
import X.C17SY;
import X.C21075417Sr;
import Y.ACallableS430S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS511S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.redpacket.RedPacketState;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RedPacketViewModel implements C07VH {
    public final RedPacketRepository a;
    public final CompositeDisposable b;
    public final CompositeDisposable c;
    public final PropertyOwner<C17SA> d;
    public final PropertyOwner e;
    public final PropertyOwner<Integer> f;
    public final PropertyOwner g;
    public final PropertyOwner<Unit> h;
    public final PropertyOwner i;
    public final PropertyOwner<AbstractC1443570nYm<C17SY>> j;
    public final PropertyOwner k;

    @Override // X.C07VH
    public final void onStop() {
        this.b.dispose();
    }

    public final int LIZ() {
        Iterable iterable = (Iterable) this.a.h.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((RedPacket) it.next()).getState().getInfo());
        }
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (it2.hasNext()) {
            i += ((C17SY) it2.next()).LJIIIZ;
        }
        return i;
    }

    @Override // X.C07VH
    public final void onStart() {
        C1616840s4F c1616840s4F = this.a.h;
        Intrinsics.checkNotNullParameter(c1616840s4F, "<this>");
        Observable observableDefer = Observable.defer(new ACallableS430S0100000_43(new AObjectS511S0100000_32(c1616840s4F, 0), 1));
        Intrinsics.checkNotNullExpressionValue(observableDefer, "defer(supplier)");
        RxUtilKt.LIZIZ(observableDefer.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 228), 132)), this.b);
        RxUtilKt.LIZIZ(this.a.j.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 229), 132)), this.b);
    }

    public RedPacketViewModel(RedPacketRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.b = compositeDisposable;
        CompositeDisposable compositeDisposable2 = new CompositeDisposable();
        RxUtilKt.LIZIZ(compositeDisposable2, compositeDisposable);
        this.c = compositeDisposable2;
        PropertyOwner<C17SA> propertyOwner = new PropertyOwner<>(C17SE.LIZ);
        this.d = propertyOwner;
        this.e = propertyOwner;
        PropertyOwner<Integer> propertyOwner2 = new PropertyOwner<>(0);
        this.f = propertyOwner2;
        this.g = propertyOwner2;
        PropertyOwner<Unit> propertyOwner3 = new PropertyOwner<>(Unit.INSTANCE);
        this.h = propertyOwner3;
        this.i = propertyOwner3;
        PropertyOwner<AbstractC1443570nYm<C17SY>> propertyOwner4 = new PropertyOwner<>(C1443580nYn.LIZ);
        this.j = propertyOwner4;
        this.k = propertyOwner4;
    }

    public final void LIZIZ(boolean z) {
        RedPacketState state;
        Object next;
        C17SF c17sfLIZ;
        C17SD c17sd;
        C17SF c17sfLIZ2;
        C17SD c17sd2;
        Iterator it = ((List) this.a.h.d).iterator();
        while (true) {
            state = null;
            if (it.hasNext()) {
                next = it.next();
                if (!C21075417Sr.LIZ(((C17SF) next).getState())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C17SF c17sf = (C17SF) next;
        Object obj = this.d.c;
        if ((obj instanceof C17SD) && (c17sd2 = (C17SD) obj) != null) {
            c17sfLIZ = c17sd2.LIZ();
        } else {
            c17sfLIZ = null;
        }
        if (Intrinsics.areEqual(c17sf, c17sfLIZ)) {
            return;
        }
        Object obj2 = this.d.c;
        if ((obj2 instanceof C17SD) && (c17sd = (C17SD) obj2) != null && (c17sfLIZ2 = c17sd.LIZ()) != null) {
            state = c17sfLIZ2.getState();
        }
        if ((state instanceof RedPacketState.Empty) && z) {
            return;
        }
        this.c.clear();
        if (c17sf == null) {
            this.d.LIZJ(C17SE.LIZ);
        } else {
            RxUtilKt.LIZIZ(c17sf.LIZ().map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(67), 32)).startWith((Observable<R>) c17sf.getState()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, c17sf, 44), 132)), this.c);
        }
    }
}
