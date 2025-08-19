package cn.ever.cloud.android.services.download;

import android.util.Base64;
import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.runtime.DigestHasher;
import cn.ever.cloud.android.services.task.entity.ItemProgress;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.network.entity.NEncChunk;
import cn.ever.cloud.utils.AesUtil;
import cn.ever.cloud.utils.DigestUtils;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.Result;
import cn.ever.cloud.utils.ThrottleKt;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.EpError;
import cn.ever.cloud.utils.error.ErrorCode;
import cn.ever.cloud.utils.monitor.MonitorKit;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS28S0200100_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* loaded from: classes6.dex */
public final class Downloader {
    public static final Companion Companion = new Companion();
    public final ApiClient apiClient;
    public final DigestHasher digestHasher;
    public final SdkScope scope;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader", f = "Downloader.kt", i = {0}, l = {369}, m = "directDownloadInternal", n = {"downloaded"}, s = {"L$0"})
    /* renamed from: cn.ever.cloud.android.services.download.Downloader$directDownloadInternal$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Downloader.this.directDownloadInternal(null, 0L, 0L, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader", f = "Downloader.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {100, 114, 118}, m = "downloadAndCheckIntegrity", n = {"this", "media", "progressFn", "targetPath", "tempPath", "alreadyDownloaded", "this", "media", "targetPath", "tempPath", "this", "media", "targetPath", "tempPath"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "J$0", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    /* renamed from: cn.ever.cloud.android.services.download.Downloader$downloadAndCheckIntegrity$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427041 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public /* synthetic */ Object result;

