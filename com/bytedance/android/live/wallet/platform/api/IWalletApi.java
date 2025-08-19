package com.bytedance.android.live.wallet.platform.api;

import X.C1418590muU;
import X.C1422820n1J;
import X.C1430760nE7;
import X.C1478990oTu;
import X.C941030aUE;
import com.bytedance.android.live.base.model.MinorExtra;
import com.bytedance.android.live.network.annotation.MonitorTimeCost;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.wallet.model.MinorExtraJson;
import com.bytedance.android.live.wallet.model.WalletCheckOrderOriginalResult;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes25.dex */
public interface IWalletApi {
    @FormUrlEncoded
    @POST("/webcast/certification/ack_cert_auth/")
    Observable<C941030aUE<C1422820n1J>> ackCertAuth(@FieldMap Map<String, String> map);

    @MonitorTimeCost(key = "rechargeOrder")
    @GET("/webcast/wallet_api/diamond_buy/")
    Observable<C1430760nE7<C1478990oTu, MinorExtraJson>> createPreOrder(@QueryMap Map<String, Object> map);

    @MonitorTimeCost(key = "rechargeOrderPb")
    @GET("/webcast/wallet_api/diamond_buy/")
    Observable<ExtraResponse<C1478990oTu, MinorExtra>> createPreOrderPb(@QueryMap Map<String, Object> map);

    @GET("/webcast/wallet_api/withdrawal_qualification/")
    Observable<C941030aUE<C1418590muU>> getWithdrawQualificationStatus(@QueryMap Map<String, Object> map);

    @MonitorTimeCost(key = "queryOrder")
    @GET("/webcast/wallet_api/query_order/")
    Observable<WalletCheckOrderOriginalResult> queryOrder(@QueryMap Map<String, Object> map);

    @FormUrlEncoded
    @POST
    Observable<C941030aUE<Void>> unbindOldWithdrawAccount(@Url String str, @FieldMap Map<String, String> map);
}
