package X;

import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0GGV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GGV implements CoroutineExceptionHandler {
    public final Function1<C416630GFe, Unit> a;
    public final /* synthetic */ UnifyAIGCEditTaskLogicComponent b;

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final CoroutineContext.Key<?> getKey() {
        return CoroutineExceptionHandler.Key;
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <E extends CoroutineContext.Element> E get(CoroutineContext.Key<E> key) {
        return (E) CoroutineExceptionHandler.DefaultImpls.get(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(CoroutineContext.Key<?> key) {
        return CoroutineExceptionHandler.DefaultImpls.minusKey(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return CoroutineExceptionHandler.DefaultImpls.plus(this, coroutineContext);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public final <R> R fold(R r, Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) CoroutineExceptionHandler.DefaultImpls.fold(this, r, function2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0GGV(UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent, Function1<? super C416630GFe, Unit> queryCallback) {
        Intrinsics.checkNotNullParameter(queryCallback, "queryCallback");
        this.b = unifyAIGCEditTaskLogicComponent;
        this.a = queryCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0098  */
    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleException(kotlin.coroutines.CoroutineContext r15, java.lang.Throwable r16) {
        /*
            r14 = this;
            java.lang.String r0 = "context"
            r1 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "exception"
            r5 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.aigc.error.UploadTaskException
            r2 = r14
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r4 = r2.b
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[handleException] queue failed, errorCode="
            r3.append(r0)
            r1 = r5
            com.ss.android.ugc.aweme.aigc.error.UploadTaskException r1 = (com.ss.android.ugc.aweme.aigc.error.UploadTaskException) r1
            int r0 = r1.getErrorCode()
            r3.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            r4.E0(r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r5)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r0 = r2.b
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.d
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L9a
            int r0 = r0.getAigcType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L43:
            int r10 = com.ss.android.ugc.aweme.aicreation.IAICreationQueueServiceKt.getAITypeScene(r0)
            long r4 = java.lang.System.currentTimeMillis()
            java.lang.String r9 = r1.getEffectId()
            int r3 = r1.getErrorCode()
            java.lang.String r12 = r1.getErrorMsg()
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r0 = r2.b
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.d
            com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel r0 = r0.getAiCreationEditModel()
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUGCLORAData r0 = r0.getUgcLoraData()
            if (r0 == 0) goto L98
            java.lang.Integer r0 = r0.isCreateRole()
            if (r0 == 0) goto L98
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L98
        L74:
            r6 = 0
            r8 = 0
            java.lang.Long r7 = java.lang.Long.valueOf(r4)
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r1)
            com.ss.android.ugc.aweme.tools.infini.effect.ai.AICreationQueueStateHandlerKt.LJFF(r6, r7, r8, r9, r10, r11, r12, r13)
            kotlin.jvm.functions.Function1<X.0GFe, kotlin.Unit> r0 = r2.a
            X.0GFe r2 = new X.0GFe
            r9 = 118(0x76, float:1.65E-43)
            r3 = r6
            r4 = r6
            r5 = r8
            r6 = r8
            r7 = r8
            r8 = r8
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r0.invoke(r2)
            return
        L98:
            r1 = 0
            goto L74
        L9a:
            r0 = 0
            goto L43
        L9c:
            com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent r2 = r2.b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[handleException] queue failed, error="
            r1.append(r0)
            java.lang.String r0 = r5.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.E0(r0)
            java.lang.String r0 = r5.getMessage()
            if (r0 != 0) goto Lbd
            java.lang.String r0 = ""
        Lbd:
            X.C1212670hYM.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GGV.handleException(kotlin.coroutines.CoroutineContext, java.lang.Throwable):void");
    }
}
