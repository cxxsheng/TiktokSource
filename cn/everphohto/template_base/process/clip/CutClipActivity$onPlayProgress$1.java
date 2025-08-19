package cn.everphohto.template_base.process.clip;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.cut_ui_impl.process.clip.view.SingleSelectFrameView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "cn.everphohto.template_base.process.clip.CutClipActivity$onPlayProgress$1", f = "CutClipActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class CutClipActivity$onPlayProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $clipDuration;
    public final /* synthetic */ long $progress;
    public int label;
    public final /* synthetic */ CutClipActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CutClipActivity$onPlayProgress$1(CutClipActivity cutClipActivity, long j, long j2, Continuation<? super CutClipActivity$onPlayProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = cutClipActivity;
        this.$progress = j;
        this.$clipDuration = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CutClipActivity$onPlayProgress$1(this.this$0, this.$progress, this.$clipDuration, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ((SingleSelectFrameView) this.this$0._$_findCachedViewById(R.id._0iw_res_0x7f0aaccc)).LIZ((this.$progress - this.this$0.h) / this.$clipDuration);
            long j = this.$progress;
            CutClipActivity cutClipActivity = this.this$0;
            int i = cutClipActivity.h;
            if (j >= i + this.$clipDuration) {
                cutClipActivity.Y3(i, cutClipActivity.j);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
