package cn.ever.cloud.network_impl.api;

import cn.ever.cloud.network.api.ApiBundle;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.network.api.BeanFactory;
import cn.ever.cloud.network.entity.NGetAssetEncRequest;
import cn.ever.cloud.network.entity.NGetAssetEncResponse;
import cn.ever.cloud.network.entity.NGetUpdatesRequest;
import cn.ever.cloud.network.entity.NGetUpdatesResponse;
import cn.ever.cloud.network.entity.NGetVideoPlayerRequest;
import cn.ever.cloud.network.entity.NGetVideoPlayerResponse;
import cn.ever.cloud.network.entity.NPostSyncCommandRequest;
import cn.ever.cloud.network.entity.NPostSyncCommandResponse;
import cn.ever.cloud.network.entity.NUploadChunkRequest;
import cn.ever.cloud.network.entity.NUploadChunkResponse;
import cn.ever.cloud.network.entity.NUploadCompleteRequest;
import cn.ever.cloud.network.entity.NUploadCompleteResponse;
import cn.ever.cloud.network.entity.NUploadStateRequest;
import cn.ever.cloud.network.entity.NUploadStateResponse;
import cn.ever.cloud.network.retrofit.NetTypedOutput;
import cn.ever.cloud.network_impl.DataConverterKt;
import cn.ever.cloud.network_impl.NetworkHelperKt;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.ttnet.utils.RetrofitUtils;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ApiClientImpl implements ApiClient {
    public final ApiBundle apiBundle;
    public final ApiExecutor apiExecutor;
    public final RetrofitDownloadApi downloadService;
    public final Retrofit retrofit;
    public final RetrofitApi service;
    public final RetrofitUploadApi uploadService;

    @DebugMetadata(c = "cn.ever.cloud.network_impl.api.ApiClientImpl", f = "ApiClientImpl.kt", i = {}, l = {140}, m = "streamDownload", n = {}, s = {})
    /* renamed from: cn.ever.cloud.network_impl.api.ApiClientImpl$streamDownload$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ApiClientImpl.this.streamDownload(null, 0L, null, this);
        }
    }

    @DebugMetadata(c = "cn.ever.cloud.network_impl.api.ApiClientImpl", f = "ApiClientImpl.kt", i = {}, l = {152}, m = "streamDownload", n = {}, s = {})
    /* renamed from: cn.ever.cloud.network_impl.api.ApiClientImpl$streamDownload$2, reason: invalid class name */
    public static final class AnonymousClass2 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass2(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ApiClientImpl.this.streamDownload(null, 0L, 0L, null, this);
        }
    }

    @Override // cn.ever.cloud.network.api.ApiClient
    public Object getAssetEnc(NGetAssetEncRequest nGetAssetEncRequest, Continuation<? super NGetAssetEncResponse> continuation) {
        return this.apiExecutor.execute(this.service.getAssetEnc(this.apiBundle.getSourceFrom(), BeanFactory.INSTANCE.getAssetEnc().getPath(), nGetAssetEncRequest), continuation);
    }

    @Override // cn.ever.cloud.network.api.ApiClient
    public Object getUpdates(NGetUpdatesRequest nGetUpdatesRequest, Continuation<? super NGetUpdatesResponse> continuation) {
        return this.apiExecutor.execute(this.service.getUpdates(this.apiBundle.getSourceFrom(), BeanFactory.INSTANCE.getUpdates().getPath(), nGetUpdatesRequest), continuation);
    }

    @Override // cn.ever.cloud.network.api.ApiClient
    public Object getVideoPlayer(NGetVideoPlayerRequest nGetVideoPlayerRequest, Continuation<? super NGetVideoPlayerResponse> continuation) {
        return this.apiExecutor.execute(this.service.getVideoPlayer(this.apiBundle.getSourceFrom(), BeanFactory.INSTANCE.getVideoPlayer().getPath(), nGetVideoPlayerRequest), continuation);
    }

    @Override // cn.ever.cloud.network.api.ApiClient
    public Object postSyncCommand(NPostSyncCommandRequest nPostSyncCommandRequest, Continuation<? super NPostSyncCommandResponse> continuation) {
        return this.apiExecutor.execute(this.service.postSyncCommand(this.apiBundle.getSourceFrom(), BeanFactory.INSTANCE.postSyncCommand().getPath(), nPostSyncCommandRequest), continuation);
    }

    @Override // cn.ever.cloud.network.api.ApiClient
    public Object uploadComplete(NUploadCompleteRequest nUploadCompleteRequest, Continuation<? super NUploadCompleteResponse> continuation) {
        return this.apiExecutor.execute(this.service.uploadComplete(this.apiBundle.getSourceFrom(), BeanFactory.INSTANCE.uploadComplete().getPath(), nUploadCompleteRequest), continuation);
    }

    @Override // cn.ever.cloud.network.api.ApiClient
    public Object uploadState(NUploadStateRequest nUploadStateRequest, Continuation<? super NUploadStateResponse> continuation) {
        return this.apiExecutor.execute(this.service.uploadState(this.apiBundle.getSourceFrom(), BeanFactory.INSTANCE.uploadState().getPath(), nUploadStateRequest), continuation);
    }

    @Override // cn.ever.cloud.network.api.UploadApi
    public Object uploadChunk(NetTypedOutput netTypedOutput, NUploadChunkRequest nUploadChunkRequest, Continuation<? super NUploadChunkResponse> continuation) {
        return this.apiExecutor.execute(this.uploadService.uploadChunk(this.apiBundle.getSourceFrom(), NetworkHelperKt.toTypedOutput(netTypedOutput), DataConverterKt.toQueryMap(nUploadChunkRequest)), continuation);
    }

    public ApiClientImpl(ApiBundle apiBundle, Retrofit retrofit, ApiExecutor apiExecutor) {
        Intrinsics.checkNotNullParameter(apiBundle, "apiBundle");
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Intrinsics.checkNotNullParameter(apiExecutor, "apiExecutor");
        this.apiBundle = apiBundle;
        this.retrofit = retrofit;
        this.apiExecutor = apiExecutor;
        this.service = (RetrofitApi) RetrofitUtils.createService(retrofit, RetrofitApi.class);
        this.uploadService = (RetrofitUploadApi) RetrofitUtils.createService(retrofit, RetrofitUploadApi.class);
        this.downloadService = (RetrofitDownloadApi) RetrofitUtils.createService(retrofit, RetrofitDownloadApi.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    @Override // cn.ever.cloud.network.api.DownloadApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object streamDownload(java.lang.String r7, long r8, java.lang.Long r10, kotlin.coroutines.Continuation<? super cn.ever.cloud.network.retrofit.NetTypedInput> r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof cn.ever.cloud.network_impl.api.ApiClientImpl.AnonymousClass1
            if (r0 == 0) goto L64
            r4 = r11
            cn.ever.cloud.network_impl.api.ApiClientImpl$streamDownload$1 r4 = (cn.ever.cloud.network_impl.api.ApiClientImpl.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L64
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L6a
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            com.bytedance.retrofit2.mime.TypedInput r1 = (com.bytedance.retrofit2.mime.TypedInput) r1
            cn.ever.cloud.network.retrofit.NetTypedInput r0 = cn.ever.cloud.network_impl.NetworkHelperKt.toNetTypedInput(r1)
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.bytedance.retrofit2.client.Header r2 = new com.bytedance.retrofit2.client.Header
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bytes="
            r1.append(r0)
            r1.append(r8)
            r0 = 45
            r1.append(r0)
            if (r10 != 0) goto L43
            java.lang.String r10 = ""
        L43:
            r1.append(r10)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "Range"
            r2.<init>(r0, r1)
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            cn.ever.cloud.network_impl.api.ApiExecutor r1 = r6.apiExecutor
            cn.ever.cloud.network_impl.api.RetrofitDownloadApi r0 = r6.downloadService
            com.bytedance.retrofit2.Call r0 = r0.download(r7, r2)
            r4.label = r3
            java.lang.Object r1 = r1.execute(r0, r4)
            if (r1 != r5) goto L22
            return r5
        L64:
            cn.ever.cloud.network_impl.api.ApiClientImpl$streamDownload$1 r4 = new cn.ever.cloud.network_impl.api.ApiClientImpl$streamDownload$1
            r4.<init>(r11)
            goto L12
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.network_impl.api.ApiClientImpl.streamDownload(java.lang.String, long, java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    @Override // cn.ever.cloud.network.api.DownloadApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object streamDownload(java.lang.String r7, long r8, long r10, java.lang.Long r12, kotlin.coroutines.Continuation<? super cn.ever.cloud.network.retrofit.NetTypedInput> r13) {
        /*
            r6 = this;
            boolean r0 = r13 instanceof cn.ever.cloud.network_impl.api.ApiClientImpl.AnonymousClass2
            if (r0 == 0) goto L64
            r4 = r13
            cn.ever.cloud.network_impl.api.ApiClientImpl$streamDownload$2 r4 = (cn.ever.cloud.network_impl.api.ApiClientImpl.AnonymousClass2) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L64
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r3 = 1
            if (r0 == 0) goto L29
            if (r0 != r3) goto L6a
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            com.bytedance.retrofit2.mime.TypedInput r1 = (com.bytedance.retrofit2.mime.TypedInput) r1
            cn.ever.cloud.network.retrofit.NetTypedInput r0 = cn.ever.cloud.network_impl.NetworkHelperKt.toNetTypedInput(r1)
            return r0
        L29:
            kotlin.ResultKt.throwOnFailure(r1)
            com.bytedance.retrofit2.client.Header r2 = new com.bytedance.retrofit2.client.Header
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bytes="
            r1.append(r0)
            r1.append(r10)
            r0 = 45
            r1.append(r0)
            if (r12 != 0) goto L43
            java.lang.String r12 = ""
        L43:
            r1.append(r12)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "Range"
            r2.<init>(r0, r1)
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            cn.ever.cloud.network_impl.api.ApiExecutor r1 = r6.apiExecutor
            cn.ever.cloud.network_impl.api.RetrofitDownloadApi r0 = r6.downloadService
            com.bytedance.retrofit2.Call r0 = r0.download(r7, r8, r2)
            r4.label = r3
            java.lang.Object r1 = r1.execute(r0, r4)
            if (r1 != r5) goto L22
            return r5
        L64:
            cn.ever.cloud.network_impl.api.ApiClientImpl$streamDownload$2 r4 = new cn.ever.cloud.network_impl.api.ApiClientImpl$streamDownload$2
            r4.<init>(r13)
            goto L12
        L6a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.network_impl.api.ApiClientImpl.streamDownload(java.lang.String, long, long, java.lang.Long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
