package cn.ever.cloud.android.services.upload;

import cn.ever.cloud.android.services.task.entity.TaskItem;
import cn.ever.cloud.android.services.task.entity.TaskItemProcessListener;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "cn.ever.cloud.android.services.upload.UploadService$process$job$1", f = "UploadService.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UploadService$process$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TaskItemProcessListener $listener;
    public final /* synthetic */ TaskItem $taskItem;
    public final /* synthetic */ UploadTaskItem $uploadItem;
    public int label;
    public final /* synthetic */ UploadService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadService$process$job$1(UploadService uploadService, UploadTaskItem uploadTaskItem, TaskItemProcessListener taskItemProcessListener, TaskItem taskItem, Continuation continuation) {
        super(2, continuation);
        this.this$0 = uploadService;
        this.$uploadItem = uploadTaskItem;
        this.$listener = taskItemProcessListener;
        this.$taskItem = taskItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new UploadService$process$job$1(this.this$0, this.$uploadItem, this.$listener, this.$taskItem, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Uploader uploader = this.this$0.uploader;
            UploadMedia media = this.$uploadItem.getMedia();
            ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 9);
            this.label = 1;
            obj = uploader.uploadWithGuardPath(media, aLambdaS897S0100000_13, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.repo.markTaskItemComplete(this.$uploadItem.getId(), ((Number) obj).longValue());
        this.$listener.onCompleted(UploadEventBag.Companion.complete(this.$taskItem));
        return Unit.INSTANCE;
    }
}
