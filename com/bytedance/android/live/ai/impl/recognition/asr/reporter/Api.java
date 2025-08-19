package com.bytedance.android.live.ai.impl.recognition.asr.reporter;

import X.C918600Zu3;
import X.C918670ZuA;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface Api {
    @POST
    Observable<C918670ZuA> report(@Url String str, @Body C918600Zu3 c918600Zu3);
}