        public C2427041(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Downloader.this.downloadAndCheckIntegrity(null, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader", f = "Downloader.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {398, 400, 425}, m = "downloadInternal", n = {"this", "url", "spec", "cloudId", "onReadBuffer", "retryCount", "hasProgress", "offset", "MAX_RETRY", "this", "url", "spec", "cloudId", "onReadBuffer", "retryCount", "hasProgress", "offset", "MAX_RETRY", "this", "url", "spec", "cloudId", "onReadBuffer", "retryCount", "hasProgress", "$this$onFailure$iv", "offset", "MAX_RETRY"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "I$0"})
    /* renamed from: cn.ever.cloud.android.services.download.Downloader$downloadInternal$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427051 extends ContinuationImpl {
        public int I$0;
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public Object L$7;
        public int label;
        public /* synthetic */ Object result;

        public C2427051(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Downloader.this.downloadInternal(null, null, null, 0L, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader", f = "Downloader.kt", i = {0}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "downloadWithRetry", n = {"media"}, s = {"L$0"})
    /* renamed from: cn.ever.cloud.android.services.download.Downloader$downloadWithRetry$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427061 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2427061(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Downloader.this.downloadWithRetry(null, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader", f = "Downloader.kt", i = {}, l = {199}, m = "encryptDownload", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.download.Downloader$encryptDownload$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427071 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public C2427071(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Downloader.this.encryptDownload(null, null, null, 0L, 0L, null, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader", f = "Downloader.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {299}, m = "encryptDownloadChunkToFile", n = {"this", "aesKey", "targetFile", "downloadedChunks", "chunksToDecrypt", "sortedPendingChunks", "realDownloadedSize"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    /* renamed from: cn.ever.cloud.android.services.download.Downloader$encryptDownloadChunkToFile$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427081 extends ContinuationImpl {
        public long J$0;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public int label;
        public /* synthetic */ Object result;

        public C2427081(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Downloader.this.encryptDownloadChunkToFile(null, 0L, null, null, null, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader", f = "Downloader.kt", i = {0, 0}, l = {347}, m = "encryptDownloadInternal", n = {"chunkBytes", "downloaded"}, s = {"L$0", "L$1"})
    /* renamed from: cn.ever.cloud.android.services.download.Downloader$encryptDownloadInternal$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2427091 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public int label;
        public /* synthetic */ Object result;

        public C2427091(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Downloader.this.encryptDownloadInternal(null, null, this);
        }
    }

    public static final class DownloadReport {
        public final long cloudId;
        public final int code;
        public final int downloadPass;
        public final long durationMs;
        public final long fileSize;
        public final String md5;
        public final String message;
        public final long spaceId;
        public final float speed;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.spaceId), Integer.valueOf(this.code), this.message, Long.valueOf(this.durationMs), this.md5, Long.valueOf(this.fileSize), Float.valueOf(this.speed), Long.valueOf(this.cloudId), Integer.valueOf(this.downloadPass)};
        }

        public final DownloadReport copy(long j, int i, String str, long j2, String md5, long j3, float f, long j4, int i2) {
            Intrinsics.checkNotNullParameter(md5, "md5");
            return new DownloadReport(j, i, str, j2, md5, j3, f, j4, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof DownloadReport) {
                return CheckNpe.checkEqual(((DownloadReport) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Downloader$DownloadReport:%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final long getCloudId() {
            return this.cloudId;
        }

        public final int getCode() {
            return this.code;
        }

        public final int getDownloadPass() {
            return this.downloadPass;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        public final long getFileSize() {
            return this.fileSize;
        }

        public final String getMd5() {
            return this.md5;
        }

        public final String getMessage() {
            return this.message;
        }

        public final long getSpaceId() {
            return this.spaceId;
        }

        public final float getSpeed() {
            return this.speed;
        }

        public DownloadReport(long j, int i, String str, long j2, String md5, long j3, float f, long j4, int i2) {
            Intrinsics.checkNotNullParameter(md5, "md5");
            this.spaceId = j;
            this.code = i;
            this.message = str;
            this.durationMs = j2;
            this.md5 = md5;
            this.fileSize = j3;
            this.speed = f;
            this.cloudId = j4;
            this.downloadPass = i2;
        }
    }

    private final boolean validateChunksOrder(List<NEncChunk> list) {
        NEncChunk nEncChunk = (NEncChunk) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        if (nEncChunk != null) {
            long offset = nEncChunk.getOffset();
            for (NEncChunk nEncChunk2 : list) {
                if (offset > nEncChunk2.getOffset()) {
                    return false;
                }
                offset = nEncChunk2.getOffset();
            }
        }
        return true;
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.download.Downloader$encryptDownloadChunkToFile$3", f = "Downloader.kt", i = {0, 0, 0, 0}, l = {259, 288}, m = "invokeSuspend", n = {"semaphore", "jobs", "throttledProgressFn", "chunk"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* renamed from: cn.ever.cloud.android.services.download.Downloader$encryptDownloadChunkToFile$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Channel $chunksToDecrypt;
        public final /* synthetic */ List $chunksToDownload;
        public final /* synthetic */ CoroutineContext $coroutineContext;
        public final /* synthetic */ Map $downloadedChunks;
        public final /* synthetic */ AtomicLong $downloadedSize;
        public final /* synthetic */ DownloadMedia $media;
        public final /* synthetic */ Function1 $progressFn;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, DownloadMedia downloadMedia, AtomicLong atomicLong, List list, CoroutineContext coroutineContext, Map map, Channel channel, Continuation continuation) {
            super(2, continuation);
            this.$progressFn = function1;
            this.$media = downloadMedia;
            this.$downloadedSize = atomicLong;
            this.$chunksToDownload = list;
            this.$coroutineContext = coroutineContext;
            this.$downloadedChunks = map;
            this.$chunksToDecrypt = channel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return Downloader.this.new AnonymousClass3(this.$progressFn, this.$media, this.$downloadedSize, this.$chunksToDownload, this.$coroutineContext, this.$downloadedChunks, this.$chunksToDecrypt, completion);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00c2  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0078 -> B:19:0x0092). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                r7 = r12
                int r0 = r7.label
                r6 = 1
                r3 = 2
                r2 = 0
                if (r0 == 0) goto L38
                if (r0 == r6) goto L7b
                if (r0 != r3) goto Lcb
                java.lang.Object r2 = r7.L$0
                java.util.Iterator r2 = (java.util.Iterator) r2
                kotlin.ResultKt.throwOnFailure(r13)
            L17:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto Lc8
                java.lang.Object r1 = r2.next()
                kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                r7.L$0 = r2
                r0 = 0
                r7.L$1 = r0
                r7.L$2 = r0
                r7.L$3 = r0
                r7.L$4 = r0
                r0 = 2
                r7.label = r0
                java.lang.Object r0 = r1.join(r7)
                if (r0 != r4) goto L17
                return r4
            L38:
                kotlin.ResultKt.throwOnFailure(r13)
                r1 = 3
                r0 = 0
                kotlinx.coroutines.sync.Semaphore r10 = kotlinx.coroutines.sync.SemaphoreKt.Semaphore$default(r1, r0, r3, r2)
                java.util.ArrayList r2 = new java.util.ArrayList
                r2.<init>()
                cn.ever.cloud.android.services.download.Downloader r0 = cn.ever.cloud.android.services.download.Downloader.this
                cn.ever.cloud.android.coroutine.SdkScope r5 = r0.scope
                kotlin.jvm.internal.ALambdaS897S0100000_13 r3 = new kotlin.jvm.internal.ALambdaS897S0100000_13
                r0 = 7
                r3.<init>(r7, r0)
                r0 = 300(0x12c, double:1.48E-321)
                kotlin.jvm.functions.Function1 r9 = cn.ever.cloud.utils.ThrottleKt.throttleLatest(r0, r5, r3)
                java.util.List r0 = r7.$chunksToDownload
                java.util.Iterator r3 = r0.iterator()
            L5c:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto Lc2
                java.lang.Object r8 = r3.next()
                cn.ever.cloud.network.entity.NEncChunk r8 = (cn.ever.cloud.network.entity.NEncChunk) r8
                r7.L$0 = r10
                r7.L$1 = r2
                r7.L$2 = r9
                r7.L$3 = r8
                r7.L$4 = r3
                r7.label = r6
                java.lang.Object r0 = r10.acquire(r7)
                if (r0 != r4) goto L92
                return r4
            L7b:
                java.lang.Object r3 = r7.L$4
                java.util.Iterator r3 = (java.util.Iterator) r3
                java.lang.Object r8 = r7.L$3
                cn.ever.cloud.network.entity.NEncChunk r8 = (cn.ever.cloud.network.entity.NEncChunk) r8
                java.lang.Object r9 = r7.L$2
                kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                java.lang.Object r2 = r7.L$1
                java.util.List r2 = (java.util.List) r2
                java.lang.Object r10 = r7.L$0
                kotlinx.coroutines.sync.Semaphore r10 = (kotlinx.coroutines.sync.Semaphore) r10
                kotlin.ResultKt.throwOnFailure(r13)
            L92:
                cn.ever.cloud.utils.LogHelper r6 = cn.ever.cloud.utils.LogHelper.INSTANCE
                java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
                java.lang.String r0 = "start download chunk="
                r5.append(r0)
                long r0 = r8.getOffset()
                r5.append(r0)
                java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r5)
                java.lang.String r0 = "Downloader"
                r6.v(r0, r1)
                cn.ever.cloud.android.services.download.Downloader r0 = cn.ever.cloud.android.services.download.Downloader.this
                cn.ever.cloud.android.coroutine.SdkScope r1 = r0.scope
                kotlin.coroutines.CoroutineContext r0 = r7.$coroutineContext
                cn.ever.cloud.android.services.download.Downloader$encryptDownloadChunkToFile$3$job$1 r6 = new cn.ever.cloud.android.services.download.Downloader$encryptDownloadChunkToFile$3$job$1
                r11 = 0
                r6.<init>(r7, r8, r9, r10, r11)
                kotlinx.coroutines.Job r0 = r1.launch(r0, r6)
                r2.add(r0)
                r6 = 1
                goto L5c
            Lc2:
                java.util.Iterator r2 = r2.iterator()
                goto L17
            Lc8:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            Lcb:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.Downloader.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final Result<Boolean> swapFile(String str, String str2) {
        try {
            return Result.Companion.success(Boolean.valueOf(new File(str).renameTo(new File(str2))));
        } catch (Throwable th) {
            return Result.Companion.failure(th);
        }
    }

    private final boolean validateChunksCompletion(List<NEncChunk> list, long j) {
        long size = 0;
        for (NEncChunk nEncChunk : list) {
            if (nEncChunk.getOffset() != size) {
                return false;
            }
            size += nEncChunk.getSize();
        }
        if (size != j) {
            return false;
        }
        return true;
    }

    private final long rectifyAlreadyDownloaded(List<NEncChunk> list, long j) {
        long size = 0;
        for (NEncChunk nEncChunk : list) {
            if (nEncChunk.getOffset() + nEncChunk.getSize() == j) {
                break;
            }
            if (nEncChunk.getOffset() + nEncChunk.getSize() > j) {
                break;
            }
            size += nEncChunk.getSize();
        }
        j = size;
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rectifyAlreadyDownloaded offset=");
        sb.append(j);
        logHelper.d("Downloader", StringBuilderCache.release(sb));
        return j;
    }

    public final void monitorDownload(Throwable th, DownloadMedia downloadMedia) {
        float size;
        String message;
        int code;
        long jServiceEndAndGetDuration = -1;
        try {
            jServiceEndAndGetDuration = MonitorKit.INSTANCE.serviceEndAndGetDuration("singleAssetDownloadResult", downloadMedia.getItemKey());
            size = (downloadMedia.getSize() / 1024.0f) / (jServiceEndAndGetDuration / 1000.0f);
        } catch (Exception e) {
            LogHelper.INSTANCE.e("Downloader", String.valueOf(e.getMessage()));
            size = 0.0f;
        }
        if (th == null) {
            message = "success";
            code = 0;
        } else {
            if (th instanceof CancellationException) {
                return;
            }
            if (th instanceof EpError) {
                EpError epError = (EpError) th;
                code = epError.getCode();
                message = epError.getHumanMessage();
            } else {
                message = th.getMessage();
                if (message == null) {
                    message = th.getClass().getCanonicalName();
                }
                code = -1;
            }
        }
        DownloadReport downloadReport = new DownloadReport(0L, code, message, jServiceEndAndGetDuration, downloadMedia.getMd5(), downloadMedia.getSize(), size, downloadMedia.getCloudId(), downloadMedia.getDownloadPass() ? 1 : 0);
        MonitorKit.INSTANCE.download("singleAssetDownloadResult", Long.valueOf(downloadReport.getSpaceId()), Integer.valueOf(downloadReport.getCode()), downloadReport.getMessage(), Long.valueOf(downloadReport.getDurationMs()), downloadReport.getMd5(), Long.valueOf(downloadReport.getFileSize()), Float.valueOf(downloadReport.getSpeed()), String.valueOf(downloadReport.getCloudId()), Integer.valueOf(downloadReport.getDownloadPass()));
    }

    public Downloader(DigestHasher digestHasher, ApiClient apiClient, SdkScope scope) {
        Intrinsics.checkNotNullParameter(digestHasher, "digestHasher");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.digestHasher = digestHasher;
        this.apiClient = apiClient;
        this.scope = scope;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object downloadWithRetry(cn.ever.cloud.android.services.download.DownloadMedia r6, kotlin.jvm.functions.Function1<? super cn.ever.cloud.android.services.task.entity.ItemProgress, kotlin.Unit> r7, kotlin.coroutines.Continuation<? super java.lang.String> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof cn.ever.cloud.android.services.download.Downloader.C2427061
            if (r0 == 0) goto L39
            r4 = r8
            cn.ever.cloud.android.services.download.Downloader$downloadWithRetry$1 r4 = (cn.ever.cloud.android.services.download.Downloader.C2427061) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L39
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L2b
            if (r1 != r0) goto L3f
            java.lang.Object r6 = r4.L$0
            cn.ever.cloud.android.services.download.DownloadMedia r6 = (cn.ever.cloud.android.services.download.DownloadMedia) r6
            kotlin.ResultKt.throwOnFailure(r3)
        L26:
            java.lang.String r0 = r6.getTargetPath()
            return r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.L$0 = r6
            r4.label = r0
            java.lang.Object r0 = r5.downloadAndCheckIntegrity(r6, r7, r4)
            if (r0 != r2) goto L26
            return r2
        L39:
            cn.ever.cloud.android.services.download.Downloader$downloadWithRetry$1 r4 = new cn.ever.cloud.android.services.download.Downloader$downloadWithRetry$1
            r4.<init>(r8)
            goto L12
        L3f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.Downloader.downloadWithRetry(cn.ever.cloud.android.services.download.DownloadMedia, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Result<Long> alreadyDownloaded(String str, long j, String str2) {
        File file = new File(str);
        long j2 = 0;
        if (!file.exists()) {
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" not exists. reset offset.");
            logHelper.i("Downloader", StringBuilderCache.release(sb));
            return Result.Companion.success(0L);
        }
        if (!file.isFile()) {
            Result.Companion companion = Result.Companion;
            ErrorCode errorCode = ErrorCode.CLIENT_DOWNLOAD_PATH_IS_DIRECTORY;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(" is a directory.");
            return companion.failure(new ClientError(errorCode, StringBuilderCache.release(sb2)));
        }
        long length = file.length();
        if (j == length) {
            Result<DigestUtils.HashResult> resultHashMd5AndCrc = this.digestHasher.hashMd5AndCrc(str);
            if (resultHashMd5AndCrc.exceptionOrNull() == null) {
                if (Intrinsics.areEqual(((DigestUtils.HashResult) resultHashMd5AndCrc.getValue()).md5, str2)) {
                    LogHelper logHelper2 = LogHelper.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("target:");
                    sb3.append(str);
                    sb3.append(" already exists");
                    logHelper2.i("Downloader", StringBuilderCache.release(sb3));
                    return Result.Companion.success(Long.valueOf(j));
                }
                LogHelper logHelper3 = LogHelper.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("target:");
                sb4.append(str);
                sb4.append(" exists with same size, but md5 inconsistency");
                logHelper3.i("Downloader", StringBuilderCache.release(sb4));
                return Result.Companion.success(0L);
            }
            LogHelper logHelper4 = LogHelper.INSTANCE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(str);
            sb5.append(" not exists. reset offset.");
            logHelper4.i("Downloader", StringBuilderCache.release(sb5));
            return Result.Companion.success(0L);
        }
        if (length < j) {
            j2 = length;
        }
        LogHelper logHelper5 = LogHelper.INSTANCE;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append(" exists. set offset to ");
        sb6.append(j2);
        sb6.append('.');
        logHelper5.i("Downloader", StringBuilderCache.release(sb6));
        return Result.Companion.success(Long.valueOf(j2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, byte[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object encryptDownloadInternal(final cn.ever.cloud.network.entity.NEncChunk r20, final kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r21, kotlin.coroutines.Continuation<? super byte[]> r22) {
        /*
            r19 = this;
            r3 = r22
            boolean r0 = r3 instanceof cn.ever.cloud.android.services.download.Downloader.C2427091
            r11 = r19
            if (r0 == 0) goto L81
            r7 = r3
            cn.ever.cloud.android.services.download.Downloader$encryptDownloadInternal$1 r7 = (cn.ever.cloud.android.services.download.Downloader.C2427091) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L81
            int r2 = r2 - r1
            r7.label = r2
        L16:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r4 = 0
            r8 = 1
            if (r0 == 0) goto L3a
            if (r0 != r8) goto L87
            java.lang.Object r2 = r7.L$1
            kotlin.jvm.internal.Ref$IntRef r2 = (kotlin.jvm.internal.Ref.IntRef) r2
            java.lang.Object r3 = r7.L$0
            kotlin.jvm.internal.Ref$ObjectRef r3 = (kotlin.jvm.internal.Ref.ObjectRef) r3
            kotlin.ResultKt.throwOnFailure(r1)
        L2f:
            T r1 = r3.element
            byte[] r1 = (byte[]) r1
            int r0 = r2.element
            byte[] r0 = kotlin.collections.ArraysKt.copyOfRange(r1, r4, r0)
            return r0
        L3a:
            kotlin.ResultKt.throwOnFailure(r1)
            r5 = r20
            long r9 = r5.getSize()
            r0 = 2147483647(0x7fffffff, float:NaN)
            long r0 = (long) r0
            int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
            if (r2 > 0) goto L8f
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            long r1 = r5.getSize()
            int r0 = (int) r1
            byte[] r0 = new byte[r0]
            r3.element = r0
            kotlin.jvm.internal.Ref$IntRef r2 = new kotlin.jvm.internal.Ref$IntRef
            r2.<init>()
            r2.element = r4
            java.lang.String r12 = r5.getLink()
            r14 = 0
            cn.ever.cloud.android.services.download.Downloader$encryptDownloadInternal$2 r0 = new cn.ever.cloud.android.services.download.Downloader$encryptDownloadInternal$2
            r1 = r21
            r0.<init>()
            r7.L$0 = r3
            r7.L$1 = r2
            r7.label = r8
            r15 = 0
            java.lang.String r13 = "origin"
            r17 = r0
            r18 = r7
            java.lang.Object r0 = r11.downloadInternal(r12, r13, r14, r15, r17, r18)
            if (r0 != r6) goto L2f
            return r6
        L81:
            cn.ever.cloud.android.services.download.Downloader$encryptDownloadInternal$1 r7 = new cn.ever.cloud.android.services.download.Downloader$encryptDownloadInternal$1
            r7.<init>(r3)
            goto L16
        L87:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L8f:
            cn.ever.cloud.utils.error.ClientError r4 = new cn.ever.cloud.utils.error.ClientError
            cn.ever.cloud.utils.error.ErrorCode r3 = cn.ever.cloud.utils.error.ErrorCode.CLIENT_DOWNLOAD_CHUNK_TO_LARGE
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "chunk="
            r2.append(r0)
            java.lang.String r0 = r5.getLink()
            r2.append(r0)
            java.lang.String r0 = ", size="
            r2.append(r0)
            long r0 = r5.getSize()
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r4.<init>(r3, r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.Downloader.encryptDownloadInternal(cn.ever.cloud.network.entity.NEncChunk, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x034b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object downloadAndCheckIntegrity(cn.ever.cloud.android.services.download.DownloadMedia r31, kotlin.jvm.functions.Function1<? super cn.ever.cloud.android.services.task.entity.ItemProgress, kotlin.Unit> r32, kotlin.coroutines.Continuation<? super kotlin.Unit> r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 979
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.Downloader.downloadAndCheckIntegrity(cn.ever.cloud.android.services.download.DownloadMedia, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Result<Object> decryptAndWriteToFile(String str, byte[] bArr, long j, RandomAccessFile randomAccessFile) {
        Result resultFailure;
        Result.Companion companion;
        AesUtil aesUtil;
        Charset charset;
        LogHelper.INSTANCE.v("Downloader", "decrypt data");
        try {
            companion = Result.Companion;
            aesUtil = AesUtil.INSTANCE;
            charset = Charsets.UTF_8;
        } catch (Throwable th) {
            resultFailure = Result.Companion.failure(th);
        }
        if (str != null) {
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            byte[] bArrDecode = Base64.decode(bytes, 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "Base64.decode(aesKey.toB…eArray(), Base64.DEFAULT)");
            resultFailure = companion.success(aesUtil.decrypt(bArr, bArrDecode));
            Throwable thExceptionOrNull = resultFailure.exceptionOrNull();
            if (thExceptionOrNull == null) {
                byte[] bArr2 = (byte[]) resultFailure.getValue();
                if (bArr2.length != j) {
                    return Result.Companion.failure(new ClientError(ErrorCode.CLIENT_DOWNLOAD_CHUNK_DECRYPT, "decrypt size=" + bArr2.length + ", expect " + j));
                }
                LogHelper.INSTANCE.v("Downloader", "write to file");
                try {
                    Result.Companion companion2 = Result.Companion;
                    randomAccessFile.write(bArr2);
                    companion2.success(Unit.INSTANCE);
                } catch (Throwable th2) {
                    Result.Companion.failure(th2);
                }
                LogHelper.INSTANCE.v("Downloader", "write to file success");
                return Result.Companion.success(new Object());
            }
            return Result.Companion.failure(thExceptionOrNull);
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    public final /* synthetic */ Object directDownload(DownloadMedia downloadMedia, long j, String str, Function1<? super ItemProgress, Unit> function1, Continuation<? super Long> continuation) {
        return directDownloadInternal(str, downloadMedia.getCloudId(), j, ThrottleKt.throttleLatest(300L, this.scope, new ALambdaS28S0200100_13(function1, downloadMedia, j, 0)), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object directDownloadInternal(java.lang.String r15, long r16, long r18, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r20, kotlin.coroutines.Continuation<? super java.lang.Long> r21) throws java.io.IOException {
        /*
            r14 = this;
            r3 = r21
            boolean r0 = r3 instanceof cn.ever.cloud.android.services.download.Downloader.AnonymousClass1
            r6 = r14
            if (r0 == 0) goto L65
            r13 = r3
            cn.ever.cloud.android.services.download.Downloader$directDownloadInternal$1 r13 = (cn.ever.cloud.android.services.download.Downloader.AnonymousClass1) r13
            int r2 = r13.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L65
            int r2 = r2 - r1
            r13.label = r2
        L15:
            java.lang.Object r2 = r13.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r4 = 1
            if (r0 == 0) goto L30
            if (r0 != r4) goto L6b
            java.lang.Object r1 = r13.L$0
            kotlin.jvm.internal.Ref$LongRef r1 = (kotlin.jvm.internal.Ref.LongRef) r1
            kotlin.ResultKt.throwOnFailure(r2)
        L29:
            long r0 = r1.element
            java.lang.Long r0 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r0)
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r2)
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile
            java.io.File r1 = new java.io.File
            r1.<init>(r15)
            java.lang.String r0 = "rw"
            r2.<init>(r1, r0)
            r10 = r18
            r2.seek(r10)
            kotlin.jvm.internal.Ref$LongRef r1 = new kotlin.jvm.internal.Ref$LongRef
            r1.<init>()
            r1.element = r10
            r7 = 0
            java.lang.Long r9 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r16)
            kotlin.jvm.internal.ALambdaS333S0300000_13 r12 = new kotlin.jvm.internal.ALambdaS333S0300000_13
            r0 = 0
            r5 = r20
            r12.<init>(r2, r1, r5, r0)
            r13.L$0 = r1
            r13.label = r4
            java.lang.String r8 = "origin"
            java.lang.Object r0 = r6.downloadInternal(r7, r8, r9, r10, r12, r13)
            if (r0 != r3) goto L29
            return r3
        L65:
            cn.ever.cloud.android.services.download.Downloader$directDownloadInternal$1 r13 = new cn.ever.cloud.android.services.download.Downloader$directDownloadInternal$1
            r13.<init>(r3)
            goto L15
        L6b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.Downloader.directDownloadInternal(java.lang.String, long, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:18:0x0064, B:87:0x005c], limit reached: 99 */
    /* JADX WARN: Path cross not found for [B:87:0x005c, B:18:0x0064], limit reached: 99 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067 A[Catch: all -> 0x0170, TryCatch #0 {all -> 0x0170, blocks: (B:15:0x005c, B:20:0x0067, B:24:0x0096, B:29:0x00a1), top: B:87:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163 A[Catch: all -> 0x016c, TryCatch #3 {all -> 0x016c, blocks: (B:51:0x0156, B:56:0x015f, B:57:0x0162, B:58:0x0163, B:59:0x016b, B:54:0x015d), top: B:92:0x012f, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [cn.ever.cloud.android.services.download.Downloader, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r13v11, types: [byte[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object, kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Object, kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r6v4, types: [kotlin.jvm.internal.Ref$BooleanRef] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0, types: [cn.ever.cloud.android.services.download.Downloader] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v3, types: [int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [int] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x017b -> B:13:0x0058). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x01e6 -> B:13:0x0058). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object downloadInternal(java.lang.String r25, java.lang.String r26, java.lang.Long r27, long r28, kotlin.jvm.functions.Function2<? super byte[], ? super java.lang.Integer, kotlin.Unit> r30, kotlin.coroutines.Continuation<? super kotlin.Unit> r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.Downloader.downloadInternal(java.lang.String, java.lang.String, java.lang.Long, long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d8  */
    /* JADX WARN: Type inference failed for: r6v7, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x01d5 -> B:11:0x0046). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object encryptDownloadChunkToFile(cn.ever.cloud.android.services.download.DownloadMedia r30, long r31, java.lang.String r33, java.util.List<cn.ever.cloud.network.entity.NEncChunk> r34, java.lang.String r35, kotlin.jvm.functions.Function1<? super cn.ever.cloud.android.services.task.entity.ItemProgress, kotlin.Unit> r36, kotlin.coroutines.Continuation<? super cn.ever.cloud.utils.Result<java.lang.Long>> r37) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.Downloader.encryptDownloadChunkToFile(cn.ever.cloud.android.services.download.DownloadMedia, long, java.lang.String, java.util.List, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* synthetic */ java.lang.Object encryptDownload(cn.ever.cloud.android.services.download.DownloadMedia r15, java.lang.String r16, java.util.List<cn.ever.cloud.network.entity.NEncChunk> r17, long r18, long r20, java.lang.String r22, kotlin.jvm.functions.Function1<? super cn.ever.cloud.android.services.task.entity.ItemProgress, kotlin.Unit> r23, kotlin.coroutines.Continuation<? super java.lang.Long> r24) throws java.lang.Throwable {
        /*
            r14 = this;
            r3 = r24
            r10 = r17
            boolean r0 = r3 instanceof cn.ever.cloud.android.services.download.Downloader.C2427071
            r5 = r14
            if (r0 == 0) goto L66
            r13 = r3
            cn.ever.cloud.android.services.download.Downloader$encryptDownload$1 r13 = (cn.ever.cloud.android.services.download.Downloader.C2427071) r13
            int r2 = r13.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L66
            int r2 = r2 - r1
            r13.label = r2
        L17:
            java.lang.Object r1 = r13.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r3 = 1
            if (r0 == 0) goto L2e
            if (r0 != r3) goto L6c
            kotlin.ResultKt.throwOnFailure(r1)
        L27:
            cn.ever.cloud.utils.Result r1 = (cn.ever.cloud.utils.Result) r1
            java.lang.Object r0 = cn.ever.cloud.utils.ResultKt.getOrThrow(r1)
            return r0
        L2e:
            kotlin.ResultKt.throwOnFailure(r1)
            boolean r0 = r5.validateChunksOrder(r10)
            if (r0 != 0) goto L49
            cn.ever.cloud.utils.LogHelper r2 = cn.ever.cloud.utils.LogHelper.INSTANCE
            java.lang.String r1 = "Downloader"
            java.lang.String r0 = "chunks order error, resort."
            r2.e(r1, r0)
            cn.ever.cloud.android.services.download.Downloader$encryptDownload$$inlined$sortedBy$1 r0 = new cn.ever.cloud.android.services.download.Downloader$encryptDownload$$inlined$sortedBy$1
            r0.<init>()
            java.util.List r10 = kotlin.collections.CollectionsKt.sortedWith(r10, r0)
        L49:
            r0 = r18
            boolean r0 = r5.validateChunksCompletion(r10, r0)
            r6 = r15
            if (r0 == 0) goto L74
            r7 = r20
            r5.rectifyAlreadyDownloaded(r10, r7)
            r13.label = r3
            r12 = r23
            r11 = r22
            r9 = r16
            java.lang.Object r1 = r5.encryptDownloadChunkToFile(r6, r7, r9, r10, r11, r12, r13)
            if (r1 != r4) goto L27
            return r4
        L66:
            cn.ever.cloud.android.services.download.Downloader$encryptDownload$1 r13 = new cn.ever.cloud.android.services.download.Downloader$encryptDownload$1
            r13.<init>(r3)
            goto L17
        L6c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L74:
            cn.ever.cloud.utils.error.ClientError r3 = new cn.ever.cloud.utils.error.ClientError
            cn.ever.cloud.utils.error.ErrorCode r2 = cn.ever.cloud.utils.error.ErrorCode.CLIENT_DOWNLOAD_CHUNK_INCOMPLETE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "media="
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r2, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.download.Downloader.encryptDownload(cn.ever.cloud.android.services.download.DownloadMedia, java.lang.String, java.util.List, long, long, java.lang.String, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
