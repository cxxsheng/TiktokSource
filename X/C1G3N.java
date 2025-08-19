package X;

import com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G3N, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3N<I, P> extends LinkerReceiverNode<P> {
    public final C1G3M<I> LJIIIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1G3N(String nodeName, C1G3M<I> collectorNode) {
        super(nodeName, collectorNode);
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(collectorNode, "collectorNode");
        this.LJIIIZ = collectorNode;
    }

    @Override // com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode
    public final Object LJII(C1G3O c1g3o, Continuation<? super Unit> continuation) {
        final I iLJII = this.LJIIIZ.LJII();
        if (iLJII == null) {
            return Unit.INSTANCE;
        }
        final List<LinkerReceiverNode<?>> listLJI = this.LJIIIZ.LJI();
        C1G3F<IN, OUT> c1g3f = new C1G3F<IN, OUT>(listLJI, iLJII) { // from class: X.1G3I
            public final OUT LJFF;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(listLJI, "realNodes");
                StringBuilder sb = new StringBuilder("proxy-by-list-of-");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI, 10));
                Iterator it = listLJI.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1G3F) it.next()).LIZ.LIZ);
                }
                sb.append(arrayList);
                super(new C1G3K(sb.toString()), new ALambdaS896S0100000_12(iLJII, (Object) 20), null);
                this.LJFF = iLJII;
            }
        };
        C1G3M<I> c1g3m = this.LJIIIZ;
        c1g3m.getClass();
        Object objLJ = C1G3D.LJ(c1g3o, c1g3m, c1g3f, iLJII, continuation);
        if (objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJ;
        }
        return Unit.INSTANCE;
    }
}
