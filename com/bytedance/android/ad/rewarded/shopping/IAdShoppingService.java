package com.bytedance.android.ad.rewarded.shopping;

import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public interface IAdShoppingService {
    void getRewardInfo(Context context, JSONObject jSONObject, GetRewardInfoCallback getRewardInfoCallback);

    boolean openAdShoppingPage(Context context, JSONObject jSONObject);
}
