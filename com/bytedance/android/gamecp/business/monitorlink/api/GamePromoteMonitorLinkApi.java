package com.bytedance.android.gamecp.business.monitorlink.api;

import X.AbstractC19782212Lh;
import com.bytedance.android.gamecp.business.monitorlink.api.response.GetPromoteGamesMonitorInfoResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes25.dex */
public interface GamePromoteMonitorLinkApi {
    @FormUrlEncoded
    @POST("/webcast/gamecp/game/get_monitor_info/")
    Observable<AbstractC19782212Lh<GetPromoteGamesMonitorInfoResponse>> getGamePromoteMonitorInfo(@FieldMap Map<String, String> map);
}
