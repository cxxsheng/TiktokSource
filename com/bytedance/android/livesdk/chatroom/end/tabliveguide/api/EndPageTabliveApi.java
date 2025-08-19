package com.bytedance.android.livesdk.chatroom.end.tabliveguide.api;

import X.C0B27;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes13.dex */
public interface EndPageTabliveApi {
    @GET("/webcast/distribution/live_tab_guide")
    Observable<C941030aUE<C0B27>> getEndPageTabliveData(@Query("anchor_id") String str, @Query("room_id") String str2, @Query(Scene.SCENE_SERVICE) String str3);
}
