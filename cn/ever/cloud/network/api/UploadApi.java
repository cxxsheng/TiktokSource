package cn.ever.cloud.network.api;

import cn.ever.cloud.network.entity.NUploadChunkRequest;
import cn.ever.cloud.network.entity.NUploadChunkResponse;
import cn.ever.cloud.network.retrofit.NetTypedOutput;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public interface UploadApi {
    Object uploadChunk(NetTypedOutput netTypedOutput, NUploadChunkRequest nUploadChunkRequest, Continuation<? super NUploadChunkResponse> continuation);
}
