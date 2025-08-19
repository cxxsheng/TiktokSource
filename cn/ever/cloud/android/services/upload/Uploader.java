package cn.ever.cloud.android.services.upload;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.coroutine.SdkScope;
import cn.ever.cloud.android.repo.ToDelAssetRepository;
import cn.ever.cloud.android.runtime.DigestHasher;
import cn.ever.cloud.android.runtime.RuntimeExtManager;
import cn.ever.cloud.android.runtime.SandboxManager;
import cn.ever.cloud.android.services.task.entity.ItemProgress;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.network.retrofit.NetTypedOutput;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.Result;
import cn.ever.cloud.utils.ThrottleKt;
import cn.ever.cloud.utils.error.ClientError;
import cn.ever.cloud.utils.error.EpError;
import cn.ever.cloud.utils.error.ErrorCode;
import cn.ever.cloud.utils.monitor.MonitorKit;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.JobKt;

/* loaded from: classes6.dex */
public final class Uploader {
    public static final Companion Companion = new Companion();
    public final ApiClient apiClient;
    public final DigestHasher hasher;
    public final ToDelAssetRepository repo;
    public final RuntimeExtManager runtimeExtManager;
    public final SandboxManager sandboxManager;
    public final SdkScope scope;
    public final MediaUploadCompleter uploadCompleter;
    public final UploadGuard uploadGuard;

    public static final class Companion {
    }

