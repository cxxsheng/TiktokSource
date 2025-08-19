package com.bytedance.android.gamecp.business.datachannelmonitorlink.api;

import X.AbstractC19782212Lh;
import com.bytedance.android.gamecp.business.datachannelmonitorlink.api.response.GetGameDataChannelMonitorInfoResponse;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes25.dex */
public interface DataChannelMonitorLinkApi {
    @FormUrlEncoded
    @POST("/webcast/gamecp/attribute/get_data_channel_monitor_info/")
    Observable<AbstractC19782212Lh<GetGameDataChannelMonitorInfoResponse>> getGamePromoteMonitorInfo(@FieldMap Map<String, String> map);
}
