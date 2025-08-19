package com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector;

import X.C1G3D;
import X.C1G3F;
import X.C1G3K;
import X.C1G3M;
import X.C1G3O;
import com.bytedance.android.ec.window.base.common.taskgraph.context.NodeType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class LinkerReceiverNode<T> extends C1G3D<T, Unit> {
    public final C1G3M<?> LJII;
    public T LJIIIIZZ;

    @Override // X.C1G3D, X.C1G3F
    public final Object LIZ(C1G3F<?, T> c1g3f, T t2, C1G3O c1g3o, Continuation<? super Unit> continuation) {
        return LJI(this, t2, c1g3o, continuation);
    }

    public abstract Object LJII(C1G3O c1g3o, Continuation<? super Unit> continuation);

    @Override // X.C1G3F
    public final NodeType LIZJ() {
        return NodeType.LINK;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LinkerReceiverNode(String nodeName, C1G3M<?> hostNode) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(hostNode, "hostNode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("linker-");
        sb.append(nodeName);
        super(new C1G3K(StringBuilderCache.release(sb)), AFLambdaS410S0000000_50.get$arr$(12), null);
        this.LJII = hostNode;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJI(com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode r8, java.lang.Object r9, X.C1G3O r10, kotlin.coroutines.Continuation r11) throws java.lang.Throwable {
        /*
            boolean r0 = r11 instanceof com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode$execute$1
            if (r0 == 0) goto L28
            r7 = r11
            com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode$execute$1 r7 = (com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode$execute$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r6 = r7.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 2
            r3 = 1
            r2 = 0
            if (r0 == 0) goto L4e
            if (r0 == r3) goto L3c
            if (r0 != r4) goto L34
            java.lang.Object r1 = r7.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            goto L2e
        L28:
            com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode$execute$1 r7 = new com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode$execute$1
            r7.<init>(r8, r11)
            goto L12
        L2e:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L32
            goto L83
        L32:
            r0 = move-exception
            goto L88
        L34:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L3c:
            java.lang.Object r1 = r7.L$3
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            java.lang.Object r10 = r7.L$2
            X.1G3O r10 = (X.C1G3O) r10
            java.lang.Object r9 = r7.L$1
            java.lang.Object r8 = r7.L$0
            com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode r8 = (com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode) r8
            kotlin.ResultKt.throwOnFailure(r6)
            goto L70
        L4e:
            kotlin.ResultKt.throwOnFailure(r6)
            X.1G3M<?> r0 = r8.LJII
            r10.LIZIZ(r8, r0)
            X.1G3M<?> r0 = r8.LJII
            r10.LIZ(r8, r0)
            X.1G3M<?> r0 = r8.LJII
            kotlinx.coroutines.sync.Mutex r1 = r0.LJII
            r7.L$0 = r8
            r7.L$1 = r9
            r7.L$2 = r10
            r7.L$3 = r1
            r7.label = r3
            java.lang.Object r0 = r1.lock(r2, r7)
            if (r0 != r5) goto L70
            return r5
        L70:
            r8.LJIIIIZZ = r9     // Catch: java.lang.Throwable -> L87
            r7.L$0 = r1     // Catch: java.lang.Throwable -> L87
            r7.L$1 = r2     // Catch: java.lang.Throwable -> L87
            r7.L$2 = r2     // Catch: java.lang.Throwable -> L87
            r7.L$3 = r2     // Catch: java.lang.Throwable -> L87
            r7.label = r4     // Catch: java.lang.Throwable -> L87
            java.lang.Object r0 = r8.LJII(r10, r7)     // Catch: java.lang.Throwable -> L87
            if (r0 != r5) goto L83
            return r5
        L83:
            r1.unlock(r2)
            return r2
        L87:
            r0 = move-exception
        L88:
            r1.unlock(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode.LJI(com.bytedance.android.ec.window.base.common.taskgraph.collector.staticcollector.LinkerReceiverNode, java.lang.Object, X.1G3O, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
