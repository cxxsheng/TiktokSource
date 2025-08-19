package cn.ever.cloud.android.services.download;

import cn.ever.cloud.android.services.download.Downloader;
import cn.ever.cloud.network.entity.NEncChunk;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.Result;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.sync.Semaphore;

@DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader$encryptDownloadChunkToFile$3$job$1", f = "Downloader.kt", i = {}, l = {265, 281}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class Downloader$encryptDownloadChunkToFile$3$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ NEncChunk $chunk;
    public final /* synthetic */ Semaphore $semaphore;
    public final /* synthetic */ Function1 $throttledProgressFn;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ Downloader.AnonymousClass3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Downloader$encryptDownloadChunkToFile$3$job$1(Downloader.AnonymousClass3 anonymousClass3, NEncChunk nEncChunk, Function1 function1, Semaphore semaphore, Continuation continuation) {
        super(2, continuation);
        this.this$0 = anonymousClass3;
        this.$chunk = nEncChunk;
        this.$throttledProgressFn = function1;
        this.$semaphore = semaphore;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        Downloader$encryptDownloadChunkToFile$3$job$1 downloader$encryptDownloadChunkToFile$3$job$1 = new Downloader$encryptDownloadChunkToFile$3$job$1(this.this$0, this.$chunk, this.$throttledProgressFn, this.$semaphore, completion);
        downloader$encryptDownloadChunkToFile$3$job$1.L$0 = obj;
        return downloader$encryptDownloadChunkToFile$3$job$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Result resultFailure;
        Result.Companion companion;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Throwable th) {
            resultFailure = Result.Companion.failure(th);
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    LogHelper.INSTANCE.v("Downloader", "send chunk");
                    this.$semaphore.release();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (Result.Companion) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            companion = Result.Companion;
            Downloader downloader = Downloader.this;
            NEncChunk nEncChunk = this.$chunk;
            ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 6);
            this.L$0 = companion;
            this.label = 1;
            obj = downloader.encryptDownloadInternal(nEncChunk, aLambdaS897S0100000_13, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        resultFailure = companion.success((byte[]) obj);
        Throwable thExceptionOrNull = resultFailure.exceptionOrNull();
        if (thExceptionOrNull == null) {
            Object orNull = resultFailure.getOrNull();
            if (orNull != null) {
                LogHelper.INSTANCE.i("Downloader", "chunk offset=" + this.$chunk.getOffset() + " download success. media=" + this.this$0.$media.getCloudId());
                Map downloadedChunks = this.this$0.$downloadedChunks;
                Intrinsics.checkNotNullExpressionValue(downloadedChunks, "downloadedChunks");
                downloadedChunks.put(this.$chunk, orNull);
                Channel channel = this.this$0.$chunksToDecrypt;
                this.L$0 = null;
                this.label = 2;
                if (channel.send(orNull, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                LogHelper.INSTANCE.v("Downloader", "send chunk");
            }
            this.$semaphore.release();
            return Unit.INSTANCE;
        }
        LogHelper.INSTANCE.i("Downloader", "got error, cancel all jobs. media=" + this.this$0.$media.getCloudId() + ", chunk offset=" + this.$chunk.getOffset());
        throw thExceptionOrNull;
    }
}
