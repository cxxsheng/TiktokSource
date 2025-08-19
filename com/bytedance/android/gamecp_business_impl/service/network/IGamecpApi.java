package com.bytedance.android.gamecp_business_impl.service.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderMap;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IGamecpApi {
    @GET
    @Streaming
    Call<TypedInput> downloadFile(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @HeaderMap Map<String, String> map, @ExtraInfo Object obj);

    @GET
    Call<TypedInput> get(@Url String str, @HeaderMap Map<String, String> map);

    @GET
    Call<TypedInput> get(@Url String str, @HeaderMap Map<String, String> map, @AddCommonParam Boolean bool);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderMap Map<String, String> map);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderMap Map<String, String> map, @AddCommonParam Boolean bool);

    @POST
    Call<TypedInput> postMultiPart(@MaxLength int i, @Url String str, @HeaderMap Map<String, String> map, @Body TypedOutput typedOutput);
}
