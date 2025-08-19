package com.bytedance.android.gamecp.common.network.net;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface ILiveApi {
    @FormUrlEncoded
    @POST
    Call<TypedInput> doPost(@Url String str, @HeaderList List<Header> list, @FieldMap Map<String, String> map);

    @GET
    @Streaming
    Call<TypedInput> downloadFile(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @GET
    Call<TypedInput> get(@Url String str, @HeaderList List<Header> list);

    @GET
    Call<TypedInput> get(@Url String str, @HeaderList List<Header> list, @AddCommonParam Boolean bool);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderList List<Header> list);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderList List<Header> list, @AddCommonParam Boolean bool);

    @POST
    Call<TypedInput> postMultiPart(@MaxLength int i, @Url String str, @HeaderList List<Header> list, @Body TypedOutput typedOutput);
}
