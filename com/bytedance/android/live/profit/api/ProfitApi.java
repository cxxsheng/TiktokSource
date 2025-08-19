package com.bytedance.android.live.profit.api;

import X.C1115020f0r;
import X.C12M5;
import X.C2520509nU;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;

/* loaded from: classes19.dex */
public interface ProfitApi {
    @POST("/webcast/privilege/subscribe/emoji/template/get/")
    Observable<C941030aUE<C1115020f0r>> getVipEmojiTemplateData();

    @POST("/webcast/privilege/subscribe/emoji/add/")
    Observable<C12M5<C2520509nU>> uploadSubscribeCustomEmoji(@Query("emoji_scale") int i, @Query("author_id") String str, @Body TypedOutput typedOutput);
}
