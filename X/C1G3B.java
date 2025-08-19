package X;

import com.bytedance.android.ec.window.base.common.taskgraph.Pipeline$launch$1;
import com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode;
import com.bytedance.android.ec.window.base.common.taskgraph.collector.stub.TimePointProcessorNode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.1G3B, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G3B<S> {
    public final C1G3O LIZ;
    public final LinkedHashSet<C1G3D<?, ?>> LIZIZ;
    public final Map<Object, C1G3C<?, ?>> LIZJ;
    public final Map<C1G3J<?, ?>, TimePointProcessorNode<?, ?>> LIZLLL;
    public S LJ;

    public C1G3B(C1G3O nodeContextMgr) {
        Intrinsics.checkNotNullParameter(nodeContextMgr, "nodeContextMgr");
        this.LIZ = nodeContextMgr;
        this.LIZIZ = new LinkedHashSet<>();
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
    }

    public final void LIZJ(C1G3J nodeId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        TimePointProcessorNode timePointProcessorNode = (TimePointProcessorNode) ((LinkedHashMap) this.LIZLLL).get(nodeId);
        if (timePointProcessorNode != null) {
            timePointProcessorNode.LJI();
        }
    }

    public final void LIZIZ(C1G3J nodeId, Object obj) {
        TimePointProcessorNode timePointProcessorNode;
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Object obj2 = ((LinkedHashMap) this.LIZLLL).get(nodeId);
        if ((obj2 instanceof TimePointProcessorNode) && (timePointProcessorNode = (TimePointProcessorNode) obj2) != null) {
            timePointProcessorNode.LJIIIZ.set(obj);
            timePointProcessorNode.LJIIJ.release();
        }
    }

    public final void LIZLLL(C1G3D<?, ?> c1g3d, Set<C1G3D<?, ?>> set) {
        LJ(c1g3d, set);
        Iterator it = CollectionsKt___CollectionsKt.toList(c1g3d.LJI).iterator();
        while (it.hasNext()) {
            LJ((C1G3F) it.next(), set);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJ(C1G3F<? extends Object, ? extends Object> c1g3f, Set<C1G3D<?, ?>> set) {
        if (CollectionsKt___CollectionsKt.contains(set, c1g3f)) {
            return;
        }
        if (c1g3f instanceof C1G3D) {
            this.LIZIZ.add(c1g3f);
            set.add(c1g3f);
            LIZLLL((C1G3D) c1g3f, set);
        }
        if (c1g3f instanceof C1G3C) {
            Map<Object, C1G3C<?, ?>> map = this.LIZJ;
            c1g3f.getClass();
            map.put(null, c1g3f);
        }
        if (c1g3f instanceof TimePointProcessorNode) {
            this.LIZLLL.put(((TimePointProcessorNode) c1g3f).LJII, c1g3f);
        }
        if (c1g3f instanceof LinkerReceiverNode) {
            LinkerReceiverNode linkerReceiverNode = (LinkerReceiverNode) c1g3f;
            this.LIZIZ.add(linkerReceiverNode.LJII);
            set.add(linkerReceiverNode.LJII);
            LIZLLL(linkerReceiverNode.LJII, set);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C1G3E sourceNode, Unit unit, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(sourceNode, "sourceNode");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LJ = unit;
        LIZLLL(sourceNode, new LinkedHashSet());
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new Pipeline$launch$1(sourceNode, unit, this, null), 3, null);
    }
}
