package X;

import Y.AFunctionS232S0000000_19;
import android.util.Pair;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.0saM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636750saM<K, V> implements InterfaceC2181271AIg<K, V> {
    public final Function<K, Integer> LIZ;
    public final BiFunction<K, V, Boolean> LIZIZ;
    public final Function3<K, V, Long, Boolean> LIZJ;
    public final BiFunction<V, V, V> LIZLLL;
    public final Map<Integer, Pair<V, Long>> LJ;
    public final ConcurrentMap<Integer, AbstractC1633080sUR<V>> LJFF;

    public C1636750saM() {
        BiFunction<K, V, Boolean> biFunction = new BiFunction() { // from class: X.0saN
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return Boolean.FALSE;
            }
        };
        AFunctionS232S0000000_19 aFunctionS232S0000000_19 = new AFunctionS232S0000000_19(6);
        Function3<K, V, Long, Boolean> function3 = new Function3() { // from class: X.0PPG
            public final /* synthetic */ long LIZ = Long.MAX_VALUE;

            @Override // io.reactivex.functions.Function3
            public final Object apply(Object obj, Object obj2, Object obj3) {
                boolean z;
                Long l = (Long) obj3;
                if (System.currentTimeMillis() - l.longValue() <= this.LIZ && System.currentTimeMillis() >= l.longValue()) {
                    z = false;
                } else {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        BiFunction<V, V, V> biFunction2 = new BiFunction() { // from class: X.0saO
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return obj2;
            }
        };
        this.LJ = new ConcurrentHashMap();
        this.LJFF = new ConcurrentHashMap(20, 0.75f, 4);
        this.LIZ = aFunctionS232S0000000_19;
        this.LIZIZ = biFunction;
        this.LIZJ = function3;
        this.LIZLLL = biFunction2;
    }

    @Override // X.InterfaceC2181271AIg
    public final void LIZ(K k) {
        ((ConcurrentHashMap) this.LJ).remove(RxUtil.LIZIZ(this.LIZ, k));
    }

    @Override // X.InterfaceC2181271AIg
    public final V get(K k) {
        Pair pair = (Pair) ((ConcurrentHashMap) this.LJ).get(RxUtil.LIZIZ(this.LIZ, k));
        if (pair != null) {
            try {
                if (!((Boolean) this.LIZJ.apply(k, pair.first, pair.second)).booleanValue()) {
                    return (V) pair.first;
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.rx.RxUtil", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                throw ExceptionHelper.wrapOrThrow(th);
            }
        }
        return null;
    }

    @Override // X.InterfaceC2181271AIg
    public final void put(K k, V v) {
        if (((Boolean) RxUtil.LIZ(this.LIZIZ, k, v)).booleanValue()) {
            return;
        }
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, k)).intValue();
        Pair pair = (Pair) ((ConcurrentHashMap) this.LJ).get(Integer.valueOf(iIntValue));
        if (pair != null) {
            try {
                if (!((Boolean) this.LIZJ.apply(k, pair.first, pair.second)).booleanValue()) {
                    Object obj = ((Pair) ((ConcurrentHashMap) this.LJ).get(Integer.valueOf(iIntValue))).first;
                    if (!v.equals(obj)) {
                        v = (V) RxUtil.LIZ(this.LIZLLL, obj, v);
                        if (v.equals(obj)) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.rx.RxUtil", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                throw ExceptionHelper.wrapOrThrow(th);
            }
        }
        ((ConcurrentHashMap) this.LJ).put(Integer.valueOf(iIntValue), new Pair(v, Long.valueOf(System.currentTimeMillis())));
        if (((ConcurrentHashMap) this.LJFF).containsKey(Integer.valueOf(iIntValue))) {
            ((AbstractC1633080sUR) ((ConcurrentHashMap) this.LJFF).get(Integer.valueOf(iIntValue))).onNext(v);
        }
    }
}
