package Y;

import X.C1723450uqC;
import X.C1725910uuA;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.utils.recycle.IMDiskCleanOrRestore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AContinuationS181S0300000_2 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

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

    public static final Object then$1(AContinuationS181S0300000_2 aContinuationS181S0300000_2, Task task) {
        ((Function2) aContinuationS181S0300000_2.l0).invoke((List) aContinuationS181S0300000_2.l1, (List) aContinuationS181S0300000_2.l2);
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS181S0300000_2 aContinuationS181S0300000_2, Task task) {
        if (task.isFaulted() && task.getError() != null) {
            Function1 function1 = (Function1) aContinuationS181S0300000_2.l0;
            Exception error = task.getError();
            Intrinsics.checkNotNullExpressionValue(error, "getError(...)");
            function1.invoke(error);
        } else {
            List list = (List) aContinuationS181S0300000_2.l1;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1725910uuA) it.next()).LIZ);
            }
            ((IMDiskCleanOrRestore) C1723450uqC.LIZ().LJIIZILJ()).g3(new IRequestListener<List<? extends String>>() { // from class: X.05kI
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final /* bridge */ /* synthetic */ void onSuccess(List<? extends String> list2) {
                }
            }, arrayList, true);
            Function1 function12 = (Function1) aContinuationS181S0300000_2.l2;
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            function12.invoke(result);
        }
        return Unit.INSTANCE;
    }

    public AContinuationS181S0300000_2(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj3;
        this.l1 = obj;
        this.l2 = obj2;
    }
}
