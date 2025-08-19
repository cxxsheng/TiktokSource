package cn.ever.cloud.network_impl.api;

import cn.ever.cloud.network.entity.NUploadChunkResponse;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.Map;

/* loaded from: classes6.dex */
public interface RetrofitUploadApi {
    @Headers({"Content-Type:application/octet-stream"})
    @POST("/sf/{sf}/v4/UploadChunk")
    Call<NUploadChunkResponse> uploadChunk(@Path("sf") String str, @Body TypedOutput typedOutput, @QueryMap Map<String, String> map);
}
