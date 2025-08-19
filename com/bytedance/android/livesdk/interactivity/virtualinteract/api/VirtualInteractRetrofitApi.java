package com.bytedance.android.livesdk.interactivity.virtualinteract.api;

import X.C261770A7o;
import X.C261790A7q;
import X.C941030aUE;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes51.dex */
public interface VirtualInteractRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/anchor/virtualgame/user/create_actor/")
    Observable<C941030aUE<C261790A7q>> createActor(@FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/anchor/virtualgame/user/command/")
    Observable<C941030aUE<C261770A7o>> sendInteractionCommand(@FieldMap HashMap<String, String> map);
}
