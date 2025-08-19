package cn.ever.cloud.network.api;

import cn.ever.cloud.network.entity.NGetAssetEncRequest;
import cn.ever.cloud.network.entity.NGetAssetEncResponse;
import cn.ever.cloud.network.entity.NGetUpdatesRequest;
import cn.ever.cloud.network.entity.NGetUpdatesResponse;
import cn.ever.cloud.network.entity.NGetVideoPlayerRequest;
import cn.ever.cloud.network.entity.NGetVideoPlayerResponse;
import cn.ever.cloud.network.entity.NPostSyncCommandRequest;
import cn.ever.cloud.network.entity.NPostSyncCommandResponse;
import cn.ever.cloud.network.entity.NUploadCompleteRequest;
import cn.ever.cloud.network.entity.NUploadCompleteResponse;
import cn.ever.cloud.network.entity.NUploadStateRequest;
import cn.ever.cloud.network.entity.NUploadStateResponse;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public interface ApiClient extends UploadApi, DownloadApi {
    Object getAssetEnc(NGetAssetEncRequest nGetAssetEncRequest, Continuation<? super NGetAssetEncResponse> continuation);

    Object getUpdates(NGetUpdatesRequest nGetUpdatesRequest, Continuation<? super NGetUpdatesResponse> continuation);

    Object getVideoPlayer(NGetVideoPlayerRequest nGetVideoPlayerRequest, Continuation<? super NGetVideoPlayerResponse> continuation);

    Object postSyncCommand(NPostSyncCommandRequest nPostSyncCommandRequest, Continuation<? super NPostSyncCommandResponse> continuation);

    Object uploadComplete(NUploadCompleteRequest nUploadCompleteRequest, Continuation<? super NUploadCompleteResponse> continuation);

    Object uploadState(NUploadStateRequest nUploadStateRequest, Continuation<? super NUploadStateResponse> continuation);
}
