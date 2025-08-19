package cn.ever.cloud.android.services.download;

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

@DebugMetadata(c = "cn.ever.cloud.android.services.download.DownloadService$process$job$1", f = "DownloadService.kt", i = {}, l = {156}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class DownloadService$process$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ TaskItemProcessListener $listener;
    public final /* synthetic */ DownloadMedia $media;
    public final /* synthetic */ TaskItem $taskItem;
    public int label;
    public final /* synthetic */ DownloadService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadService$process$job$1(DownloadService downloadService, DownloadMedia downloadMedia, TaskItemProcessListener taskItemProcessListener, TaskItem taskItem, Continuation continuation) {
        super(2, continuation);
        this.this$0 = downloadService;
        this.$media = downloadMedia;
        this.$listener = taskItemProcessListener;
        this.$taskItem = taskItem;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new DownloadService$process$job$1(this.this$0, this.$media, this.$listener, this.$taskItem, completion);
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
            Downloader downloader = this.this$0.downloader;
            DownloadMedia downloadMedia = this.$media;
            ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 5);
            this.label = 1;
            obj = downloader.downloadWithRetry(downloadMedia, aLambdaS897S0100000_13, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$listener.onCompleted(DownloadEventBag.Companion.complete(this.$taskItem, (String) obj));
        return Unit.INSTANCE;
    }
}
