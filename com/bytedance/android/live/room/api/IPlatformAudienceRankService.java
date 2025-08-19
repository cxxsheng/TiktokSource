package com.bytedance.android.live.room.api;

import X.InterfaceC1689806cn;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter;

@ServiceLookup("com.bytedance.android.live.room.PlatformAudienceRankService")
/* loaded from: classes27.dex */
public interface IPlatformAudienceRankService extends IService {
    WidgetPresenter<InterfaceC1689806cn> getPlatformWatchUserPresenter();

    boolean interceptAudienceCountRefresh();
}
