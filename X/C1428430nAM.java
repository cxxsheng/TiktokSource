package X;

import Y.AActionS591S0100000_30;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428430nAM {
    public static final C1428430nAM LIZ = new C1428430nAM();
    public static final Map<String, IDataProvider<?>> LIZIZ = new ConcurrentHashMap();
    public static final Map<Character, Integer> LIZJ = new ConcurrentHashMap();

    public static IDataProvider LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (IDataProvider) ((ConcurrentHashMap) LIZIZ).get(key);
    }

    public final synchronized <T> Observable<Unit> LIZJ(InterfaceC1428420nAL<T> state) {
        Observable<T> observableDoOnDispose;
        Intrinsics.checkNotNullParameter(state, "state");
        observableDoOnDispose = Observable.empty().doOnSubscribe(new AConsumerS117S0100000_30(state, 9)).doOnDispose(new AActionS591S0100000_30(state, 0));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "state: IDataObservablePr…ster(state)\n            }");
        return observableDoOnDispose;
    }

    public static void LIZIZ(IDataProvider state) {
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register data provider, key:");
        sb.append(state.key());
        sb.append(", split: ");
        sb.append(state.LJI());
        sb.append(", hasExist: ");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        sb.append(concurrentHashMap.containsKey(state.key()));
        C1484260ocP.LIZLLL("DataShareRegisterCenter", StringBuilderCache.release(sb), false);
        concurrentHashMap.put(state.key(), state);
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) LIZJ;
        Integer num = (Integer) concurrentHashMap2.get(Character.valueOf(state.LJI()));
        if (num != null) {
            concurrentHashMap2.put(Character.valueOf(state.LJI()), Integer.valueOf(num.intValue() + 1));
        } else {
            concurrentHashMap2.put(Character.valueOf(state.LJI()), 1);
        }
    }

    public final synchronized void LIZLLL(InterfaceC1428420nAL state) {
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregister data provider, key:");
        sb.append(state.key());
        sb.append(", split: ");
        sb.append(state.LJI());
        sb.append(", hashcode: ");
        sb.append(state.hashCode());
        sb.append(", hasExist: ");
        Map<String, IDataProvider<?>> map = LIZIZ;
        sb.append(((ConcurrentHashMap) map).containsKey(state.key()));
        C1484260ocP.LIZLLL("DataShareRegisterCenter", StringBuilderCache.release(sb), false);
        if (Intrinsics.areEqual(((ConcurrentHashMap) map).get(state.key()), state)) {
            ((ConcurrentHashMap) map).remove(state.key());
        }
        Map<Character, Integer> map2 = LIZJ;
        Integer num = (Integer) ((ConcurrentHashMap) map2).get(Character.valueOf(state.LJI()));
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue > 1) {
                ((ConcurrentHashMap) map2).put(Character.valueOf(state.LJI()), Integer.valueOf(iIntValue - 1));
            } else {
                ((ConcurrentHashMap) map2).remove(Character.valueOf(state.LJI()));
            }
        }
    }
}
