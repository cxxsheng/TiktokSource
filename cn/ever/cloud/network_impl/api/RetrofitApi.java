package cn.ever.cloud.network_impl.api;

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
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;

/* loaded from: classes6.dex */
public interface RetrofitApi {
    @Headers({"Content-Type:application/json"})
    @POST("/sf/{sf}/{method}")
    Call<NGetAssetEncResponse> getAssetEnc(@Path("sf") String str, @Path(encode = false, value = "method") String str2, @Body NGetAssetEncRequest nGetAssetEncRequest);

    @Headers({"Content-Type:application/json"})
    @POST("/sf/{sf}/{method}")
    Call<NGetUpdatesResponse> getUpdates(@Path("sf") String str, @Path(encode = false, value = "method") String str2, @Body NGetUpdatesRequest nGetUpdatesRequest);

    @Headers({"Content-Type:application/json"})
    @POST("/sf/{sf}/{method}")
    Call<NGetVideoPlayerResponse> getVideoPlayer(@Path("sf") String str, @Path(encode = false, value = "method") String str2, @Body NGetVideoPlayerRequest nGetVideoPlayerRequest);

    @Headers({"Content-Type:application/json"})
    @POST("/sf/{sf}/{method}")
    Call<NPostSyncCommandResponse> postSyncCommand(@Path("sf") String str, @Path(encode = false, value = "method") String str2, @Body NPostSyncCommandRequest nPostSyncCommandRequest);

    @Headers({"Content-Type:application/json"})
    @POST("/sf/{sf}/{method}")
    Call<NUploadCompleteResponse> uploadComplete(@Path("sf") String str, @Path(encode = false, value = "method") String str2, @Body NUploadCompleteRequest nUploadCompleteRequest);

    @Headers({"Content-Type:application/json"})
    @POST("/sf/{sf}/{method}")
    Call<NUploadStateResponse> uploadState(@Path("sf") String str, @Path(encode = false, value = "method") String str2, @Body NUploadStateRequest nUploadStateRequest);
}
