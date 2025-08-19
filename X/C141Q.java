package X;

import Y.AConsumerS127S0100000_40;
import Y.AFunctionS472S0100000_40;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS117S0400000_40;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.141Q, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C141Q {
    public static final C141U LIZLLL = new Object() { // from class: X.141U
    };
    public static final String LJ = "LiveSkyLight";
    public final C141H LIZ;
    public final C141S LIZIZ;
    public C141I LIZJ;

    public C141Q(AnonymousClass1417 view, AnonymousClass1412 elementConfig) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(elementConfig, "elementConfig");
        this.LIZ = view;
        this.LIZIZ = elementConfig;
    }

    public final void LIZ(C141A params, Function1<? super Boolean, Unit> callBack) {
        C141I c141i;
        Pair pair;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C141J.LIZ.getClass();
        if (C141J.LIZ() && (c141i = this.LIZJ) != null && !c141i.LJ && c141i != null) {
            c141i.LJ = true;
            C141S bizConfig = c141i.LIZIZ;
            Intrinsics.checkNotNullParameter(bizConfig, "bizConfig");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(bizConfig.LIZ());
            int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends C141R<Object>>) arrayList, bizConfig.LIZLLL());
            if (iIndexOf == arrayList.size() - 1) {
                pair = new Pair(Boolean.FALSE, new ArrayList());
            } else {
                List listSlice = CollectionsKt___CollectionsKt.slice((List) arrayList, RangesKt___RangesKt.until(iIndexOf + 1, arrayList.size()));
                if (listSlice.isEmpty()) {
                    pair = new Pair(Boolean.FALSE, listSlice);
                } else {
                    pair = new Pair(Boolean.TRUE, listSlice);
                }
            }
            boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
            List list = (List) pair.getSecond();
            c141i.LIZIZ.LJFF(null);
            if (!zBooleanValue) {
                C141G.LIZ("no more biz to fetch");
                callBack.invoke(Boolean.TRUE);
                c141i.LJ = false;
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Observable<C141T> observableLJIIJJI = ((C141R) it.next()).LJIIJJI(params);
                if (observableLJIIJJI != null) {
                    arrayList2.add(observableLJIIJJI);
                }
            }
            if (arrayList2.isEmpty()) {
                c141i.LJ = false;
                callBack.invoke(Boolean.TRUE);
            } else {
                c141i.LIZLLL.add(Observable.zip(arrayList2, new AFunctionS472S0100000_40((Function1) new ALambdaS263S0300000_40(c141i, (C141I) list, (List<? extends C141R<Object>>) params, (C141A) 8), 9)).timeout(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40(c141i, (C141I) callBack, (Function1<? super Boolean, Unit>) 18), 42), new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40(c141i, (C141I) callBack, (Function1<? super Boolean, Unit>) 19), 42)));
            }
        }
    }

    public final void LIZIZ(C141A params, Function1<? super C141T, Unit> onSuccess, Function0<Unit> onFailed) {
        Observable<C141T> observableLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        C141J.LIZ.getClass();
        if (C141J.LIZ()) {
            C141I c141i = this.LIZJ;
            if (c141i == null || !c141i.LJ) {
                C141G.LIZ("presenter load more start!");
                C141I c141i2 = this.LIZJ;
                if (c141i2 != null) {
                    C141G.LIZ("fetcher start load more");
                    c141i2.LJ = true;
                    C141R<Object> c141rLIZLLL = c141i2.LIZIZ.LIZLLL();
                    if (c141rLIZLLL != null && (observableLIZ = c141rLIZLLL.LIZ(params)) != null) {
                        c141i2.LIZLLL.add(observableLIZ.timeout(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS117S0400000_40(c141i2, (C141I) c141rLIZLLL, (C141R<Object>) params, (C141A) onSuccess, (Function1<? super C141T, Unit>) 0), 42), new AConsumerS127S0100000_40((Function1) new ALambdaS513S0200000_40(c141i2, (C141I) onFailed, (Function0<Unit>) 20), 42)));
                    }
                }
            }
        }
    }
}
