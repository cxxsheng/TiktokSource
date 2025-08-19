package com.bytedance.android.live.core.feed;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public interface AsrApi {
    @POST
    Observable<C941030aUE> report(@Url String str, @Body JSONObject jSONObject);
}
