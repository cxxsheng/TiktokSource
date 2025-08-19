package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetPresetCardResponse;
import com.bytedance.android.livehostapi.business.depend.livead.model.StampSensitiveResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface MiniAppExplainCardApi {
    @GET("/webcast/stamp/check/")
    Observable<C941030aUE<StampSensitiveResponse>> checkStamp(@Query("type") Integer num, @Query("text") String str);

    @GET("/webcast/microapp/get/preset_card/")
    Observable<C12M5<GetPresetCardResponse>> getPresetCard(@Query(Constants.APP_ID) String str, @Query("schema") String str2, @Query("source_page") String str3, @Query("need_icon_background") boolean z);
}