    public static final class UploadReport {
        public final int code;
        public final long durationMs;
        public final String message;
        public final long spaceId;
        public final float speed;
        public final int uploadPass;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.spaceId), Integer.valueOf(this.code), this.message, Long.valueOf(this.durationMs), Float.valueOf(this.speed), Integer.valueOf(this.uploadPass)};
        }

        public final UploadReport copy(long j, int i, String str, long j2, float f, int i2) {
            return new UploadReport(j, i, str, j2, f, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof UploadReport) {
                return CheckNpe.checkEqual(((UploadReport) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("Uploader$UploadReport:%s,%s,%s,%s,%s,%s", getObjects());
        }

        public final int getCode() {
            return this.code;
        }

        public final long getDurationMs() {
            return this.durationMs;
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

        public final int getUploadPass() {
            return this.uploadPass;
        }

        public UploadReport(long j, int i, String str, long j2, float f, int i2) {
            this.spaceId = j;
            this.code = i;
            this.message = str;
            this.durationMs = j2;
            this.speed = f;
            this.uploadPass = i2;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.upload.Uploader$uploadWithGuardPath$2", f = "Uploader.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.services.upload.Uploader$uploadWithGuardPath$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
        public final /* synthetic */ UploadMedia $media;
        public final /* synthetic */ Function1 $progressFn;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(UploadMedia uploadMedia, Function1 function1, Continuation continuation) {
            super(1, continuation);
            this.$media = uploadMedia;
            this.$progressFn = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return Uploader.this.new AnonymousClass2(this.$media, this.$progressFn, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Long> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws IOException {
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
                Uploader uploader = Uploader.this;
                UploadMedia uploadMedia = this.$media;
                Function1<? super ItemProgress, Unit> function1ThrottleLatest = ThrottleKt.throttleLatest(500L, uploader.scope, this.$progressFn);
                this.label = 1;
                obj = uploader.upload(uploadMedia, function1ThrottleLatest, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return obj;
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.upload.Uploader$upload$3", f = "Uploader.kt", i = {1, 1, 1, 2}, l = {82, 119, 141, 144}, m = "invokeSuspend", n = {"uploadState", "uploadedSize", "chunkSplit", "completeExtra"}, s = {"L$0", "L$1", "L$3", "L$0"})
    /* renamed from: cn.ever.cloud.android.services.upload.Uploader$upload$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function1<Continuation<? super Long>, Object> {
        public final /* synthetic */ UploadSandboxEnv $env;
        public final /* synthetic */ UploadMedia $media;
        public final /* synthetic */ Function1 $progressFn;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(UploadSandboxEnv uploadSandboxEnv, Function1 function1, UploadMedia uploadMedia, Continuation continuation) {
            super(1, continuation);
            this.$env = uploadSandboxEnv;
            this.$progressFn = function1;
            this.$media = uploadMedia;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> completion) {
            Intrinsics.checkNotNullParameter(completion, "completion");
            return Uploader.this.new AnonymousClass3(this.$env, this.$progressFn, this.$media, completion);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Long> continuation) {
            return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x015c  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x017a  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0255  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0309 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x015c -> B:30:0x0174). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x01f7 -> B:38:0x0211). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r31) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 821
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.upload.Uploader.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final String str(UploadMedia uploadMedia, UploadSandboxEnv uploadSandboxEnv) {
        String md5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("media={assetId=");
        sb.append(uploadMedia.getAssetId());
        sb.append("}, path=");
        String path = uploadMedia.getPath();
        if (path == null) {
            path = uploadMedia.getUri();
        }
        sb.append(path);
        sb.append(", itemKey=");
        sb.append(uploadMedia.getItemKey());
        sb.append(", md5=");
        if (uploadSandboxEnv != null) {
            md5 = uploadSandboxEnv.getMd5();
        } else {
            md5 = null;
        }
        sb.append(md5);
        return StringBuilderCache.release(sb);
    }

    public final Object uploadWithGuardPath(UploadMedia uploadMedia, Function1<? super ItemProgress, Unit> function1, Continuation<? super Long> continuation) {
        String path = uploadMedia.getPath();
        if (path == null && (path = uploadMedia.getUri()) == null) {
            path = "";
        }
        return this.uploadGuard.runInGuard(path, new AnonymousClass2(uploadMedia, function1, null), continuation);
    }

    public final Object upload(UploadMedia uploadMedia, Function1<? super ItemProgress, Unit> function1, Continuation<? super Long> continuation) throws IOException {
        MonitorKit.INSTANCE.serviceStart("singleAssetBackupResult", uploadMedia.getItemKey());
        try {
            UploadSandboxEnv uploadSandboxEnvPrepareUploadSandbox = this.sandboxManager.prepareUploadSandbox(uploadMedia);
            JobKt.getJob(continuation.getContext()).invokeOnCompletion(new ALambdaS236S0300000_13(this, uploadSandboxEnvPrepareUploadSandbox, uploadMedia, 2));
            LogHelper logHelper = LogHelper.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start upload: ");
            sb.append(str(uploadMedia, uploadSandboxEnvPrepareUploadSandbox));
            logHelper.i("Uploader", StringBuilderCache.release(sb));
            return this.uploadGuard.runInGuard(uploadSandboxEnvPrepareUploadSandbox.getMd5(), new AnonymousClass3(uploadSandboxEnvPrepareUploadSandbox, function1, uploadMedia, null), continuation);
        } catch (FileNotFoundException e) {
            LogHelper logHelper2 = LogHelper.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sandbox manager prepare upload env occured err: ");
            sb2.append(e.getMessage());
            logHelper2.e("Uploader", StringBuilderCache.release(sb2));
            throw ClientError.Companion.toClientError(ErrorCode.CLIENT_UPLOAD_FILE_NOT_EXISTS);
        }
    }

    public final void monitorBackup(Throwable th, UploadSandboxEnv uploadSandboxEnv, UploadMedia uploadMedia) {
        float size;
        String message;
        int code;
        long jServiceEndAndGetDuration = -1;
        try {
            jServiceEndAndGetDuration = MonitorKit.INSTANCE.serviceEndAndGetDuration("singleAssetBackupResult", uploadMedia.getItemKey());
            size = (uploadSandboxEnv.getSize() / 1024.0f) / (jServiceEndAndGetDuration / 1000.0f);
        } catch (Exception e) {
            LogHelper.INSTANCE.e("Uploader", String.valueOf(e.getMessage()));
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
        UploadReport uploadReport = new UploadReport(0L, code, message, jServiceEndAndGetDuration, size, uploadSandboxEnv.getUploadPass() ? 1 : 0);
        MonitorKit.INSTANCE.backup("singleAssetBackupResult", Long.valueOf(uploadReport.getSpaceId()), Integer.valueOf(uploadReport.getCode()), uploadReport.getMessage(), Long.valueOf(uploadReport.getDurationMs()), Float.valueOf(uploadReport.getSpeed()), Integer.valueOf(uploadReport.getUploadPass()));
    }

    public final NetTypedOutput createNewTypedOutput(String str, long j, long j2, Function1<? super Long, Unit> function1) {
        return new NetTypedOutput(j, j2, str, function1) { // from class: cn.ever.cloud.android.services.upload.Uploader.createNewTypedOutput.1
            public final /* synthetic */ long $length;
            public final /* synthetic */ long $offset;
            public final /* synthetic */ String $path;
            public final /* synthetic */ Function1 $progressFn;
            public final File file;
            public final String fileName;

            @Override // cn.ever.cloud.network.retrofit.NetTypedOutput
            public long length() {
                return -1L;
            }

            @Override // cn.ever.cloud.network.retrofit.NetTypedOutput
            public String mimeType() {
                return null;
            }

            @Override // cn.ever.cloud.network.retrofit.NetTypedOutput
            public String fileName() {
                return this.fileName;
            }

            public final File getFile() {
                return this.file;
            }

            public final String getFileName() {
                return this.fileName;
            }

            @Override // cn.ever.cloud.network.retrofit.NetTypedOutput
            public void writeTo(OutputStream outputStream) throws IOException {
                Result resultFailure;
                try {
                    resultFailure = Result.Companion.success(new RandomAccessFile(this.file, "r"));
                } catch (Throwable th) {
                    resultFailure = Result.Companion.failure(th);
                }
                if (resultFailure.isSuccess()) {
                    RandomAccessFile randomAccessFile = (RandomAccessFile) resultFailure.getValue();
                    randomAccessFile.seek(this.$offset);
                    long j3 = this.$length;
                    int i = 1048576;
                    long j4 = 1048576;
                    if (0 <= j3 && j4 > j3) {
                        i = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                    } else {
                        try {
                            long j5 = 10485760;
                            if (j4 <= j3 && j5 > j3) {
                                i = 131072;
                            } else {
                                long j6 = 52428800;
                                if (j5 <= j3 && j6 > j3) {
                                    i = 524288;
                                }
                            }
                        } catch (Throwable th2) {
                            LogHelper logHelper = LogHelper.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("read file input stream error: path=");
                            sb.append(this.$path);
                            sb.append(", error=");
                            sb.append(th2);
                            logHelper.e("Uploader", StringBuilderCache.release(sb));
                            if (th2 instanceof IOException) {
                                throw ClientError.Companion.toClientError(ErrorCode.CLIENT_UPLOAD_FILE_NOT_EXISTS);
                            }
                            throw th2;
                        }
                    }
                    byte[] bArr = new byte[i];
                    while (true) {
                        int i2 = randomAccessFile.read(bArr, 0, Math.min(i, (int) j3));
                        if (i2 <= 0) {
                            LogHelper logHelper2 = LogHelper.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("read size=");
                            sb2.append(i2);
                            sb2.append(" <= 0, break");
                            logHelper2.v("Uploader", StringBuilderCache.release(sb2));
                            break;
                        }
                        LogHelper logHelper3 = LogHelper.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("read size=");
                        sb3.append(i2);
                        logHelper3.v("Uploader", StringBuilderCache.release(sb3));
                        if (outputStream != null) {
                            outputStream.write(bArr, 0, i2);
                        }
                        j3 -= i2;
                        this.$progressFn.invoke(Long.valueOf(this.$length - j3));
                        if (j3 <= 0) {
                            break;
                        }
                    }
                }
                Throwable thExceptionOrNull = resultFailure.exceptionOrNull();
                if (thExceptionOrNull == null) {
                    return;
                }
                LogHelper logHelper4 = LogHelper.INSTANCE;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("open file error: path=");
                sb4.append(this.$path);
                sb4.append(", error=");
                sb4.append(thExceptionOrNull);
                logHelper4.e("Uploader", StringBuilderCache.release(sb4));
                throw ClientError.Companion.toClientError(ErrorCode.CLIENT_UPLOAD_FILE_NOT_EXISTS);
            }

            {
                this.$path = str;
                this.$progressFn = function1;
                File file = new File(str);
                this.file = file;
                this.fileName = file.getName();
            }
        };
    }

    public Uploader(ApiClient apiClient, DigestHasher hasher, SandboxManager sandboxManager, MediaUploadCompleter uploadCompleter, SdkScope scope, UploadGuard uploadGuard, RuntimeExtManager runtimeExtManager, ToDelAssetRepository repo) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(hasher, "hasher");
        Intrinsics.checkNotNullParameter(sandboxManager, "sandboxManager");
        Intrinsics.checkNotNullParameter(uploadCompleter, "uploadCompleter");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(uploadGuard, "uploadGuard");
        Intrinsics.checkNotNullParameter(runtimeExtManager, "runtimeExtManager");
        Intrinsics.checkNotNullParameter(repo, "repo");
        this.apiClient = apiClient;
        this.hasher = hasher;
        this.sandboxManager = sandboxManager;
        this.uploadCompleter = uploadCompleter;
        this.scope = scope;
        this.uploadGuard = uploadGuard;
        this.runtimeExtManager = runtimeExtManager;
        this.repo = repo;
    }
}
