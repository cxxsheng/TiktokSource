package com.bytedance.android.live.core.gift;

import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public interface IMiddlewareGiftCoreService extends IService {
    IGift findGiftById(long j);

    ILiteGiftProtocol findLiteGiftById(long j);

    void openGiftDialog(int i, long j, Bundle bundle, List<String> list, boolean z, String str);

    void openGiftDialog(int i, long j, String str, Bundle bundle, int i2, JSONObject jSONObject, String str2);

    void openGiftDialog(IBaseUser iBaseUser);

    void openGiftDialog(IBaseUser iBaseUser, Bundle bundle);

    void registerRecommendReceiver(String str, String str2, Map<String, String> map, Map<String, String> map2);
}
