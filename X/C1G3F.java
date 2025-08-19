package X;

import com.bytedance.android.ec.window.base.common.taskgraph.PipelineNode$execute$2;
import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeState;
import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeType;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* renamed from: X.1G3F, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1G3F<IN, OUT> {
    public final C1G3K<IN, OUT> LIZ;
    public final Function1<IN, OUT> LIZIZ;
    public final Function1<IN, Unit> LIZJ;
    public final CoroutineContext LIZLLL;
    public final AtomicReference<OUT> LJ;

    public NodeType LIZJ() {
        return NodeType.NORMAL;
    }

    public final String toString() {
        return this.LIZ.LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final OUT LIZIZ(IN r6, X.C1G3O r7) {
        /*
            r5 = this;
            java.util.concurrent.atomic.AtomicReference<OUT> r0 = r5.LJ
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto Lf
            java.util.concurrent.atomic.AtomicReference<OUT> r0 = r5.LJ
            java.lang.Object r0 = r0.get()
            return r0
        Lf:
            com.bytedance.android.ec.window.base.common.taskgraph.context.NodeState r0 = com.bytedance.android.ec.window.base.common.taskgraph.context.NodeState.IDLE     // Catch: java.lang.Throwable -> L1b
            kotlin.jvm.functions.Function1<IN, OUT> r0 = r5.LIZIZ     // Catch: java.lang.Throwable -> L1b
            java.lang.Object r1 = r0.invoke(r6)     // Catch: java.lang.Throwable -> L1b
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L1b
            goto L2e
        L1b:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.wi.ba.com.tas34.pip3"
            java.lang.String r2 = "innexe"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L2e:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
            if (r0 == 0) goto L45
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L3b
        L3a:
            r1 = 0
        L3b:
            if (r1 != 0) goto L72
            kotlin.jvm.functions.Function1<IN, kotlin.Unit> r0 = r5.LIZJ
            if (r0 == 0) goto L44
            r0.invoke(r6)
        L44:
            return r1
        L45:
            com.bytedance.android.ec.window.base.common.taskgraph.context.NodeState r0 = com.bytedance.android.ec.window.base.common.taskgraph.context.NodeState.IDLE
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r1)
            boolean r0 = r1 instanceof java.lang.Exception
            if (r0 == 0) goto L3a
            r7.getClass()
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.1ACx r0 = r7.LIZIZ
            r0.getClass()
            java.util.Set<X.1G3L> r0 = r0.LIZ
            java.util.Iterator r1 = r0.iterator()
        L62:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r1.next()
            X.1G3L r0 = (X.C1G3L) r0
            r0.onError()
            goto L62
        L72:
            com.bytedance.android.ec.window.base.common.taskgraph.context.NodeState r0 = com.bytedance.android.ec.window.base.common.taskgraph.context.NodeState.IDLE
            java.util.concurrent.atomic.AtomicReference<OUT> r0 = r5.LJ
            r0.set(r1)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1G3F.LIZIZ(java.lang.Object, X.1G3O):java.lang.Object");
    }

    public C1G3F(C1G3K nodeId, Function1 taskAction, CoroutineContext coroutineContext) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(taskAction, "taskAction");
        this.LIZ = nodeId;
        this.LIZIZ = taskAction;
        this.LIZJ = null;
        this.LIZLLL = coroutineContext;
        this.LJ = new AtomicReference<>();
        NodeState nodeState = NodeState.IDLE;
    }

    public Object LIZ(C1G3F<?, IN> c1g3f, IN in, C1G3O c1g3o, Continuation<? super OUT> continuation) {
        if (c1g3f != null) {
            c1g3o.LIZ(c1g3f, this);
        }
        CoroutineContext coroutineContext = this.LIZLLL;
        if (coroutineContext == null) {
            return LIZIZ(in, c1g3o);
        }
        return BuildersKt.withContext(coroutineContext, new PipelineNode$execute$2(this, in, c1g3o, null), continuation);
    }
}
