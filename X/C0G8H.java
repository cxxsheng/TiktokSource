package X;

import X.C0G8I;
import com.ss.android.ugc.aweme.miniluna.util.state.NotifyStrategy;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G8H, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C0G8H<T extends C0G8I> extends AbstractC2193511AmI<T, List<? extends InterfaceC411250Fxg>> {
    public abstract Observable<List<InterfaceC411250Fxg>> LJIIJ(List<? extends InterfaceC411250Fxg> list);

    public abstract Observable<List<InterfaceC411250Fxg>> LJIIJJI(List<? extends InterfaceC411250Fxg> list);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0G8H(NotifyStrategy notifyStrategy) {
        super(notifyStrategy);
        Intrinsics.checkNotNullParameter(notifyStrategy, "notifyStrategy");
    }

    @Override // X.AbstractC2193511AmI
    public final Observable<List<? extends InterfaceC411250Fxg>> LJIIIZ(List<? extends Pair<? extends InterfaceC411250Fxg, ? extends T>> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        ArrayList arrayList = new ArrayList();
        for (Pair<? extends InterfaceC411250Fxg, ? extends T> pair : states) {
            if (pair.getSecond().getState()) {
                arrayList.add(pair);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Pair) it.next()).getFirst());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Pair<? extends InterfaceC411250Fxg, ? extends T> pair2 : states) {
            if (!pair2.getSecond().getState()) {
                arrayList3.add(pair2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList4.add(((Pair) it2.next()).getFirst());
        }
        if ((!arrayList2.isEmpty()) && (!arrayList4.isEmpty())) {
            Observable<List<? extends InterfaceC411250Fxg>> observableZip = Observable.zip(LJIIJ(arrayList2).onErrorReturnItem(CollectionsKt__CollectionsKt.emptyList()), LJIIJJI(arrayList4).onErrorReturnItem(CollectionsKt__CollectionsKt.emptyList()), new BiFunction() { // from class: X.0LAf
                @Override // io.reactivex.functions.BiFunction
                public final Object apply(Object obj, Object obj2) {
                    List it1 = (List) obj;
                    List it22 = (List) obj2;
                    Intrinsics.checkNotNullParameter(it1, "it1");
                    Intrinsics.checkNotNullParameter(it22, "it2");
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.addAll(it1);
                    arrayList5.addAll(it22);
                    return arrayList5;
                }
            });
            Intrinsics.checkNotNull(observableZip);
            return observableZip;
        }
        if (!arrayList2.isEmpty()) {
            return LJIIJ(arrayList2);
        }
        if (!arrayList4.isEmpty()) {
            return LJIIJJI(arrayList4);
        }
        Observable<List<? extends InterfaceC411250Fxg>> observableJust = Observable.just(CollectionsKt__CollectionsKt.emptyList());
        Intrinsics.checkNotNull(observableJust);
        return observableJust;
    }
}
