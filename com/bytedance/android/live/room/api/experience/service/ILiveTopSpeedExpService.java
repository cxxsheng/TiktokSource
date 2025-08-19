package com.bytedance.android.live.room.api.experience.service;

import X.InterfaceC1611180rv7;
import X.InterfaceC1620800sAd;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.service.LiveTopSpeedExpService")
/* loaded from: classes27.dex */
public interface ILiveTopSpeedExpService extends IService {
    boolean isDegradingForScene(InterfaceC1611180rv7 interfaceC1611180rv7);

    void registerExpBizListener(InterfaceC1611180rv7 interfaceC1611180rv7, InterfaceC1620800sAd interfaceC1620800sAd);

    void showExpOptDialog();

    void showTopSpeedGuideDialog();

    void showTopSpeedPush(int i, int i2);

    void unregisterExpBizListener(InterfaceC1611180rv7 interfaceC1611180rv7, InterfaceC1620800sAd interfaceC1620800sAd);
}
