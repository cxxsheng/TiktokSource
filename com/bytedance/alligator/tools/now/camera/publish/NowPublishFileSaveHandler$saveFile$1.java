package com.bytedance.alligator.tools.now.camera.publish;

import X.C1772090w6e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$saveFile$1", f = "NowPublishFileSaveHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class NowPublishFileSaveHandler$saveFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1772090w6e $shootInfo;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NowPublishFileSaveHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NowPublishFileSaveHandler$saveFile$1(C1772090w6e c1772090w6e, NowPublishFileSaveHandler nowPublishFileSaveHandler, Continuation<? super NowPublishFileSaveHandler$saveFile$1> continuation) {
        super(2, continuation);
        this.$shootInfo = c1772090w6e;
        this.this$0 = nowPublishFileSaveHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NowPublishFileSaveHandler$saveFile$1 nowPublishFileSaveHandler$saveFile$1 = new NowPublishFileSaveHandler$saveFile$1(this.$shootInfo, this.this$0, continuation);
        nowPublishFileSaveHandler$saveFile$1.L$0 = obj;
        return nowPublishFileSaveHandler$saveFile$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            if (r0 != 0) goto Lb4
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r4 = r8.L$0
            kotlinx.coroutines.CoroutineScope r4 = (kotlinx.coroutines.CoroutineScope) r4
            X.0w3X r0 = new X.0w3X
            r0.<init>()
            int r7 = r0.LIZ()
            X.0w3X r0 = new X.0w3X
            r0.<init>()
            boolean r6 = r0.LIZIZ()
            X.0w6e r3 = r8.$shootInfo
            r1 = 0
            if (r3 == 0) goto Lb1
            android.graphics.Bitmap r2 = r3.LIZLLL
            com.bytedance.alligator.tools.now.camera.shoot.NowSourceType r1 = r3.LIZJ
        L29:
            java.lang.String r0 = ""
            if (r1 == 0) goto Laf
            com.bytedance.alligator.tools.now.camera.shoot.NowSourceType r3 = r3.LIZJ
            java.util.List<com.bytedance.alligator.tools.now.camera.shoot.NowSourceType> r1 = X.C1772100w6f.LIZIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r1 = r1.contains(r3)
            r5 = 40
            if (r1 == 0) goto L88
            X.0w6e r0 = r8.$shootInfo
            java.lang.String r0 = r0.LIZ
            java.lang.String r0 = X.C0LBC.LIZLLL(r2, r7, r6, r0, r5)
            X.0w6e r1 = r8.$shootInfo
            android.graphics.Bitmap r2 = r1.LJ
            java.lang.String r1 = r1.LIZ
            java.lang.String r5 = X.C0LBC.LIZLLL(r2, r7, r6, r1, r5)
        L4d:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = "NowPublishFileSaveHandler#saveFile: file path is "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r1 = ", secondaryPath is "
            r2.append(r1)
            r2.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            X.C1771850w6G.LJII(r1)
            kotlin.coroutines.CoroutineContext r1 = r4.getCoroutineContext()
            kotlinx.coroutines.JobKt.ensureActive(r1)
            com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler r3 = r8.this$0
            kotlinx.coroutines.flow.MutableStateFlow<X.0w6j> r2 = r3.LIZIZ
            X.0w6i r1 = new X.0w6i
            r1.<init>(r0)
            r2.setValue(r1)
            kotlinx.coroutines.flow.MutableStateFlow<X.0w6j> r1 = r3.LIZJ
            X.0w6i r0 = new X.0w6i
            r0.<init>(r5)
            r1.setValue(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L88:
            com.bytedance.alligator.tools.now.camera.shoot.NowSourceType r1 = com.bytedance.alligator.tools.now.camera.shoot.NowSourceType.ShootPicture
            if (r3 == r1) goto L96
            java.util.List<com.bytedance.alligator.tools.now.camera.shoot.NowSourceType> r1 = X.C1772100w6f.LIZLLL
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            boolean r1 = r1.contains(r3)
            if (r1 == 0) goto Laf
        L96:
            X.0w6e r1 = r8.$shootInfo
            java.lang.String r1 = r1.LIZ
            java.lang.String r3 = X.C0LBC.LIZLLL(r2, r7, r6, r1, r5)
            X.0w6e r2 = r8.$shootInfo
            boolean r1 = r2.LJIIL
            if (r1 == 0) goto Lac
            android.graphics.Bitmap r1 = r2.LJ
            java.lang.String r0 = r2.LIZ
            java.lang.String r0 = X.C0LBC.LIZLLL(r1, r7, r6, r0, r5)
        Lac:
            r5 = r0
            r0 = r3
            goto L4d
        Laf:
            r5 = r0
            goto L4d
        Lb1:
            r2 = r1
            goto L29
        Lb4:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.alligator.tools.now.camera.publish.NowPublishFileSaveHandler$saveFile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
