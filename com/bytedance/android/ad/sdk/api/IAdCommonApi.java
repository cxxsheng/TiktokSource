package com.bytedance.android.ad.sdk.api;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public interface IAdCommonApi {
    @GET
    Call<String> doGet(@Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @AddCommonParam boolean z);

    @GET
    Call<String> doGet(@Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @AddCommonParam boolean z, @ExtraInfo Object obj);

    @FormUrlEncoded
    @POST
    Call<String> doPostForm(@Url String str, @FieldMap(encode = true) Map<String, String> map, @QueryMap(encode = true) Map<String, String> map2, @HeaderList List<Header> list, @AddCommonParam boolean z);

    @FormUrlEncoded
    @POST
    Call<String> doPostForm(@Url String str, @FieldMap(encode = true) Map<String, String> map, @QueryMap(encode = true) Map<String, String> map2, @HeaderList List<Header> list, @AddCommonParam boolean z, @ExtraInfo Object obj);

    @POST
    Call<String> doPostJson(@Url String str, @Body JsonObject jsonObject, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @AddCommonParam boolean z);

    @POST
    Call<String> doPostJson(@Url String str, @Body JsonObject jsonObject, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @AddCommonParam boolean z, @ExtraInfo Object obj);

    @GET
    @Streaming
    Call<TypedInput> downloadFile(@Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @AddCommonParam boolean z);

    @GET
    @Streaming
    Call<TypedInput> downloadFile(@Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @AddCommonParam boolean z, @ExtraInfo Object obj);
}
