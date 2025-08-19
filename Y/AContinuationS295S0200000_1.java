package Y;

import X.C719950S5u;
import android.app.Activity;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.commercialize.service.RifleAdPreloadServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.preload.FeedAdComponentServicePreloadProvider;
import com.ss.android.ugc.aweme.experiment.RifleServicePreloadTypeAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class AContinuationS295S0200000_1 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS295S0200000_1 aContinuationS295S0200000_1, Task task) {
        List list = (List) task.getResult();
        Intrinsics.checkNotNull(list);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((C719950S5u) it.next()).toString());
        }
        ((Function1) aContinuationS295S0200000_1.l0).invoke(list);
        ((Function0) aContinuationS295S0200000_1.l1).invoke();
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS295S0200000_1 aContinuationS295S0200000_1, Task task) {
        Lazy lazy = RifleServicePreloadTypeAB.LIZ;
        if (((Number) lazy.getValue()).intValue() == 2) {
            ((FeedAdComponentServicePreloadProvider) aContinuationS295S0200000_1.l0).LIZ.set(true);
            RifleAdPreloadServiceImpl.LJ().LIZJ((Activity) aContinuationS295S0200000_1.l1);
        } else if (((Number) lazy.getValue()).intValue() == 1) {
            ((FeedAdComponentServicePreloadProvider) aContinuationS295S0200000_1.l0).LIZ.set(true);
            RifleAdPreloadServiceImpl.LJ().LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public AContinuationS295S0200000_1(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
