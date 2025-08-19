package com.bytedance.android.ec.common.api;

import com.bytedance.android.shopping.api.common.TickListener;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface ISkuLiveService {
    JSONObject getLogDataForCouponPanelFromSku();

    void registerTickListener(TickListener tickListener);

    void unRegisterTickListener(TickListener tickListener);
}
