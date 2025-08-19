package com.bytedance.alligator.tools.now.camera.publish;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes30.dex */
public final class NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1 implements Flow<Object> {
    public final /* synthetic */ Flow a;

    public NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1(MutableStateFlow mutableStateFlow) {
        this.a = mutableStateFlow;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector<? super Object> flowCollector, Continuation continuation) {
        Object objCollect = this.a.collect(new AnonymousClass2(flowCollector), continuation);
        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objCollect;
        }
        return Unit.INSTANCE;
    }

    /* renamed from: com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements FlowCollector {
        public final /* synthetic */ FlowCollector a;

        @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1$2", f = "NowPublishFileSaveHandler.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
        /* renamed from: com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends ContinuationImpl {
            public Object L$0;
            public Object L$1;
            public int label;
            public /* synthetic */ Object result;

            public AnonymousClass1(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass2.this.emit(null, this);
            }
        }

        public AnonymousClass2(FlowCollector flowCollector) {
            this.a = flowCollector;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            /*
                r5 = this;
                boolean r0 = r7 instanceof com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L37
                r4 = r7
                com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1$2$1 r4 = (com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1.AnonymousClass2.AnonymousClass1) r4
                int r2 = r4.label
                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                r0 = r2 & r1
                if (r0 == 0) goto L37
                int r2 = r2 - r1
                r4.label = r2
            L12:
                java.lang.Object r1 = r4.result
                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r4.label
                r2 = 1
                if (r0 == 0) goto L25
                if (r0 != r2) goto L3d
                kotlin.ResultKt.throwOnFailure(r1)
            L22:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L25:
                kotlin.ResultKt.throwOnFailure(r1)
                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                boolean r0 = r6 instanceof X.C1772130w6i
                if (r0 == 0) goto L22
                r4.label = r2
                java.lang.Object r0 = r1.emit(r6, r4)
                if (r0 != r3) goto L22
                return r3
            L37:
                com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1$2$1 r4 = new com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1$2$1
                r4.<init>(r7)
                goto L12
            L3d:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$observeFileSaveFinish$$inlined$filterIsInstance$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
