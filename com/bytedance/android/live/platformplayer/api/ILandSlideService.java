package com.bytedance.android.live.platformplayer.api;

import X.C0ZKL;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.landscapeslide.LandSlideService")
/* loaded from: classes16.dex */
public interface ILandSlideService extends IService {
    boolean checkIsNotSupportLandFromDrawer(C0ZKL c0zkl);

    boolean enableLand2Land();

    long getSelectedRoomId();

    boolean isSlideAble();

    void showToast(C0ZKL c0zkl);
}
