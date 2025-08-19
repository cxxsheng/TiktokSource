package com.bytedance.android.livesdk.interactivity.service.textrender.inject;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.FansClubMemberUser")
/* loaded from: classes27.dex */
public interface IFansClubMemberUser extends IService {
    boolean canShowVipSingleBadge();

    boolean enableEcomFansClubReverse();

    boolean isShopFansClubUser();
}
