package X;

import com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode;
import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* renamed from: X.1G3M, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1G3M<IN> extends C1G3D<IN, IN> {
    public final Mutex LJII;
    public final String LJIIIIZZ;

    public abstract List<LinkerReceiverNode<?>> LJI();

    public abstract IN LJII();

    @Override // X.C1G3F
    public final NodeType LIZJ() {
        return NodeType.COLLECTOR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1G3M(C1G3K nodeId) {
        super(nodeId, AFLambdaS383S0000000_25.get$arr$(3), null);
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Mutex mutexMutex$default = MutexKt.Mutex$default(false, 1, null);
        this.LJII = mutexMutex$default;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass());
        sb.append('-');
        sb.append(mutexMutex$default.hashCode());
        this.LJIIIIZZ = StringBuilderCache.release(sb);
    }
}
