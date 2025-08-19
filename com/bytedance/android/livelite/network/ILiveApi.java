package com.bytedance.android.livelite.network;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.HeaderList;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.List;

/* loaded from: classes3.dex */
public interface ILiveApi {
    @GET
    Call<TypedInput> get(@Url String str, @HeaderList List<Header> list);

    @POST
    Call<TypedInput> post(@Url String str, @Body TypedByteArray typedByteArray, @HeaderList List<Header> list);
}
