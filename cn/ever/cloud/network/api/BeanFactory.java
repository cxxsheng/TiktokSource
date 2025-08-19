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

/* loaded from: classes6.dex */
public final class BeanFactory {
    public static final BeanFactory INSTANCE = new BeanFactory();

    public final ApiBean<NGetAssetEncRequest, NGetAssetEncResponse> getAssetEnc() {
        return new ApiBean<>(new MethodVersionConfig().ofGetAssetEnc(), "GetAssetEnc", NGetAssetEncRequest.class, NGetAssetEncResponse.class);
    }

    public final ApiBean<NGetUpdatesRequest, NGetUpdatesResponse> getUpdates() {
        return new ApiBean<>(new MethodVersionConfig().ofGetUpdates(), "GetUpdates", NGetUpdatesRequest.class, NGetUpdatesResponse.class);
    }

    public final ApiBean<NGetVideoPlayerRequest, NGetVideoPlayerResponse> getVideoPlayer() {
        return new ApiBean<>(new MethodVersionConfig().ofGetVideoPlayer(), "GetVideoPlayer", NGetVideoPlayerRequest.class, NGetVideoPlayerResponse.class);
    }

    public final ApiBean<NPostSyncCommandRequest, NPostSyncCommandResponse> postSyncCommand() {
        return new ApiBean<>(new MethodVersionConfig().ofPostSyncCommand(), "PostSyncCommand", NPostSyncCommandRequest.class, NPostSyncCommandResponse.class);
    }

    public final ApiBean<NUploadCompleteRequest, NUploadCompleteResponse> uploadComplete() {
        return new ApiBean<>(new MethodVersionConfig().ofUploadComplete(), "UploadComplete", NUploadCompleteRequest.class, NUploadCompleteResponse.class);
    }

    public final ApiBean<NUploadStateRequest, NUploadStateResponse> uploadState() {
        return new ApiBean<>(new MethodVersionConfig().ofUploadState(), "UploadState", NUploadStateRequest.class, NUploadStateResponse.class);
    }
}
