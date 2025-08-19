package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.utils;

import X.C12M5;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import kotlin.Unit;

/* loaded from: classes51.dex */
public interface ToolbarBehaviorApi {
    @POST("/webcast/paid/room_toolbar")
    Observable<C12M5<Unit>> roomToolbar(@Query("room_id") long j, @Query("switch_status") int i, @Query("switch_type") int i2);
}
