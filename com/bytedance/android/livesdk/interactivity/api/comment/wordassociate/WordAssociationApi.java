package com.bytedance.android.livesdk.interactivity.api.comment.wordassociate;

import X.C12M5;
import X.C1582990rBe;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes27.dex */
public interface WordAssociationApi {
    @FormUrlEncoded
    @POST("/webcast/interaction/word_association/")
    Observable<C12M5<C1582990rBe>> association(@FieldMap Map<String, String> map, @Header("x-tt-request-tag") String str);
}
