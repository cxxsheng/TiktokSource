package com.bytedance.android.ad.sheo.dev.net;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.ExtraInfo;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HEAD;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public interface IBaseRuntimeTTNetApi {
    @GET
    Call<TypedInput> doGetForStream(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @GET
    Call<String> doGetForString(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @HEAD
    @Streaming
    Call<String> doHead(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @POST
    Call<TypedInput> doPostForStream(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap Map<String, String> map, @HeaderList List<Header> list, @Body TypedOutput typedOutput, @ExtraInfo Object obj);

    @FormUrlEncoded
    @POST
    Call<TypedInput> doPostForStream(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap Map<String, String> map, @HeaderList List<Header> list, @FieldMap(encode = true) Map<String, String> map2, @ExtraInfo Object obj);

    @POST
    Call<String> doPostForString(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap Map<String, String> map, @HeaderList List<Header> list, @Body TypedOutput typedOutput, @ExtraInfo Object obj);

    @FormUrlEncoded
    @POST
    Call<String> doPostForString(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap Map<String, String> map, @HeaderList List<Header> list, @FieldMap(encode = true) Map<String, String> map2, @ExtraInfo Object obj);

    @GET
    @Streaming
    Call<TypedInput> downloadFile(@AddCommonParam boolean z, @MaxLength int i, @Url String str, @QueryMap(encode = true) Map<String, String> map, @HeaderList List<Header> list, @ExtraInfo Object obj);

    @GET
    Call<String> getUrlContent(@Url String str);
}
