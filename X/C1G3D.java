package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* renamed from: X.1G3D, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1G3D<IN, OUT> extends C1G3F<IN, OUT> {
    public final List<Job> LJFF;
    public final List<C1G3F<OUT, ?>> LJI;

    @Override // X.C1G3F
    public Object LIZ(C1G3F<?, IN> c1g3f, IN in, C1G3O c1g3o, Continuation<? super OUT> continuation) {
        return LJ(c1g3o, this, c1g3f, in, continuation);
    }

    public final void LIZLLL(C1G3F node) {
        Intrinsics.checkNotNullParameter(node, "node");
        ((ArrayList) this.LJI).add(node);
    }

    public final void LJFF(C1G3G<OUT, ?> node) {
        Intrinsics.checkNotNullParameter(node, "node");
        ((ArrayList) this.LJI).add(node);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1G3D(C1G3K nodeId, Function1 taskAction, CoroutineContext coroutineContext) {
        super(nodeId, taskAction, coroutineContext);
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(taskAction, "taskAction");
        this.LJFF = new ArrayList();
        this.LJI = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LJ(X.C1G3O r13, X.C1G3D r14, X.C1G3F r15, java.lang.Object r16, kotlin.coroutines.Continuation r17) {
        /*
            r3 = r17
            r7 = r13
            r8 = r14
            boolean r0 = r3 instanceof com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode$execute$1
            if (r0 == 0) goto Lad
            r4 = r3
            com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode$execute$1 r4 = (com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode$execute$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lad
            int r2 = r2 - r1
            r4.label = r2
        L16:
            java.lang.Object r10 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r0 = 1
            if (r1 == 0) goto L4e
            if (r1 == r0) goto L62
            if (r1 != r2) goto Lbc
            java.lang.Object r5 = r4.L$2
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r1 = r4.L$1
            java.lang.Object r8 = r4.L$0
            X.1G3D r8 = (X.C1G3D) r8
            kotlin.ResultKt.throwOnFailure(r10)
        L33:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r5.next()
            kotlinx.coroutines.Job r0 = (kotlinx.coroutines.Job) r0
            r4.L$0 = r8
            r4.L$1 = r1
            r4.L$2 = r5
            r4.label = r2
            java.lang.Object r0 = r0.join(r4)
            if (r0 != r3) goto L33
            return r3
        L4e:
            kotlin.ResultKt.throwOnFailure(r10)
            r4.L$0 = r8
            r4.L$1 = r15
            r4.L$2 = r7
            r4.label = r0
            r0 = r16
            java.lang.Object r10 = super.LIZ(r15, r0, r7, r4)
            if (r10 != r3) goto L71
            return r3
        L62:
            java.lang.Object r7 = r4.L$2
            X.1G3O r7 = (X.C1G3O) r7
            java.lang.Object r15 = r4.L$1
            X.1G3F r15 = (X.C1G3F) r15
            java.lang.Object r8 = r4.L$0
            X.1G3D r8 = (X.C1G3D) r8
            kotlin.ResultKt.throwOnFailure(r10)
        L71:
            if (r15 == 0) goto L76
            r7.LIZ(r15, r8)
        L76:
            if (r10 == 0) goto La5
            java.util.List<X.1G3F<OUT, ?>> r0 = r8.LJI
            java.util.Iterator r5 = r0.iterator()
        L7e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r9 = r5.next()
            X.1G3F r9 = (X.C1G3F) r9
            com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode$execute$2$block$1 r6 = new com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode$execute$2$block$1
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            kotlinx.coroutines.CoroutineScope r12 = r7.LIZJ
            r16 = 3
            r13 = r11
            r14 = r11
            r15 = r6
            r17 = r11
            kotlinx.coroutines.Deferred r1 = kotlinx.coroutines.BuildersKt.async$default(r12, r13, r14, r15, r16, r17)
            java.util.List<kotlinx.coroutines.Job> r0 = r8.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
            goto L7e
        La5:
            java.util.List<kotlinx.coroutines.Job> r0 = r8.LJFF
            java.util.Iterator r5 = r0.iterator()
            r1 = r10
            goto L33
        Lad:
            com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode$execute$1 r4 = new com.bytedance.android.ec.window.base.common.taskgraph.ProcessorNode$execute$1
            r4.<init>(r8, r3)
            goto L16
        Lb4:
            java.util.List<kotlinx.coroutines.Job> r0 = r8.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            return r1
        Lbc:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1G3D.LJ(X.1G3O, X.1G3D, X.1G3F, java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
