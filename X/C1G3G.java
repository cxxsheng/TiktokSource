package X;

import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeType;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G3G, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1G3G<IN, OUT> extends C1G3F<IN, OUT> {
    @Override // X.C1G3F
    public final NodeType LIZJ() {
        return NodeType.SINK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1G3G(C1G3K nodeId, Function1 taskAction, CoroutineContext coroutineContext) {
        super(nodeId, taskAction, coroutineContext);
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(taskAction, "taskAction");
    }
}
