package cn.everphohto.template_base.process.compress;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "cn.everphohto.template_base.process.compress.CutCompressActivity", f = "CutCompressActivity.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {369, 569, 423}, m = "waitSourcePrepare$suspendImpl", n = {"$this", "cutSource", "cutZipMd5", "$this", "cutSource", "cutZipMd5", "service"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes19.dex */
public final class CutCompressActivity$waitSourcePrepare$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CutCompressActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutCompressActivity$waitSourcePrepare$1(CutCompressActivity cutCompressActivity, Continuation<? super CutCompressActivity$waitSourcePrepare$1> continuation) {
        super(continuation);
        this.this$0 = cutCompressActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return CutCompressActivity.Z3(this.this$0, null, null, this);
    }
}
