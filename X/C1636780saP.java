package X;

import Y.AFunctionS232S0000000_19;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function4;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: X.0saP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1636780saP<K, V> implements InterfaceC2181301AIj<K, V> {
    public final Function<K, Integer> LIZ;
    public final BiFunction<K, List<V>, List<V>> LIZIZ;
    public final Function4<K, List<V>, Integer, List<V>, List<V>> LIZJ;
    public final Map<Integer, List<V>> LIZLLL;
    public final ConcurrentMap<Integer, PublishSubject<C1636790saQ>> LJ;
    public final PublishSubject<Pair<K, C1636790saQ>> LJFF;

    @Override // X.InterfaceC2181301AIj
    public final void clear() {
        ((ConcurrentHashMap) this.LIZLLL).clear();
    }

    public C1636780saP() {
        this(new AFunctionS232S0000000_19(7), new Function4() { // from class: X.0saS
            @Override // io.reactivex.functions.Function4
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                return obj4;
            }
        }, new BiFunction() { // from class: X.0saT
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return obj2;
            }
        });
    }

    @Override // X.InterfaceC2181301AIj
    public final void LIZLLL(K k) {
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, k)).intValue();
        if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue))) {
            ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue), new ArrayList());
        }
        ((List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue))).clear();
    }

    @Override // X.InterfaceC2181301AIj
    public final int LJFF(K k) {
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, k)).intValue();
        if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue))) {
            ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue), new ArrayList());
        }
        return ((List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue))).size();
    }

    @Override // X.InterfaceC2181301AIj
    public final List<V> get(K k) {
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, k)).intValue();
        if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue))) {
            ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue), new ArrayList());
        }
        return (List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue));
    }

    @Override // X.InterfaceC2181301AIj
    public final int LIZ(Object obj, FeedItem feedItem) {
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, obj)).intValue();
        if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue))) {
            ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue), new ArrayList());
        }
        return ((List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue))).indexOf(feedItem);
    }

    @Override // X.InterfaceC2181301AIj
    public final Object LIZIZ(FeedDataKey feedDataKey, InterfaceC1636800saR interfaceC1636800saR) {
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, feedDataKey)).intValue();
        if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue))) {
            ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue), new ArrayList());
        }
        for (Object obj : (List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue))) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ca.mem30", "fin", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (interfaceC1636800saR.test(obj)) {
                return obj;
            }
        }
        return null;
    }

    @Override // X.InterfaceC2181301AIj
    public final V LJ(K k, int i) {
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, k)).intValue();
        if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue))) {
            ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue), new ArrayList());
        }
        List list = (List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue));
        if (i >= 0 && i <= list.size()) {
            return (V) list.get(i);
        }
        return null;
    }

    @Override // X.InterfaceC2181301AIj
    public final void LJI(K k, V v) {
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, k)).intValue();
        if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue))) {
            ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue), new ArrayList());
        }
        List list = (List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue));
        list.indexOf(v);
        if (!list.remove(v)) {
            return;
        }
        C1636790saQ c1636790saQ = new C1636790saQ(Collections.singletonList(v));
        if (((ConcurrentHashMap) this.LJ).containsKey(Integer.valueOf(iIntValue))) {
            ((PublishSubject) ((ConcurrentHashMap) this.LJ).get(Integer.valueOf(iIntValue))).onNext(c1636790saQ);
        }
        this.LJFF.onNext(Pair.create(k, c1636790saQ));
    }

    @Override // X.InterfaceC2181301AIj
    public final List<V> LIZJ(K k, List<V> list) {
        int iIntValue = ((Integer) RxUtil.LIZIZ(this.LIZ, k)).intValue();
        if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue))) {
            ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue), new ArrayList());
        }
        int size = ((List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue))).size();
        synchronized (this) {
            int iIntValue2 = ((Integer) RxUtil.LIZIZ(this.LIZ, k)).intValue();
            if (!((ConcurrentHashMap) this.LIZLLL).containsKey(Integer.valueOf(iIntValue2))) {
                ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue2), new ArrayList());
            }
            List<V> list2 = (List) RxUtil.LIZ(this.LIZIZ, k, list);
            List<V> list3 = (List) ((ConcurrentHashMap) this.LIZLLL).get(Integer.valueOf(iIntValue2));
            try {
                List<V> listApply = this.LIZJ.apply(k, list3, Integer.valueOf(size), list2);
                if (Lists.isEmpty(listApply)) {
                    return listApply;
                }
                list3.addAll(Math.min(size, list3.size()), listApply);
                ((ConcurrentHashMap) this.LIZLLL).put(Integer.valueOf(iIntValue2), list3);
                C1636790saQ c1636790saQ = new C1636790saQ(listApply);
                if (((ConcurrentHashMap) this.LJ).containsKey(Integer.valueOf(iIntValue2))) {
                    ((PublishSubject) ((ConcurrentHashMap) this.LJ).get(Integer.valueOf(iIntValue2))).onNext(c1636790saQ);
                }
                this.LJFF.onNext(Pair.create(k, c1636790saQ));
                return listApply;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.rx.RxUtil", "app1", "java/lang/Throwable", ProfileManager.VERSION);
                throw ExceptionHelper.wrapOrThrow(th);
            }
        }
    }

    public C1636780saP(Function<K, Integer> function, Function4<K, List<V>, Integer, List<V>, List<V>> function4, BiFunction<K, List<V>, List<V>> biFunction) {
        this.LIZLLL = new ConcurrentHashMap();
        this.LJ = new ConcurrentHashMap(20, 0.75f, 4);
        this.LJFF = PublishSubject.create();
        this.LIZ = function;
        this.LIZJ = function4;
        this.LIZIZ = biFunction;
    }
}
