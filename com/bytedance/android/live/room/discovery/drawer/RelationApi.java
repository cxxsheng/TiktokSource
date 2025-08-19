package com.bytedance.android.live.room.discovery.drawer;

import X.C1430760nE7;
import X.C1ELS;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.GET;
import io.reactivex.Observable;

/* loaded from: classes46.dex */
public interface RelationApi {
    @GET("/webcast/distribution/more_live_relation_show/")
    Observable<C1430760nE7<Room, C1ELS>> getRelationShow();
}
