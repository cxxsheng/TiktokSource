package Y;

import X.C501040Je7;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.miniluna.util.JSONUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes5.dex */
public class ACallableS3S0200100_12 implements Callable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS3S0200100_12 aCallableS3S0200100_12) {
        ((Function2) aCallableS3S0200100_12.l0).invoke(((C501040Je7) aCallableS3S0200100_12.l1).LIZ, Long.valueOf(aCallableS3S0200100_12.j2));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS3S0200100_12 aCallableS3S0200100_12) {
        List list = (List) aCallableS3S0200100_12.l0;
        List list2 = (List) aCallableS3S0200100_12.l1;
        long j = aCallableS3S0200100_12.j2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            if (((IPlayable) obj).getFetchedDate() == j) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Lazy lazy = JSONUtil.LIZ;
            arrayList2.add(JSONUtil.LIZJ(next, "DailyMixLocalDataStore#storeLocalData"));
        }
        return Boolean.valueOf(list.addAll(arrayList2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r1 I:Y.ACallableS3S0200100_12) (LINE:67239936) Y.ACallableS3S0200100_12.$t int, block:B:2:0x0000 */
    public ACallableS3S0200100_12(Object obj, List<String> list, List<? extends IPlayable> list2, long j) {
        int i;
        this.$t = i;
        this.l0 = obj;
        this.l1 = list;
        this.j2 = list2;
    }
}
