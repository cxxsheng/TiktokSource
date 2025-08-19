package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS117S0000000_23;
import Y.AObjectS332S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21180217np implements InterfaceC21180817nv {
    public static WeakReference<Pair<C21190417pT, Observable<C17O8>>> LIZ = new WeakReference<>(null);

    public abstract Long LJ(C17O8 c17o8);

    @Override // X.InterfaceC21180817nv
    public final Long LIZJ() {
        return LJ((C17O8) C21171317mO.LIZJ.LIZIZ);
    }

    @Override // X.InterfaceC21180817nv
    public final Observable LIZLLL() {
        Observable map = C21180417nr.LIZ(C21171317mO.LIZJ, true).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 243), 80));
        final AObjectS117S0000000_23 aObjectS117S0000000_23 = new AObjectS117S0000000_23(5);
        Observable observableDistinctUntilChanged = map.filter(new Predicate() { // from class: X.0cYt
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object p0) {
                Function1 function1 = aObjectS117S0000000_23;
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Boolean) function1.invoke(p0)).booleanValue();
            }
        }).distinctUntilChanged();
        Intrinsics.checkNotNullExpressionValue(observableDistinctUntilChanged, "distinctUntilChanged(...)");
        return observableDistinctUntilChanged;
    }

    @Override // X.InterfaceC21180817nv
    public final Observable<Long> LIZ(C21190417pT request) {
        Observable<C17O8> observableLIZIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        Pair<C21190417pT, Observable<C17O8>> pair = LIZ.get();
        if (pair != null && pair.getFirst() == request) {
            observableLIZIZ = pair.getSecond();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateExchangeInfo, reason = ");
            sb.append(request.LIZ);
            C21223317um.LIZLLL("Incentive/UserIncomeProvider", StringBuilderCache.release(sb));
            observableLIZIZ = C21171317mO.LIZ.LIZIZ();
            LIZ = new WeakReference<>(TuplesKt.to(request, observableLIZIZ));
        }
        Observable<R> map = observableLIZIZ.map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 244), 81));
        final AObjectS117S0000000_23 aObjectS117S0000000_23 = new AObjectS117S0000000_23(6);
        Observable<Long> observableFilter = map.filter(new Predicate() { // from class: X.0cYu
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object p0) {
                Function1 function1 = aObjectS117S0000000_23;
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Boolean) function1.invoke(p0)).booleanValue();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        return observableFilter;
    }
}
