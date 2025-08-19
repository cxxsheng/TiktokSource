package X;

import Y.AConsumerS128S0100000_41;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.ss.android.ugc.aweme.miniluna.share.sync.ShareCountService;
import com.ss.android.ugc.aweme.miniluna.util.state.NotifyStrategy;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2193511AmI<State, Response> {
    public final NotifyStrategy LIZ;
    public final ConcurrentHashMap<String, State> LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC2193621AmT<State>> LIZJ;

    public AbstractC2193511AmI() {
        this(0);
    }

    public abstract Observable<Response> LJIIIZ(List<? extends Pair<? extends InterfaceC411250Fxg, ? extends State>> list);

    public /* synthetic */ AbstractC2193511AmI(int i) {
        this(NotifyStrategy.FAKE);
    }

    public final void LJ(InterfaceC2193621AmT<State> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.remove(listener);
    }

    public AbstractC2193511AmI(NotifyStrategy notifyStrategy) {
        Intrinsics.checkNotNullParameter(notifyStrategy, "notifyStrategy");
        this.LIZ = notifyStrategy;
        this.LIZIZ = new ConcurrentHashMap<>();
        this.LIZJ = new CopyOnWriteArrayList<>();
        new CompositeDisposable();
    }

    public final void LIZ(InterfaceC2193621AmT<State> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZJ.contains(listener)) {
            this.LIZJ.add(listener);
        }
    }

    public final void LIZIZ(List<? extends Pair<? extends InterfaceC411250Fxg, ? extends State>> list) {
        Iterator<InterfaceC2193621AmT<State>> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            InterfaceC2193621AmT<State> next = it.next();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                arrayList.add(TuplesKt.to(((InterfaceC411250Fxg) pair.getFirst()).getId(), pair.getSecond()));
            }
            next.LIZJ(arrayList);
        }
    }

    public List<Pair<InterfaceC411250Fxg, State>> LIZJ(Throwable t2, List<? extends Pair<? extends InterfaceC411250Fxg, ? extends State>> list) {
        Intrinsics.checkNotNullParameter(t2, "t");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public List<Pair<InterfaceC411250Fxg, State>> LIZLLL(Response response, List<? extends Pair<? extends InterfaceC411250Fxg, ? extends State>> states) {
        Intrinsics.checkNotNullParameter(states, "states");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void LJFF(InterfaceC411250Fxg id, State state) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZIZ.put(id.getId(), state);
    }

    public static void LJI(ShareCountService shareCountService, String id, Object obj, boolean z, int i) {
        boolean z2;
        boolean z3 = z;
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = true;
        }
        Intrinsics.checkNotNullParameter(id, "id");
        List<Pair> listListOf = CollectionsKt__CollectionsJVMKt.listOf(TuplesKt.to(id, obj));
        Intrinsics.checkNotNullParameter(listListOf, "<this>");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (Pair pair : listListOf) {
            arrayList.add(TuplesKt.to(new C2190611Ahc((String) pair.getFirst()), pair.getSecond()));
        }
        shareCountService.LJII(null, arrayList, null, z2, z3);
    }

    public final void LJII(List<? extends Pair<? extends InterfaceC411250Fxg, ? extends State>> list, List<? extends Pair<? extends InterfaceC411250Fxg, ? extends State>> newStates, InterfaceC2193731Ame interfaceC2193731Ame, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(newStates, "newStates");
        if (!z) {
            for (Pair<? extends InterfaceC411250Fxg, ? extends State> pair : newStates) {
                if (z2 || !this.LIZIZ.containsKey(pair.getFirst().getId())) {
                    this.LIZIZ.put(pair.getFirst().getId(), pair.getSecond());
                }
                if (interfaceC2193731Ame != null) {
                    interfaceC2193731Ame.onSuccess();
                }
            }
            return;
        }
        NotifyStrategy notifyStrategy = this.LIZ;
        if (notifyStrategy == NotifyStrategy.FAKE) {
            for (Pair<? extends InterfaceC411250Fxg, ? extends State> pair2 : newStates) {
                LJFF(pair2.getFirst(), pair2.getSecond());
            }
            LIZIZ(newStates);
            RxExtKt.io2main(LJIIIZ(newStates)).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS930S0100000_46(interfaceC2193731Ame, 556), 43), new AConsumerS128S0100000_41((Function1) new ALambdaS268S0300000_46(interfaceC2193731Ame, (InterfaceC2193731Ame) list, (List<? extends Pair<? extends InterfaceC411250Fxg, Object>>) this, (AbstractC2193511AmI<Object, Object>) 25), 43));
            return;
        }
        if (notifyStrategy == NotifyStrategy.STRICT) {
            LJIIIZ(newStates).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS268S0300000_46((List) newStates, (List<? extends Pair<? extends InterfaceC411250Fxg, Object>>) this, (AbstractC2193511AmI<Object, Object>) interfaceC2193731Ame, (InterfaceC2193731Ame) 26), 43), new AConsumerS128S0100000_41((Function1) new ALambdaS268S0300000_46(interfaceC2193731Ame, (InterfaceC2193731Ame) list, (List<? extends Pair<? extends InterfaceC411250Fxg, Object>>) this, (AbstractC2193511AmI<Object, Object>) 27), 43));
        }
    }
}
