package X;

import Y.AConsumerS272S0200000_6;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0AjH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274920AjH {
    public static void LIZ(C271670Ae2 c271670Ae2, final C1161304Zk c1161304Zk, final long j) {
        AbstractC272200Aet abstractC272200Aet;
        if (c271670Ae2 != null && (abstractC272200Aet = c271670Ae2.LIZJ) != null && abstractC272200Aet.LJJIIJ() != null) {
            final AtomicInteger atomicInteger = new AtomicInteger(-1);
            ArrayList arrayList = new ArrayList(c271670Ae2.LIZJ.LJJIIJ());
            Observable.fromIterable(arrayList).filter(new Predicate() { // from class: X.0AjG
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    AtomicInteger atomicInteger2 = atomicInteger;
                    long j2 = j;
                    C1161304Zk c1161304Zk2 = c1161304Zk;
                    atomicInteger2.getAndIncrement();
                    if (((Room) obj).getId() == j2 && atomicInteger2.get() > c1161304Zk2.LJIILL) {
                        return true;
                    }
                    return false;
                }
            }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS272S0200000_6(c271670Ae2, arrayList, 17), new C694602gf());
        }
    }
}
